package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUnsignedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnsignedType.kt\norg/jetbrains/kotlin/builtins/UnsignedTypes\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n11335#2:123\n11670#2,3:124\n11335#2:127\n11670#2,3:128\n11670#2,3:131\n*S KotlinDebug\n*F\n+ 1 UnsignedType.kt\norg/jetbrains/kotlin/builtins/UnsignedTypes\n*L\n36#1:123\n36#1:124,3\n37#1:127\n37#1:128,3\n47#1:131,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35805j {

    /* renamed from: a */
    @NotNull
    public static final C35805j f134106a = new C35805j();

    /* renamed from: b */
    @NotNull
    public static final Set<C36206f> f134107b;

    /* renamed from: c */
    @NotNull
    public static final Set<C36206f> f134108c;

    /* renamed from: d */
    @NotNull
    public static final HashMap<C36202b, C36202b> f134109d;

    /* renamed from: e */
    @NotNull
    public static final HashMap<C36202b, C36202b> f134110e;

    /* renamed from: f */
    @NotNull
    public static final HashMap<UnsignedArrayType, C36206f> f134111f;

    /* renamed from: g */
    @NotNull
    public static final Set<C36206f> f134112g;

    static {
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList.add(unsignedType.getTypeName());
        }
        f134107b = C35411r0.m143313f6(arrayList);
        UnsignedArrayType[] unsignedArrayTypeArrValues = UnsignedArrayType.values();
        ArrayList arrayList2 = new ArrayList(unsignedArrayTypeArrValues.length);
        for (UnsignedArrayType unsignedArrayType : unsignedArrayTypeArrValues) {
            arrayList2.add(unsignedArrayType.getTypeName());
        }
        f134108c = C35411r0.m143313f6(arrayList2);
        f134109d = new HashMap<>();
        f134110e = new HashMap<>();
        f134111f = C35391k1.m142621M(C35632j1.m144207a(UnsignedArrayType.UBYTEARRAY, C36206f.m147335h("ubyteArrayOf")), C35632j1.m144207a(UnsignedArrayType.USHORTARRAY, C36206f.m147335h("ushortArrayOf")), C35632j1.m144207a(UnsignedArrayType.UINTARRAY, C36206f.m147335h("uintArrayOf")), C35632j1.m144207a(UnsignedArrayType.ULONGARRAY, C36206f.m147335h("ulongArrayOf")));
        UnsignedType[] unsignedTypeArrValues2 = UnsignedType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType unsignedType2 : unsignedTypeArrValues2) {
            linkedHashSet.add(unsignedType2.getArrayClassId().m147298j());
        }
        f134112g = linkedHashSet;
        for (UnsignedType unsignedType3 : UnsignedType.values()) {
            f134109d.put(unsignedType3.getArrayClassId(), unsignedType3.getClassId());
            f134110e.put(unsignedType3.getClassId(), unsignedType3.getArrayClassId());
        }
    }

    @InterfaceC38930o
    /* renamed from: d */
    public static final boolean m145260d(@NotNull AbstractC36466d0 type) {
        InterfaceC35860f interfaceC35860fMo486c;
        C35645f0.m144276p(type, "type");
        if (C36482i1.m148938w(type) || (interfaceC35860fMo486c = type.mo148013J0().mo486c()) == null) {
            return false;
        }
        return f134106a.m145263c(interfaceC35860fMo486c);
    }

    @Nullable
    /* renamed from: a */
    public final C36202b m145261a(@NotNull C36202b arrayClassId) {
        C35645f0.m144276p(arrayClassId, "arrayClassId");
        return f134109d.get(arrayClassId);
    }

    /* renamed from: b */
    public final boolean m145262b(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return f134112g.contains(name);
    }

    /* renamed from: c */
    public final boolean m145263c(@NotNull InterfaceC35911k descriptor) {
        C35645f0.m144276p(descriptor, "descriptor");
        InterfaceC35911k interfaceC35911kMo468b = descriptor.mo468b();
        return (interfaceC35911kMo468b instanceof InterfaceC35864g0) && C35645f0.m144267g(((InterfaceC35864g0) interfaceC35911kMo468b).mo145436d(), C35803h.f134011v) && f134107b.contains(descriptor.getName());
    }
}
