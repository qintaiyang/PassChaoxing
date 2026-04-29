package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.Collection;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC36326h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nResolutionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolutionScope.kt\norg/jetbrains/kotlin/resolve/scopes/ResolutionScope$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.h$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ Collection m148293a(InterfaceC36326h interfaceC36326h, C36322d c36322d, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i11 & 1) != 0) {
                c36322d = C36322d.f135724o;
            }
            if ((i11 & 2) != 0) {
                interfaceC39210l = MemberScope.f135690a.m148245a();
            }
            return interfaceC36326h.mo145547g(c36322d, interfaceC39210l);
        }

        /* renamed from: b */
        public static void m148294b(@NotNull InterfaceC36326h interfaceC36326h, @NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            interfaceC36326h.mo145591a(name, location);
        }
    }

    @NotNull
    /* renamed from: a */
    Collection<? extends InterfaceC35962w> mo145591a(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);

    /* renamed from: e */
    void mo146092e(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);

    @NotNull
    /* renamed from: g */
    Collection<InterfaceC35911k> mo145547g(@NotNull C36322d c36322d, @NotNull InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l);

    @Nullable
    /* renamed from: h */
    InterfaceC35860f mo146093h(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);
}
