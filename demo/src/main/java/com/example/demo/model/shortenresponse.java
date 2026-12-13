package com.example.demo.model;

public class shortenresponse {

    private String shortcode;
    private String longurl;

    public shortenresponse(String shortcode,String longurl)
    {

        this.shortcode=shortcode;
        this.longurl=longurl;
    }

    public String getShortcode() {
        return shortcode;
    }

    public String getLongurl() {
        return longurl;
    }
}
