package com.rkcloud.msclient;

import org.webrtc.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class Transport {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface Listener {
        @CalledByNative("Listener")
        void onConnect(Transport transport, String str);

        @CalledByNative("Listener")
        void onConnectionStateChange(Transport transport, String str);
    }

    private native void nativeClose();

    private native String nativeGetAppData();

    private native String nativeGetConnectionState();

    private native String nativeGetId();

    private native String nativeGetStats();

    private native boolean nativeIsClosed();

    private native void nativeRestartIce(String str);

    private native void nativeUpdateIceServers(String str);

    @CalledByNative
    public abstract long getNativeTransport();

    public void close() {
        nativeClose();
    }

    public String getAppData() {
        return nativeGetAppData();
    }

    public String getConnectionState() {
        return nativeGetConnectionState();
    }

    public String getId() {
        return nativeGetId();
    }

    public String getStats() throws MSException {
        return nativeGetStats();
    }

    public boolean isClosed() {
        return nativeIsClosed();
    }

    public void restartIce(String str) throws MSException {
        nativeRestartIce(str);
    }

    public void updateIceServers(String str) throws MSException {
        nativeUpdateIceServers(str);
    }
}
