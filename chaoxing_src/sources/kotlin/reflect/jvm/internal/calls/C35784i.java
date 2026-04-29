package kotlin.reflect.jvm.internal.calls;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: kotlin.reflect.jvm.internal.calls.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35784i implements InterfaceC35778c {

    /* renamed from: a */
    @NotNull
    public static final C35784i f133940a = new C35784i();

    @Nullable
    /* renamed from: c */
    public Void m145110c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    public Type getReturnType() {
        Class TYPE = Void.TYPE;
        C35645f0.m144275o(TYPE, "TYPE");
        return TYPE;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    /* renamed from: a */
    public List<Type> mo145074a() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Member mo145075b() {
        return (Member) m145110c();
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @Nullable
    public Object call(@NotNull Object[] args) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35645f0.m144276p(args, "args");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("call/callBy are not supported for this declaration.");
        NBSRunnableInstrumentation.sufRunMethod(this);
        throw unsupportedOperationException;
    }
}
