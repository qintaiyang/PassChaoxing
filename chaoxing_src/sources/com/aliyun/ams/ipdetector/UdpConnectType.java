package com.aliyun.ams.ipdetector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class UdpConnectType {
    private static native int nativeTestUdpConnectIpv4();

    private static native int nativeTestUdpConnectIpv6();

    /* renamed from: a */
    public static boolean m12080a() {
        if (nativeTestUdpConnectIpv4() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m12081b() {
        if (nativeTestUdpConnectIpv6() != 0) {
            return true;
        }
        return false;
    }
}
