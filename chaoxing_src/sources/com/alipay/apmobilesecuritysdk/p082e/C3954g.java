package com.alipay.apmobilesecuritysdk.p082e;

import android.content.Context;
import android.content.SharedPreferences;
import p319q2.C6671a;
import p329r2.C6744c;
import p350t2.C7239e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3954g {
    /* renamed from: a */
    public static synchronized String m8640a(Context context, String str) {
        String strM24223a = C7239e.m24223a(context, "openapi_file_pri", "openApi" + str, "");
        if (C6671a.m22033d(strM24223a)) {
            return "";
        }
        String strM22177e = C6744c.m22177e(C6744c.m22173a(), strM24223a);
        return C6671a.m22033d(strM22177e) ? "" : strM22177e;
    }

    /* renamed from: a */
    public static synchronized void m8641a() {
    }

    /* renamed from: a */
    public static synchronized void m8642a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
        if (editorEdit != null) {
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    /* renamed from: a */
    public static synchronized void m8643a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (editorEdit != null) {
                editorEdit.putString("openApi" + str, C6744c.m22174b(C6744c.m22173a(), str2));
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }
}
