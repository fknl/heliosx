package com.heliosx.genovia.model;

import java.util.List;

public record AnswerResponse(List<String> wrongAnswer,List<String> missingAnswer, String result) {
}
