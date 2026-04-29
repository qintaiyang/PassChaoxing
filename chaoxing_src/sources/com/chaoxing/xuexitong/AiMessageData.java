package com.chaoxing.xuexitong;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AiMessageData implements Serializable {
    private String content;
    private String conversationId;
    private long createTime;
    private String extraInfo;

    /* renamed from: id */
    private String f95650id;
    private String messageId;
    private int messageType;
    private int platform;
    private String robotId;
    private long updateTime;

    public String getContent() {
        return this.content;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public String getId() {
        return this.f95650id;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public int getPlatform() {
        return this.platform;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setId(String id2) {
        this.f95650id = id2;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public void setPlatform(int platform) {
        this.platform = platform;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }
}
