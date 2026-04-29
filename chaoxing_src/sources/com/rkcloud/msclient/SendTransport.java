package com.rkcloud.msclient;

import com.rkcloud.msclient.Producer;
import com.rkcloud.msclient.Transport;
import java.util.List;
import org.webrtc.CalledByNative;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RTCUtils;
import org.webrtc.RtpParameters;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SendTransport extends Transport {
    private long mNativeTransport;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface Listener extends Transport.Listener {
        @CalledByNative("Listener")
        String onProduce(Transport transport, String str, String str2, String str3);
    }

    private static native void nativeFreeTransport(long j11);

    private static native long nativeGetNativeTransport(long j11);

    private static native Producer nativeProduce(long j11, Producer.Listener listener, long j12, RtpParameters.Encoding[] encodingArr, String str, String str2);

    public Producer produce(Producer.Listener listener, MediaStreamTrack mediaStreamTrack, List<RtpParameters.Encoding> list, String str) throws MSException {
        return produce(listener, mediaStreamTrack, list, str, null);
    }

    private void checkTransportExists() {
        if (this.mNativeTransport == 0) {
            throw new IllegalStateException("SendTransport has been disposed.");
        }
    }

    @Override // com.rkcloud.msclient.Transport
    public long getNativeTransport() {
        return nativeGetNativeTransport(this.mNativeTransport);
    }

    public Producer produce(Producer.Listener listener, MediaStreamTrack mediaStreamTrack, List<RtpParameters.Encoding> list, String str, String str2) throws MSException {
        RtpParameters.Encoding[] encodingArr;
        checkTransportExists();
        long nativeMediaStreamTrack = RTCUtils.getNativeMediaStreamTrack(mediaStreamTrack);
        if (list == null || list.isEmpty()) {
            encodingArr = null;
        } else {
            encodingArr = new RtpParameters.Encoding[list.size()];
            list.toArray(encodingArr);
        }
        return nativeProduce(this.mNativeTransport, listener, nativeMediaStreamTrack, encodingArr, str, str2);
    }

    @CalledByNative
    public SendTransport(long j11) {
        this.mNativeTransport = j11;
    }

    public void dispose() {
        checkTransportExists();
        nativeFreeTransport(this.mNativeTransport);
        this.mNativeTransport = 0L;
    }
}
