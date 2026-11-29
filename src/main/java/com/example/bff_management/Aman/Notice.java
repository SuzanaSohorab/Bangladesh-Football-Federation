package com.example.bff_management.Aman;

import java.time.LocalDate;

public class Notice {
    private String noticeId;
    private String title;
    private String details;
    private LocalDate publishDate;

    public Notice(String noticeId, String title, String details, LocalDate publishDate) {
        this.noticeId = noticeId;
        this.title = title;
        this.details = details;
        this.publishDate = publishDate;
    }

    public String getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(String noticeId) {
        this.noticeId = noticeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }

    @Override
    public String toString() {
        return noticeId + ": " + title;
    }
}