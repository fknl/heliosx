package com.heliosx.genovia.service;

import com.heliosx.genovia.model.Product;
import com.heliosx.genovia.model.Question;
import com.heliosx.genovia.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    private final ProductRepo productRepo;

    public QuestionService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public List<Question> getQuestions(String productId) {
        final Optional<Product> productFound = productRepo.getProducts().stream()
                .filter(product -> product.base().id().equals(productId))
                .findFirst();
        if (productFound.isEmpty()) {
            return List.of();
        }

        final HashSet<String> questionsSet = new HashSet<>(productFound.get().questions());
        return productRepo.getQuestions().stream().filter(question -> questionsSet.contains(question.uuid())).toList();

    }
}
