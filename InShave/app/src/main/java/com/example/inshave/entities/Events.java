package com.example.inshave.entities;

import androidx.annotation.DrawableRes;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "eventTable")
public class Events {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @DrawableRes
    private int imageRes;

    private String title;
    private String description;

    public Events(int id, int imageRes, String title, String description) {
        this.id = id;
        this.imageRes = imageRes;
        this.title = title;
        this.description = description;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
