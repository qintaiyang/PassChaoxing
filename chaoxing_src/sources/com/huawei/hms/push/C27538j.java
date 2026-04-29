package com.huawei.hms.push;

import android.app.Notification;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27538j {
    /* renamed from: a */
    public static EnumC27539k m110751a(C27543o c27543o) {
        return (c27543o.m110805v() < 0 || c27543o.m110805v() >= EnumC27539k.values().length) ? EnumC27539k.STYLE_DEFAULT : EnumC27539k.values()[c27543o.m110805v()];
    }

    /* renamed from: a */
    public static void m110752a(Notification.Builder builder, String str, C27543o c27543o) {
        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
        if (!TextUtils.isEmpty(c27543o.m110792g())) {
            bigTextStyle.setBigContentTitle(c27543o.m110792g());
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            bigTextStyle.bigText(str);
        }
        builder.setStyle(bigTextStyle);
    }
}
