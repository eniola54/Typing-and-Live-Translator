package com.beer.smartTyping.model;

import com.google.gson.annotations.SerializedName;

public class Language {

    @SerializedName("responseData")
    private ResponseData responseData;

    public String getTranslateResult() {
        if (responseData != null) return responseData.getTranslatedText();
        return "N/A";
    }

    public String getTypeTest() {
        if (responseData != null) return responseData.getMatch();
        return "N/A";
    }

    public static class ResponseData {
        @SerializedName("translatedText")
        private String translatedText;

        @SerializedName("match")
        private String match;

        public String getTranslatedText() { return translatedText; }
        public String getMatch() { return match != null ? match.toString() : "N/A"; }
    }
}