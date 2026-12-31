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
package io.kubernetes.client.openapi.models;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import io.kubernetes.client.openapi.models.V1alpha3ShareableCapacityStatus;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.kubernetes.client.openapi.JSON;

/**
 * ShareableSummaryStatus reports aggregate capacity for a pool that contains devices with AllowMultipleAllocations.
 */
@ApiModel(description = "ShareableSummaryStatus reports aggregate capacity for a pool that contains devices with AllowMultipleAllocations.")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-10-15T02:48:00.835726Z[Etc/UTC]", comments = "Generator version: 7.18.0")
public class V1alpha3ShareableSummaryStatus {
  public static final String SERIALIZED_NAME_CAPACITY = "capacity";
  @SerializedName(SERIALIZED_NAME_CAPACITY)
  @jakarta.annotation.Nullable
  private List<V1alpha3ShareableCapacityStatus> capacity = new ArrayList<>();

  public static final String SERIALIZED_NAME_FULLY_AVAILABLE_DEVICES = "fullyAvailableDevices";
  @SerializedName(SERIALIZED_NAME_FULLY_AVAILABLE_DEVICES)
  @jakarta.annotation.Nonnull
  private Integer fullyAvailableDevices;

  public static final String SERIALIZED_NAME_PARTIALLY_AVAILABLE_DEVICES = "partiallyAvailableDevices";
  @SerializedName(SERIALIZED_NAME_PARTIALLY_AVAILABLE_DEVICES)
  @jakarta.annotation.Nonnull
  private Integer partiallyAvailableDevices;

  public V1alpha3ShareableSummaryStatus() {
  }

  public V1alpha3ShareableSummaryStatus capacity(@jakarta.annotation.Nullable List<V1alpha3ShareableCapacityStatus> capacity) {
    this.capacity = capacity;
    return this;
  }

  public V1alpha3ShareableSummaryStatus addCapacityItem(V1alpha3ShareableCapacityStatus capacityItem) {
    if (this.capacity == null) {
      this.capacity = new ArrayList<>();
    }
    this.capacity.add(capacityItem);
    return this;
  }

  /**
   * Capacity reports aggregate total, consumed, and available amounts per shareable capacity key across the pool.
   * @return capacity
   */
  @jakarta.annotation.Nullable
  @ApiModelProperty(value = "Capacity reports aggregate total, consumed, and available amounts per shareable capacity key across the pool.")
  public List<V1alpha3ShareableCapacityStatus> getCapacity() {
    return capacity;
  }

  public void setCapacity(@jakarta.annotation.Nullable List<V1alpha3ShareableCapacityStatus> capacity) {
    this.capacity = capacity;
  }


  public V1alpha3ShareableSummaryStatus fullyAvailableDevices(@jakarta.annotation.Nonnull Integer fullyAvailableDevices) {
    this.fullyAvailableDevices = fullyAvailableDevices;
    return this;
  }

  /**
   * FullyAvailableDevices is the number of shareable devices with no capacity consumed.
   * @return fullyAvailableDevices
   */
  @jakarta.annotation.Nonnull
  @ApiModelProperty(required = true, value = "FullyAvailableDevices is the number of shareable devices with no capacity consumed.")
  public Integer getFullyAvailableDevices() {
    return fullyAvailableDevices;
  }

  public void setFullyAvailableDevices(@jakarta.annotation.Nonnull Integer fullyAvailableDevices) {
    this.fullyAvailableDevices = fullyAvailableDevices;
  }


  public V1alpha3ShareableSummaryStatus partiallyAvailableDevices(@jakarta.annotation.Nonnull Integer partiallyAvailableDevices) {
    this.partiallyAvailableDevices = partiallyAvailableDevices;
    return this;
  }

