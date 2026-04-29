package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/IndexedParametersSubstitution\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,207:1\n37#2,2:208\n*S KotlinDebug\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/IndexedParametersSubstitution\n*L\n127#1:208,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36436c0 extends AbstractC36473f1 {

    /* renamed from: c */
    @NotNull
    public final InterfaceC35967y0[] f136046c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36437c1[] f136047d;

    /* renamed from: e */
    public final boolean f136048e;

    public /* synthetic */ C36436c0(InterfaceC35967y0[] interfaceC35967y0Arr, InterfaceC36437c1[] interfaceC36437c1Arr, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35967y0Arr, interfaceC36437c1Arr, (i11 & 4) != 0 ? false : z11);
    }

    public C36436c0(@NotNull InterfaceC35967y0[] parameters, @NotNull InterfaceC36437c1[] arguments, boolean z11) {
        C35645f0.m144276p(parameters, "parameters");
        C35645f0.m144276p(arguments, "arguments");
        this.f136046c = parameters;
        this.f136047d = arguments;
        this.f136048e = z11;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: b */
    public boolean mo148010b() {
        return this.f136048e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @Nullable
    /* renamed from: e */
    public InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 key) {
        C35645f0.m144276p(key, "key");
        InterfaceC35860f interfaceC35860fMo486c = key.mo148013J0().mo486c();
        InterfaceC35967y0 interfaceC35967y0 = interfaceC35860fMo486c instanceof InterfaceC35967y0 ? (InterfaceC35967y0) interfaceC35860fMo486c : null;
        if (interfaceC35967y0 == null) {
            return null;
        }
        int index = interfaceC35967y0.getIndex();
        InterfaceC35967y0[] interfaceC35967y0Arr = this.f136046c;
        if (index >= interfaceC35967y0Arr.length || !C35645f0.m144267g(interfaceC35967y0Arr[index].mo477q(), interfaceC35967y0.mo477q())) {
            return null;
        }
        return this.f136047d[index];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: f */
    public boolean mo146263f() {
        return this.f136047d.length == 0;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC36437c1[] m148749i() {
        return this.f136047d;
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC35967y0[] m148750j() {
        return this.f136046c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36436c0(@NotNull List<? extends InterfaceC35967y0> parameters, @NotNull List<? extends InterfaceC36437c1> argumentsList) {
        this((InterfaceC35967y0[]) parameters.toArray(new InterfaceC35967y0[0]), (InterfaceC36437c1[]) argumentsList.toArray(new InterfaceC36437c1[0]), false, 4, null);
        C35645f0.m144276p(parameters, "parameters");
        C35645f0.m144276p(argumentsList, "argumentsList");
    }
}
