package com.ace.emailsender.dto;

public record EmailMessage(String to, String subject, String message) {
}
