package com.techDuoBackend.TechDuoBackend.Entites;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "terms")
public class Term {
    @Id
    private String id;
    private String term;
    private String definition;
    private String example;
    private String codeSnippet;

    public Term() {}

    public Term(String id, String term, String definition, String example, String codeSnippet) {
        this.id = id;
        this.term = term;
        this.definition = definition;
        this.example = example;
        this.codeSnippet = codeSnippet;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }

    public String getCodeSnippet() {
        return codeSnippet;
    }

    public void setCodeSnippet(String codeSnippet) {
        this.codeSnippet = codeSnippet;
    }
}



