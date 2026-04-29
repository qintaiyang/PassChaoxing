package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36538f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.f$a */
    public static final class a {
        @Nullable
        /* renamed from: a */
        public static String m149092a(@NotNull InterfaceC36538f interfaceC36538f, @NotNull InterfaceC35962w functionDescriptor) {
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            if (interfaceC36538f.mo149079b(functionDescriptor)) {
                return null;
            }
            return interfaceC36538f.getDescription();
        }
    }

    @Nullable
    /* renamed from: a */
    String mo149078a(@NotNull InterfaceC35962w interfaceC35962w);

    /* renamed from: b */
    boolean mo149079b(@NotNull InterfaceC35962w interfaceC35962w);

    @NotNull
    String getDescription();
}
