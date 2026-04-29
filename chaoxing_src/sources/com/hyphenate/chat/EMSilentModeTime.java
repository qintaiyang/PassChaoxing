package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMASilentModeTime;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMSilentModeTime extends EMBase<EMASilentModeTime> {
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMASilentModeTime] */
    public EMSilentModeTime(int i11, int i12) {
        this.emaObject = new EMASilentModeTime(i11, i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getHour() {
        T t11 = this.emaObject;
        if (t11 != 0) {
            return ((EMASilentModeTime) t11).getHour();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getMinute() {
        T t11 = this.emaObject;
        if (t11 != 0) {
            return ((EMASilentModeTime) t11).getMinute();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setHour(int i11) {
        ((EMASilentModeTime) this.emaObject).setHour(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMinute(int i11) {
        ((EMASilentModeTime) this.emaObject).setMinute(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeTime(EMASilentModeTime eMASilentModeTime) {
        this.emaObject = eMASilentModeTime;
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
