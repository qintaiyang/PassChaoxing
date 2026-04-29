package com.rkcloud.rtcengine.device.media.video;

import android.media.MediaCodecInfo;
import b10.C2851f;
import com.rkcloud.data.config.Name;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import l00.C37291c;
import org.webrtc.C38817t0;
import org.webrtc.EglBase;
import org.webrtc.H264Utils;
import org.webrtc.LibH264Decoder;
import org.webrtc.LibvpxVp8Decoder;
import org.webrtc.LibvpxVp9Decoder;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoCodecMimeType;
import org.webrtc.VideoDecoder;
import org.webrtc.VideoDecoderFactory;
import org.webrtc.VideoDecoderFallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29959k implements VideoDecoderFactory {

    /* renamed from: a */
    public final EglBase.Context f113764a;

    /* renamed from: b */
    public final List f113765b = C35381h0.m142542Q("OMX.google.", "c2.android.");

    @Override // org.webrtc.VideoDecoderFactory
    public /* synthetic */ VideoDecoder createDecoder(String str) {
        return C38817t0.m158573a(this, str);
    }

    /* renamed from: a */
    public final LinkedList m121385a(VideoCodecMimeType videoCodecMimeType) {
        List listM121348b = C29953g.f113731a.m121348b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM121348b) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
            if (!mediaCodecInfo.isEncoder()) {
                C35645f0.m144273m(mediaCodecInfo);
                if (m121388d(mediaCodecInfo, videoCodecMimeType)) {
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

    /* renamed from: b */
    public final VideoDecoder m121386b(VideoCodecInfo videoCodecInfo) {
        C37291c.m153262d("RKVideoDecoderFactory", "hardDecoder: createEncoder " + videoCodecInfo.name + " , params = " + videoCodecInfo.params);
        String name = videoCodecInfo.name;
        C35645f0.m144275o(name, "name");
        VideoCodecMimeType videoCodecMimeTypeValueOf = VideoCodecMimeType.valueOf(name);
        MediaCodecInfo mediaCodecInfoM121392h = m121392h(videoCodecMimeTypeValueOf);
        if (mediaCodecInfoM121392h == null) {
            return null;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoM121392h.getCapabilitiesForType(videoCodecMimeTypeValueOf.mimeType());
        C29953g c29953g = C29953g.f113731a;
        int[] iArrM121345i = C29953g.m121345i();
        C35645f0.m144273m(capabilitiesForType);
        Integer numM121347a = c29953g.m121347a(iArrM121345i, capabilitiesForType);
        if (numM121347a == null) {
            return null;
        }
        return new C29961m(new C29958j(), m121385a(videoCodecMimeTypeValueOf), videoCodecMimeTypeValueOf, numM121347a.intValue(), this.f113764a);
    }

    /* renamed from: c */
    public final boolean m121387c(MediaCodecInfo info) {
        Object obj;
        C35645f0.m144276p(info, "info");
        Iterator it = this.f113765b.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = info.getName();
            C35645f0.m144275o(name, "getName(...)");
            if (C36670g0.m149884J2(name, (String) next, false, 2, null)) {
                obj = next;
                break;
            }
        }
        return obj != null;
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo codecType) {
        C35645f0.m144276p(codecType, "codecType");
        VideoDecoder videoDecoderM121393i = m121393i(codecType);
        VideoDecoder videoDecoderM121386b = m121386b(codecType);
        return videoDecoderM121386b != null ? new VideoDecoderFallback(videoDecoderM121393i, videoDecoderM121386b) : videoDecoderM121393i;
    }

    /* renamed from: d */
    public final boolean m121388d(MediaCodecInfo mediaCodecInfo, VideoCodecMimeType videoCodecMimeType) {
        C29953g c29953g = C29953g.f113731a;
        if (!c29953g.m121351f(mediaCodecInfo, videoCodecMimeType)) {
            return false;
        }
        int[] iArrM121345i = C29953g.m121345i();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(videoCodecMimeType.mimeType());
        C35645f0.m144275o(capabilitiesForType, "getCapabilitiesForType(...)");
        if (c29953g.m121347a(iArrM121345i, capabilitiesForType) == null) {
            return false;
        }
        return !c29953g.m121350e(mediaCodecInfo);
    }

    /* renamed from: e */
    public final LinkedList m121389e(VideoCodecMimeType videoCodecMimeType) {
        List listM121348b = C29953g.f113731a.m121348b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM121348b) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
            if (!mediaCodecInfo.isEncoder()) {
                C35645f0.m144273m(mediaCodecInfo);
                if (m121391g(mediaCodecInfo, videoCodecMimeType)) {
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

    /* renamed from: f */
    public final VideoDecoder m121390f(VideoCodecInfo videoCodecInfo) {
        C37291c.m153262d("RKVideoDecoderFactory", "mediaCodecSoftDecoder: createEncoder " + videoCodecInfo.name + " , params = " + videoCodecInfo.params);
        String name = videoCodecInfo.name;
        C35645f0.m144275o(name, "name");
        VideoCodecMimeType videoCodecMimeTypeValueOf = VideoCodecMimeType.valueOf(name);
        MediaCodecInfo mediaCodecInfoM121394j = m121394j(videoCodecMimeTypeValueOf);
        if (mediaCodecInfoM121394j == null) {
            return null;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoM121394j.getCapabilitiesForType(videoCodecMimeTypeValueOf.mimeType());
        C29953g c29953g = C29953g.f113731a;
        int[] iArrM121345i = C29953g.m121345i();
        C35645f0.m144273m(capabilitiesForType);
        Integer numM121347a = c29953g.m121347a(iArrM121345i, capabilitiesForType);
        if (numM121347a == null) {
            return null;
        }
        return new C29961m(new C29958j(), m121389e(videoCodecMimeTypeValueOf), videoCodecMimeTypeValueOf, numM121347a.intValue(), this.f113764a);
    }

    /* renamed from: g */
    public final boolean m121391g(MediaCodecInfo mediaCodecInfo, VideoCodecMimeType videoCodecMimeType) {
        C29953g c29953g = C29953g.f113731a;
        if (!c29953g.m121351f(mediaCodecInfo, videoCodecMimeType)) {
            return false;
        }
        int[] iArrM121345i = C29953g.m121345i();
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(videoCodecMimeType.mimeType());
        C35645f0.m144275o(capabilitiesForType, "getCapabilitiesForType(...)");
        return (c29953g.m121347a(iArrM121345i, capabilitiesForType) == null || !m121387c(mediaCodecInfo) || c29953g.m121350e(mediaCodecInfo)) ? false : true;
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoCodecInfo("H264", H264Utils.getDefaultH264Params(false)));
        arrayList.add(new VideoCodecInfo("VP8", new HashMap()));
        arrayList.add(new VideoCodecInfo("VP9", new HashMap()));
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[0]);
    }

    /* renamed from: h */
    public final MediaCodecInfo m121392h(VideoCodecMimeType videoCodecMimeType) {
        Object next;
        Iterator it = C29953g.f113731a.m121348b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) next;
            if (!mediaCodecInfo.isEncoder()) {
                C35645f0.m144273m(mediaCodecInfo);
                if (m121388d(mediaCodecInfo, videoCodecMimeType)) {
                    break;
                }
            }
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) next;
        if (mediaCodecInfo2 == null) {
            return null;
        }
        C37291c.m153262d("RKVideoDecoderFactory", "findCodecForType: isSupportedCodec info = " + mediaCodecInfo2.getName());
        return mediaCodecInfo2;
    }

    /* renamed from: i */
    public final VideoDecoder m121393i(VideoCodecInfo videoCodecInfo) {
        VideoDecoder videoDecoderM121390f;
        C37291c.m153262d("RKVideoDecoderFactory", "softDecoder: createEncoder " + videoCodecInfo.name + " , params = " + videoCodecInfo.params);
        if (C2851f.f2827a.m3118a(Name.SOFT_CODEC_DECODER) && (videoDecoderM121390f = m121390f(videoCodecInfo)) != null) {
            return videoDecoderM121390f;
        }
        if (C36670g0.m149920c2(videoCodecInfo.name, "H264", true)) {
            return new LibH264Decoder();
        }
        if (C36670g0.m149920c2(videoCodecInfo.name, "VP8", true)) {
            return new LibvpxVp8Decoder();
        }
        if (C36670g0.m149920c2(videoCodecInfo.name, "VP9", true)) {
            return new LibvpxVp9Decoder();
        }
        return null;
    }

    /* renamed from: j */
    public final MediaCodecInfo m121394j(VideoCodecMimeType videoCodecMimeType) {
        Object next;
        Iterator it = C29953g.f113731a.m121348b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) next;
            if (!mediaCodecInfo.isEncoder()) {
                C35645f0.m144273m(mediaCodecInfo);
                if (m121391g(mediaCodecInfo, videoCodecMimeType)) {
                    break;
                }
            }
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) next;
        if (mediaCodecInfo2 == null) {
            return null;
        }
        C37291c.m153262d("RKVideoDecoderFactory", "findSwCodecForType: isSupportedCodec info = " + mediaCodecInfo2.getName());
        return mediaCodecInfo2;
    }

    public C29959k(EglBase.Context context) {
        this.f113764a = context;
    }
}
