package com.eightfold.transformer.normalizer;

public class PhoneNormalizer {

    public String normalize(String phone) {

        if (phone == null || phone.isEmpty()) {
            return null;
        }

        phone = phone.replaceAll("\\D", "");

        if (phone.length() == 10) {
            return "+91" + phone;
        }

        return phone;
    }
}