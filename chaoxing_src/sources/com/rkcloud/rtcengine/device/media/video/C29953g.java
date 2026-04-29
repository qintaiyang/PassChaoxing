package com.rkcloud.rtcengine.device.media.video;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import b10.C2851f;
import c50.C3132g;
import com.rkcloud.data.config.Name;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import org.webrtc.H264Utils;
import org.webrtc.VideoCodecMimeType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29953g {

    /* renamed from: a */
    public static final C29953g f113731a = new C29953g();

    /* renamed from: b */
    public static final int[] f113732b = {19, 21, 2141391872, 2141391873, 2141391874, 2141391875, 2141391876};

    /* renamed from: c */
    public static final int[] f113733c = {19, 21, 2141391872, 2141391876};

    /* renamed from: d */
    public static final int[] f113734d = {2130708361};

    /* renamed from: e */
    public static final List f113735e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
            C29953g c29953g = C29953g.f113731a;
            C35645f0.m144273m(mediaCodecInfo);
            Boolean boolValueOf = Boolean.valueOf(c29953g.m121355l(mediaCodecInfo));
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) obj2;
            C35645f0.m144273m(mediaCodecInfo2);
            return C3132g.m5184l(boolValueOf, Boolean.valueOf(c29953g.m121355l(mediaCodecInfo2)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113736a;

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
            f113736a = iArr;
        }
    }

    static {
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        C35645f0.m144275o(codecInfos, "getCodecInfos(...)");
        f113735e = C35340a0.m141477Wv(codecInfos, new b());
    }

    /* renamed from: d */
    public static final boolean m121343d(int i11) {
        return C35340a0.m142381z8(f113732b, i11);
    }

    /* renamed from: i */
    public static final int[] m121345i() {
        return f113732b;
    }

    /* renamed from: n */
    public static final Map m121346n() {
        String str;
        List list = f113735e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
            if (mediaCodecInfo.isEncoder()) {
                C29953g c29953g = f113731a;
                C35645f0.m144273m(mediaCodecInfo);
                str = c29953g.m121355l(mediaCodecInfo) ? "软编" : "硬编";
            } else {
                C29953g c29953g2 = f113731a;
                C35645f0.m144273m(mediaCodecInfo);
                str = c29953g2.m121353j(mediaCodecInfo) ? "软解" : "硬解";
            }
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public final List m121348b() {
        return f113735e;
    }

    /* renamed from: e */
    public final boolean m121350e(MediaCodecInfo info) {
        C35645f0.m144276p(info, "info");
        List<String> listM3119b = C2851f.f2827a.m3119b(Name.VIDEO_DECODER);
        Object obj = null;
        if (listM3119b != null) {
            Iterator<T> it = listM3119b.iterator();
            while (true) {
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
            obj = (String) obj;
        }
        return obj != null;
    }

    /* renamed from: f */
    public final boolean m121351f(MediaCodecInfo info, VideoCodecMimeType type) {
        String str;
        C35645f0.m144276p(info, "info");
        C35645f0.m144276p(type, "type");
        String[] supportedTypes = info.getSupportedTypes();
        if (supportedTypes != null) {
            int length = supportedTypes.length;
            for (int i11 = 0; i11 < length; i11++) {
                str = supportedTypes[i11];
                if (C35645f0.m144267g(str, type.mimeType())) {
                    break;
                }
            }
            str = null;
        } else {
            str = null;
        }
        return str != null;
    }

    /* renamed from: h */
    public final boolean m121352h(MediaCodecInfo info) {
        C35645f0.m144276p(info, "info");
        List<String> listM3119b = C2851f.f2827a.m3119b(Name.VIDEO_ENCODER);
        Object obj = null;
        if (listM3119b != null) {
            Iterator<T> it = listM3119b.iterator();
            while (true) {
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
            obj = (String) obj;
        }
        return obj != null;
    }

    /* renamed from: j */
    public final boolean m121353j(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isSoftwareOnly()) {
            return m121350e(mediaCodecInfo);
        }
        return true;
    }

    /* renamed from: k */
    public final int[] m121354k() {
        return f113733c;
    }

    /* renamed from: l */
    public final boolean m121355l(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isSoftwareOnly()) {
            return m121352h(mediaCodecInfo);
        }
        return true;
    }

    /* renamed from: m */
    public final int[] m121356m() {
        return f113734d;
    }

    /* renamed from: a */
    public final Integer m121347a(int[] supportedColorFormats, MediaCodecInfo.CodecCapabilities capabilities) {
        C35645f0.m144276p(supportedColorFormats, "supportedColorFormats");
        C35645f0.m144276p(capabilities, "capabilities");
        int length = supportedColorFormats.length;
        int i11 = 0;
        while (true) {
            Integer numValueOf = null;
            if (i11 >= length) {
                return null;
            }
            int i12 = supportedColorFormats[i11];
            int[] colorFormats = capabilities.colorFormats;
            C35645f0.m144275o(colorFormats, "colorFormats");
            int length2 = colorFormats.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    break;
                }
                int i14 = colorFormats[i13];
                if (i14 == i12) {
                    numValueOf = Integer.valueOf(i14);
                    break;
                }
                i13++;
            }
            if (numValueOf != null) {
                return Integer.valueOf(i12);
            }
            i11++;
        }
    }

    /* renamed from: c */
    public final Map m121349c(VideoCodecMimeType type, boolean z11) {
        C35645f0.m144276p(type, "type");
        int i11 = a.f113736a[type.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    Map<String, String> defaultH264Params = H264Utils.getDefaultH264Params(z11);
                    C35645f0.m144275o(defaultH264Params, "getDefaultH264Params(...)");
                    return defaultH264Params;
                }
                throw new NoWhenBranchMatchedException();
            }
            return new HashMap();
        }
        return new HashMap();
    }
}
