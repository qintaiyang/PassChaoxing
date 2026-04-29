package com.rkcloud.msclient;

import com.rkcloud.msclient.PeerConnection;
import com.rkcloud.msclient.RecvTransport;
import com.rkcloud.msclient.SendTransport;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Device {
    private long mNativeDevice = nativeNewDevice();

    private static native boolean nativeCanProduce(long j11, String str);

    private static native RecvTransport nativeCreateRecvTransport(long j11, RecvTransport.Listener listener, String str, String str2, String str3, String str4, PeerConnection.RTCConfiguration rTCConfiguration, long j12, String str5);

    private static native SendTransport nativeCreateSendTransport(long j11, SendTransport.Listener listener, String str, String str2, String str3, String str4, PeerConnection.RTCConfiguration rTCConfiguration, long j12, String str5);

    private static native void nativeFreeDevice(long j11);

    private static native String nativeGetRtpCapabilities(long j11);

    private static native boolean nativeIsLoaded(long j11);

    private static native void nativeLoad(long j11, String str, PeerConnection.RTCConfiguration rTCConfiguration, long j12);

    private static native long nativeNewDevice();

    public RecvTransport createRecvTransport(RecvTransport.Listener listener, String str, String str2, String str3, String str4, String str5) throws MSException {
        return createRecvTransport(listener, str, str2, str3, str4, null, str5);
    }

    public SendTransport createSendTransport(SendTransport.Listener listener, String str, String str2, String str3, String str4) throws MSException {
        return createSendTransport(listener, str, str2, str3, str4, null, null);
    }

    private void checkDeviceExists() {
        if (this.mNativeDevice == 0) {
            throw new IllegalStateException("Device has been disposed.");
        }
    }

    public RecvTransport createRecvTransport(RecvTransport.Listener listener, String str, String str2, String str3, String str4, PeerConnection.Options options, String str5) throws MSException {
        PeerConnectionFactory peerConnectionFactory;
        checkDeviceExists();
        return nativeCreateRecvTransport(this.mNativeDevice, listener, str, str2, str3, str4, options != null ? options.mRTCConfig : null, (options == null || (peerConnectionFactory = options.mFactory) == null) ? 0L : peerConnectionFactory.getNativePeerConnectionFactory(), str5);
    }

    public SendTransport createSendTransport(SendTransport.Listener listener, String str, String str2, String str3, String str4, PeerConnection.Options options, String str5) throws MSException {
        PeerConnectionFactory peerConnectionFactory;
        checkDeviceExists();
        return nativeCreateSendTransport(this.mNativeDevice, listener, str, str2, str3, str4, options != null ? options.mRTCConfig : null, (options == null || (peerConnectionFactory = options.mFactory) == null) ? 0L : peerConnectionFactory.getNativePeerConnectionFactory(), str5);
    }

    public boolean canProduce(String str) throws MSException {
        checkDeviceExists();
        return nativeCanProduce(this.mNativeDevice, str);
    }

    public void dispose() {
        checkDeviceExists();
        nativeFreeDevice(this.mNativeDevice);
        this.mNativeDevice = 0L;
    }

    public String getRtpCapabilities() throws MSException {
        checkDeviceExists();
        return nativeGetRtpCapabilities(this.mNativeDevice);
    }

    public boolean isLoaded() {
        checkDeviceExists();
        return nativeIsLoaded(this.mNativeDevice);
    }

    public void load(String str, PeerConnection.Options options) throws MSException {
        PeerConnection.RTCConfiguration rTCConfiguration;
        long nativePeerConnectionFactory;
        PeerConnectionFactory peerConnectionFactory;
        checkDeviceExists();
        long j11 = this.mNativeDevice;
        if (options != null) {
            rTCConfiguration = options.mRTCConfig;
        } else {
            rTCConfiguration = null;
        }
        PeerConnection.RTCConfiguration rTCConfiguration2 = rTCConfiguration;
        if (options != null && (peerConnectionFactory = options.mFactory) != null) {
            nativePeerConnectionFactory = peerConnectionFactory.getNativePeerConnectionFactory();
        } else {
            nativePeerConnectionFactory = 0;
        }
        nativeLoad(j11, str, rTCConfiguration2, nativePeerConnectionFactory);
    }
}
