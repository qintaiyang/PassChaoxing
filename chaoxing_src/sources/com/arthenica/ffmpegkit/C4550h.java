package com.arthenica.ffmpegkit;

import java.util.List;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4550h {
    /* renamed from: a */
    public static void m12211a() {
        FFmpegKitConfig.nativeFFmpegCancel(0L);
    }

    /* renamed from: b */
    public static void m12212b(long j11) {
        FFmpegKitConfig.nativeFFmpegCancel(j11);
    }

    /* renamed from: c */
    public static C4551i m12213c(String str) {
        return m12218h(FFmpegKitConfig.m12111V(str));
    }

    /* renamed from: d */
    public static C4551i m12214d(String str, InterfaceC4552j interfaceC4552j) {
        return m12219i(FFmpegKitConfig.m12111V(str), interfaceC4552j);
    }

    /* renamed from: e */
    public static C4551i m12215e(String str, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z) {
        return m12220j(FFmpegKitConfig.m12111V(str), interfaceC4552j, interfaceC4557o, interfaceC4567z);
    }

    /* renamed from: f */
    public static C4551i m12216f(String str, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z, ExecutorService executorService) {
        C4551i c4551iM12226C = C4551i.m12226C(FFmpegKitConfig.m12111V(str), interfaceC4552j, interfaceC4557o, interfaceC4567z);
        FFmpegKitConfig.m12124e(c4551iM12226C, executorService);
        return c4551iM12226C;
    }

    /* renamed from: g */
    public static C4551i m12217g(String str, InterfaceC4552j interfaceC4552j, ExecutorService executorService) {
        C4551i c4551iM12225B = C4551i.m12225B(FFmpegKitConfig.m12111V(str), interfaceC4552j);
        FFmpegKitConfig.m12124e(c4551iM12225B, executorService);
        return c4551iM12225B;
    }

    /* renamed from: h */
    public static C4551i m12218h(String[] strArr) {
        C4551i c4551iM12224A = C4551i.m12224A(strArr);
        FFmpegKitConfig.m12143u(c4551iM12224A);
        return c4551iM12224A;
    }

    /* renamed from: i */
    public static C4551i m12219i(String[] strArr, InterfaceC4552j interfaceC4552j) {
        C4551i c4551iM12225B = C4551i.m12225B(strArr, interfaceC4552j);
        FFmpegKitConfig.m12122d(c4551iM12225B);
        return c4551iM12225B;
    }

    /* renamed from: j */
    public static C4551i m12220j(String[] strArr, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z) {
        C4551i c4551iM12226C = C4551i.m12226C(strArr, interfaceC4552j, interfaceC4557o, interfaceC4567z);
        FFmpegKitConfig.m12122d(c4551iM12226C);
        return c4551iM12226C;
    }

    /* renamed from: k */
    public static C4551i m12221k(String[] strArr, InterfaceC4552j interfaceC4552j, InterfaceC4557o interfaceC4557o, InterfaceC4567z interfaceC4567z, ExecutorService executorService) {
        C4551i c4551iM12226C = C4551i.m12226C(strArr, interfaceC4552j, interfaceC4557o, interfaceC4567z);
        FFmpegKitConfig.m12124e(c4551iM12226C, executorService);
        return c4551iM12226C;
    }

    /* renamed from: l */
    public static C4551i m12222l(String[] strArr, InterfaceC4552j interfaceC4552j, ExecutorService executorService) {
        C4551i c4551iM12225B = C4551i.m12225B(strArr, interfaceC4552j);
        FFmpegKitConfig.m12124e(c4551iM12225B, executorService);
        return c4551iM12225B;
    }

    /* renamed from: m */
    public static List<C4551i> m12223m() {
        return FFmpegKitConfig.m12148z();
    }
}
