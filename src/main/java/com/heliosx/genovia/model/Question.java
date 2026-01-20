package com.heliosx.genovia.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record Question(
                       String uuid,
                       boolean multipleAnswer,
                       String question,
                       List<Choice> choice,
                       @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
                       List<Integer> answers) {
}
