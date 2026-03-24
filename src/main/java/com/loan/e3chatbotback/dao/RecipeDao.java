package com.loan.e3chatbotback.dao;

import com.loan.e3chatbotback.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeDao extends JpaRepository<Recipe, Integer> {
}
