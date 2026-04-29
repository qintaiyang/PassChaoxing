package o10;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38049b extends AbstractC38062o {

    /* renamed from: b */
    public final String f140545b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C38049b) && C35645f0.m144267g(this.f140545b, ((C38049b) obj).f140545b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38049b(String producerId) {
        super(producerId);
        C35645f0.m144276p(producerId, "producerId");
        this.f140545b = producerId;
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "closeProducer";
    }

    public int hashCode() {
        return this.f140545b.hashCode();
    }

    public String toString() {
        return "CloseProduce(producerId=" + this.f140545b + ")";
    }
}
