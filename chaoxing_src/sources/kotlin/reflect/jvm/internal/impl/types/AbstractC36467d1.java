package kotlin.reflect.jvm.internal.impl.types;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36467d1 implements InterfaceC36437c1 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC36437c1)) {
            return false;
        }
        InterfaceC36437c1 interfaceC36437c1 = (InterfaceC36437c1) obj;
        return mo148663b() == interfaceC36437c1.mo148663b() && mo148664c() == interfaceC36437c1.mo148664c() && getType().equals(interfaceC36437c1.getType());
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = mo148664c().hashCode();
        if (C36482i1.m148938w(getType())) {
            return (iHashCode2 * 31) + 19;
        }
        int i11 = iHashCode2 * 31;
        if (mo148663b()) {
            iHashCode = 17;
        } else {
            iHashCode = getType().hashCode();
        }
        return i11 + iHashCode;
    }

    public String toString() {
        if (mo148663b()) {
            return "*";
        }
        if (mo148664c() == Variance.INVARIANT) {
            return getType().toString();
        }
        return mo148664c() + " " + getType();
    }
}
