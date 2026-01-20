package com.heliosx.genovia.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

import java.util.List;


public record Product(@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
                      List<String> questions,
                      @JsonUnwrapped
                      ProductBase base) {
}

