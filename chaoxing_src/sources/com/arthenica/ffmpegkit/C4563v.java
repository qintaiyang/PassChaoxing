package com.arthenica.ffmpegkit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4563v {

    /* renamed from: a */
    public static final List<String> f9921a;

    static {
        ArrayList arrayList = new ArrayList();
        f9921a = arrayList;
        arrayList.add("dav1d");
        arrayList.add("fontconfig");
        arrayList.add("freetype");
        arrayList.add("fribidi");
        arrayList.add("gmp");
        arrayList.add("gnutls");
        arrayList.add("kvazaar");
        arrayList.add("mp3lame");
        arrayList.add("libass");
        arrayList.add("iconv");
        arrayList.add("libilbc");
        arrayList.add("libtheora");
        arrayList.add("libvidstab");
        arrayList.add("libvorbis");
        arrayList.add("libvpx");
        arrayList.add("libwebp");
        arrayList.add("libxml2");
        arrayList.add("opencore-amr");
        arrayList.add("openh264");
        arrayList.add("openssl");
        arrayList.add("opus");
        arrayList.add("rubberband");
        arrayList.add("sdl2");
        arrayList.add("shine");
        arrayList.add("snappy");
        arrayList.add("soxr");
        arrayList.add("speex");
        arrayList.add("srt");
        arrayList.add("tesseract");
        arrayList.add("twolame");
        arrayList.add("x264");
        arrayList.add("x265");
        arrayList.add("xvid");
        arrayList.add("zimg");
    }

    /* renamed from: a */
    public static List<String> m12313a() {
        String nativeBuildConf = AbiDetect.getNativeBuildConf();
        ArrayList arrayList = new ArrayList();
        for (String str : f9921a) {
            if (!nativeBuildConf.contains("enable-" + str)) {
                if (nativeBuildConf.contains("enable-lib" + str)) {
                }
            }
            arrayList.add(str);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0170  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m12314b() {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        List<String> listM12313a = m12313a();
        boolean zContains = listM12313a.contains("speex");
        boolean zContains2 = listM12313a.contains("fribidi");
        boolean zContains3 = listM12313a.contains("gnutls");
        boolean zContains4 = listM12313a.contains("xvid");
        boolean z16 = true;
        boolean z17 = false;
        if (zContains && zContains2) {
            if (zContains4) {
                z11 = false;
                z12 = false;
                z13 = false;
                z14 = false;
            } else {
                z11 = false;
                z12 = false;
                z13 = false;
                z14 = false;
                z16 = false;
                z17 = true;
            }
        } else {
            if (zContains) {
                z11 = false;
                z12 = true;
            } else if (zContains2) {
                z11 = true;
                z12 = false;
            } else if (zContains4) {
                if (zContains3) {
                    z11 = false;
                    z12 = false;
                    z13 = true;
                    z14 = false;
                    z16 = false;
                } else {
                    z11 = false;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    z16 = false;
                    z15 = true;
                    boolean z18 = z11;
                    boolean z19 = z12;
                    boolean z21 = z13;
                    boolean z22 = z14;
                    boolean z23 = z17;
                    boolean z24 = z15;
                    if (!z16) {
                        if (!listM12313a.contains("dav1d") || !listM12313a.contains("fontconfig") || !listM12313a.contains("freetype") || !listM12313a.contains("fribidi") || !listM12313a.contains("gmp") || !listM12313a.contains("gnutls") || !listM12313a.contains("kvazaar") || !listM12313a.contains("mp3lame") || !listM12313a.contains("libass") || !listM12313a.contains("iconv") || !listM12313a.contains("libilbc") || !listM12313a.contains("libtheora") || !listM12313a.contains("libvidstab") || !listM12313a.contains("libvorbis") || !listM12313a.contains("libvpx") || !listM12313a.contains("libwebp") || !listM12313a.contains("libxml2") || !listM12313a.contains("opencore-amr") || !listM12313a.contains("opus") || !listM12313a.contains("shine") || !listM12313a.contains("snappy") || !listM12313a.contains("soxr") || !listM12313a.contains("speex") || !listM12313a.contains("twolame") || !listM12313a.contains("x264") || !listM12313a.contains("x265") || !listM12313a.contains("xvid") || !listM12313a.contains("zimg")) {
                            return "custom";
                        }
                        return "full-gpl";
                    }
                    if (z23) {
                        if (!listM12313a.contains("dav1d") || !listM12313a.contains("fontconfig") || !listM12313a.contains("freetype") || !listM12313a.contains("fribidi") || !listM12313a.contains("gmp") || !listM12313a.contains("gnutls") || !listM12313a.contains("kvazaar") || !listM12313a.contains("mp3lame") || !listM12313a.contains("libass") || !listM12313a.contains("iconv") || !listM12313a.contains("libilbc") || !listM12313a.contains("libtheora") || !listM12313a.contains("libvorbis") || !listM12313a.contains("libvpx") || !listM12313a.contains("libwebp") || !listM12313a.contains("libxml2") || !listM12313a.contains("opencore-amr") || !listM12313a.contains("opus") || !listM12313a.contains("shine") || !listM12313a.contains("snappy") || !listM12313a.contains("soxr") || !listM12313a.contains("speex") || !listM12313a.contains("twolame") || !listM12313a.contains("zimg")) {
                            return "custom";
                        }
                        return "full";
                    }
                    if (z18) {
                        if (!listM12313a.contains("dav1d") || !listM12313a.contains("fontconfig") || !listM12313a.contains("freetype") || !listM12313a.contains("fribidi") || !listM12313a.contains("kvazaar") || !listM12313a.contains("libass") || !listM12313a.contains("iconv") || !listM12313a.contains("libtheora") || !listM12313a.contains("libvpx") || !listM12313a.contains("libwebp") || !listM12313a.contains("snappy") || !listM12313a.contains("zimg")) {
                            return "custom";
                        }
                        return "video";
                    }
                    if (z19) {
                        if (!listM12313a.contains("mp3lame") || !listM12313a.contains("libilbc") || !listM12313a.contains("libvorbis") || !listM12313a.contains("opencore-amr") || !listM12313a.contains("opus") || !listM12313a.contains("shine") || !listM12313a.contains("soxr") || !listM12313a.contains("speex") || !listM12313a.contains("twolame")) {
                            return "custom";
                        }
                        return "audio";
                    }
                    if (z21) {
                        if (!listM12313a.contains("gmp") || !listM12313a.contains("gnutls") || !listM12313a.contains("libvidstab") || !listM12313a.contains("x264") || !listM12313a.contains("x265") || !listM12313a.contains("xvid")) {
                            return "custom";
                        }
                        return "https-gpl";
                    }
                    if (z22) {
                        if (!listM12313a.contains("gmp") || !listM12313a.contains("gnutls")) {
                            return "custom";
                        }
                        return "https";
                    }
                    if (z24) {
                        if (!listM12313a.contains("libvidstab") || !listM12313a.contains("x264") || !listM12313a.contains("x265") || !listM12313a.contains("xvid")) {
                            return "custom";
                        }
                        return "min-gpl";
                    }
                    if (listM12313a.size() != 0) {
                        return "custom";
                    }
                    return "min";
                }
            } else {
                z11 = false;
                z12 = false;
                if (zContains3) {
                    z13 = false;
                    z14 = true;
                    z16 = false;
                }
            }
            z13 = false;
            z14 = false;
            z16 = false;
        }
        z15 = false;
        boolean z182 = z11;
        boolean z192 = z12;
        boolean z212 = z13;
        boolean z222 = z14;
        boolean z232 = z17;
        boolean z242 = z15;
        if (!z16) {
        }
    }
}
