/*
Copyright 2026 The Kubernetes Authors.
Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at
http://www.apache.org/licenses/LICENSE-2.0
Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
*/
package io.kubernetes.client.openapi;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.kubernetes.client.openapi.models.V1JSONSchemaProps;
import io.kubernetes.client.openapi.models.V1Node;
import io.kubernetes.client.openapi.models.V1NodeSystemInfo;
import io.kubernetes.client.openapi.models.V1Status;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class UnknownFieldTest {
  private static final String REQUIRED =
      "\"architecture\":\"amd64\",\"bootID\":\"b\",\"containerRuntimeVersion\":\"c\","
          + "\"kernelVersion\":\"k\",\"kubeProxyVersion\":\"kp\",\"kubeletVersion\":\"kl\","
          + "\"machineID\":\"m\",\"operatingSystem\":\"linux\",\"osImage\":\"o\",\"systemUUID\":\"u\"";

  private final JSON json = new JSON();

  @Test
  public void unknownFieldsLandInAdditionalProperties() {
    V1NodeSystemInfo i =
        json.deserialize(
            "{" + REQUIRED + ",\"newStr\":\"x\",\"newNum\":3,\"newBool\":true,\"newObj\":{\"a\":1},\"newArr\":[1,2]}",
            V1NodeSystemInfo.class);
    assertThat(i.getArchitecture()).isEqualTo("amd64");
    Map<String, Object> ap = i.getAdditionalProperties();
    assertThat(ap).containsKeys("newStr", "newNum", "newBool", "newObj", "newArr");
    assertThat(i.getAdditionalProperty("newStr")).isEqualTo("x");
    assertThat(i.getAdditionalProperty("newBool")).isEqualTo(true);
    assertThat(ap.get("newArr")).isInstanceOf(List.class);
    assertThat(ap.get("newObj")).isInstanceOf(Map.class);
    // round trip keeps the unknown fields
    String out = json.serialize(i);
    assertThat(out).contains("\"newStr\":\"x\"").contains("\"newArr\":[1.0,2.0]");
    assertThat(out).doesNotContain("additionalProperties");
  }

  @Test
  public void knownOnlyHasNullAdditionalProperties() {
    V1NodeSystemInfo i = json.deserialize("{" + REQUIRED + "}", V1NodeSystemInfo.class);
    assertThat(i.getAdditionalProperties()).isNull();
  }

  @Test
  public void nestedUnknownField() {
    V1Node n =
        json.deserialize(
            "{\"kind\":\"Node\",\"status\":{\"nodeInfo\":{" + REQUIRED + ",\"future\":\"y\"},\"futureStatus\":1}}",
            V1Node.class);
    assertThat(n.getStatus().getNodeInfo().getAdditionalProperty("future")).isEqualTo("y");
    assertThat(n.getStatus().getAdditionalProperty("futureStatus")).isNotNull();
  }

  @Test
  public void missingRequiredFieldStillThrows() {
    String noArch = REQUIRED.replace("\"architecture\":\"amd64\",", "");
    assertThatThrownBy(() -> json.deserialize("{" + noArch + ",\"newStr\":\"x\"}", V1NodeSystemInfo.class))
        .hasMessageContaining("architecture");
  }

  @Test
  public void wrongTypedFieldStillThrows() {
    String bad = REQUIRED.replace("\"architecture\":\"amd64\"", "\"architecture\":{\"a\":1}");
    assertThatThrownBy(() -> json.deserialize("{" + bad + "}", V1NodeSystemInfo.class))
        .hasMessageContaining("architecture");
    String badArr = REQUIRED.replace("\"architecture\":\"amd64\"", "\"architecture\":[1]");
    assertThatThrownBy(() -> json.deserialize("{" + badArr + "}", V1NodeSystemInfo.class))
        .hasMessageContaining("architecture");
  }

  @Test
  public void patchedModelsStillTolerant() {
    V1Status s = json.deserialize("{\"kind\":\"Status\",\"weird\":1}", V1Status.class);
    assertThat(s.getKind()).isEqualTo("Status");
    V1JSONSchemaProps p = json.deserialize("{\"type\":\"object\",\"weird\":1}", V1JSONSchemaProps.class);
    assertThat(p.getType()).isEqualTo("object");
  }
}
