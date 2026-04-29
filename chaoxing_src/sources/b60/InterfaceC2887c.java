package b60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC2887c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b60.c$a */
    public static final class a implements InterfaceC2887c {

        /* renamed from: a */
        @NotNull
        public static final a f2884a = new a();

        @Override // b60.InterfaceC2887c
        /* renamed from: a */
        public boolean mo4004a(@NotNull InterfaceC35854d classDescriptor, @NotNull InterfaceC35955s0 functionDescriptor) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b60.c$b */
    public static final class b implements InterfaceC2887c {

        /* renamed from: a */
        @NotNull
        public static final b f2885a = new b();

        @Override // b60.InterfaceC2887c
        /* renamed from: a */
        public boolean mo4004a(@NotNull InterfaceC35854d classDescriptor, @NotNull InterfaceC35955s0 functionDescriptor) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            C35645f0.m144276p(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().mo145391f0(C2888d.m4005a());
        }
    }

    /* renamed from: a */
    boolean mo4004a(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35955s0 interfaceC35955s0);
}
