package com.umeng.message.proguard;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31111h1 {

    /* renamed from: a */
    public final /* synthetic */ C31117h7 f119931a;

    public C31111h1(C31117h7 c31117h7) {
        this.f119931a = c31117h7;
    }

    /* renamed from: a */
    public final void m126743a() {
        C31117h7 c31117h7 = this.f119931a;
        C31257u4 c31257u4 = c31117h7.f119936c;
        EnumC31232s1 enumC31232s1M126758a = AbstractC31135j3.m126758a(c31117h7.f119930b.f119925a);
        c31257u4.f120264f = (enumC31232s1M126758a != null && enumC31232s1M126758a == EnumC31232s1.f120227b) || this.f119931a.f119930b.f119925a.f119945b.optInt("video_loop", 1) == 1;
        boolean z11 = this.f119931a.f119930b.f119925a.f119945b.optInt("video_sound", 0) == 0;
        C31257u4 c31257u42 = this.f119931a.f119936c;
        c31257u42.f120263e = z11;
        c31257u42.m126834b();
        this.f119931a.m126745a(z11);
    }
}
