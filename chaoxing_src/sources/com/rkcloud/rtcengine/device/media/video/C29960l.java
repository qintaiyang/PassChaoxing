package com.rkcloud.rtcengine.device.media.video;

import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36670g0;
import l00.C37291c;
import org.webrtc.BaseBitrateAdjuster;
import org.webrtc.BitrateAdjuster;
import org.webrtc.C38824w0;
import org.webrtc.DynamicBitrateAdjuster;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.FramerateBitrateAdjuster;
import org.webrtc.H264Utils;
import org.webrtc.LibH264Encoder;
import org.webrtc.LibvpxVp8Encoder;
import org.webrtc.LibvpxVp9Encoder;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoCodecMimeType;
import org.webrtc.VideoEncoder;
import org.webrtc.VideoEncoderFactory;
import org.webrtc.VideoEncoderFallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29960l implements VideoEncoderFactory {

    /* renamed from: a */
    public final EglBase.Context f113766a;

    /* renamed from: b */
    public final boolean f113767b;

    /* renamed from: c */
    public final boolean f113768c;

    /* renamed from: d */
    public boolean f113769d;

    public C29960l(EglBase.Context eglContext, boolean z11, boolean z12) {
        C35645f0.m144276p(eglContext, "eglContext");
        this.f113766a = eglContext;
        this.f113767b = z11;
        this.f113768c = z12;
    }

    /* renamed from: b */
    public final BitrateAdjuster m121396b(VideoCodecMimeType videoCodecMimeType, String str) {
        return C36670g0.m149884J2(str, "OMX.Exynos.", false, 2, null) ? videoCodecMimeType == VideoCodecMimeType.VP8 ? new DynamicBitrateAdjuster() : new FramerateBitrateAdjuster() : new BaseBitrateAdjuster();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113770a;

        static {
            int[] iArr = new int[VideoCodecMimeType.values().length];
            try {
                iArr[VideoCodecMimeType.VP8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoCodecMimeType.VP9.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VideoCodecMimeType.H264.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f113770a = iArr;
        }
    }

    /* renamed from: a */
    public final LinkedList m121395a(VideoCodecMimeType videoCodecMimeType) {
        List listM121348b = C29953g.f113731a.m121348b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM121348b) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
            if (mediaCodecInfo.isEncoder()) {
                C35645f0.m144273m(mediaCodecInfo);
                if (m121399e(mediaCodecInfo, videoCodecMimeType)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((MediaCodecInfo) it.next()).getName());
        }
        return new LinkedList(arrayList2);
    }

    /* renamed from: c */
    public final VideoEncoder m121397c(VideoCodecInfo videoCodecInfo) {
        C37291c.m153262d("RKVideoEncoderFactory", "hardEncoder: createEncoder " + videoCodecInfo.name + " , params = " + videoCodecInfo.params);
        String name = videoCodecInfo.name;
        C35645f0.m144275o(name, "name");
        VideoCodecMimeType videoCodecMimeTypeValueOf = VideoCodecMimeType.valueOf(name);
        MediaCodecInfo mediaCodecInfoM121401g = m121401g(videoCodecMimeTypeValueOf);
        EglBase14.Context context = null;
        if (mediaCodecInfoM121401g == null) {
            return null;
        }
        String name2 = mediaCodecInfoM121401g.getName();
        C35645f0.m144275o(name2, "getName(...)");
        C37291c.m153262d("RKVideoEncoderFactory", "hardEncoder: codecName  " + name2);
        String strMimeType = videoCodecMimeTypeValueOf.mimeType();
        C29953g c29953g = C29953g.f113731a;
        int[] iArrM121356m = c29953g.m121356m();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoM121401g.getCapabilitiesForType(strMimeType);
        C35645f0.m144275o(capabilitiesForType, "getCapabilitiesForType(...)");
        Integer numM121347a = c29953g.m121347a(iArrM121356m, capabilitiesForType);
        int[] iArrM121354k = c29953g.m121354k();
        MediaCodecInfo.CodecCapabilities capabilitiesForType2 = mediaCodecInfoM121401g.getCapabilitiesForType(strMimeType);
        C35645f0.m144275o(capabilitiesForType2, "getCapabilitiesForType(...)");
        Integer numM121347a2 = c29953g.m121347a(iArrM121354k, capabilitiesForType2);
        if (videoCodecMimeTypeValueOf == VideoCodecMimeType.H264) {
            boolean zIsSameH264Profile = H264Utils.isSameH264Profile(videoCodecInfo.params, c29953g.m121349c(videoCodecMimeTypeValueOf, true));
            boolean zIsSameH264Profile2 = H264Utils.isSameH264Profile(videoCodecInfo.params, c29953g.m121349c(videoCodecMimeTypeValueOf, false));
            if (!zIsSameH264Profile && !zIsSameH264Profile2) {
                return null;
            }
        }
        EglBase.Context context2 = this.f113766a;
        if (context2 instanceof EglBase14.Context) {
            context = (EglBase14.Context) context2;
        } else {
            C37291c.m153268j("RKVideoEncoderFactory", "No shared EglBase.Context.  Encoders will not use texture mode.");
        }
        return new RkVideoEncoder(new C29958j(), m121395a(videoCodecMimeTypeValueOf), videoCodecMimeTypeValueOf, numM121347a, numM121347a2, videoCodecInfo.params, m121403i(videoCodecMimeTypeValueOf), m121400f(videoCodecMimeTypeValueOf, name2), m121396b(videoCodecMimeTypeValueOf, name2), context);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo codecType) {
        VideoEncoder videoEncoderM121397c;
        C35645f0.m144276p(codecType, "codecType");
        VideoEncoder videoEncoderM121402h = m121402h(codecType);
        return (this.f113769d || (videoEncoderM121397c = m121397c(codecType)) == null) ? videoEncoderM121402h : new VideoEncoderFallback(videoEncoderM121402h, videoEncoderM121397c);
    }

    /* renamed from: d */
    public final void m121398d(boolean z11) {
        this.f113769d = z11;
    }

    /* renamed from: e */
    public final boolean m121399e(MediaCodecInfo mediaCodecInfo, VideoCodecMimeType videoCodecMimeType) {
        C29953g c29953g = C29953g.f113731a;
        if (!c29953g.m121351f(mediaCodecInfo, videoCodecMimeType)) {
            return false;
        }
        int[] iArrM121354k = c29953g.m121354k();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(videoCodecMimeType.mimeType());
        C35645f0.m144275o(capabilitiesForType, "getCapabilitiesForType(...)");
        if (c29953g.m121347a(iArrM121354k, capabilitiesForType) == null) {
            return false;
        }
        return !c29953g.m121352h(mediaCodecInfo);
    }

    /* renamed from: f */
    public final int m121400f(VideoCodecMimeType videoCodecMimeType, String str) {
        if (videoCodecMimeType == VideoCodecMimeType.VP8 && C36670g0.m149884J2(str, "OMX.qcom.", false, 2, null)) {
            return Build.VERSION.SDK_INT != 23 ? 15000 : 20000;
        }
        return 0;
    }

    /* renamed from: g */
    public final MediaCodecInfo m121401g(VideoCodecMimeType videoCodecMimeType) {
        Object next;
        Iterator it = C29953g.f113731a.m121348b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) next;
            if (mediaCodecInfo.isEncoder()) {
                C35645f0.m144273m(mediaCodecInfo);
                if (m121399e(mediaCodecInfo, videoCodecMimeType)) {
                    break;
                }
            }
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) next;
        if (mediaCodecInfo2 == null) {
            return null;
        }
        C37291c.m153262d("RKVideoEncoderFactory", "findCodecForType: isSupportedCodec info = " + mediaCodecInfo2.getName());
        return mediaCodecInfo2;
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoCodecInfo("H264", H264Utils.getDefaultH264Params(false)));
        arrayList.add(new VideoCodecInfo("VP8", new HashMap()));
        arrayList.add(new VideoCodecInfo("VP9", new HashMap()));
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[0]);
    }

    /* renamed from: h */
    public final VideoEncoder m121402h(VideoCodecInfo videoCodecInfo) {
        C37291c.m153262d("RKVideoEncoderFactory", "softEncoder: createEncoder " + videoCodecInfo.name + " , params = " + videoCodecInfo.params);
        if (C36670g0.m149920c2(videoCodecInfo.name, "H264", true)) {
            return new LibH264Encoder();
        }
        if (C36670g0.m149920c2(videoCodecInfo.name, "VP8", true)) {
            return new LibvpxVp8Encoder();
        }
        if (C36670g0.m149920c2(videoCodecInfo.name, "VP9", true)) {
            return new LibvpxVp9Encoder();
        }
        return null;
    }

    /* renamed from: i */
    public final int m121403i(VideoCodecMimeType videoCodecMimeType) {
        int i11 = a.f113770a[videoCodecMimeType.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return 100;
        }
        if (i11 == 3) {
            return 5;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // org.webrtc.VideoEncoderFactory
    public /* synthetic */ VideoEncoderFactory.VideoEncoderSelector getEncoderSelector() {
        return C38824w0.m158598a(this);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public /* synthetic */ VideoCodecInfo[] getImplementations() {
        return C38824w0.m158599b(this);
    }

    public /* synthetic */ C29960l(EglBase.Context context, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? false : z12);
    }
}
