package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nClassifierBasedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassifierBasedTypeConstructor.kt\norg/jetbrains/kotlin/types/ClassifierBasedTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC36486k implements InterfaceC36526z0 {

    /* renamed from: a */
    public int f136105a;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: c */
    public abstract InterfaceC35860f mo486c();

    /* renamed from: g */
    public abstract boolean mo145525g(@NotNull InterfaceC35860f interfaceC35860f);

    /* renamed from: e */
    public final boolean m148942e(@NotNull InterfaceC35860f first, @NotNull InterfaceC35860f second) {
        C35645f0.m144276p(first, "first");
        C35645f0.m144276p(second, "second");
        if (!C35645f0.m144267g(first.getName(), second.getName())) {
            return false;
        }
        InterfaceC35911k interfaceC35911kMo468b = first.mo468b();
        for (InterfaceC35911k interfaceC35911kMo468b2 = second.mo468b(); interfaceC35911kMo468b != null && interfaceC35911kMo468b2 != null; interfaceC35911kMo468b2 = interfaceC35911kMo468b2.mo468b()) {
            if (interfaceC35911kMo468b instanceof InterfaceC35855d0) {
                return interfaceC35911kMo468b2 instanceof InterfaceC35855d0;
            }
            if (interfaceC35911kMo468b2 instanceof InterfaceC35855d0) {
                return false;
            }
            if (interfaceC35911kMo468b instanceof InterfaceC35864g0) {
                return (interfaceC35911kMo468b2 instanceof InterfaceC35864g0) && C35645f0.m144267g(((InterfaceC35864g0) interfaceC35911kMo468b).mo145436d(), ((InterfaceC35864g0) interfaceC35911kMo468b2).mo145436d());
            }
            if ((interfaceC35911kMo468b2 instanceof InterfaceC35864g0) || !C35645f0.m144267g(interfaceC35911kMo468b.getName(), interfaceC35911kMo468b2.getName())) {
                return false;
            }
            interfaceC35911kMo468b = interfaceC35911kMo468b.mo468b();
        }
        return true;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC36526z0) || obj.hashCode() != hashCode()) {
            return false;
        }
        InterfaceC36526z0 interfaceC36526z0 = (InterfaceC36526z0) obj;
        if (interfaceC36526z0.getParameters().size() != getParameters().size()) {
            return false;
        }
        InterfaceC35860f interfaceC35860fMo486c = mo486c();
        InterfaceC35860f interfaceC35860fMo486c2 = interfaceC36526z0.mo486c();
        if (interfaceC35860fMo486c2 != null && m148943f(interfaceC35860fMo486c) && m148943f(interfaceC35860fMo486c2)) {
            return mo145525g(interfaceC35860fMo486c2);
        }
        return false;
    }

    public int hashCode() {
        int i11 = this.f136105a;
        if (i11 != 0) {
            return i11;
        }
        InterfaceC35860f interfaceC35860fMo486c = mo486c();
        int iHashCode = m148943f(interfaceC35860fMo486c) ? C36302d.m148094m(interfaceC35860fMo486c).hashCode() : System.identityHashCode(this);
        this.f136105a = iHashCode;
        return iHashCode;
    }

    /* renamed from: f */
    public final boolean m148943f(InterfaceC35860f interfaceC35860f) {
        if (!C40218h.m163387m(interfaceC35860f) && !C36302d.m148073E(interfaceC35860f)) {
            return true;
        }
        return false;
    }
}
