package kotlin.time;

import kotlin.InterfaceC35332b1;
import kotlin.time.InterfaceC36717d0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* renamed from: kotlin.time.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36711a0 implements InterfaceC36717d0.c {

    /* renamed from: b */
    @NotNull
    public static final C36711a0 f136589b = new C36711a0();

    /* renamed from: c */
    public static final long f136590c = System.nanoTime();

    @Override // kotlin.time.InterfaceC36717d0.c, kotlin.time.InterfaceC36717d0
    /* renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC36722g mo150574a() {
        return InterfaceC36717d0.b.a.m150605d(m150588e());
    }

    @Override // kotlin.time.InterfaceC36717d0
    /* renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC36715c0 mo150574a() {
        return InterfaceC36717d0.b.a.m150605d(m150588e());
    }

    /* renamed from: b */
    public final long m150585b(long j11, long j12) {
        return InterfaceC36717d0.b.a.m150608i(C36739x.m150828d(j11, DurationUnit.NANOSECONDS, j12));
    }

    /* renamed from: c */
    public final long m150586c(long j11, long j12) {
        return C36739x.m150832h(j11, j12, DurationUnit.NANOSECONDS);
    }

    @NotNull
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    /* renamed from: f */
    private final long m150584f() {
        return System.nanoTime() - f136590c;
    }

    /* renamed from: d */
    public final long m150587d(long j11) {
        return C36739x.m150830f(m150584f(), j11, DurationUnit.NANOSECONDS);
    }

    /* renamed from: e */
    public long m150588e() {
        return InterfaceC36717d0.b.a.m150608i(m150584f());
    }
}
