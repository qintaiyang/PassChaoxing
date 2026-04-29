package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31794m implements BaseNotifyLayoutAdapter {

    /* renamed from: a */
    private Resources f121668a;

    /* renamed from: b */
    private String f121669b;

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getNotificationLayout() {
        return this.f121668a.getIdentifier("push_notify", "layout", this.f121669b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getSuitIconId() {
        Resources resources;
        String str;
        if (C31795n.f121673d) {
            resources = this.f121668a;
            str = "notify_icon_rom30";
        } else if (C31795n.f121672c) {
            resources = this.f121668a;
            str = "notify_icon_rom20";
        } else {
            resources = this.f121668a;
            str = "notify_icon";
        }
        return resources.getIdentifier(str, "id", this.f121669b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getTitleColor() {
        int iIntValue;
        try {
            iIntValue = ((Integer) C31782ag.m128052a("com.android.internal.R$color", "vivo_notification_title_text_color")).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            return this.f121668a.getColor(iIntValue);
        }
        boolean z11 = C31795n.f121673d;
        if (z11) {
            return -1;
        }
        if (!C31795n.f121672c) {
            return -16777216;
        }
        if (z11) {
            return Color.parseColor("#ff999999");
        }
        return -1;
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final void init(Context context) {
        this.f121669b = context.getPackageName();
        this.f121668a = context.getResources();
    }
}
