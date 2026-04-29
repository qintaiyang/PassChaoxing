package com.chaoxing.aicore.coze.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeConversation implements Serializable {
    private String appId;
    private CozeCommonData<CozeConversationInfo> conversation;
    private String userId;

    public String getAppId() {
        return this.appId;
    }

    public CozeCommonData<CozeConversationInfo> getConversation() {
        return this.conversation;
    }

    public String getConversationId() {
        CozeCommonData<CozeConversationInfo> cozeCommonData = this.conversation;
        if (cozeCommonData == null || cozeCommonData.getData() == null) {
            return null;
        }
        return this.conversation.getData().getId();
    }

    public String getUserId() {
        return this.userId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setConversation(CozeCommonData<CozeConversationInfo> conversation) {
        this.conversation = conversation;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
