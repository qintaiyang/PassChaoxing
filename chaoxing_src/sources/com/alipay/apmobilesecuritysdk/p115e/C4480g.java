package com.alipay.apmobilesecuritysdk.p115e;

import android.content.Context;
import android.content.SharedPreferences;
import p871q2.C39171a;
import p907r2.C39382c;
import p954t2.C40128e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4480g {
    /* renamed from: a */
    public static synchronized String m11922a(Context context, String str) {
        String strM163120a = C40128e.m163120a(context, "openapi_file_pri", "openApi" + str, "");
        if (C39171a.m159571d(strM163120a)) {
            return "";
        }
        String strM160172e = C39382c.m160172e(C39382c.m160168a(), strM163120a);
        return C39171a.m159571d(strM160172e) ? "" : strM160172e;
    }

    /* renamed from: a */
    public static synchronized void m11923a() {
    }

    /* renamed from: a */
    public static synchronized void m11924a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
        if (editorEdit != null) {
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    /* renamed from: a */
    public static synchronized void m11925a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (editorEdit != null) {
                editorEdit.putString("openApi" + str, C39382c.m160169b(C39382c.m160168a(), str2));
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }
}
