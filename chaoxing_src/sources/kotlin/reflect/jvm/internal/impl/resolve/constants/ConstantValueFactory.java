package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConstantValueFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstantValueFactory.kt\norg/jetbrains/kotlin/resolve/constants/ConstantValueFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1603#2,9:104\n1855#2:113\n1856#2:115\n1612#2:116\n1#3:114\n*S KotlinDebug\n*F\n+ 1 ConstantValueFactory.kt\norg/jetbrains/kotlin/resolve/constants/ConstantValueFactory\n*L\n64#1:104,9\n64#1:113\n64#1:115\n64#1:116\n64#1:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ConstantValueFactory {

    /* renamed from: a */
    @NotNull
    public static final ConstantValueFactory f135641a = new ConstantValueFactory();

    /* renamed from: d */
    public static /* synthetic */ AbstractC36283g m148021d(ConstantValueFactory constantValueFactory, Object obj, InterfaceC35855d0 interfaceC35855d0, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            interfaceC35855d0 = null;
        }
        return constantValueFactory.m148024c(obj, interfaceC35855d0);
    }

    /* renamed from: a */
    public final C36278b m148022a(List<?> list, InterfaceC35855d0 interfaceC35855d0, final PrimitiveType primitiveType) {
        List listM143288a6 = C35411r0.m143288a6(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM143288a6.iterator();
        while (it.hasNext()) {
            AbstractC36283g abstractC36283gM148021d = m148021d(this, it.next(), null, 2, null);
            if (abstractC36283gM148021d != null) {
                arrayList.add(abstractC36283gM148021d);
            }
        }
        if (interfaceC35855d0 == null) {
            return new C36278b(arrayList, new InterfaceC39210l<InterfaceC35855d0, AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory$createArrayValue$1
                {
                    super(1);
                }

                @Override // q50.InterfaceC39210l
                @NotNull
                public final AbstractC36466d0 invoke(@NotNull InterfaceC35855d0 it2) {
                    C35645f0.m144276p(it2, "it");
                    AbstractC36484j0 abstractC36484j0M145211O = it2.mo145426s().m145211O(primitiveType);
                    C35645f0.m144275o(abstractC36484j0M145211O, "it.builtIns.getPrimitive…KotlinType(componentType)");
                    return abstractC36484j0M145211O;
                }
            });
        }
        AbstractC36484j0 abstractC36484j0M145211O = interfaceC35855d0.mo145426s().m145211O(primitiveType);
        C35645f0.m144275o(abstractC36484j0M145211O, "module.builtIns.getPrimi…KotlinType(componentType)");
        return new TypedArrayValue(arrayList, abstractC36484j0M145211O);
    }

    @NotNull
    /* renamed from: b */
    public final C36278b m148023b(@NotNull List<? extends AbstractC36283g<?>> value, @NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(type, "type");
        return new TypedArrayValue(value, type);
    }

    @Nullable
    /* renamed from: c */
    public final AbstractC36283g<?> m148024c(@Nullable Object obj, @Nullable InterfaceC35855d0 interfaceC35855d0) {
        if (obj instanceof Byte) {
            return new C36280d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C36295s(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C36288l(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C36292p(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C36281e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new C36287k(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C36284h(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C36279c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new C36296t((String) obj);
        }
        if (obj instanceof byte[]) {
            return m148022a(C35340a0.m141221Oy((byte[]) obj), interfaceC35855d0, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            return m148022a(C35340a0.m141447Vy((short[]) obj), interfaceC35855d0, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            return m148022a(C35340a0.m141349Sy((int[]) obj), interfaceC35855d0, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            return m148022a(C35340a0.m141381Ty((long[]) obj), interfaceC35855d0, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            return m148022a(C35340a0.m141253Py((char[]) obj), interfaceC35855d0, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            return m148022a(C35340a0.m141317Ry((float[]) obj), interfaceC35855d0, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            return m148022a(C35340a0.m141285Qy((double[]) obj), interfaceC35855d0, PrimitiveType.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return m148022a(C35340a0.m141480Wy((boolean[]) obj), interfaceC35855d0, PrimitiveType.BOOLEAN);
        }
        if (obj == null) {
            return new C36293q();
        }
        return null;
    }
}
