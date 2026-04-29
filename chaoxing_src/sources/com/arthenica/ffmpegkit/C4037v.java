package com.arthenica.ffmpegkit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4037v {

    /* renamed from: a */
    public static final List<String> f8194a;

    static {
        ArrayList arrayList = new ArrayList();
        f8194a = arrayList;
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
    public static List<String> m9032a() {
        String nativeBuildConf = AbiDetect.getNativeBuildConf();
        ArrayList arrayList = new ArrayList();
        for (String str : f8194a) {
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
    public static String m9033b() {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        List<String> listM9032a = m9032a();
        boolean zContains = listM9032a.contains("speex");
        boolean zContains2 = listM9032a.contains("fribidi");
        boolean zContains3 = listM9032a.contains("gnutls");
        boolean zContains4 = listM9032a.contains("xvid");
        boolean z14 = true;
        boolean z15 = false;
        if (zContains && zContains2) {
            if (zContains4) {
                z9 = false;
                z10 = false;
                z11 = false;
                z12 = false;
            } else {
                z9 = false;
                z10 = false;
                z11 = false;
                z12 = false;
                z14 = false;
                z15 = true;
            }
        } else {
            if (zContains) {
                z9 = false;
                z10 = true;
            } else if (zContains2) {
                z9 = true;
                z10 = false;
            } else if (zContains4) {
                if (zContains3) {
                    z9 = false;
                    z10 = false;
                    z11 = true;
                    z12 = false;
                    z14 = false;
                } else {
                    z9 = false;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    z14 = false;
                    z13 = true;
                    boolean z16 = z9;
                    boolean z17 = z10;
                    boolean z18 = z11;
                    boolean z19 = z12;
                    boolean z20 = z15;
                    boolean z21 = z13;
                    if (!z14) {
                        if (!listM9032a.contains("dav1d") || !listM9032a.contains("fontconfig") || !listM9032a.contains("freetype") || !listM9032a.contains("fribidi") || !listM9032a.contains("gmp") || !listM9032a.contains("gnutls") || !listM9032a.contains("kvazaar") || !listM9032a.contains("mp3lame") || !listM9032a.contains("libass") || !listM9032a.contains("iconv") || !listM9032a.contains("libilbc") || !listM9032a.contains("libtheora") || !listM9032a.contains("libvidstab") || !listM9032a.contains("libvorbis") || !listM9032a.contains("libvpx") || !listM9032a.contains("libwebp") || !listM9032a.contains("libxml2") || !listM9032a.contains("opencore-amr") || !listM9032a.contains("opus") || !listM9032a.contains("shine") || !listM9032a.contains("snappy") || !listM9032a.contains("soxr") || !listM9032a.contains("speex") || !listM9032a.contains("twolame") || !listM9032a.contains("x264") || !listM9032a.contains("x265") || !listM9032a.contains("xvid") || !listM9032a.contains("zimg")) {
                            return "custom";
                        }
                        return "full-gpl";
                    }
                    if (z20) {
                        if (!listM9032a.contains("dav1d") || !listM9032a.contains("fontconfig") || !listM9032a.contains("freetype") || !listM9032a.contains("fribidi") || !listM9032a.contains("gmp") || !listM9032a.contains("gnutls") || !listM9032a.contains("kvazaar") || !listM9032a.contains("mp3lame") || !listM9032a.contains("libass") || !listM9032a.contains("iconv") || !listM9032a.contains("libilbc") || !listM9032a.contains("libtheora") || !listM9032a.contains("libvorbis") || !listM9032a.contains("libvpx") || !listM9032a.contains("libwebp") || !listM9032a.contains("libxml2") || !listM9032a.contains("opencore-amr") || !listM9032a.contains("opus") || !listM9032a.contains("shine") || !listM9032a.contains("snappy") || !listM9032a.contains("soxr") || !listM9032a.contains("speex") || !listM9032a.contains("twolame") || !listM9032a.contains("zimg")) {
                            return "custom";
                        }
                        return "full";
                    }
                    if (z16) {
                        if (!listM9032a.contains("dav1d") || !listM9032a.contains("fontconfig") || !listM9032a.contains("freetype") || !listM9032a.contains("fribidi") || !listM9032a.contains("kvazaar") || !listM9032a.contains("libass") || !listM9032a.contains("iconv") || !listM9032a.contains("libtheora") || !listM9032a.contains("libvpx") || !listM9032a.contains("libwebp") || !listM9032a.contains("snappy") || !listM9032a.contains("zimg")) {
                            return "custom";
                        }
                        return "video";
                    }
                    if (z17) {
                        if (!listM9032a.contains("mp3lame") || !listM9032a.contains("libilbc") || !listM9032a.contains("libvorbis") || !listM9032a.contains("opencore-amr") || !listM9032a.contains("opus") || !listM9032a.contains("shine") || !listM9032a.contains("soxr") || !listM9032a.contains("speex") || !listM9032a.contains("twolame")) {
                            return "custom";
                        }
                        return "audio";
                    }
                    if (z18) {
                        if (!listM9032a.contains("gmp") || !listM9032a.contains("gnutls") || !listM9032a.contains("libvidstab") || !listM9032a.contains("x264") || !listM9032a.contains("x265") || !listM9032a.contains("xvid")) {
                            return "custom";
                        }
                        return "https-gpl";
                    }
                    if (z19) {
                        if (!listM9032a.contains("gmp") || !listM9032a.contains("gnutls")) {
                            return "custom";
                        }
                        return "https";
                    }
                    if (z21) {
                        if (!listM9032a.contains("libvidstab") || !listM9032a.contains("x264") || !listM9032a.contains("x265") || !listM9032a.contains("xvid")) {
                            return "custom";
                        }
                        return "min-gpl";
                    }
                    if (listM9032a.size() != 0) {
                        return "custom";
                    }
                    return "min";
                }
            } else {
                z9 = false;
                z10 = false;
                if (zContains3) {
                    z11 = false;
                    z12 = true;
                    z14 = false;
                }
            }
            z11 = false;
            z12 = false;
            z14 = false;
        }
        z13 = false;
        boolean z162 = z9;
        boolean z172 = z10;
        boolean z182 = z11;
        boolean z192 = z12;
        boolean z202 = z15;
        boolean z212 = z13;
        if (!z14) {
        }
    }
}
