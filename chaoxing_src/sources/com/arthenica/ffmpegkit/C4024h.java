package com.arthenica.ffmpegkit;

import java.util.List;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4024h {
    /* renamed from: a */
    public static void m8930a() {
        FFmpegKitConfig.nativeFFmpegCancel(0L);
    }

    /* renamed from: b */
    public static void m8931b(long j9) {
        FFmpegKitConfig.nativeFFmpegCancel(j9);
    }

    /* renamed from: c */
    public static C4025i m8932c(String str) {
        return m8937h(FFmpegKitConfig.m8830V(str));
    }

    /* renamed from: d */
    public static C4025i m8933d(String str, InterfaceC4026j interfaceC4026j) {
        return m8938i(FFmpegKitConfig.m8830V(str), interfaceC4026j);
    }

    /* renamed from: e */
    public static C4025i m8934e(String str, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z) {
        return m8939j(FFmpegKitConfig.m8830V(str), interfaceC4026j, interfaceC4031o, interfaceC4041z);
    }

    /* renamed from: f */
    public static C4025i m8935f(String str, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z, ExecutorService executorService) {
        C4025i c4025iM8945C = C4025i.m8945C(FFmpegKitConfig.m8830V(str), interfaceC4026j, interfaceC4031o, interfaceC4041z);
        FFmpegKitConfig.m8843e(c4025iM8945C, executorService);
        return c4025iM8945C;
    }

    /* renamed from: g */
    public static C4025i m8936g(String str, InterfaceC4026j interfaceC4026j, ExecutorService executorService) {
        C4025i c4025iM8944B = C4025i.m8944B(FFmpegKitConfig.m8830V(str), interfaceC4026j);
        FFmpegKitConfig.m8843e(c4025iM8944B, executorService);
        return c4025iM8944B;
    }

    /* renamed from: h */
    public static C4025i m8937h(String[] strArr) {
        C4025i c4025iM8943A = C4025i.m8943A(strArr);
        FFmpegKitConfig.m8862u(c4025iM8943A);
        return c4025iM8943A;
    }

    /* renamed from: i */
    public static C4025i m8938i(String[] strArr, InterfaceC4026j interfaceC4026j) {
        C4025i c4025iM8944B = C4025i.m8944B(strArr, interfaceC4026j);
        FFmpegKitConfig.m8841d(c4025iM8944B);
        return c4025iM8944B;
    }

    /* renamed from: j */
    public static C4025i m8939j(String[] strArr, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z) {
        C4025i c4025iM8945C = C4025i.m8945C(strArr, interfaceC4026j, interfaceC4031o, interfaceC4041z);
        FFmpegKitConfig.m8841d(c4025iM8945C);
        return c4025iM8945C;
    }

    /* renamed from: k */
    public static C4025i m8940k(String[] strArr, InterfaceC4026j interfaceC4026j, InterfaceC4031o interfaceC4031o, InterfaceC4041z interfaceC4041z, ExecutorService executorService) {
        C4025i c4025iM8945C = C4025i.m8945C(strArr, interfaceC4026j, interfaceC4031o, interfaceC4041z);
        FFmpegKitConfig.m8843e(c4025iM8945C, executorService);
        return c4025iM8945C;
    }

    /* renamed from: l */
    public static C4025i m8941l(String[] strArr, InterfaceC4026j interfaceC4026j, ExecutorService executorService) {
        C4025i c4025iM8944B = C4025i.m8944B(strArr, interfaceC4026j);
        FFmpegKitConfig.m8843e(c4025iM8944B, executorService);
        return c4025iM8944B;
    }

    /* renamed from: m */
    public static List<C4025i> m8942m() {
        return FFmpegKitConfig.m8867z();
    }
}
