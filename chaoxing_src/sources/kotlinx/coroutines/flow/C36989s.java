package kotlinx.coroutines.flow;

import kotlin.time.C36723h;
import kotlinx.coroutines.flow.InterfaceC36988r;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36989s {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC36988r m152297a(@NotNull InterfaceC36988r.a aVar, long j11, long j12) {
        return new StartedWhileSubscribed(C36723h.m150697x(j11), C36723h.m150697x(j12));
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC36988r m152298b(InterfaceC36988r.a aVar, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = C36723h.f136619b.m150733T();
        }
        if ((i11 & 2) != 0) {
            j12 = C36723h.f136619b.m150745n();
        }
        return m152297a(aVar, j11, j12);
    }
}
