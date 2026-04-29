package com.arthenica.ffmpegkit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4560s extends AbstractC4542a implements InterfaceC4565x {

    /* renamed from: p */
    public C4558p f9917p;

    /* renamed from: q */
    public final InterfaceC4561t f9918q;

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: g */
    public boolean mo12234g() {
        return false;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: i */
    public boolean mo12235i() {
        return true;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: q */
    public boolean mo12236q() {
        return false;
    }

    public C4560s(String[] strArr, InterfaceC4561t interfaceC4561t, InterfaceC4557o interfaceC4557o) {
        super(strArr, interfaceC4557o, LogRedirectionStrategy.NEVER_PRINT_LOGS);
        this.f9918q = interfaceC4561t;
    }

    /* renamed from: A */
    public static C4560s m12291A(String[] strArr, InterfaceC4561t interfaceC4561t) {
        return new C4560s(strArr, interfaceC4561t, null);
    }

    /* renamed from: B */
    public static C4560s m12292B(String[] strArr, InterfaceC4561t interfaceC4561t, InterfaceC4557o interfaceC4557o) {
        return new C4560s(strArr, interfaceC4561t, interfaceC4557o);
    }

    /* renamed from: z */
    public static C4560s m12293z(String[] strArr) {
        return new C4560s(strArr, null, null);
    }

    /* renamed from: C */
    public InterfaceC4561t m12294C() {
        return this.f9918q;
    }

    /* renamed from: D */
    public C4558p m12295D() {
        return this.f9917p;
    }

    /* renamed from: E */
    public void m12296E(C4558p c4558p) {
        this.f9917p = c4558p;
    }

    public String toString() {
        return "MediaInformationSession{sessionId=" + this.f9852a + ", createTime=" + this.f9854c + ", startTime=" + this.f9855d + ", endTime=" + this.f9856e + ", arguments=" + FFmpegKitConfig.m12120c(this.f9857f) + ", logs=" + mo12171t() + ", state=" + this.f9861j + ", returnCode=" + this.f9862k + ", failStackTrace='" + this.f9863l + "'}";
    }
}
