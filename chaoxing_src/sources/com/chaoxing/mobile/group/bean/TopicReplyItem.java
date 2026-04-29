package com.chaoxing.mobile.group.bean;

import com.chaoxing.mobile.group.AtToInfo;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyItem implements Serializable {
    private List<AtToInfo> atTo;
    private String bbsid;
    private String content;
    private String content_imgs;
    private long create_time;
    private String createrName;
    private int createrPuid;
    private int creater_id;
    private int floor;

    /* renamed from: id */
    private int f46960id;
    private int lastLevelId;
    private int last_level_id;
    private int praise_count;
    private int reply_praise_count;
    private int root_id;
    private ScoreItem score;

    /* renamed from: top, reason: collision with root package name */
    private int f152682top;
    private int topic_creater_id;
    private int topic_id;
    private int unitId;
    private String uuid;

    public List<AtToInfo> getAtTo() {
        return this.atTo;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_imgs() {
        return this.content_imgs;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public int getFloor() {
        return this.floor;
    }

    public int getId() {
        return this.f46960id;
    }

    public int getLastLevelId() {
        return this.lastLevelId;
    }

    public int getLast_level_id() {
        return this.last_level_id;
    }

    public int getPraise_count() {
        return this.praise_count;
    }

    public int getReply_praise_count() {
        return this.reply_praise_count;
    }

    public int getRoot_id() {
        return this.root_id;
    }

    public ScoreItem getScore() {
        return this.score;
    }

    public int getTop() {
        return this.f152682top;
    }

    public int getTopic_creater_id() {
        return this.topic_creater_id;
    }

    public int getTopic_id() {
        return this.topic_id;
    }

    public int getUnitId() {
        return this.unitId;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAtTo(List<AtToInfo> atTo) {
        this.atTo = atTo;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_imgs(String content_imgs) {
        this.content_imgs = content_imgs;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public void setId(int id2) {
        this.f46960id = id2;
    }

    public void setLastLevelId(int lastLevelId) {
        this.lastLevelId = lastLevelId;
    }

    public void setLast_level_id(int last_level_id) {
        this.last_level_id = last_level_id;
    }

    public void setPraise_count(int praise_count) {
        this.praise_count = praise_count;
    }

    public void setReply_praise_count(int reply_praise_count) {
        this.reply_praise_count = reply_praise_count;
    }

    public void setRoot_id(int root_id) {
        this.root_id = root_id;
    }

    public void setScore(ScoreItem score) {
        this.score = score;
    }

    public void setTop(int top2) {
        this.f152682top = top2;
    }

    public void setTopic_creater_id(int topic_creater_id) {
        this.topic_creater_id = topic_creater_id;
    }

    public void setTopic_id(int topic_id) {
        this.topic_id = topic_id;
    }

    public void setUnitId(int unitId) {
        this.unitId = unitId;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}
