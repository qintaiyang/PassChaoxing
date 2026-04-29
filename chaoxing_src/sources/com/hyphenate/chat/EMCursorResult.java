package com.hyphenate.chat;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMCursorResult<T> extends EMResult<List<T>> {
    private String cursor = "";

    public String getCursor() {
        return this.cursor;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    @Override // com.hyphenate.chat.EMResult
    public /* bridge */ /* synthetic */ Object getData() {
        return super.getData();
    }

    @Override // com.hyphenate.chat.EMResult
    public /* bridge */ /* synthetic */ void setData(Object obj) {
        super.setData(obj);
    }
}
