package kotlin.time;

import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.time.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36720f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.f$a */
    public static final class a implements InterfaceC36718e {

        /* renamed from: b */
        public final InterfaceC36715c0 f136609b;

        /* renamed from: c */
        public final /* synthetic */ Instant f136610c;

        public a(InterfaceC36717d0 interfaceC36717d0, Instant instant) {
            this.f136610c = instant;
            this.f136609b = interfaceC36717d0.mo150574a();
        }

        @Override // kotlin.time.InterfaceC36718e
        /* renamed from: a */
        public Instant mo150623a() {
            return this.f136610c.m170519plusLRDsOJo(this.f136609b.mo150578a());
        }
    }

    @InterfaceC36729n
    @InterfaceC38925j(name = "fromTimeSource")
    @NotNull
    @InterfaceC35332b1(version = "2.2")
    /* renamed from: a */
    public static final InterfaceC36718e m150630a(@NotNull InterfaceC36717d0 interfaceC36717d0, @NotNull Instant origin) {
        C35645f0.m144276p(interfaceC36717d0, "<this>");
        C35645f0.m144276p(origin, "origin");
        return new a(interfaceC36717d0, origin);
    }
}
