package com.demo.demokeycloak.util;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public final class JsonUtil {

  private JsonUtil() {
    throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
  }

  public static String toJson(Object object) {
    ObjectMapper mapper = new ObjectMapper().setSerializationInclusion(Include.NON_NULL);
    mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
    mapper.registerModule(new JavaTimeModule());
    String jsonString;

    try {
      jsonString = mapper.writeValueAsString(object);
    } catch (JsonProcessingException ex) {
      log.error("ERROR", ex);
      jsonString = "Can't build json from object";
    }

    return jsonString;
  }

  /**
   * Gets the json by binding to the specified object.
   *
   * @param valueType Type to bind json (any class)
   * @param json      String json
   * @param <T>       Type to bind json
   * @return Object
   */
  public static <T> T fromJson(String json, Class<T> valueType) {
    if (json == null) {
      return null;
    }
    T object = null;
    try {
      object = new ObjectMapper().readValue(json, valueType);
    } catch (IOException e) {
      log.error(e.getMessage());
    }
    return object;
  }

  public static String toJsonDateAsTimestamps(final Object object) {
    final ObjectMapper mapper = new ObjectMapper();
    mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
    mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
    String jsonString = "";
    try {
      jsonString = mapper.writeValueAsString(object);
    } catch (JsonProcessingException e) {
      e.printStackTrace();
      jsonString = "Can't build json from object";
    }
    return jsonString;
  }
}
