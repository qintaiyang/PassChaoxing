package kotlin;

import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35462k;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.7")
@InterfaceC35462k
@InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
/* renamed from: kotlin.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35694m<T, R> {
    public /* synthetic */ AbstractC35694m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    /* renamed from: a */
    public abstract Object mo144563a(T t11, @NotNull InterfaceC35446e<? super R> interfaceC35446e);

    @Nullable
    /* renamed from: b */
    public abstract <U, S> Object mo144564b(@NotNull C35686k<U, S> c35686k, U u11, @NotNull InterfaceC35446e<? super S> interfaceC35446e);

    public AbstractC35694m() {
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "'invoke' should not be called from DeepRecursiveScope. Use 'callRecursive' to do recursion in the heap instead of the call stack.", replaceWith = @InterfaceC36765z0(expression = "this.callRecursive(value)", imports = {}))
    @NotNull
    /* renamed from: c */
    public final Void m144565c(@NotNull C35686k<?, ?> c35686k, @Nullable Object obj) {
        C35645f0.m144276p(c35686k, "<this>");
        throw new UnsupportedOperationException("Should not be called from DeepRecursiveScope");
    }
}
