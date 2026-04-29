package com.arthenica.ffmpegkit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4554l extends AbstractC4542a implements InterfaceC4565x {

    /* renamed from: p */
    public final InterfaceC4555m f9899p;

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: g */
    public boolean mo12234g() {
        return true;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: i */
    public boolean mo12235i() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: q */
    public boolean mo12236q() {
        return false;
    }

    /* renamed from: A */
    public static C4554l m12261A(String[] strArr, InterfaceC4555m interfaceC4555m) {
        return new C4554l(strArr, interfaceC4555m, null, FFmpegKitConfig.m12096G());
    }

    /* renamed from: B */
    public static C4554l m12262B(String[] strArr, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o) {
        return new C4554l(strArr, interfaceC4555m, interfaceC4557o, FFmpegKitConfig.m12096G());
    }

    /* renamed from: C */
    public static C4554l m12263C(String[] strArr, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o, LogRedirectionStrategy logRedirectionStrategy) {
        return new C4554l(strArr, interfaceC4555m, interfaceC4557o, logRedirectionStrategy);
    }

    /* renamed from: z */
    public static C4554l m12264z(String[] strArr) {
        return new C4554l(strArr, null, null, FFmpegKitConfig.m12096G());
    }

    /* renamed from: D */
    public InterfaceC4555m m12265D() {
        return this.f9899p;
    }

    public String toString() {
        return "FFprobeSession{sessionId=" + this.f9852a + ", createTime=" + this.f9854c + ", startTime=" + this.f9855d + ", endTime=" + this.f9856e + ", arguments=" + FFmpegKitConfig.m12120c(this.f9857f) + ", logs=" + mo12171t() + ", state=" + this.f9861j + ", returnCode=" + this.f9862k + ", failStackTrace='" + this.f9863l + "'}";
    }

    public C4554l(String[] strArr, InterfaceC4555m interfaceC4555m, InterfaceC4557o interfaceC4557o, LogRedirectionStrategy logRedirectionStrategy) {
        super(strArr, interfaceC4557o, logRedirectionStrategy);
        this.f9899p = interfaceC4555m;
    }
}
