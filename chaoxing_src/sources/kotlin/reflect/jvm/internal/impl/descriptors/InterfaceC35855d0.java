package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35855d0 extends InterfaceC35911k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.d0$a */
    public static final class a {
        @Nullable
        /* renamed from: b */
        public static InterfaceC35911k m145428b(@NotNull InterfaceC35855d0 interfaceC35855d0) {
            return null;
        }

        @Nullable
        /* renamed from: a */
        public static <R, D> R m145427a(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull InterfaceC35915m<R, D> visitor, D d11) {
            C35645f0.m144276p(visitor, "visitor");
            return visitor.mo145580m(interfaceC35855d0, d11);
        }
    }

    /* renamed from: D */
    boolean mo145421D(@NotNull InterfaceC35855d0 interfaceC35855d0);

    @NotNull
    /* renamed from: O */
    InterfaceC35912k0 mo145422O(@NotNull C36203c c36203c);

    @NotNull
    /* renamed from: R */
    List<InterfaceC35855d0> mo145423R();

    @Nullable
    /* renamed from: V */
    <T> T mo145424V(@NotNull C35852c0<T> c35852c0);

    @NotNull
    /* renamed from: n */
    Collection<C36203c> mo145425n(@NotNull C36203c c36203c, @NotNull InterfaceC39210l<? super C36206f, Boolean> interfaceC39210l);

    @NotNull
    /* renamed from: s */
    AbstractC35802g mo145426s();
}
