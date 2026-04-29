package p901qx;

import java.util.Objects;
import p866px.C39148b;
import p866px.C39149c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C39345b {

    /* renamed from: a */
    public final C39148b f143062a;

    /* renamed from: b */
    public final C39148b f143063b;

    /* renamed from: c */
    public final C39149c f143064c;

    /* renamed from: a */
    public C39149c m160062a() {
        return this.f143064c;
    }

    /* renamed from: b */
    public C39148b m160063b() {
        return this.f143062a;
    }

    /* renamed from: c */
    public C39148b m160064c() {
        return this.f143063b;
    }

    /* renamed from: d */
    public boolean m160065d() {
        return this.f143063b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C39345b)) {
            return false;
        }
        C39345b c39345b = (C39345b) obj;
        return Objects.equals(this.f143062a, c39345b.f143062a) && Objects.equals(this.f143063b, c39345b.f143063b) && Objects.equals(this.f143064c, c39345b.f143064c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f143062a) ^ Objects.hashCode(this.f143063b)) ^ Objects.hashCode(this.f143064c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[ ");
        sb2.append(this.f143062a);
        sb2.append(" , ");
        sb2.append(this.f143063b);
        sb2.append(" : ");
        C39149c c39149c = this.f143064c;
        sb2.append(c39149c == null ? "null" : Integer.valueOf(c39149c.m159443c()));
        sb2.append(" ]");
        return sb2.toString();
    }

    public C39345b(C39148b c39148b, C39148b c39148b2, C39149c c39149c) {
        this.f143062a = c39148b;
        this.f143063b = c39148b2;
        this.f143064c = c39149c;
    }
}
