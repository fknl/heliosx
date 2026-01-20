package com.heliosx.genovia.service;

import com.heliosx.genovia.model.Answer;
import com.heliosx.genovia.model.AnswerResponse;
import com.heliosx.genovia.model.Question;
import com.heliosx.genovia.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnswerService {

    private final ProductRepo productRepo;

    private final QuestionService questionService;

    public AnswerService(ProductRepo productRepo, QuestionService questionService) {
        this.productRepo = productRepo;
        this.questionService = questionService;
    }

    public AnswerResponse getAnswers(String productId, List<Answer> answers) {
        List<String> wrongAnswer = new ArrayList<>();
        List<String> missingAnswer = new ArrayList<>();

        final boolean existingProduct = productRepo.getProducts().stream().anyMatch(obj -> obj.base().id().equals(productId));
        if (!existingProduct) {
            return new AnswerResponse(wrongAnswer, missingAnswer, "You send wrong product id !");
        }
        final List<Question> questions = questionService.getQuestions(productId);
        Map<String, Answer> answerMap = answers.stream()
                .collect(Collectors.toMap(
                        Answer::uuid,
                        answer -> answer
                ));
        for (Question question : questions) {
            if (answerMap.containsKey(question.uuid())) {
                final Answer answer = answerMap.get(question.uuid());
                if (!answer.choiceList().equals(question.answers())) {
                    wrongAnswer.add(answer.uuid());
                }
            } else {
                missingAnswer.add(question.uuid());
            }
        }
        String result = !wrongAnswer.isEmpty() ? "You are not eligible for this product"
                : !missingAnswer.isEmpty() ? "You have unset answers !"
                : "You are eligible for this product ";

        return new AnswerResponse(wrongAnswer, missingAnswer, result);
    }

}
