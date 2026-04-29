package com.arthenica.ffmpegkit;

import android.os.Build;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4562u {

    /* renamed from: a */
    public static final String[] f9919a = {"avutil", "swscale", "swresample", "avcodec", "avformat", "avfilter", "avdevice"};

    /* renamed from: b */
    public static final String[] f9920b = {"chromaprint", "openh264", "rubberband", "snappy", "srt", "tesseract", "x265", "zimg"};

    /* renamed from: g */
    public static boolean m12304g() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m12305h(boolean z11) {
        boolean z12;
        boolean z13 = false;
        if (!z11 && AbiDetect.f9822a.equals(m12310m())) {
            try {
                m12308k("ffmpegkit_armv7a_neon");
            } catch (Error e11) {
                e = e11;
                z12 = false;
            }
            try {
                AbiDetect.m12089c();
                z13 = true;
            } catch (Error e12) {
                e = e12;
                z12 = true;
                Log.i(FFmpegKitConfig.f9825a, String.format("NEON supported armeabi-v7a ffmpegkit library not found. Loading default armeabi-v7a library.%s", C2858a.m3166l(e)));
                z13 = z12;
                if (z13) {
                }
            }
        }
        if (z13) {
            m12308k("ffmpegkit");
        }
    }

    /* renamed from: b */
    public static String m12299b() {
        return "brand: " + Build.BRAND + ", model: " + Build.MODEL + ", device: " + Build.DEVICE + ", api level: " + Build.VERSION.SDK_INT + ", abis: " + FFmpegKitConfig.m12120c(Build.SUPPORTED_ABIS) + ", 32bit abis: " + FFmpegKitConfig.m12120c(Build.SUPPORTED_32_BIT_ABIS) + ", 64bit abis: " + FFmpegKitConfig.m12120c(Build.SUPPORTED_64_BIT_ABIS);
    }

    /* renamed from: c */
    public static boolean m12300c() {
        return System.getProperty("enable.ffmpeg.kit.test.mode") == null;
    }

    /* renamed from: i */
    public static void m12306i() {
        m12308k("ffmpegkit_abidetect");
    }

    /* renamed from: a */
    public static void m12298a() {
        if (m12300c()) {
            FFmpegKitConfig.m12140r();
        }
    }

    /* renamed from: d */
    public static String m12301d() {
        if (m12300c()) {
            return AbiDetect.m12087a();
        }
        return Abi.ABI_X86_64.getName();
    }

    /* renamed from: e */
    public static String m12302e() {
        if (m12300c()) {
            return FFmpegKitConfig.m12146x();
        }
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
    }

    /* renamed from: f */
    public static List<String> m12303f() {
        if (m12300c()) {
            return C4563v.m12313a();
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: j */
    public static boolean m12307j() {
        if (m12300c()) {
            return AbiDetect.isNativeLTSBuild();
        }
        return true;
    }

    /* renamed from: k */
    public static void m12308k(String str) {
        if (m12300c()) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e11) {
                throw new Error(String.format("FFmpegKit failed to start on %s.", m12299b()), e11);
            }
        }
    }

    /* renamed from: l */
    public static int m12309l() {
        if (m12300c()) {
            return FFmpegKitConfig.getNativeLogLevel();
        }
        return Level.AV_LOG_DEBUG.getValue();
    }

    /* renamed from: m */
    public static String m12310m() {
        if (m12300c()) {
            return AbiDetect.getNativeAbi();
        }
        return Abi.ABI_X86_64.getName();
    }

    /* renamed from: n */
    public static String m12311n() {
        if (m12300c()) {
            return C4563v.m12314b();
        }
        return "test";
    }

    /* renamed from: o */
    public static String m12312o() {
        if (m12300c()) {
            return FFmpegKitConfig.m12108S();
        }
        if (!m12307j()) {
            return "5.1";
        }
        return String.format("%s-lts", "5.1");
    }
}
