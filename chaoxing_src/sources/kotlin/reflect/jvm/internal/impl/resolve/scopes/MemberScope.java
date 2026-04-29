package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import f60.InterfaceC32981b;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface MemberScope extends InterfaceC36326h {

    /* renamed from: a */
    @NotNull
    public static final Companion f135690a = Companion.f135691a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f135691a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final InterfaceC39210l<C36206f, Boolean> f135692b = new InterfaceC39210l<C36206f, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope$Companion$ALL_NAME_FILTER$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull C36206f it) {
                C35645f0.m144276p(it, "it");
                return Boolean.TRUE;
            }
        };

        @NotNull
        /* renamed from: a */
        public final InterfaceC39210l<C36206f, Boolean> m148245a() {
            return f135692b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class C36316a {
        /* renamed from: a */
        public static void m148246a(@NotNull MemberScope memberScope, @NotNull C36206f name, @NotNull InterfaceC32981b location) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(location, "location");
            InterfaceC36326h.a.m148294b(memberScope, name, location);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: a */
    Collection<? extends InterfaceC35955s0> mo145591a(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);

    @NotNull
    /* renamed from: b */
    Set<C36206f> mo145592b();

    @NotNull
    /* renamed from: c */
    Collection<? extends InterfaceC35920o0> mo145593c(@NotNull C36206f c36206f, @NotNull InterfaceC32981b interfaceC32981b);

    @NotNull
    /* renamed from: d */
    Set<C36206f> mo145594d();

    @Nullable
    /* renamed from: f */
    Set<C36206f> mo145546f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class C36317b extends AbstractC36324f {

        /* renamed from: b */
        @NotNull
        public static final C36317b f135693b = new C36317b();

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: b */
        public Set<C36206f> mo145592b() {
            return C35424v1.m143436k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: d */
        public Set<C36206f> mo145594d() {
            return C35424v1.m143436k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: f */
        public Set<C36206f> mo145546f() {
            return C35424v1.m143436k();
        }
    }
}
