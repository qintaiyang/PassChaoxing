package com.chaoxing.mobile.group;

import com.chaoxing.mobile.group.bean.TopicReplyItem;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyResult implements Serializable {
    private List<AtToInfo> atTo;
    private String content;
    private String floor;
    private List<TopicImage> img_data;
    private TopicReplyItem reply;
    private long replyId;
    private String replyUuid;
    private String updateText;

    public List<AtToInfo> getAtTo() {
        return this.atTo;
    }

    public String getContent() {
        return this.content;
    }

    public String getFloor() {
        return this.floor;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public TopicReplyItem getReply() {
        return this.reply;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public String getReplyUuid() {
        return this.replyUuid;
    }

    public String getUpdateText() {
        return this.updateText;
    }

    public void setAtTo(List<AtToInfo> atTo) {
        this.atTo = atTo;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setReply(TopicReplyItem reply) {
        this.reply = reply;
    }

    public void setReplyId(long replyId) {
        this.replyId = replyId;
    }

    public void setReplyUuid(String replyUuid) {
        this.replyUuid = replyUuid;
    }

    public void setUpdateText(String updateText) {
        this.updateText = updateText;
    }
}
