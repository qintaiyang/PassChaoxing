package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAGroupReadAck;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMGroupReadAck extends EMBase<EMAGroupReadAck> {
    EMAGroupReadAck emaObject;

    public EMGroupReadAck() {
        this.emaObject = new EMAGroupReadAck();
    }

    public String getAckId() {
        return this.emaObject.getAckId();
    }

    public String getContent() {
        return this.emaObject.getContent();
    }

    public int getCount() {
        return this.emaObject.getCount();
    }

    public String getFrom() {
        return this.emaObject.getFrom();
    }

    public String getMsgId() {
        return this.emaObject.getMsgId();
    }

    public long getTimestamp() {
        return this.emaObject.getTimestamp();
    }

    public EMGroupReadAck(EMAGroupReadAck eMAGroupReadAck) {
        this.emaObject = new EMAGroupReadAck(eMAGroupReadAck);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
