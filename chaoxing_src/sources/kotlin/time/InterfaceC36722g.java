package kotlin.time;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.jvm.internal.C35645f0;
import kotlin.time.InterfaceC36715c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
/* renamed from: kotlin.time.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36722g extends InterfaceC36715c0, Comparable<InterfaceC36722g> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.g$a */
    public static final class a {
        /* renamed from: a */
        public static int m150640a(@NotNull InterfaceC36722g interfaceC36722g, @NotNull InterfaceC36722g other) {
            C35645f0.m144276p(other, "other");
            return C36723h.m150679j(interfaceC36722g.mo150583l(other), C36723h.f136619b.m150733T());
        }

        /* renamed from: b */
        public static boolean m150641b(@NotNull InterfaceC36722g interfaceC36722g) {
            return InterfaceC36715c0.a.m150598a(interfaceC36722g);
        }

        /* renamed from: c */
        public static boolean m150642c(@NotNull InterfaceC36722g interfaceC36722g) {
            return InterfaceC36715c0.a.m150599b(interfaceC36722g);
        }

        @NotNull
        /* renamed from: d */
        public static InterfaceC36722g m150643d(@NotNull InterfaceC36722g interfaceC36722g, long j11) {
            return interfaceC36722g.mo150581f(C36723h.m150687n0(j11));
        }
    }

    /* renamed from: Q */
    int mo150577Q(@NotNull InterfaceC36722g interfaceC36722g);

    boolean equals(@Nullable Object obj);

    @Override // kotlin.time.InterfaceC36715c0
    @NotNull
    /* renamed from: f */
    InterfaceC36722g mo150581f(long j11);

    @Override // kotlin.time.InterfaceC36715c0
    @NotNull
    /* renamed from: g */
    InterfaceC36722g mo150582g(long j11);

    int hashCode();

    /* renamed from: l */
    long mo150583l(@NotNull InterfaceC36722g interfaceC36722g);
}
