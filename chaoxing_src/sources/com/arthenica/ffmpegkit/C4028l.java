package com.arthenica.ffmpegkit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4028l extends AbstractC4016a implements InterfaceC4039x {

    /* renamed from: p */
    public final InterfaceC4029m f8172p;

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: g */
    public boolean mo8953g() {
        return true;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: i */
    public boolean mo8954i() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: q */
    public boolean mo8955q() {
        return false;
    }

    /* renamed from: A */
    public static C4028l m8980A(String[] strArr, InterfaceC4029m interfaceC4029m) {
        return new C4028l(strArr, interfaceC4029m, null, FFmpegKitConfig.m8815G());
    }

    /* renamed from: B */
    public static C4028l m8981B(String[] strArr, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o) {
        return new C4028l(strArr, interfaceC4029m, interfaceC4031o, FFmpegKitConfig.m8815G());
    }

    /* renamed from: C */
    public static C4028l m8982C(String[] strArr, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o, LogRedirectionStrategy logRedirectionStrategy) {
        return new C4028l(strArr, interfaceC4029m, interfaceC4031o, logRedirectionStrategy);
    }

    /* renamed from: z */
    public static C4028l m8983z(String[] strArr) {
        return new C4028l(strArr, null, null, FFmpegKitConfig.m8815G());
    }

    /* renamed from: D */
    public InterfaceC4029m m8984D() {
        return this.f8172p;
    }

    public String toString() {
        return "FFprobeSession{sessionId=" + this.f8125a + ", createTime=" + this.f8127c + ", startTime=" + this.f8128d + ", endTime=" + this.f8129e + ", arguments=" + FFmpegKitConfig.m8839c(this.f8130f) + ", logs=" + mo8890t() + ", state=" + this.f8134j + ", returnCode=" + this.f8135k + ", failStackTrace='" + this.f8136l + "'}";
    }

    public C4028l(String[] strArr, InterfaceC4029m interfaceC4029m, InterfaceC4031o interfaceC4031o, LogRedirectionStrategy logRedirectionStrategy) {
        super(strArr, interfaceC4031o, logRedirectionStrategy);
        this.f8172p = interfaceC4029m;
    }
}
