package com.cmic.gen.sdk.p279e;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25244c {

    /* renamed from: a */
    private static final C25244c f95922a = new C25244c();

    /* renamed from: b */
    private static boolean f95923b = false;

    /* renamed from: a */
    public static void m103187a(boolean z11) {
        f95923b = z11;
    }

    /* renamed from: a */
    public static void m103186a(String str, String str2) {
        if (f95923b) {
            Log.e("CMCC-SDK:" + str, "" + str2);
        }
    }

    /* renamed from: b */
    public static void m103188b(String str, String str2) {
        if (f95923b) {
            Log.d("CMCC-SDK:" + str, "" + str2);
        }
    }

    /* renamed from: c */
    public static void m103189c(String str, String str2) {
        if (f95923b) {
            Log.i("CMCC-SDK:" + str, "" + str2);
        }
    }
}
