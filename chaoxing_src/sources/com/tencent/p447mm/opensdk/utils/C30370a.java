package com.tencent.p447mm.opensdk.utils;

import android.os.Bundle;

/* renamed from: com.tencent.mm.opensdk.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30370a {
    /* renamed from: a */
    public static int m122983a(Bundle bundle, String str) {
        if (bundle == null) {
            return -1;
        }
        try {
            return bundle.getInt(str, -1);
        } catch (Exception e11) {
            Log.m122979e("MicroMsg.IntentUtil", "getIntExtra exception:" + e11.getMessage());
            return -1;
        }
    }

    /* renamed from: b */
    public static String m122984b(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.getString(str);
        } catch (Exception e11) {
            Log.m122979e("MicroMsg.IntentUtil", "getStringExtra exception:" + e11.getMessage());
            return null;
        }
    }
}
