package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMABase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class EMBase<T> {
    protected T emaObject;

    public boolean equals(Object obj) {
        T t11 = this.emaObject;
        return (t11 == null || !(t11 instanceof EMABase) || obj == null || !(obj instanceof EMBase)) ? (t11 == null || !(t11 instanceof EMABase) || obj == null || !(obj instanceof EMABase)) ? super.equals(obj) : t11.equals(obj) : t11.equals(((EMBase) obj).emaObject);
    }

    public int hashCode() {
        T t11 = this.emaObject;
        return (t11 == null || !(t11 instanceof EMABase)) ? super.hashCode() : t11.hashCode();
    }
}
