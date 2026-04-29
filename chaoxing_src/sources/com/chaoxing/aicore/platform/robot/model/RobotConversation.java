package com.chaoxing.aicore.platform.robot.model;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RobotConversation implements Serializable {
    private CvsInfo cvsInfo;
    private boolean newVisitor;
    private String robotId;
    private String visitorId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CvsInfo implements Serializable {
        private int chatStatus;
        private String conversationId;

        public int getChatStatus() {
            return this.chatStatus;
        }

        public String getConversationId() {
            return this.conversationId;
        }
    }

    public CvsInfo getCvsInfo() {
        return this.cvsInfo;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getVisitorId() {
        return this.visitorId;
    }

    public boolean isNewVisitor() {
        return this.newVisitor;
    }
}