  /**
   * PartiallyAvailableDevices is the number of shareable devices with some but not all capacity consumed.
   * @return partiallyAvailableDevices
   */
  @jakarta.annotation.Nonnull
  @ApiModelProperty(required = true, value = "PartiallyAvailableDevices is the number of shareable devices with some but not all capacity consumed.")
  public Integer getPartiallyAvailableDevices() {
    return partiallyAvailableDevices;
  }

  public void setPartiallyAvailableDevices(@jakarta.annotation.Nonnull Integer partiallyAvailableDevices) {
    this.partiallyAvailableDevices = partiallyAvailableDevices;
  }

  /**
   * A container for additional, undeclared properties.
   * This is a holder for any undeclared properties as specified with
   * the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * If the property does not already exist, create it otherwise replace it.
   *
   * @param key name of the property
   * @param value value of the property
   * @return the V1alpha3ShareableSummaryStatus instance itself
   */
  public V1alpha3ShareableSummaryStatus putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return a map of objects
   */
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key name of the property
   * @return an object
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    V1alpha3ShareableSummaryStatus v1alpha3ShareableSummaryStatus = (V1alpha3ShareableSummaryStatus) o;
    return Objects.equals(this.capacity, v1alpha3ShareableSummaryStatus.capacity) &&
        Objects.equals(this.fullyAvailableDevices, v1alpha3ShareableSummaryStatus.fullyAvailableDevices) &&
        Objects.equals(this.partiallyAvailableDevices, v1alpha3ShareableSummaryStatus.partiallyAvailableDevices)&&
        Objects.equals(this.additionalProperties, v1alpha3ShareableSummaryStatus.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(capacity, fullyAvailableDevices, partiallyAvailableDevices, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class V1alpha3ShareableSummaryStatus {\n");
    sb.append("    capacity: ").append(toIndentedString(capacity)).append("\n");
    sb.append("    fullyAvailableDevices: ").append(toIndentedString(fullyAvailableDevices)).append("\n");
    sb.append("    partiallyAvailableDevices: ").append(toIndentedString(partiallyAvailableDevices)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("capacity", "fullyAvailableDevices", "partiallyAvailableDevices"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("fullyAvailableDevices", "partiallyAvailableDevices"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to V1alpha3ShareableSummaryStatus
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!V1alpha3ShareableSummaryStatus.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in V1alpha3ShareableSummaryStatus is not found in the empty JSON string", V1alpha3ShareableSummaryStatus.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : V1alpha3ShareableSummaryStatus.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("capacity") != null && !jsonObj.get("capacity").isJsonNull()) {
        JsonArray jsonArraycapacity = jsonObj.getAsJsonArray("capacity");
        if (jsonArraycapacity != null) {
          // ensure the json data is an array
          if (!jsonObj.get("capacity").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `capacity` to be an array in the JSON string but got `%s`", jsonObj.get("capacity").toString()));
          }

          // validate the optional field `capacity` (array)
          for (int i = 0; i < jsonArraycapacity.size(); i++) {
            V1alpha3ShareableCapacityStatus.validateJsonElement(jsonArraycapacity.get(i));
          };
        }
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!V1alpha3ShareableSummaryStatus.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'V1alpha3ShareableSummaryStatus' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<V1alpha3ShareableSummaryStatus> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(V1alpha3ShareableSummaryStatus.class));

       return (TypeAdapter<T>) new TypeAdapter<V1alpha3ShareableSummaryStatus>() {
           @Override
           public void write(JsonWriter out, V1alpha3ShareableSummaryStatus value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public V1alpha3ShareableSummaryStatus read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             V1alpha3ShareableSummaryStatus instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of V1alpha3ShareableSummaryStatus given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of V1alpha3ShareableSummaryStatus
   * @throws IOException if the JSON string is invalid with respect to V1alpha3ShareableSummaryStatus
   */
  public static V1alpha3ShareableSummaryStatus fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, V1alpha3ShareableSummaryStatus.class);
  }

  /**
   * Convert an instance of V1alpha3ShareableSummaryStatus to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}
