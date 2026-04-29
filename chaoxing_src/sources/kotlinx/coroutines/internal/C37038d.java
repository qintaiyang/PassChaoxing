package kotlinx.coroutines.internal;

import kotlin.jvm.internal.C35645f0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@IgnoreJRERequirement
/* renamed from: kotlinx.coroutines.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37038d extends AbstractC37052k {

    /* renamed from: a */
    @NotNull
    public static final C37038d f137190a = new C37038d();

    /* renamed from: b */
    @NotNull
    public static final a f137191b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.internal.d$a */
    public static final class a extends ClassValue<InterfaceC39210l<? super Throwable, ? extends Throwable>> {
        @Override // java.lang.ClassValue
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC39210l<Throwable, Throwable> computeValue(@Nullable Class<?> cls) {
            C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Throwable>");
            return ExceptionsConstructorKt.m152397b(cls);
        }
    }

    @Override // kotlinx.coroutines.internal.AbstractC37052k
    @NotNull
    /* renamed from: a */
    public InterfaceC39210l<Throwable, Throwable> mo152441a(@NotNull Class<? extends Throwable> cls) {
        return (InterfaceC39210l) f137191b.get(cls);
    }
}
