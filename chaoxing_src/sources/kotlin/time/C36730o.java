package kotlin.time;

import j50.C35071n;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.time.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36730o {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC36718e f136632a = C35071n.f132556a.mo139113e();

    @InterfaceC36729n
    @NotNull
    /* renamed from: b */
    public static final Object m150788b(@NotNull Instant instant) {
        C35645f0.m144276p(instant, "instant");
        return new InstantSerialized(instant.getEpochSeconds(), instant.getNanosecondsOfSecond());
    }

    @InterfaceC36729n
    @NotNull
    /* renamed from: c */
    public static final Instant m150789c() {
        return f136632a.mo150623a();
    }

    @InterfaceC36729n
    /* renamed from: a */
    public static /* synthetic */ void m150787a() {
    }
}
