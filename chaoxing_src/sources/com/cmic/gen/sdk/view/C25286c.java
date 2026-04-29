package com.cmic.gen.sdk.view;

import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25286c {
    /* renamed from: a */
    public static int m103437a(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    /* renamed from: b */
    public static int m103438b(Context context, String str) {
        int iM103437a = m103437a(context, str, "drawable");
        if (iM103437a != 0) {
            return iM103437a;
        }
        throw new Resources.NotFoundException(str);
    }

    /* renamed from: c */
    public static int m103439c(Context context, String str) {
        int iM103437a = m103437a(context, str, "anim");
        if (iM103437a != 0) {
            return iM103437a;
        }
        throw new Resources.NotFoundException(str);
    }

    /* renamed from: a */
    public static int m103436a(Context context, String str) {
        int iM103437a = m103437a(context, str, "id");
        if (iM103437a != 0) {
            return iM103437a;
        }
        throw new Resources.NotFoundException(str);
    }
}
