package junit.framework;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35212b {

    /* renamed from: f */
    public static final String f133044f = "...";

    /* renamed from: g */
    public static final String f133045g = "]";

    /* renamed from: h */
    public static final String f133046h = "[";

    /* renamed from: a */
    public int f133047a;

    /* renamed from: b */
    public String f133048b;

    /* renamed from: c */
    public String f133049c;

    /* renamed from: d */
    public int f133050d;

    /* renamed from: e */
    public int f133051e;

    /* renamed from: f */
    public final void m140087f() {
        this.f133050d = 0;
        int iMin = Math.min(this.f133048b.length(), this.f133049c.length());
        while (true) {
            int i11 = this.f133050d;
            if (i11 >= iMin || this.f133048b.charAt(i11) != this.f133049c.charAt(this.f133050d)) {
                return;
            } else {
                this.f133050d++;
            }
        }
    }

    /* renamed from: a */
    public final boolean m140082a() {
        return this.f133048b.equals(this.f133049c);
    }

    /* renamed from: b */
    public String m140083b(String str) {
        if (this.f133048b == null || this.f133049c == null || m140082a()) {
            return C35211a.m140055L(str, this.f133048b, this.f133049c);
        }
        m140087f();
        m140088g();
        return C35211a.m140055L(str, m140084c(this.f133048b), m140084c(this.f133049c));
    }

    /* renamed from: c */
    public final String m140084c(String str) {
        String str2 = "[" + str.substring(this.f133050d, (str.length() - this.f133051e) + 1) + "]";
        if (this.f133050d > 0) {
            str2 = m140085d() + str2;
        }
        if (this.f133051e <= 0) {
            return str2;
        }
        return str2 + m140086e();
    }

    /* renamed from: d */
    public final String m140085d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f133050d > this.f133047a ? f133044f : "");
        sb2.append(this.f133048b.substring(Math.max(0, this.f133050d - this.f133047a), this.f133050d));
        return sb2.toString();
    }

    /* renamed from: e */
    public final String m140086e() {
        int iMin = Math.min((this.f133048b.length() - this.f133051e) + 1 + this.f133047a, this.f133048b.length());
        StringBuilder sb2 = new StringBuilder();
        String str = this.f133048b;
        sb2.append(str.substring((str.length() - this.f133051e) + 1, iMin));
        sb2.append((this.f133048b.length() - this.f133051e) + 1 < this.f133048b.length() - this.f133047a ? f133044f : "");
        return sb2.toString();
    }

    /* renamed from: g */
    public final void m140088g() {
        int length = this.f133048b.length() - 1;
        int length2 = this.f133049c.length() - 1;
        while (true) {
            int i11 = this.f133050d;
            if (length2 < i11 || length < i11 || this.f133048b.charAt(length) != this.f133049c.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        this.f133051e = this.f133048b.length() - length;
    }

    public C35212b(int i11, String str, String str2) {
        this.f133047a = i11;
        this.f133048b = str;
        this.f133049c = str2;
    }
}
