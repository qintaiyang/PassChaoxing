package com.chaoxing.mobile.sign.util;

import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.sign.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22027c {

    /* renamed from: a */
    public static boolean f81339a = true;

    /* renamed from: b */
    public static String f81340b = "zxing";

    /* renamed from: a */
    public static void m87860a(String msg) {
        if (!f81339a || msg == null || TextUtils.isEmpty(msg)) {
            return;
        }
        C6335d.m22919d().mo22905d(f81340b, msg);
    }

    /* renamed from: b */
    public static void m87861b(String msg) {
        if (!f81339a || msg == null || TextUtils.isEmpty(msg)) {
            return;
        }
        C6335d.m22919d().mo22907e(f81340b, msg);
    }

    /* renamed from: c */
    public static void m87862c(String msg) {
        if (!f81339a || msg == null || TextUtils.isEmpty(msg)) {
            return;
        }
        C6335d.m22919d().mo22909i(f81340b, msg);
    }
}
