package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36988r {

    /* renamed from: a */
    @NotNull
    public static final a f137146a = a.f137147a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.r$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f137147a = new a();

        /* renamed from: b */
        @NotNull
        public static final InterfaceC36988r f137148b = new C36990t();

        /* renamed from: c */
        @NotNull
        public static final InterfaceC36988r f137149c = new StartedLazily();

        /* renamed from: b */
        public static /* synthetic */ InterfaceC36988r m152293b(a aVar, long j11, long j12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = 0;
            }
            if ((i11 & 2) != 0) {
                j12 = Long.MAX_VALUE;
            }
            return aVar.m152294a(j11, j12);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC36988r m152294a(long j11, long j12) {
            return new StartedWhileSubscribed(j11, j12);
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC36988r m152295c() {
            return f137148b;
        }

        @NotNull
        /* renamed from: d */
        public final InterfaceC36988r m152296d() {
            return f137149c;
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC36951e<SharingCommand> mo152057a(@NotNull InterfaceC36991u<Integer> interfaceC36991u);
}
