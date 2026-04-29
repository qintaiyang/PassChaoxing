package com.arthenica.ffmpegkit;

import java.util.List;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4553k {
    /* renamed from: a */
    public static String[] m12239a(String str) {
        return new String[]{"-v", "error", "-hide_banner", "-print_format", "json", "-show_format", "-show_streams", "-show_chapters", "-i", str};
    }

    /* renamed from: b */
    public static C4554l m12240b(String str) {
        return m12245g(FFmpegKitConfig.m12111V(str));
    }

    /* renamed from: c */
    public static C4554l m12241c(String str, InterfaceC4555m interfaceC4555m) {
        return m12246h(FFmpegKitConfig.m12111V(str), interfaceC4555m);
    }

    /* renamed from: d */
    public static C4554l m12242d(String str, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o) {
        return m12247i(FFmpegKitConfig.m12111V(str), interfaceC4555m, interfaceC4557o);
    }

    /* renamed from: e */
    public static C4554l m12243e(String str, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o, ExecutorService executorService) {
        C4554l c4554lM12262B = C4554l.m12262B(FFmpegKitConfig.m12111V(str), interfaceC4555m, interfaceC4557o);
        FFmpegKitConfig.m12128g(c4554lM12262B, executorService);
        return c4554lM12262B;
    }

    /* renamed from: f */
    public static C4554l m12244f(String str, InterfaceC4555m interfaceC4555m, ExecutorService executorService) {
        C4554l c4554lM12261A = C4554l.m12261A(FFmpegKitConfig.m12111V(str), interfaceC4555m);
        FFmpegKitConfig.m12128g(c4554lM12261A, executorService);
        return c4554lM12261A;
    }

    /* renamed from: g */
    public static C4554l m12245g(String[] strArr) {
        C4554l c4554lM12264z = C4554l.m12264z(strArr);
        FFmpegKitConfig.m12144v(c4554lM12264z);
        return c4554lM12264z;
    }

    /* renamed from: h */
    public static C4554l m12246h(String[] strArr, InterfaceC4555m interfaceC4555m) {
        C4554l c4554lM12261A = C4554l.m12261A(strArr, interfaceC4555m);
        FFmpegKitConfig.m12126f(c4554lM12261A);
        return c4554lM12261A;
    }

    /* renamed from: i */
    public static C4554l m12247i(String[] strArr, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o) {
        C4554l c4554lM12262B = C4554l.m12262B(strArr, interfaceC4555m, interfaceC4557o);
        FFmpegKitConfig.m12126f(c4554lM12262B);
        return c4554lM12262B;
    }

    /* renamed from: j */
    public static C4554l m12248j(String[] strArr, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o, ExecutorService executorService) {
        C4554l c4554lM12262B = C4554l.m12262B(strArr, interfaceC4555m, interfaceC4557o);
        FFmpegKitConfig.m12128g(c4554lM12262B, executorService);
        return c4554lM12262B;
    }

    /* renamed from: k */
    public static C4554l m12249k(String[] strArr, InterfaceC4555m interfaceC4555m, ExecutorService executorService) {
        C4554l c4554lM12261A = C4554l.m12261A(strArr, interfaceC4555m);
        FFmpegKitConfig.m12128g(c4554lM12261A, executorService);
        return c4554lM12261A;
    }

    /* renamed from: l */
    public static C4560s m12250l(String str) {
        C4560s c4560sM12293z = C4560s.m12293z(m12239a(str));
        FFmpegKitConfig.m12097H(c4560sM12293z, 5000);
        return c4560sM12293z;
    }

    /* renamed from: m */
    public static C4560s m12251m(String str, int i11) {
        C4560s c4560sM12293z = C4560s.m12293z(m12239a(str));
        FFmpegKitConfig.m12097H(c4560sM12293z, i11);
        return c4560sM12293z;
    }

    /* renamed from: n */
    public static C4560s m12252n(String str, InterfaceC4561t interfaceC4561t) {
        C4560s c4560sM12291A = C4560s.m12291A(m12239a(str), interfaceC4561t);
        FFmpegKitConfig.m12130h(c4560sM12291A, 5000);
        return c4560sM12291A;
    }

    /* renamed from: o */
    public static C4560s m12253o(String str, InterfaceC4561t interfaceC4561t, InterfaceC4557o interfaceC4557o, int i11) {
        C4560s c4560sM12292B = C4560s.m12292B(m12239a(str), interfaceC4561t, interfaceC4557o);
        FFmpegKitConfig.m12130h(c4560sM12292B, i11);
        return c4560sM12292B;
    }

    /* renamed from: p */
    public static C4560s m12254p(String str, InterfaceC4561t interfaceC4561t, InterfaceC4557o interfaceC4557o, ExecutorService executorService, int i11) {
        C4560s c4560sM12292B = C4560s.m12292B(m12239a(str), interfaceC4561t, interfaceC4557o);
        FFmpegKitConfig.m12131i(c4560sM12292B, executorService, i11);
        return c4560sM12292B;
    }

    /* renamed from: q */
    public static C4560s m12255q(String str, InterfaceC4561t interfaceC4561t, ExecutorService executorService) {
        C4560s c4560sM12291A = C4560s.m12291A(m12239a(str), interfaceC4561t);
        FFmpegKitConfig.m12131i(c4560sM12291A, executorService, 5000);
        return c4560sM12291A;
    }

    /* renamed from: r */
    public static C4560s m12256r(String str) {
        C4560s c4560sM12293z = C4560s.m12293z(FFmpegKitConfig.m12111V(str));
        FFmpegKitConfig.m12097H(c4560sM12293z, 5000);
        return c4560sM12293z;
    }

    /* renamed from: s */
    public static C4560s m12257s(String[] strArr, InterfaceC4561t interfaceC4561t, InterfaceC4557o interfaceC4557o, int i11) {
        C4560s c4560sM12292B = C4560s.m12292B(strArr, interfaceC4561t, interfaceC4557o);
        FFmpegKitConfig.m12130h(c4560sM12292B, i11);
        return c4560sM12292B;
    }

    /* renamed from: t */
    public static C4560s m12258t(String str, InterfaceC4561t interfaceC4561t, InterfaceC4557o interfaceC4557o, int i11) {
        return m12257s(FFmpegKitConfig.m12111V(str), interfaceC4561t, interfaceC4557o, i11);
    }

    /* renamed from: u */
    public static List<C4554l> m12259u() {
        return FFmpegKitConfig.m12092C();
    }

    /* renamed from: v */
    public static List<C4560s> m12260v() {
        return FFmpegKitConfig.m12099J();
    }
}
