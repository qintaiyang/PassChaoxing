package com.umeng.message.proguard;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.y6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31303y6 {

    /* renamed from: a */
    public static String f120382a;

    /* renamed from: a */
    public static Uri m126903a(Context context) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("content");
        builder.authority(m126904b(context));
        builder.path("MsgAlias");
        return builder.build();
    }

    /* renamed from: b */
    public static String m126904b(Context context) {
        if (f120382a == null) {
            f120382a = context.getPackageName() + ".umeng.message";
        }
        return f120382a;
    }

    /* renamed from: c */
    public static Uri m126905c(Context context) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("content");
        builder.authority(m126904b(context));
        builder.path("InAppLogStores");
        return builder.build();
    }

    /* renamed from: d */
    public static Uri m126906d(Context context) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("content");
        builder.authority(m126904b(context));
        builder.path("MsgLogStores");
        return builder.build();
    }
}
