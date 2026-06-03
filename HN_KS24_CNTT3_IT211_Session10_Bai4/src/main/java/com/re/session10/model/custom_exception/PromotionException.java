package com.re.session10.model.custom_exception;

public class PromotionException extends RuntimeException {
    public PromotionException(String message) {
        super(message);
    }
}
