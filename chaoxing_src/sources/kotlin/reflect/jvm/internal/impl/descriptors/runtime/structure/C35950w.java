package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33584w;
import h60.InterfaceC33585x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaRecordComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaRecordComponent.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaRecordComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35950w extends AbstractC35945r implements InterfaceC33584w {

    /* renamed from: a */
    @NotNull
    public final Object f134535a;

    @Override // h60.InterfaceC33584w
    /* renamed from: a */
    public boolean mo135886a() {
        return false;
    }

    public C35950w(@NotNull Object recordComponent) {
        C35645f0.m144276p(recordComponent, "recordComponent");
        this.f134535a = recordComponent;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35945r
    @NotNull
    /* renamed from: P */
    public Member mo145838P() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method methodM145811c = C35927a.f134497a.m145811c(this.f134535a);
        if (methodM145811c != null) {
            return methodM145811c;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // h60.InterfaceC33584w
    @NotNull
    public InterfaceC33585x getType() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> clsM145812d = C35927a.f134497a.m145812d(this.f134535a);
        if (clsM145812d != null) {
            return new C35939l(clsM145812d);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
