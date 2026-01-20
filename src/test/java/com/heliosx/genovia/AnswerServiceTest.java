package com.heliosx.genovia.service;

import com.heliosx.genovia.model.*;
import com.heliosx.genovia.repository.ProductRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnswerServiceTest {

    @Mock
    private ProductRepo productRepo;

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private AnswerService answerService;

    private final String productId = "prod-1";
    private Product mockProduct;

    @BeforeEach
    void setUp() {
        mockProduct = new Product(List.of("q1"), new ProductBase("Test", productId));
    }

    @Test
    void shouldReturnErrorWhenProductIdIsInvalid() {
        // Given
        when(productRepo.getProducts()).thenReturn(List.of());

        // When
        AnswerResponse response = answerService.getAnswers("wrong-id", List.of());

        // Then
        assertEquals("You send wrong product id !", response.result());
    }

    @Test
    void shouldReturnEligibleWhenAnswersAreCorrect() {
        // Given
        when(productRepo.getProducts()).thenReturn(List.of(mockProduct));

        List<Question> questions = List.of(
                new Question("q1", false, "Q?", List.of(), List.of(1))
        );
        when(questionService.getQuestions(productId)).thenReturn(questions);

        List<Answer> userAnswers = List.of(new Answer("q1", List.of(1)));

        // When
        AnswerResponse response = answerService.getAnswers(productId, userAnswers);

        // Then
        assertEquals("You are eligible for this product ", response.result());
        assertTrue(response.wrongAnswer().isEmpty());
    }

    @Test
    void shouldReturnMissingWhenAnswersAreIncomplete() {
        // Given
        when(productRepo.getProducts()).thenReturn(List.of(mockProduct));
        when(questionService.getQuestions(productId)).thenReturn(List.of(
                new Question("q1", false, "Q1", List.of(), List.of(1))
        ));

        // When: Kullanıcı boş liste gönderiyor
        AnswerResponse response = answerService.getAnswers(productId, List.of());

        // Then
        assertEquals("You have unset answers !", response.result());
        assertEquals("q1", response.missingAnswer().get(0));
    }
}