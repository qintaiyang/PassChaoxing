package com.baidu.speech.easr;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class easrNativeJni {
    public static native synchronized int AECExit();

    public static native synchronized int AECInit();

    public static native synchronized int AECProcess(short[] sArr, short[] sArr2, short[] sArr3, int i11);

    public static native synchronized int AECReset();

    public static native synchronized int SetLogLevel(int i11);

    static {
        try {
            synchronized (easrNativeJni.class) {
                System.loadLibrary("bdEASRAndroid");
            }
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    private easrNativeJni() {
    }
}
