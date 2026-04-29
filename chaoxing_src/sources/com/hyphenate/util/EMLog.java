package com.hyphenate.util;

import android.util.Log;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.adapter.EMAChatConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMLog {
    public static boolean debugMode;

    /* renamed from: d */
    public static void m113210d(String str, String str2) {
        if (str2 != null && debugMode) {
            if (EMClient.getInstance().isSdkInited()) {
                EMAChatConfig.logD(str, str2);
            } else {
                Log.d(str, str2);
            }
        }
    }

    /* renamed from: e */
    public static void m113211e(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (EMClient.getInstance().isSdkInited()) {
            EMAChatConfig.logE(str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    /* renamed from: i */
    public static void m113212i(String str, String str2) {
        if (str2 != null && debugMode) {
            if (EMClient.getInstance().isSdkInited()) {
                EMAChatConfig.logI(str, str2);
            } else {
                Log.i(str, str2);
            }
        }
    }

    /* renamed from: v */
    public static void m113213v(String str, String str2) {
        if (str2 != null && debugMode) {
            if (EMClient.getInstance().isSdkInited()) {
                EMAChatConfig.logV(str, str2);
            } else {
                Log.v(str, str2);
            }
        }
    }

    /* renamed from: w */
    public static void m113214w(String str, String str2) {
        if (str2 != null && debugMode) {
            if (EMClient.getInstance().isSdkInited()) {
                EMAChatConfig.logW(str, str2);
            } else {
                Log.w(str, str2);
            }
        }
    }
}
