package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.calls.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35778c<M extends Member> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.calls.c$a */
    public static final class a {
        /* renamed from: a */
        public static <M extends Member> void m145089a(@NotNull InterfaceC35778c<? extends M> interfaceC35778c, @NotNull Object[] args) {
            C35645f0.m144276p(args, "args");
            if (C35780e.m145094a(interfaceC35778c) == args.length) {
                return;
            }
            throw new IllegalArgumentException("Callable expects " + C35780e.m145094a(interfaceC35778c) + " arguments, but " + args.length + " were provided.");
        }
    }

    @NotNull
    /* renamed from: a */
    List<Type> mo145074a();

    /* renamed from: b */
    M mo145075b();

    @Nullable
    Object call(@NotNull Object[] objArr);

    @NotNull
    Type getReturnType();
}
