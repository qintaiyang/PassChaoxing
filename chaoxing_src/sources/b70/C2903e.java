package b70;

import java.time.Instant;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.time.InterfaceC36729n;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "InstantConversionsJDK8Kt")
/* renamed from: b70.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C2903e {
    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36729n
    @NotNull
    /* renamed from: a */
    public static final Instant m4032a(@NotNull kotlin.time.Instant instant) {
        C35645f0.m144276p(instant, "<this>");
        Instant instantOfEpochSecond = Instant.ofEpochSecond(instant.getEpochSeconds(), instant.getNanosecondsOfSecond());
        C35645f0.m144275o(instantOfEpochSecond, "ofEpochSecond(...)");
        return instantOfEpochSecond;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC36729n
    @NotNull
    /* renamed from: b */
    public static final kotlin.time.Instant m4033b(@NotNull Instant instant) {
        C35645f0.m144276p(instant, "<this>");
        return kotlin.time.Instant.Companion.m150565b(instant.getEpochSecond(), instant.getNano());
    }
}
