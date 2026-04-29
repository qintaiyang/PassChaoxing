package com.chaoxing.mobile.chat;

import com.fanzhou.p294to.TList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageTList extends TList<MessageItem> {
    private int noRead;
    private long updateTime;

    public int getNoRead() {
        return this.noRead;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setNoRead(int noRead) {
        this.noRead = noRead;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }
}
