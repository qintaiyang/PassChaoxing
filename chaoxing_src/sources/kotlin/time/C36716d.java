package kotlin.time;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.InterfaceC36715c0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.time.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36716d implements InterfaceC36715c0 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36715c0 f136598a;

    /* renamed from: b */
    public final long f136599b;

    public /* synthetic */ C36716d(InterfaceC36715c0 interfaceC36715c0, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36715c0, j11);
    }

    public C36716d(InterfaceC36715c0 mark, long j11) {
        C35645f0.m144276p(mark, "mark");
        this.f136598a = mark;
        this.f136599b = j11;
    }

    @Override // kotlin.time.InterfaceC36715c0
    /* renamed from: a */
    public long mo150578a() {
        return C36723h.m150661X(this.f136598a.mo150578a(), this.f136599b);
    }

    /* renamed from: d */
    public final long m150602d() {
        return this.f136599b;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC36715c0 m150603e() {
        return this.f136598a;
    }

    @Override // kotlin.time.InterfaceC36715c0
    @NotNull
    /* renamed from: f */
    public InterfaceC36715c0 mo150581f(long j11) {
        return new C36716d(this.f136598a, C36723h.m150662Y(this.f136599b, j11), null);
    }

    @Override // kotlin.time.InterfaceC36715c0
    /* renamed from: b */
    public boolean mo150579b() {
        return InterfaceC36715c0.a.m150598a(this);
    }

    @Override // kotlin.time.InterfaceC36715c0
    /* renamed from: c */
    public boolean mo150580c() {
        return InterfaceC36715c0.a.m150599b(this);
    }

    @Override // kotlin.time.InterfaceC36715c0
    @NotNull
    /* renamed from: g */
    public InterfaceC36715c0 mo150582g(long j11) {
        return InterfaceC36715c0.a.m150600c(this, j11);
    }
}
