package com.fdmgroup.CVGenerator.model.enums;

import com.fdmgroup.CVGenerator.security.EnumEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

public enum SecretQuestions {

    QUESTION1("What is the name of your first pet?"),

    QUESTION2("What city were you born in?"),

    QUESTION3("What is your favorite food?"),

    QUESTION4("What is the name of your favorite teacher?"),

    QUESTION5("What was the first concert you attended?"),

    QUESTION6("In what city did your parents meet?"),

    QUESTION7("What is the name of your favorite childhood friend?"),

    QUESTION8("What is the name of the street you grew up on?"),

    QUESTION9("What is your mother's maiden name?");

    private final String question;

    SecretQuestions(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }
}
