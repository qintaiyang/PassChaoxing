package com.chaoxing.securitylib.napi;

import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SecurityLib {
    public SecurityLib() {
        JniLib.m107279cV(SecurityLib.class, this, 138);
    }

    public static native String cryptUserAgent(String str, boolean z11);

    public static native boolean verifyJsSign(byte[] bArr, byte[] bArr2);

    public static native String webRequestSign(String str);

    static {
        System.loadLibrary("securitylib");
    }
}
