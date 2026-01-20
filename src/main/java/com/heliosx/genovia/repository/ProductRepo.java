package com.heliosx.genovia.repository;

import com.heliosx.genovia.model.Product;
import com.heliosx.genovia.model.Question;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

@Repository
public class ProductRepo {

    private List<Product> productList;
    private List<Question> questionList;

    public List<Product> getProducts() {
        return productList;
    }

    public List<Question> getQuestions() {
        return questionList;
    }

    @PostConstruct
    private void loadProductsAndQuestions() {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/Products.json");
        List<Product> productList = mapper.readValue(is, new TypeReference<List<Product>>() {
        });
        this.productList = List.copyOf(productList);

        is = getClass().getResourceAsStream("/Questions.json");
        List<Question> questionList = mapper.readValue(is, new TypeReference<List<Question>>() {
        });
        this.questionList = List.copyOf(questionList);
        ;
    }


}
