package com.ironhack.finbankspetros.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ironhack.finbankspetros.enums.CategoryAttribute;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="category_id")
    private Long id;

    @Column(name="category_name", unique = true, nullable = false)
    private String name;

    @Column(name="category_color")
    private String color;

    @Enumerated(EnumType.STRING)
    @Column(name="category_attribute")
    private CategoryAttribute categoryAttribute;

    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonIgnoreProperties("category")
    private List<SubCategory> subCategories;

    public Category() {
    }

    public Category(String name, String color, CategoryAttribute categoryAttribute, List<SubCategory> subCategories) {
        this.name = name;
        this.color = color;
        this.categoryAttribute = categoryAttribute;
        this.subCategories = subCategories;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public CategoryAttribute getCategoryAttribute() {
        return categoryAttribute;
    }

    public void setCategoryAttribute(CategoryAttribute categoryAttribute) {
        this.categoryAttribute = categoryAttribute;
    }

    public List<SubCategory> getSubCategories() {
        return subCategories;
    }

    public void setSubCategories(List<SubCategory> subCategories) {
        this.subCategories = subCategories;
    }
}
