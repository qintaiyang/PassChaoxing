package com.rkcloud.msclient;

import com.rkcloud.msclient.Consumer;
import com.rkcloud.msclient.Transport;
import org.webrtc.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RecvTransport extends Transport {
    private long mNativeTransport;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface Listener extends Transport.Listener {
    }

    private static native Consumer nativeConsume(long j11, Consumer.Listener listener, String str, String str2, String str3, String str4, String str5);

    private static native void nativeFreeTransport(long j11);

    private static native long nativeGetNativeTransport(long j11);

    public Consumer consume(Consumer.Listener listener, String str, String str2, String str3, String str4) throws MSException {
        return consume(listener, str, str2, str3, str4, null);
    }

    private void checkTransportExists() {
        if (this.mNativeTransport == 0) {
            throw new IllegalStateException("RecvTransport has been disposed.");
        }
    }

    public Consumer consume(Consumer.Listener listener, String str, String str2, String str3, String str4, String str5) throws MSException {
        checkTransportExists();
        return nativeConsume(this.mNativeTransport, listener, str, str2, str3, str4, str5);
    }

    @Override // com.rkcloud.msclient.Transport
    public long getNativeTransport() {
        return nativeGetNativeTransport(this.mNativeTransport);
    }

    @CalledByNative
    public RecvTransport(long j11) {
        this.mNativeTransport = j11;
    }

    public void dispose() {
        checkTransportExists();
        nativeFreeTransport(this.mNativeTransport);
        this.mNativeTransport = 0L;
    }
}
