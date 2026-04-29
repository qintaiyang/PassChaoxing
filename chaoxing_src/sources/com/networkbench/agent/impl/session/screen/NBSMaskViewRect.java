package com.networkbench.agent.impl.session.screen;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSMaskViewRect {
    private String className;
    private Rect rect;
    private String viewId = "";
    private NBSMaskViewType viewType;

    public boolean isContainViewRect(Rect rect) {
        Rect rect2;
        return (rect == null || (rect2 = this.rect) == null || !rect2.contains(rect)) ? false : true;
    }

    public String getClassName() {
        String str = this.className;
        return str == null ? "" : str;
    }

    public Rect getRect() {
        Rect rect = this.rect;
        return rect == null ? new Rect() : rect;
    }

    public String getViewId() {
        return this.viewId;
    }

    public NBSMaskViewType getViewType() {
        return this.viewType;
    }

    public boolean isRectOutofScreen(int i11, int i12) {
        Rect rect = this.rect;
        return rect == null || rect.left >= i11 || rect.top >= i12 || rect.right <= 0 || rect.bottom <= 0;
    }

    public void setViewId(String str) {
        if (str == null) {
            return;
        }
        this.viewId = str;
    }

    @NonNull
    public String toString() {
        return "maskViewRect:{rect:" + this.rect + ", viewType:" + this.viewType + ", className:" + this.className + C37850f.f139769d;
    }

    public NBSMaskViewRect(Rect rect, NBSMaskViewType nBSMaskViewType, String str) {
        this.rect = rect;
        this.viewType = nBSMaskViewType;
        this.className = str;
    }
}
