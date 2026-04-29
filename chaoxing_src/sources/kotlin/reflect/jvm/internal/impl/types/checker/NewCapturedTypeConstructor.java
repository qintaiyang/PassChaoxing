package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.InterfaceC36273b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class NewCapturedTypeConstructor implements InterfaceC36273b {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36437c1 f136050a;

    /* renamed from: b */
    @Nullable
    public InterfaceC39199a<? extends List<? extends AbstractC36491l1>> f136051b;

    /* renamed from: c */
    @Nullable
    public final NewCapturedTypeConstructor f136052c;

    /* renamed from: d */
    @Nullable
    public final InterfaceC35967y0 f136053d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC35477f0 f136054e;

    public NewCapturedTypeConstructor(@NotNull InterfaceC36437c1 projection, @Nullable InterfaceC39199a<? extends List<? extends AbstractC36491l1>> interfaceC39199a, @Nullable NewCapturedTypeConstructor newCapturedTypeConstructor, @Nullable InterfaceC35967y0 interfaceC35967y0) {
        C35645f0.m144276p(projection, "projection");
        this.f136050a = projection;
        this.f136051b = interfaceC39199a;
        this.f136052c = newCapturedTypeConstructor;
        this.f136053d = interfaceC35967y0;
        this.f136054e = C35485h0.m143660b(LazyThreadSafetyMode.PUBLICATION, new InterfaceC39199a<List<? extends AbstractC36491l1>>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor$_supertypes$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final List<? extends AbstractC36491l1> invoke() {
                InterfaceC39199a interfaceC39199a2 = this.this$0.f136051b;
                if (interfaceC39199a2 != null) {
                    return (List) interfaceC39199a2.invoke();
                }
                return null;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @Nullable
    /* renamed from: c */
    public InterfaceC35860f mo486c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C35645f0.m144267g(NewCapturedTypeConstructor.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        NewCapturedTypeConstructor newCapturedTypeConstructor = (NewCapturedTypeConstructor) obj;
        NewCapturedTypeConstructor newCapturedTypeConstructor2 = this.f136052c;
        if (newCapturedTypeConstructor2 == null) {
            newCapturedTypeConstructor2 = this;
        }
        NewCapturedTypeConstructor newCapturedTypeConstructor3 = newCapturedTypeConstructor.f136052c;
        if (newCapturedTypeConstructor3 != null) {
            newCapturedTypeConstructor = newCapturedTypeConstructor3;
        }
        return newCapturedTypeConstructor2 == newCapturedTypeConstructor;
    }

    /* renamed from: g */
    public final List<AbstractC36491l1> m148756g() {
        return (List) this.f136054e.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.InterfaceC36273b
    @NotNull
    public InterfaceC36437c1 getProjection() {
        return this.f136050a;
    }

    /* renamed from: h */
    public final void m148757h(@NotNull final List<? extends AbstractC36491l1> supertypes) {
        C35645f0.m144276p(supertypes, "supertypes");
        this.f136051b = new InterfaceC39199a<List<? extends AbstractC36491l1>>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor$initializeSupertypes$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends AbstractC36491l1> invoke() {
                return supertypes;
            }
        };
    }

    public int hashCode() {
        NewCapturedTypeConstructor newCapturedTypeConstructor = this.f136052c;
        return newCapturedTypeConstructor != null ? newCapturedTypeConstructor.hashCode() : super.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public NewCapturedTypeConstructor mo145450a(@NotNull final AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC36437c1 interfaceC36437c1Mo148662a = getProjection().mo148662a(kotlinTypeRefiner);
        C35645f0.m144275o(interfaceC36437c1Mo148662a, "projection.refine(kotlinTypeRefiner)");
        InterfaceC39199a<List<? extends AbstractC36491l1>> interfaceC39199a = this.f136051b != null ? new InterfaceC39199a<List<? extends AbstractC36491l1>>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor$refine$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends AbstractC36491l1> invoke() {
                List<AbstractC36491l1> listMo145452i = this.this$0.mo145452i();
                AbstractC36448f abstractC36448f = kotlinTypeRefiner;
                ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo145452i, 10));
                Iterator<T> it = listMo145452i.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC36491l1) it.next()).mo148718T0(abstractC36448f));
                }
                return arrayList;
            }
        } : null;
        NewCapturedTypeConstructor newCapturedTypeConstructor = this.f136052c;
        if (newCapturedTypeConstructor == null) {
            newCapturedTypeConstructor = this;
        }
        return new NewCapturedTypeConstructor(interfaceC36437c1Mo148662a, interfaceC39199a, newCapturedTypeConstructor, this.f136053d);
    }

    @NotNull
    public String toString() {
        return "CapturedType(" + getProjection() + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public List<AbstractC36491l1> mo145452i() {
        List<AbstractC36491l1> listM148756g = m148756g();
        if (listM148756g == null) {
            return C35381h0.m142535J();
        }
        return listM148756g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        AbstractC36466d0 type = getProjection().getType();
        C35645f0.m144275o(type, "projection.type");
        return TypeUtilsKt.m149014i(type);
    }

    public /* synthetic */ NewCapturedTypeConstructor(InterfaceC36437c1 interfaceC36437c1, InterfaceC39199a interfaceC39199a, NewCapturedTypeConstructor newCapturedTypeConstructor, InterfaceC35967y0 interfaceC35967y0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36437c1, (i11 & 2) != 0 ? null : interfaceC39199a, (i11 & 4) != 0 ? null : newCapturedTypeConstructor, (i11 & 8) != 0 ? null : interfaceC35967y0);
    }

    public /* synthetic */ NewCapturedTypeConstructor(InterfaceC36437c1 interfaceC36437c1, List list, NewCapturedTypeConstructor newCapturedTypeConstructor, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36437c1, list, (i11 & 4) != 0 ? null : newCapturedTypeConstructor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewCapturedTypeConstructor(@NotNull InterfaceC36437c1 projection, @NotNull final List<? extends AbstractC36491l1> supertypes, @Nullable NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this(projection, new InterfaceC39199a<List<? extends AbstractC36491l1>>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends AbstractC36491l1> invoke() {
                return supertypes;
            }
        }, newCapturedTypeConstructor, null, 8, null);
        C35645f0.m144276p(projection, "projection");
        C35645f0.m144276p(supertypes, "supertypes");
    }
}
