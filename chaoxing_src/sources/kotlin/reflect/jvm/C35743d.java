package kotlin.reflect.jvm;

import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35332b1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.InterfaceC36579s;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKTypesJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypesJvm.kt\nkotlin/reflect/jvm/KTypesJvm\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n288#2,2:53\n*S KotlinDebug\n*F\n+ 1 KTypesJvm.kt\nkotlin/reflect/jvm/KTypesJvm\n*L\n44#1:53,2\n*E\n"})
@InterfaceC38925j(name = "KTypesJvm")
/* renamed from: kotlin.reflect.jvm.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35743d {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final InterfaceC35725d<?> m144906a(@NotNull InterfaceC35736g interfaceC35736g) {
        InterfaceC35854d interfaceC35854d;
        InterfaceC35725d<?> interfaceC35725dM144907b;
        C35645f0.m144276p(interfaceC35736g, "<this>");
        if (interfaceC35736g instanceof InterfaceC35725d) {
            return (InterfaceC35725d) interfaceC35736g;
        }
        if (!(interfaceC35736g instanceof InterfaceC36579s)) {
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + interfaceC35736g);
        }
        List<InterfaceC36578r> upperBounds = ((InterfaceC36579s) interfaceC35736g).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC36578r interfaceC36578r = (InterfaceC36578r) next;
            C35645f0.m144274n(interfaceC36578r, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC35860f interfaceC35860fMo486c = ((KTypeImpl) interfaceC36578r).m145055g().mo148013J0().mo486c();
            interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
            if (interfaceC35854d != null && interfaceC35854d.mo470h() != ClassKind.INTERFACE && interfaceC35854d.mo470h() != ClassKind.ANNOTATION_CLASS) {
                interfaceC35854d = next;
                break;
            }
        }
        InterfaceC36578r interfaceC36578r2 = (InterfaceC36578r) interfaceC35854d;
        if (interfaceC36578r2 == null) {
            interfaceC36578r2 = (InterfaceC36578r) C35411r0.m143210L2(upperBounds);
        }
        return (interfaceC36578r2 == null || (interfaceC35725dM144907b = m144907b(interfaceC36578r2)) == null) ? C35661n0.m144339d(Object.class) : interfaceC35725dM144907b;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC35725d<?> m144907b(@NotNull InterfaceC36578r interfaceC36578r) {
        InterfaceC35725d<?> interfaceC35725dM144906a;
        C35645f0.m144276p(interfaceC36578r, "<this>");
        InterfaceC35736g interfaceC35736gMo144524n = interfaceC36578r.mo144524n();
        if (interfaceC35736gMo144524n != null && (interfaceC35725dM144906a = m144906a(interfaceC35736gMo144524n)) != null) {
            return interfaceC35725dM144906a;
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + interfaceC36578r);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: c */
    public static /* synthetic */ void m144908c(InterfaceC36578r interfaceC36578r) {
    }
}
