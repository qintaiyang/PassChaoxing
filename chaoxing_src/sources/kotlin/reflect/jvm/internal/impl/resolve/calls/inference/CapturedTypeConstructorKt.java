package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35340a0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.C36436c0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36497o;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCapturedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,153:1\n1549#2:154\n1620#2,3:155\n37#3,2:158\n*S KotlinDebug\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n*L\n125#1:154\n125#1:155,3\n127#1:158,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CapturedTypeConstructorKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$a */
    public static final class C36271a extends C36497o {

        /* renamed from: d */
        public final /* synthetic */ boolean f135634d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C36271a(AbstractC36473f1 abstractC36473f1, boolean z11) {
            super(abstractC36473f1);
            this.f135634d = z11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.C36497o, kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        /* renamed from: b */
        public boolean mo148010b() {
            return this.f135634d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.C36497o, kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
        @Nullable
        /* renamed from: e */
        public InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 key) {
            C35645f0.m144276p(key, "key");
            InterfaceC36437c1 interfaceC36437c1Mo146262e = super.mo146262e(key);
            if (interfaceC36437c1Mo146262e == null) {
                return null;
            }
            InterfaceC35860f interfaceC35860fMo486c = key.mo148013J0().mo486c();
            return CapturedTypeConstructorKt.m148005b(interfaceC36437c1Mo146262e, interfaceC35860fMo486c instanceof InterfaceC35967y0 ? (InterfaceC35967y0) interfaceC35860fMo486c : null);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC36473f1 m148009f(AbstractC36473f1 abstractC36473f1, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return m148008e(abstractC36473f1, z11);
    }

    /* renamed from: b */
    public static final InterfaceC36437c1 m148005b(final InterfaceC36437c1 interfaceC36437c1, InterfaceC35967y0 interfaceC35967y0) {
        if (interfaceC35967y0 == null || interfaceC36437c1.mo148664c() == Variance.INVARIANT) {
            return interfaceC36437c1;
        }
        if (interfaceC35967y0.mo145406l() != interfaceC36437c1.mo148664c()) {
            return new C36470e1(m148006c(interfaceC36437c1));
        }
        if (!interfaceC36437c1.mo148663b()) {
            return new C36470e1(interfaceC36437c1.getType());
        }
        InterfaceC36414m NO_LOCKS = LockBasedStorageManager.f135951e;
        C35645f0.m144275o(NO_LOCKS, "NO_LOCKS");
        return new C36470e1(new LazyWrappedType(NO_LOCKS, new InterfaceC39199a<AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$createCapturedIfNeeded$1
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36466d0 invoke() {
                AbstractC36466d0 type = interfaceC36437c1.getType();
                C35645f0.m144275o(type, "this@createCapturedIfNeeded.type");
                return type;
            }
        }));
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC36466d0 m148006c(@NotNull InterfaceC36437c1 typeProjection) {
        C35645f0.m144276p(typeProjection, "typeProjection");
        return new C36272a(typeProjection, null, false, null, 14, null);
    }

    /* renamed from: d */
    public static final boolean m148007d(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return abstractC36466d0.mo148013J0() instanceof InterfaceC36273b;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC36473f1 m148008e(@NotNull AbstractC36473f1 abstractC36473f1, boolean z11) {
        C35645f0.m144276p(abstractC36473f1, "<this>");
        if (!(abstractC36473f1 instanceof C36436c0)) {
            return new C36271a(abstractC36473f1, z11);
        }
        C36436c0 c36436c0 = (C36436c0) abstractC36473f1;
        InterfaceC35967y0[] interfaceC35967y0ArrM148750j = c36436c0.m148750j();
        List<Pair> listM141164NA = C35340a0.m141164NA(c36436c0.m148749i(), c36436c0.m148750j());
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM141164NA, 10));
        for (Pair pair : listM141164NA) {
            arrayList.add(m148005b((InterfaceC36437c1) pair.getFirst(), (InterfaceC35967y0) pair.getSecond()));
        }
        return new C36436c0(interfaceC35967y0ArrM148750j, (InterfaceC36437c1[]) arrayList.toArray(new InterfaceC36437c1[0]), z11);
    }
}
