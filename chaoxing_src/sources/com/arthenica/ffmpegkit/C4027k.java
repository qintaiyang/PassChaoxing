package com.arthenica.ffmpegkit;

import java.util.List;
import java.util.concurrent.ExecutorService;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4027k {
    /* renamed from: a */
    public static String[] m8958a(String str) {
        return new String[]{"-v", IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, "-hide_banner", "-print_format", "json", "-show_format", "-show_streams", "-show_chapters", "-i", str};
    }

    /* renamed from: b */
    public static C4028l m8959b(String str) {
        return m8964g(FFmpegKitConfig.m8830V(str));
    }

    /* renamed from: c */
    public static C4028l m8960c(String str, InterfaceC4029m interfaceC4029m) {
        return m8965h(FFmpegKitConfig.m8830V(str), interfaceC4029m);
    }

    /* renamed from: d */
    public static C4028l m8961d(String str, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o) {
        return m8966i(FFmpegKitConfig.m8830V(str), interfaceC4029m, interfaceC4031o);
    }

    /* renamed from: e */
    public static C4028l m8962e(String str, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o, ExecutorService executorService) {
        C4028l c4028lM8981B = C4028l.m8981B(FFmpegKitConfig.m8830V(str), interfaceC4029m, interfaceC4031o);
        FFmpegKitConfig.m8847g(c4028lM8981B, executorService);
        return c4028lM8981B;
    }

    /* renamed from: f */
    public static C4028l m8963f(String str, InterfaceC4029m interfaceC4029m, ExecutorService executorService) {
        C4028l c4028lM8980A = C4028l.m8980A(FFmpegKitConfig.m8830V(str), interfaceC4029m);
        FFmpegKitConfig.m8847g(c4028lM8980A, executorService);
        return c4028lM8980A;
    }

    /* renamed from: g */
    public static C4028l m8964g(String[] strArr) {
        C4028l c4028lM8983z = C4028l.m8983z(strArr);
        FFmpegKitConfig.m8863v(c4028lM8983z);
        return c4028lM8983z;
    }

    /* renamed from: h */
    public static C4028l m8965h(String[] strArr, InterfaceC4029m interfaceC4029m) {
        C4028l c4028lM8980A = C4028l.m8980A(strArr, interfaceC4029m);
        FFmpegKitConfig.m8845f(c4028lM8980A);
        return c4028lM8980A;
    }

    /* renamed from: i */
    public static C4028l m8966i(String[] strArr, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o) {
        C4028l c4028lM8981B = C4028l.m8981B(strArr, interfaceC4029m, interfaceC4031o);
        FFmpegKitConfig.m8845f(c4028lM8981B);
        return c4028lM8981B;
    }

    /* renamed from: j */
    public static C4028l m8967j(String[] strArr, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o, ExecutorService executorService) {
        C4028l c4028lM8981B = C4028l.m8981B(strArr, interfaceC4029m, interfaceC4031o);
        FFmpegKitConfig.m8847g(c4028lM8981B, executorService);
        return c4028lM8981B;
    }

    /* renamed from: k */
    public static C4028l m8968k(String[] strArr, InterfaceC4029m interfaceC4029m, ExecutorService executorService) {
        C4028l c4028lM8980A = C4028l.m8980A(strArr, interfaceC4029m);
        FFmpegKitConfig.m8847g(c4028lM8980A, executorService);
        return c4028lM8980A;
    }

    /* renamed from: l */
    public static C4034s m8969l(String str) {
        C4034s c4034sM9012z = C4034s.m9012z(m8958a(str));
        FFmpegKitConfig.m8816H(c4034sM9012z, 5000);
        return c4034sM9012z;
    }

    /* renamed from: m */
    public static C4034s m8970m(String str, int i9) {
        C4034s c4034sM9012z = C4034s.m9012z(m8958a(str));
        FFmpegKitConfig.m8816H(c4034sM9012z, i9);
        return c4034sM9012z;
    }

    /* renamed from: n */
    public static C4034s m8971n(String str, InterfaceC4035t interfaceC4035t) {
        C4034s c4034sM9010A = C4034s.m9010A(m8958a(str), interfaceC4035t);
        FFmpegKitConfig.m8849h(c4034sM9010A, 5000);
        return c4034sM9010A;
    }

    /* renamed from: o */
    public static C4034s m8972o(String str, InterfaceC4035t interfaceC4035t, InterfaceC4031o interfaceC4031o, int i9) {
        C4034s c4034sM9011B = C4034s.m9011B(m8958a(str), interfaceC4035t, interfaceC4031o);
        FFmpegKitConfig.m8849h(c4034sM9011B, i9);
        return c4034sM9011B;
    }

    /* renamed from: p */
    public static C4034s m8973p(String str, InterfaceC4035t interfaceC4035t, InterfaceC4031o interfaceC4031o, ExecutorService executorService, int i9) {
        C4034s c4034sM9011B = C4034s.m9011B(m8958a(str), interfaceC4035t, interfaceC4031o);
        FFmpegKitConfig.m8850i(c4034sM9011B, executorService, i9);
        return c4034sM9011B;
    }

    /* renamed from: q */
    public static C4034s m8974q(String str, InterfaceC4035t interfaceC4035t, ExecutorService executorService) {
        C4034s c4034sM9010A = C4034s.m9010A(m8958a(str), interfaceC4035t);
        FFmpegKitConfig.m8850i(c4034sM9010A, executorService, 5000);
        return c4034sM9010A;
    }

    /* renamed from: r */
    public static C4034s m8975r(String str) {
        C4034s c4034sM9012z = C4034s.m9012z(FFmpegKitConfig.m8830V(str));
        FFmpegKitConfig.m8816H(c4034sM9012z, 5000);
        return c4034sM9012z;
    }

    /* renamed from: s */
    public static C4034s m8976s(String[] strArr, InterfaceC4035t interfaceC4035t, InterfaceC4031o interfaceC4031o, int i9) {
        C4034s c4034sM9011B = C4034s.m9011B(strArr, interfaceC4035t, interfaceC4031o);
        FFmpegKitConfig.m8849h(c4034sM9011B, i9);
        return c4034sM9011B;
    }

    /* renamed from: t */
    public static C4034s m8977t(String str, InterfaceC4035t interfaceC4035t, InterfaceC4031o interfaceC4031o, int i9) {
        return m8976s(FFmpegKitConfig.m8830V(str), interfaceC4035t, interfaceC4031o, i9);
    }

    /* renamed from: u */
    public static List<C4028l> m8978u() {
        return FFmpegKitConfig.m8811C();
    }

    /* renamed from: v */
    public static List<C4034s> m8979v() {
        return FFmpegKitConfig.m8818J();
    }
}
