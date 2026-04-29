package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36086m;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38944d;
import v60.InterfaceC40669g;
import v60.InterfaceC40675m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ntypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/TypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1#2:104\n1747#3,3:105\n*S KotlinDebug\n*F\n+ 1 typeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/TypeSignatureMappingKt\n*L\n55#1:105,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36126z {
    @NotNull
    /* renamed from: a */
    public static final <T> T m146692a(@NotNull InterfaceC36112l<T> interfaceC36112l, @NotNull T possiblyPrimitiveType, boolean z11) {
        C35645f0.m144276p(interfaceC36112l, "<this>");
        C35645f0.m144276p(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z11 ? interfaceC36112l.mo146647c(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    @Nullable
    /* renamed from: b */
    public static final <T> T m146693b(@NotNull InterfaceC36479h1 interfaceC36479h1, @NotNull InterfaceC40669g type, @NotNull InterfaceC36112l<T> typeFactory, @NotNull C36125y mode) {
        C35645f0.m144276p(interfaceC36479h1, "<this>");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(typeFactory, "typeFactory");
        C35645f0.m144276p(mode, "mode");
        InterfaceC40675m interfaceC40675mMo148170M = interfaceC36479h1.mo148170M(type);
        if (!interfaceC36479h1.mo148213o0(interfaceC40675mMo148170M)) {
            return null;
        }
        PrimitiveType primitiveTypeMo148155C0 = interfaceC36479h1.mo148155C0(interfaceC40675mMo148170M);
        if (primitiveTypeMo148155C0 != null) {
            return (T) m146692a(typeFactory, typeFactory.mo146648d(primitiveTypeMo148155C0), interfaceC36479h1.mo148208m(type) || C36086m.m146439c(interfaceC36479h1, type));
        }
        PrimitiveType primitiveTypeMo148214p = interfaceC36479h1.mo148214p(interfaceC40675mMo148170M);
        if (primitiveTypeMo148214p != null) {
            return typeFactory.mo146645a('[' + JvmPrimitiveType.get(primitiveTypeMo148214p).getDesc());
        }
        if (interfaceC36479h1.mo148207l0(interfaceC40675mMo148170M)) {
            C36204d c36204dMo148201i0 = interfaceC36479h1.mo148201i0(interfaceC40675mMo148170M);
            C36202b c36202bM145321n = c36204dMo148201i0 != null ? C35818c.f134143a.m145321n(c36204dMo148201i0) : null;
            if (c36202bM145321n != null) {
                if (!mode.m146685a()) {
                    List<C35818c.a> listM145316i = C35818c.f134143a.m145316i();
                    if (!(listM145316i instanceof Collection) || !listM145316i.isEmpty()) {
                        Iterator<T> it = listM145316i.iterator();
                        while (it.hasNext()) {
                            if (C35645f0.m144267g(((C35818c.a) it.next()).m145327d(), c36202bM145321n)) {
                                return null;
                            }
                        }
                    }
                }
                String strM158909f = C38944d.m158905b(c36202bM145321n).m158909f();
                C35645f0.m144275o(strM158909f, "byClassId(classId).internalName");
                return typeFactory.mo146650f(strM158909f);
            }
        }
        return null;
    }
}
