package com.chaoxing.aicore.persistent.message.model;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageExtra implements Serializable {
    private String agentTag;
    private String askContent;

    @Deprecated
    private String cloudState;
    private HashMap<String, String> cloudStates;
    private List<MessageImageInfo> imageInfos;
    private String msgTag;
    private String sessionName;
    private int dislike = 1;
    private int taskFlowStatus = -1;
    private int sessionStatus = -1;
    private int sessionEndStatus = -1;
    private int praiseCount = -1;
    private int dislikeCount = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Tag {
        real_time_search
    }

    public String getAgentTag() {
        return this.agentTag;
    }

    public String getAskContent() {
        return this.askContent;
    }

    public String getCloudState() {
        return this.cloudState;
    }

    public HashMap<String, String> getCloudStates() {
        return this.cloudStates;
    }

    public int getDislike() {
        return this.dislike;
    }

    public int getDislikeCount() {
        return this.dislikeCount;
    }

    public List<MessageImageInfo> getImageInfos() {
        return this.imageInfos;
    }

    public Tag getMsgTag() {
        if (TextUtils.isEmpty(this.msgTag)) {
            return null;
        }
        try {
            return Tag.valueOf(this.msgTag);
        } catch (Exception unused) {
            return null;
        }
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public int getSessionEndStatus() {
        return this.sessionEndStatus;
    }

    public String getSessionName() {
        return this.sessionName;
    }

    public int getSessionStatus() {
        return this.sessionStatus;
    }

    public int getTaskFlowStatus() {
        return this.taskFlowStatus;
    }

    public void setAgentTag(String agentTag) {
        this.agentTag = agentTag;
    }

    public void setAskContent(String askContent) {
        this.askContent = askContent;
    }

    public void setCloudState(String cloudState) {
        this.cloudState = cloudState;
    }

    public void setCloudStates(HashMap<String, String> cloudStates) {
        this.cloudStates = cloudStates;
    }

    public void setDislike(int dislike) {
        this.dislike = dislike;
    }

    public void setDislikeCount(int dislikeCount) {
        this.dislikeCount = dislikeCount;
    }

    public void setImageInfos(List<MessageImageInfo> imageInfos) {
        this.imageInfos = imageInfos;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setSessionEndStatus(int sessionEndStatus) {
        this.sessionEndStatus = sessionEndStatus;
    }

    public void setSessionName(String sessionName) {
        this.sessionName = sessionName;
    }

    public void setSessionStatus(int sessionStatus) {
        this.sessionStatus = sessionStatus;
    }

    public void setTaskFlowStatus(int taskFlowStatus) {
        this.taskFlowStatus = taskFlowStatus;
    }

    public void setMsgTag(Tag msgTag) {
        this.msgTag = msgTag.name();
    }
}
