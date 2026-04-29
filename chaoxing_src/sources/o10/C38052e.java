package o10;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38052e {

    /* renamed from: a */
    public final List f140550a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C38052e) && C35645f0.m144267g(this.f140550a, ((C38052e) obj).f140550a);
    }

    public C38052e(List producerPeers) {
        C35645f0.m144276p(producerPeers, "producerPeers");
        this.f140550a = producerPeers;
    }

    /* renamed from: a */
    public final String m156742a() {
        StringBuffer stringBuffer = new StringBuffer("{\"producerPeers\":[");
        int i11 = 0;
        for (Object obj : this.f140550a) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            C38053f c38053f = (C38053f) obj;
            if (i11 == this.f140550a.size() - 1) {
                stringBuffer.append(c38053f.m156743a());
            } else {
                stringBuffer.append(c38053f.m156743a());
                stringBuffer.append(",");
            }
            i11 = i12;
        }
        stringBuffer.append("]}");
        String string = stringBuffer.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    public int hashCode() {
        return this.f140550a.hashCode();
    }

    public String toString() {
        return "ConsumerArray(producerPeers=" + this.f140550a + ")";
    }
}
