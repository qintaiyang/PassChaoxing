package kotlin.reflect.jvm.internal.impl.builtins;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35887g0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35894l;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35904v;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nsuspendFunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1549#2:66\n1620#2,3:67\n1#3:70\n*S KotlinDebug\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n*L\n54#1:66\n54#1:67,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35804i {

    /* renamed from: a */
    @NotNull
    public static final C35904v f134105a;

    static {
        C35894l c35894l = new C35894l(C40218h.f146504a.m163394i(), C35803h.f134003n);
        ClassKind classKind = ClassKind.INTERFACE;
        C36206f c36206fM147308g = C35803h.f134006q.m147308g();
        InterfaceC35957t0 interfaceC35957t0 = InterfaceC35957t0.f134543a;
        InterfaceC36414m interfaceC36414m = LockBasedStorageManager.f135951e;
        C35904v c35904v = new C35904v(c35894l, classKind, false, false, c36206fM147308g, interfaceC35957t0, interfaceC36414m);
        c35904v.m145701I0(Modality.ABSTRACT);
        c35904v.m145703K0(C35925r.f134479e);
        c35904v.m145702J0(C35378g0.m142517l(C35887g0.m145554N0(c35904v, InterfaceC35844e.f134204w0.m145396b(), false, Variance.IN_VARIANCE, C36206f.m147335h(ExifInterface.GPS_DIRECTION_TRUE), 0, interfaceC36414m)));
        c35904v.m145699G0();
        f134105a = c35904v;
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC36484j0 m145259a(@NotNull AbstractC36466d0 suspendFunType) {
        C35645f0.m144276p(suspendFunType, "suspendFunType");
        C35799f.m145148q(suspendFunType);
        AbstractC35802g abstractC35802gM149014i = TypeUtilsKt.m149014i(suspendFunType);
        InterfaceC35844e annotations = suspendFunType.getAnnotations();
        AbstractC36466d0 abstractC36466d0M145141j = C35799f.m145141j(suspendFunType);
        List<AbstractC36466d0> listM145136e = C35799f.m145136e(suspendFunType);
        List<InterfaceC36437c1> listM145143l = C35799f.m145143l(suspendFunType);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM145143l, 10));
        Iterator<T> it = listM145143l.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC36437c1) it.next()).getType());
        }
        C36520w0 c36520w0M149062h = C36520w0.f136148b.m149062h();
        InterfaceC36526z0 interfaceC36526z0Mo477q = f134105a.mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "FAKE_CONTINUATION_CLASS_DESCRIPTOR.typeConstructor");
        List listM143202J4 = C35411r0.m143202J4(arrayList, KotlinTypeFactory.m148650l(c36520w0M149062h, interfaceC36526z0Mo477q, C35378g0.m142517l(TypeUtilsKt.m149006a(C35799f.m145142k(suspendFunType))), false, null, 16, null));
        AbstractC36484j0 abstractC36484j0M145206I = TypeUtilsKt.m149014i(suspendFunType).m145206I();
        C35645f0.m144275o(abstractC36484j0M145206I, "suspendFunType.builtIns.nullableAnyType");
        return C35799f.m145133b(abstractC35802gM149014i, annotations, abstractC36466d0M145141j, listM145136e, listM143202J4, null, abstractC36484j0M145206I, (128 & 128) != 0 ? false : false).mo146400Q0(suspendFunType.mo146399K0());
    }
}
