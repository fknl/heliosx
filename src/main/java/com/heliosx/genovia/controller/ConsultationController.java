package com.heliosx.genovia.controller;

import com.heliosx.genovia.model.Answer;
import com.heliosx.genovia.model.AnswerResponse;
import com.heliosx.genovia.model.Product;
import com.heliosx.genovia.model.Question;
import com.heliosx.genovia.service.AnswerService;
import com.heliosx.genovia.service.ProductService;
import com.heliosx.genovia.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ConsultationController {


    private final AnswerService answerService;

    private final ProductService productService;

    private final QuestionService questionService;

    public ConsultationController(AnswerService answerService, ProductService productService, QuestionService questionService) {
        this.answerService = answerService;
        this.productService = productService;
        this.questionService = questionService;
    }


    @GetMapping(value = "/products")
    List<Product> getProducts() {
        return productService.getProducts();
    }


    @GetMapping(value = "/questions/{productId}")
    List<Question> getQuestions(@PathVariable String productId) {
        return questionService.getQuestions(productId);
    }

    @PostMapping(value = "/questions/{productId}")
    AnswerResponse sendResult(@PathVariable String productId, @RequestBody List<Answer> answer) {
        return answerService.getAnswers(productId, answer);
    }


}
