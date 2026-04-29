package com.chaoxing.securitylib.napi;

import android.content.Context;
import com.fort.andjni.JniLib;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CxDevice {
    public CxDevice() {
        JniLib.m107279cV(CxDevice.class, this, Integer.valueOf(InterfaceC32369r.f125245u0));
    }

    /* renamed from: a */
    public static String m97944a(Context context, String str) {
        Object objM107277cL = JniLib.m107277cL(CxDevice.class, context, str, 137);
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }

    public static native String decryptDeviceInfo(String str);

    public static native String getDeviceInfo(Context context, String str, String str2, String str3);

    static {
        System.loadLibrary("securitylib");
    }
}
