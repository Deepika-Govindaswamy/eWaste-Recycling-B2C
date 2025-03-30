package com.sheffield.ewaste.search_device_value;

public class SearchDeviceValueResult {
    private String title; //result title
    private String link; //result link
    private String snippet; //result brief
    private String imageUrl; //result image (optional)

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "SearchDeviceValueResult{" +
                "title='" + title + '\'' +
                ", link='" + link + '\'' +
                ", snippet='" + snippet + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
