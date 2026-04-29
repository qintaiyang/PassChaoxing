package com.arthenica.ffmpegkit;

import android.os.Build;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4036u {

    /* renamed from: a */
    public static final String[] f8192a = {"avutil", "swscale", "swresample", "avcodec", "avformat", "avfilter", "avdevice"};

    /* renamed from: b */
    public static final String[] f8193b = {"chromaprint", "openh264", "rubberband", "snappy", "srt", "tesseract", "x265", "zimg"};

    /* renamed from: g */
    public static boolean m9023g() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9024h(boolean z9) {
        boolean z10;
        boolean z11 = false;
        if (!z9 && AbiDetect.f8095a.equals(m9029m())) {
            try {
                m9027k("ffmpegkit_armv7a_neon");
            } catch (Error e10) {
                e = e10;
                z10 = false;
            }
            try {
                AbiDetect.m8808c();
                z11 = true;
            } catch (Error e11) {
                e = e11;
                z10 = true;
                Log.i(FFmpegKitConfig.f8098a, String.format("NEON supported armeabi-v7a ffmpegkit library not found. Loading default armeabi-v7a library.%s", b3.a.l(e)));
                z11 = z10;
                if (z11) {
                }
            }
        }
        if (z11) {
            m9027k("ffmpegkit");
        }
    }

    /* renamed from: b */
    public static String m9018b() {
        return "brand: " + Build.BRAND + ", model: " + Build.MODEL + ", device: " + Build.DEVICE + ", api level: " + Build.VERSION.SDK_INT + ", abis: " + FFmpegKitConfig.m8839c(Build.SUPPORTED_ABIS) + ", 32bit abis: " + FFmpegKitConfig.m8839c(Build.SUPPORTED_32_BIT_ABIS) + ", 64bit abis: " + FFmpegKitConfig.m8839c(Build.SUPPORTED_64_BIT_ABIS);
    }

    /* renamed from: c */
    public static boolean m9019c() {
        return System.getProperty("enable.ffmpeg.kit.test.mode") == null;
    }

    /* renamed from: i */
    public static void m9025i() {
        m9027k("ffmpegkit_abidetect");
    }

    /* renamed from: a */
    public static void m9017a() {
        if (m9019c()) {
            FFmpegKitConfig.m8859r();
        }
    }

    /* renamed from: d */
    public static String m9020d() {
        if (m9019c()) {
            return AbiDetect.m8806a();
        }
        return Abi.ABI_X86_64.getName();
    }

    /* renamed from: e */
    public static String m9021e() {
        if (m9019c()) {
            return FFmpegKitConfig.m8865x();
        }
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
    }

    /* renamed from: f */
    public static List<String> m9022f() {
        if (m9019c()) {
            return C4037v.m9032a();
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: j */
    public static boolean m9026j() {
        if (m9019c()) {
            return AbiDetect.isNativeLTSBuild();
        }
        return true;
    }

    /* renamed from: k */
    public static void m9027k(String str) {
        if (m9019c()) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e10) {
                throw new Error(String.format("FFmpegKit failed to start on %s.", m9018b()), e10);
            }
        }
    }

    /* renamed from: l */
    public static int m9028l() {
        if (m9019c()) {
            return FFmpegKitConfig.getNativeLogLevel();
        }
        return Level.AV_LOG_DEBUG.getValue();
    }

    /* renamed from: m */
    public static String m9029m() {
        if (m9019c()) {
            return AbiDetect.getNativeAbi();
        }
        return Abi.ABI_X86_64.getName();
    }

    /* renamed from: n */
    public static String m9030n() {
        if (m9019c()) {
            return C4037v.m9033b();
        }
        return "test";
    }

    /* renamed from: o */
    public static String m9031o() {
        if (m9019c()) {
            return FFmpegKitConfig.m8827S();
        }
        if (!m9026j()) {
            return "5.1";
        }
        return String.format("%s-lts", "5.1");
    }
}
