package org.webrtc;

import java.lang.reflect.Field;
import org.webrtc.RtpParameters;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RTCUtils {
    public static RtpParameters.Encoding genRtpEncodingParameters(String str, boolean z11, double d11, int i11, Integer num, Integer num2, Integer num3, Integer num4, Double d12, Long l11) {
        return new RtpParameters.Encoding(str, z11, d11, i11, num, num2, num3, num4, d12, l11);
    }

    public static long getNativeMediaStreamTrack(MediaStreamTrack mediaStreamTrack) {
        if (mediaStreamTrack != null) {
            return mediaStreamTrack.getNativeMediaStreamTrack();
        }
        return 0L;
    }

    public static long getNativeRtpSender(RtpSender rtpSender) {
        if (rtpSender != null) {
            return rtpSender.getNativeRtpSender();
        }
        return 0L;
    }

    public static MediaStreamTrack createMediaStreamTrack(long j11) {
        return MediaStreamTrack.createMediaStreamTrack(j11);
    }

    public static long getNativeRtpReceiver(RtpReceiver rtpReceiver) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = rtpReceiver.getClass().getDeclaredField("nativeRtpReceiver");
            declaredField.setAccessible(true);
            return ((Long) declaredField.get(rtpReceiver)).longValue();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return 0L;
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
            return 0L;
        }
    }
}
