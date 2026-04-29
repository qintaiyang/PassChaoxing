package c40;

import b40.C2869b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3118a implements Map.Entry<String, String>, Cloneable {

    /* renamed from: a */
    public String f3703a;

    /* renamed from: b */
    public String f3704b;

    /* renamed from: c */
    public C3119b f3705c;

    public C3118a(String str, String str2) {
        this(str, str2, null);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3118a c3118a = (C3118a) obj;
            String str = this.f3703a;
            if (str == null ? c3118a.f3703a != null : !str.equals(c3118a.f3703a)) {
                return false;
            }
            String str2 = this.f3704b;
            String str3 = c3118a.f3704b;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public C3118a(String str, String str2, C3119b c3119b) {
        C2869b.m3202j(str);
        this.f3703a = str.trim();
        C2869b.m3200h(str);
        this.f3704b = str2;
        this.f3705c = c3119b;
    }

    @Override // java.util.Map.Entry
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f3703a;
    }

    @Override // java.util.Map.Entry
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return this.f3704b;
    }

    @Override // java.util.Map.Entry
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        int iM5136t;
        String strM5132n = this.f3705c.m5132n(this.f3703a);
        C3119b c3119b = this.f3705c;
        if (c3119b != null && (iM5136t = c3119b.m5136t(this.f3703a)) != -1) {
            this.f3705c.f3713c[iM5136t] = str;
        }
        this.f3704b = str;
        return strM5132n;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.f3703a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3704b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3118a clone() {
        try {
            return (C3118a) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: d */
    public void m5118d(String str) {
        int iM5136t;
        C2869b.m3202j(str);
        String strTrim = str.trim();
        C2869b.m3200h(strTrim);
        C3119b c3119b = this.f3705c;
        if (c3119b != null && (iM5136t = c3119b.m5136t(this.f3703a)) != -1) {
            this.f3705c.f3712b[iM5136t] = strTrim;
        }
        this.f3703a = strTrim;
    }
}
