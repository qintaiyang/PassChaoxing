package kotlin.time;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.9")
@InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
/* renamed from: kotlin.time.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36715c0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.c0$a */
    public static final class a {
        @NotNull
        /* renamed from: d */
        public static InterfaceC36715c0 m150601d(@NotNull InterfaceC36715c0 interfaceC36715c0, long j11) {
            return new C36716d(interfaceC36715c0, j11, null);
        }

        /* renamed from: a */
        public static boolean m150598a(@NotNull InterfaceC36715c0 interfaceC36715c0) {
            return C36723h.m150659V(interfaceC36715c0.mo150578a());
        }

        /* renamed from: b */
        public static boolean m150599b(@NotNull InterfaceC36715c0 interfaceC36715c0) {
            return !C36723h.m150659V(interfaceC36715c0.mo150578a());
        }

        @NotNull
        /* renamed from: c */
        public static InterfaceC36715c0 m150600c(@NotNull InterfaceC36715c0 interfaceC36715c0, long j11) {
            return interfaceC36715c0.mo150581f(C36723h.m150687n0(j11));
        }
    }

    /* renamed from: a */
    long mo150578a();

    /* renamed from: b */
    boolean mo150579b();

    /* renamed from: c */
    boolean mo150580c();

    @NotNull
    /* renamed from: f */
    InterfaceC36715c0 mo150581f(long j11);

    @NotNull
    /* renamed from: g */
    InterfaceC36715c0 mo150582g(long j11);
}
