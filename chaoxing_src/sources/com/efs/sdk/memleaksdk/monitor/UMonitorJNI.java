package com.efs.sdk.memleaksdk.monitor;

import com.efs.sdk.memleaksdk.monitor.internal.C25661g;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UMonitorJNI {

    /* renamed from: a */
    public static final boolean f97348a;

    public static native void exit();

    public static native void init();

    public static native void initStrip();

    public static native void initStripPath(String str, String str2);

    public static native boolean resumeVM(int i11);

    public static native int suspendVM();

    static {
        boolean z11;
        try {
            System.loadLibrary("umonitor");
            z11 = true;
        } catch (Throwable th2) {
            C25661g.m104974b("UMonitor.JNI", "loadLibrary failed", th2);
            z11 = false;
        }
        f97348a = z11;
    }
}
