package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35957t0 {

    /* renamed from: a */
    public static final InterfaceC35957t0 f134543a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.t0$a */
    public static class a implements InterfaceC35957t0 {
        /* renamed from: d */
        public static /* synthetic */ void m145852d(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0
        @NotNull
        /* renamed from: b */
        public InterfaceC35959u0 mo132017b() {
            InterfaceC35959u0 interfaceC35959u0 = InterfaceC35959u0.f134544a;
            if (interfaceC35959u0 == null) {
                m145852d(0);
            }
            return interfaceC35959u0;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    @NotNull
    /* renamed from: b */
    InterfaceC35959u0 mo132017b();
}
