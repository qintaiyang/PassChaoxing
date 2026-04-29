package com.chaoxing.mobile.chat.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TopBean implements Serializable {
    public static final int TYPE_FOLDER = 3;
    public static final int TYPE_MESSAGE_CHAT = 1;
    public static final int TYPE_MESSAGE_GROUP_CHAT = 2;
    public static final int TYPE_SYSTEM = 4;

    /* renamed from: id */
    private long f28171id;
    private long insertTime;
    private int operateType;
    private String puid;
    private String sessionId;
    private int sort;
    private int sync;
    private int type;

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            String str = this.sessionId;
            String str2 = ((TopBean) o11).sessionId;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public long getId() {
        return this.f28171id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getOperateType() {
        return this.operateType;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int getSort() {
        return this.sort;
    }

    public int getSync() {
        return this.sync;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.sessionId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setId(long id2) {
        this.f28171id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setOperateType(int operateType) {
        this.operateType = operateType;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setSync(int sync) {
        this.sync = sync;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String toString() {
        return "TopBean{id=" + this.f28171id + ", sync=" + this.sync + ", sessionId='" + this.sessionId + "', operateType=" + this.operateType + ", sort=" + this.sort + ", type=" + this.type + ", insertTime=" + this.insertTime + '}';
    }
}
