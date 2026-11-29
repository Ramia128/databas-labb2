package se.iths.rami.verksamhet.model;

import java.time.LocalDate;

public class AccessCard {
    private final String cardNumber;
    private final LocalDate issueDate;
    private final LocalDate expiryDate;

    public AccessCard(String cardNumber, LocalDate issueDate, LocalDate expiryDate) {
        this.cardNumber = cardNumber;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }
}
