package org.android.netutil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class UdpConnectType {
    private static native int nativeTestUdpConnectIpv4();

    private static native int nativeTestUdpConnectIpv6();

    public static boolean testUdpConnectIpv4() {
        if (nativeTestUdpConnectIpv4() != 0) {
            return true;
        }
        return false;
    }

    public static boolean testUdpConnectIpv6() {
        if (nativeTestUdpConnectIpv6() != 0) {
            return true;
        }
        return false;
    }
}
