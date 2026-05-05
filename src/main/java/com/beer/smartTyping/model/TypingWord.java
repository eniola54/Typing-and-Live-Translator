package com.beer.smartTyping.model;

import com.google.gson.annotations.SerializedName;

public class TypingWord {

    @SerializedName("content")
    private String content;

    @SerializedName("author")
    private String author;

    @SerializedName("length")
    private int length;

    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public int getLength() { return length; }

    @Override
    public String toString() {
        return "Quote: " + content + "\nAuthor: " + author + "\nLength: " + length;
    }
}