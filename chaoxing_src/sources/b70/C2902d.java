package b70;

import j50.InterfaceC35063f;
import java.time.Duration;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.C36723h;
import kotlin.time.C36725j;
import kotlin.time.DurationUnit;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,33:1\n548#2:34\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n33#1:34\n*E\n"})
@InterfaceC38925j(name = "DurationConversionsJDK8Kt")
/* renamed from: b70.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C2902d {
    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: b */
    public static final long m4031b(Duration duration) {
        C35645f0.m144276p(duration, "<this>");
        return C36723h.m150662Y(C36725j.m150778x(duration.getSeconds(), DurationUnit.SECONDS), C36725j.m150777w(duration.getNano(), DurationUnit.NANOSECONDS));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: a */
    public static final Duration m4030a(long j11) {
        Duration durationOfSeconds = Duration.ofSeconds(C36723h.m150644A(j11), C36723h.m150648G(j11));
        C35645f0.m144275o(durationOfSeconds, "toComponents-impl(...)");
        return durationOfSeconds;
    }
}
