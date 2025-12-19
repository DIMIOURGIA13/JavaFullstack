package com.JAVAtraining.FirstApplication.DTO;

public class ReelsPatchDTO {

    private String reelsData;
    private Integer likes; // wrapper class

    public String getReelsData() {
        return reelsData;
    }

    public void setReelsData(String reelsData) {
        this.reelsData = reelsData;
    }

    public Integer getLikes() {
        return likes;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }
}
