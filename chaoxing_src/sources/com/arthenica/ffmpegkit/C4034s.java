package com.arthenica.ffmpegkit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4034s extends AbstractC4016a implements InterfaceC4039x {

    /* renamed from: p */
    public C4032p f8190p;

    /* renamed from: q */
    public final InterfaceC4035t f8191q;

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: g */
    public boolean mo8953g() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: i */
    public boolean mo8954i() {
        return true;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: q */
    public boolean mo8955q() {
        return false;
    }

    public C4034s(String[] strArr, InterfaceC4035t interfaceC4035t, InterfaceC4031o interfaceC4031o) {
        super(strArr, interfaceC4031o, LogRedirectionStrategy.NEVER_PRINT_LOGS);
        this.f8191q = interfaceC4035t;
    }

    /* renamed from: A */
    public static C4034s m9010A(String[] strArr, InterfaceC4035t interfaceC4035t) {
        return new C4034s(strArr, interfaceC4035t, null);
    }

    /* renamed from: B */
    public static C4034s m9011B(String[] strArr, InterfaceC4035t interfaceC4035t, InterfaceC4031o interfaceC4031o) {
        return new C4034s(strArr, interfaceC4035t, interfaceC4031o);
    }

    /* renamed from: z */
    public static C4034s m9012z(String[] strArr) {
        return new C4034s(strArr, null, null);
    }

    /* renamed from: C */
    public InterfaceC4035t m9013C() {
        return this.f8191q;
    }

    /* renamed from: D */
    public C4032p m9014D() {
        return this.f8190p;
    }

    /* renamed from: E */
    public void m9015E(C4032p c4032p) {
        this.f8190p = c4032p;
    }

    public String toString() {
        return "MediaInformationSession{sessionId=" + this.f8125a + ", createTime=" + this.f8127c + ", startTime=" + this.f8128d + ", endTime=" + this.f8129e + ", arguments=" + FFmpegKitConfig.m8839c(this.f8130f) + ", logs=" + mo8890t() + ", state=" + this.f8134j + ", returnCode=" + this.f8135k + ", failStackTrace='" + this.f8136l + "'}";
    }
}
