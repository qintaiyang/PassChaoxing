package com.chaoxing.video.document;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoSeriesInfo implements Serializable {
    private static final long serialVersionUID = 4085390396471647494L;
    private String cateId;
    public String coverLarge;
    public String institution;
    public String keywords;
    public String searchtag;
    public String source;
    public String speakerIntroduction;
    public String speakerPosition;
    public String serid = "";
    public String title = "";
    public String subject = "";
    public String keySpeaker = "";
    public String score = "";
    public String scorecount = "";
    public String playtimes = "";
    public String abstracts = "";
    public String cover = "";
    public String speakerPhoto = "";
    public String date = "";

    public String getAbstracts() {
        return this.abstracts;
    }

    public String getCateId() {
        return this.cateId;
    }

    public String getCover() {
        return this.cover;
    }

    public String getCoverLarge() {
        return this.coverLarge;
    }

    public String getDate() {
        return this.date;
    }

    public String getInstitution() {
        return this.institution;
    }

    public String getKeySpeaker() {
        return this.keySpeaker;
    }

    public String getKeywords() {
        return this.keywords;
    }

    public String getPlaytimes() {
        return this.playtimes;
    }

    public String getScore() {
        return this.score;
    }

    public String getScoreCount() {
        return this.scorecount;
    }

    public String getScorecount() {
        return this.scorecount;
    }

    public String getSearchtag() {
        return this.searchtag;
    }

    public String getSerid() {
        return this.serid;
    }

    public String getSource() {
        return this.source;
    }

    public String getSpeakerIntroduction() {
        return this.speakerIntroduction;
    }

    public String getSpeakerPhoto() {
        return this.cover;
    }

    public String getSpeakerPosition() {
        return this.speakerPosition;
    }

    public String getSubject() {
        return this.subject;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAbstracts(String abstracts) {
        this.abstracts = abstracts;
    }

    public void setCateId(String cateId) {
        this.cateId = cateId;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setCoverLarge(String coverLarge) {
        this.coverLarge = coverLarge;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public void setKeySpeaker(String speaker) {
        this.keySpeaker = speaker;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public void setPlaytimes(String playtimes) {
        this.playtimes = playtimes;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public void setScoreCount(String scorecount) {
        this.scorecount = scorecount;
    }

    public void setScorecount(String scorecount) {
        this.scorecount = scorecount;
    }

    public void setSearchtag(String searchtag) {
        this.searchtag = searchtag;
    }

    public void setSerid(String serid) {
        this.serid = serid;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setSpeakerIntroduction(String speakerIntroduction) {
        this.speakerIntroduction = speakerIntroduction;
    }

    public void setSpeakerPhoto(String photo) {
        this.speakerPhoto = photo;
    }

    public void setSpeakerPosition(String speakerPosition) {
        this.speakerPosition = speakerPosition;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
