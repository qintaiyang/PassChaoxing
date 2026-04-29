package p901qx;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C39346c {

    /* renamed from: a */
    public final List<C39345b> f143065a;

    /* renamed from: b */
    public final int f143066b;

    /* renamed from: a */
    public List<C39345b> m160066a() {
        return this.f143065a;
    }

    /* renamed from: b */
    public int m160067b() {
        return this.f143066b;
    }

    /* renamed from: c */
    public boolean m160068c(List<C39345b> list) {
        return this.f143065a.equals(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C39346c) {
            return this.f143065a.equals(((C39346c) obj).f143065a);
        }
        return false;
    }

    public int hashCode() {
        return this.f143065a.hashCode();
    }

    public String toString() {
        return "{ " + this.f143065a + " }";
    }

    public C39346c(List<C39345b> list, int i11) {
        this.f143065a = new ArrayList(list);
        this.f143066b = i11;
    }
}
