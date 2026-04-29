package com.chaoxing.camera.util;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LogUtil {
    private static final String DEFAULT_TAG = "CJT";

    /* renamed from: d */
    public static void m24514d(String str, String str2) {
        Log.d(str, str2);
    }

    /* renamed from: e */
    public static void m24516e(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: i */
    public static void m24518i(String str, String str2) {
        Log.i(str, str2);
    }

    /* renamed from: v */
    public static void m24520v(String str, String str2) {
        Log.v(str, str2);
    }

    /* renamed from: d */
    public static void m24513d(String str) {
        m24514d(DEFAULT_TAG, str);
    }

    /* renamed from: e */
    public static void m24515e(String str) {
        m24516e(DEFAULT_TAG, str);
    }

    /* renamed from: i */
    public static void m24517i(String str) {
        m24518i(DEFAULT_TAG, str);
    }

    /* renamed from: v */
    public static void m24519v(String str) {
        m24520v(DEFAULT_TAG, str);
    }
}
