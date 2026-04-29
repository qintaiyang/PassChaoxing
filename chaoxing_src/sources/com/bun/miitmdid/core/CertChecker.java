package com.bun.miitmdid.core;

import android.content.Context;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CertChecker {

    /* renamed from: a */
    public static final CertChecker f16589a = new CertChecker();

    /* renamed from: a */
    public static native CertChecker m18391a();

    public native boolean verifyCert(Context context, String str);

    static {
        try {
            System.loadLibrary("msaoaidauth");
        } catch (RuntimeException e11) {
            e11.printStackTrace();
        }
    }
}
