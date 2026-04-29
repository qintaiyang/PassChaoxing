package com.xiaomi.push;

import com.xiaomi.push.service.C32156aj;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gs */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32049gs implements InterfaceC32074hq<C32049gs, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f123261a;

    /* renamed from: a */
    public long f123262a;

    /* renamed from: a */
    public String f123263a;

    /* renamed from: a */
    private BitSet f123264a;

    /* renamed from: a */
    public Map<String, String> f123265a;

    /* renamed from: a */
    public boolean f123266a;

    /* renamed from: b */
    public int f123267b;

    /* renamed from: b */
    public String f123268b;

    /* renamed from: b */
    public Map<String, String> f123269b;

    /* renamed from: c */
    public int f123270c;

    /* renamed from: c */
    public String f123271c;

    /* renamed from: c */
    public Map<String, String> f123272c;

    /* renamed from: d */
    public String f123273d;

    /* renamed from: e */
    public String f123274e;

    /* renamed from: a */
    private static final C32090if f123248a = new C32090if("PushMetaInfo");

    /* renamed from: a */
    private static final C32081hx f123247a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123249b = new C32081hx("", (byte) 10, 2);

    /* renamed from: c */
    private static final C32081hx f123250c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123251d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123252e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123253f = new C32081hx("", (byte) 8, 6);

    /* renamed from: g */
    private static final C32081hx f123254g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f123255h = new C32081hx("", (byte) 8, 8);

    /* renamed from: i */
    private static final C32081hx f123256i = new C32081hx("", (byte) 8, 9);

    /* renamed from: j */
    private static final C32081hx f123257j = new C32081hx("", (byte) 13, 10);

    /* renamed from: k */
    private static final C32081hx f123258k = new C32081hx("", (byte) 13, 11);

    /* renamed from: l */
    private static final C32081hx f123259l = new C32081hx("", (byte) 2, 12);

    /* renamed from: m */
    private static final C32081hx f123260m = new C32081hx("", (byte) 13, 13);

    public C32049gs() {
        this.f123264a = new BitSet(5);
        this.f123266a = false;
    }

    /* renamed from: a */
    public C32049gs m129973a() {
        return new C32049gs(this);
    }

    /* renamed from: b */
    public boolean m129991b() {
        return this.f123264a.get(0);
    }

    /* renamed from: c */
    public boolean m129997c() {
        return this.f123268b != null;
    }

    /* renamed from: d */
    public boolean m130001d() {
        return this.f123271c != null;
    }

    /* renamed from: e */
    public boolean m130003e() {
        return this.f123273d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32049gs)) {
            return m129983a((C32049gs) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m129977a() {
        return this.f123263a;
    }

    /* renamed from: b */
    public String m129987b() {
        return this.f123268b;
    }

    /* renamed from: c */
    public String m129995c() {
        return this.f123271c;
    }

    /* renamed from: d */
    public String m129999d() {
        return this.f123273d;
    }

    /* renamed from: e */
    public void m130002e(boolean z11) {
        this.f123264a.set(4, z11);
    }

    /* renamed from: f */
    public boolean m130004f() {
        return this.f123264a.get(1);
    }

    /* renamed from: g */
    public boolean m130005g() {
        return this.f123274e != null;
    }

    /* renamed from: h */
    public boolean m130006h() {
        return this.f123264a.get(2);
    }

    /* renamed from: i */
    public boolean m130007i() {
        return this.f123264a.get(3);
    }

    /* renamed from: j */
    public boolean m130008j() {
        return this.f123265a != null;
    }

    /* renamed from: k */
    public boolean m130009k() {
        return this.f123269b != null;
    }

    /* renamed from: l */
    public boolean m130010l() {
        return this.f123266a;
    }

    /* renamed from: m */
    public boolean m130011m() {
        return this.f123264a.get(4);
    }

    /* renamed from: n */
    public boolean m130012n() {
        return this.f123272c != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PushMetaInfo(");
        sb2.append("id:");
        String str = this.f123263a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(C32156aj.m130824a(str));
        }
        sb2.append(", ");
        sb2.append("messageTs:");
        sb2.append(this.f123262a);
        if (m129997c()) {
            sb2.append(", ");
            sb2.append("topic:");
            String str2 = this.f123268b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        if (m130001d()) {
            sb2.append(", ");
            sb2.append("title:");
            String str3 = this.f123271c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m130003e()) {
            sb2.append(", ");
            sb2.append("description:");
            String str4 = this.f123273d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130004f()) {
            sb2.append(", ");
            sb2.append("notifyType:");
            sb2.append(this.f123261a);
        }
        if (m130005g()) {
            sb2.append(", ");
            sb2.append("url:");
            String str5 = this.f123274e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130006h()) {
            sb2.append(", ");
            sb2.append("passThrough:");
            sb2.append(this.f123267b);
        }
        if (m130007i()) {
            sb2.append(", ");
            sb2.append("notifyId:");
            sb2.append(this.f123270c);
        }
        if (m130008j()) {
            sb2.append(", ");
            sb2.append("extra:");
            Map<String, String> map = this.f123265a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        }
        if (m130009k()) {
            sb2.append(", ");
            sb2.append("internal:");
            Map<String, String> map2 = this.f123269b;
            if (map2 == null) {
                sb2.append("null");
            } else {
                sb2.append(map2);
            }
        }
        if (m130011m()) {
            sb2.append(", ");
            sb2.append("ignoreRegInfo:");
            sb2.append(this.f123266a);
        }
        if (m130012n()) {
            sb2.append(", ");
            sb2.append("apsProperFields:");
            Map<String, String> map3 = this.f123272c;
            if (map3 == null) {
                sb2.append("null");
            } else {
                sb2.append(map3);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public C32049gs m129975a(String str) {
        this.f123263a = str;
        return this;
    }

    /* renamed from: b */
    public C32049gs m129986b(String str) {
        this.f123268b = str;
        return this;
    }

    /* renamed from: c */
    public C32049gs m129994c(String str) {
        this.f123271c = str;
        return this;
    }

    /* renamed from: d */
    public C32049gs m129998d(String str) {
        this.f123273d = str;
        return this;
    }

    public C32049gs(C32049gs c32049gs) {
        BitSet bitSet = new BitSet(5);
        this.f123264a = bitSet;
        bitSet.clear();
        this.f123264a.or(c32049gs.f123264a);
        if (c32049gs.m129982a()) {
            this.f123263a = c32049gs.f123263a;
        }
        this.f123262a = c32049gs.f123262a;
        if (c32049gs.m129997c()) {
            this.f123268b = c32049gs.f123268b;
        }
        if (c32049gs.m130001d()) {
            this.f123271c = c32049gs.f123271c;
        }
        if (c32049gs.m130003e()) {
            this.f123273d = c32049gs.f123273d;
        }
        this.f123261a = c32049gs.f123261a;
        if (c32049gs.m130005g()) {
            this.f123274e = c32049gs.f123274e;
        }
        this.f123267b = c32049gs.f123267b;
        this.f123270c = c32049gs.f123270c;
        if (c32049gs.m130008j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : c32049gs.f123265a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f123265a = map;
        }
        if (c32049gs.m130009k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : c32049gs.f123269b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f123269b = map2;
        }
        this.f123266a = c32049gs.f123266a;
        if (c32049gs.m130012n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : c32049gs.f123272c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f123272c = map3;
        }
    }

    /* renamed from: a */
    public boolean m129982a() {
        return this.f123263a != null;
    }

    /* renamed from: b */
    public void m129990b(boolean z11) {
        this.f123264a.set(1, z11);
    }

    /* renamed from: c */
    public void m129996c(boolean z11) {
        this.f123264a.set(2, z11);
    }

    /* renamed from: d */
    public void m130000d(boolean z11) {
        this.f123264a.set(3, z11);
    }

    /* renamed from: a */
    public long m129972a() {
        return this.f123262a;
    }

    /* renamed from: b */
    public int m129984b() {
        return this.f123267b;
    }

    /* renamed from: c */
    public int m129992c() {
        return this.f123270c;
    }

    /* renamed from: a */
    public void m129981a(boolean z11) {
        this.f123264a.set(0, z11);
    }

    /* renamed from: b */
    public C32049gs m129985b(int i11) {
        this.f123267b = i11;
        m129996c(true);
        return this;
    }

    /* renamed from: c */
    public C32049gs m129993c(int i11) {
        this.f123270c = i11;
        m130000d(true);
        return this;
    }

    /* renamed from: a */
    public int m129970a() {
        return this.f123261a;
    }

    /* renamed from: a */
    public C32049gs m129974a(int i11) {
        this.f123261a = i11;
        m129990b(true);
        return this;
    }

    /* renamed from: b */
    public void m129989b(String str, String str2) {
        if (this.f123269b == null) {
            this.f123269b = new HashMap();
        }
        this.f123269b.put(str, str2);
    }

    /* renamed from: a */
    public void m129980a(String str, String str2) {
        if (this.f123265a == null) {
            this.f123265a = new HashMap();
        }
        this.f123265a.put(str, str2);
    }

    /* renamed from: b */
    public Map<String, String> m129988b() {
        return this.f123269b;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129979a();
        abstractC32085ia.mo130491a(f123248a);
        if (this.f123263a != null) {
            abstractC32085ia.mo130488a(f123247a);
            abstractC32085ia.mo130492a(this.f123263a);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130488a(f123249b);
        abstractC32085ia.mo130487a(this.f123262a);
        abstractC32085ia.mo130497b();
        if (this.f123268b != null && m129997c()) {
            abstractC32085ia.mo130488a(f123250c);
            abstractC32085ia.mo130492a(this.f123268b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123271c != null && m130001d()) {
            abstractC32085ia.mo130488a(f123251d);
            abstractC32085ia.mo130492a(this.f123271c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123273d != null && m130003e()) {
            abstractC32085ia.mo130488a(f123252e);
            abstractC32085ia.mo130492a(this.f123273d);
            abstractC32085ia.mo130497b();
        }
        if (m130004f()) {
            abstractC32085ia.mo130488a(f123253f);
            abstractC32085ia.mo130486a(this.f123261a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123274e != null && m130005g()) {
            abstractC32085ia.mo130488a(f123254g);
            abstractC32085ia.mo130492a(this.f123274e);
            abstractC32085ia.mo130497b();
        }
        if (m130006h()) {
            abstractC32085ia.mo130488a(f123255h);
            abstractC32085ia.mo130486a(this.f123267b);
            abstractC32085ia.mo130497b();
        }
        if (m130007i()) {
            abstractC32085ia.mo130488a(f123256i);
            abstractC32085ia.mo130486a(this.f123270c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123265a != null && m130008j()) {
            abstractC32085ia.mo130488a(f123257j);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123265a.size()));
            for (Map.Entry<String, String> entry : this.f123265a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (this.f123269b != null && m130009k()) {
            abstractC32085ia.mo130488a(f123258k);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123269b.size()));
            for (Map.Entry<String, String> entry2 : this.f123269b.entrySet()) {
                abstractC32085ia.mo130492a(entry2.getKey());
                abstractC32085ia.mo130492a(entry2.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (m130011m()) {
            abstractC32085ia.mo130488a(f123259l);
            abstractC32085ia.mo130495a(this.f123266a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123272c != null && m130012n()) {
            abstractC32085ia.mo130488a(f123260m);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123272c.size()));
            for (Map.Entry<String, String> entry3 : this.f123272c.entrySet()) {
                abstractC32085ia.mo130492a(entry3.getKey());
                abstractC32085ia.mo130492a(entry3.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public Map<String, String> m129978a() {
        return this.f123265a;
    }

    /* renamed from: a */
    public C32049gs m129976a(Map<String, String> map) {
        this.f123265a = map;
        return this;
    }

    /* renamed from: a */
    public boolean m129983a(C32049gs c32049gs) {
        if (c32049gs == null) {
            return false;
        }
        boolean zM129982a = m129982a();
        boolean zM129982a2 = c32049gs.m129982a();
        if (((zM129982a || zM129982a2) && !(zM129982a && zM129982a2 && this.f123263a.equals(c32049gs.f123263a))) || this.f123262a != c32049gs.f123262a) {
            return false;
        }
        boolean zM129997c = m129997c();
        boolean zM129997c2 = c32049gs.m129997c();
        if ((zM129997c || zM129997c2) && !(zM129997c && zM129997c2 && this.f123268b.equals(c32049gs.f123268b))) {
            return false;
        }
        boolean zM130001d = m130001d();
        boolean zM130001d2 = c32049gs.m130001d();
        if ((zM130001d || zM130001d2) && !(zM130001d && zM130001d2 && this.f123271c.equals(c32049gs.f123271c))) {
            return false;
        }
        boolean zM130003e = m130003e();
        boolean zM130003e2 = c32049gs.m130003e();
        if ((zM130003e || zM130003e2) && !(zM130003e && zM130003e2 && this.f123273d.equals(c32049gs.f123273d))) {
            return false;
        }
        boolean zM130004f = m130004f();
        boolean zM130004f2 = c32049gs.m130004f();
        if ((zM130004f || zM130004f2) && !(zM130004f && zM130004f2 && this.f123261a == c32049gs.f123261a)) {
            return false;
        }
        boolean zM130005g = m130005g();
        boolean zM130005g2 = c32049gs.m130005g();
        if ((zM130005g || zM130005g2) && !(zM130005g && zM130005g2 && this.f123274e.equals(c32049gs.f123274e))) {
            return false;
        }
        boolean zM130006h = m130006h();
        boolean zM130006h2 = c32049gs.m130006h();
        if ((zM130006h || zM130006h2) && !(zM130006h && zM130006h2 && this.f123267b == c32049gs.f123267b)) {
            return false;
        }
        boolean zM130007i = m130007i();
        boolean zM130007i2 = c32049gs.m130007i();
        if ((zM130007i || zM130007i2) && !(zM130007i && zM130007i2 && this.f123270c == c32049gs.f123270c)) {
            return false;
        }
        boolean zM130008j = m130008j();
        boolean zM130008j2 = c32049gs.m130008j();
        if ((zM130008j || zM130008j2) && !(zM130008j && zM130008j2 && this.f123265a.equals(c32049gs.f123265a))) {
            return false;
        }
        boolean zM130009k = m130009k();
        boolean zM130009k2 = c32049gs.m130009k();
        if ((zM130009k || zM130009k2) && !(zM130009k && zM130009k2 && this.f123269b.equals(c32049gs.f123269b))) {
            return false;
        }
        boolean zM130011m = m130011m();
        boolean zM130011m2 = c32049gs.m130011m();
        if ((zM130011m || zM130011m2) && !(zM130011m && zM130011m2 && this.f123266a == c32049gs.f123266a)) {
            return false;
        }
        boolean zM130012n = m130012n();
        boolean zM130012n2 = c32049gs.m130012n();
        if (zM130012n || zM130012n2) {
            return zM130012n && zM130012n2 && this.f123272c.equals(c32049gs.f123272c);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32049gs c32049gs) {
        int iM130456a;
        int iM130459a;
        int iM130456a2;
        int iM130456a3;
        int iM130450a;
        int iM130450a2;
        int iM130453a;
        int iM130450a3;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130451a;
        int iM130453a5;
        if (!getClass().equals(c32049gs.getClass())) {
            return getClass().getName().compareTo(c32049gs.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129982a()).compareTo(Boolean.valueOf(c32049gs.m129982a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129982a() && (iM130453a5 = C32075hr.m130453a(this.f123263a, c32049gs.f123263a)) != 0) {
            return iM130453a5;
        }
        int iCompareTo2 = Boolean.valueOf(m129991b()).compareTo(Boolean.valueOf(c32049gs.m129991b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129991b() && (iM130451a = C32075hr.m130451a(this.f123262a, c32049gs.f123262a)) != 0) {
            return iM130451a;
        }
        int iCompareTo3 = Boolean.valueOf(m129997c()).compareTo(Boolean.valueOf(c32049gs.m129997c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m129997c() && (iM130453a4 = C32075hr.m130453a(this.f123268b, c32049gs.f123268b)) != 0) {
            return iM130453a4;
        }
        int iCompareTo4 = Boolean.valueOf(m130001d()).compareTo(Boolean.valueOf(c32049gs.m130001d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130001d() && (iM130453a3 = C32075hr.m130453a(this.f123271c, c32049gs.f123271c)) != 0) {
            return iM130453a3;
        }
        int iCompareTo5 = Boolean.valueOf(m130003e()).compareTo(Boolean.valueOf(c32049gs.m130003e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130003e() && (iM130453a2 = C32075hr.m130453a(this.f123273d, c32049gs.f123273d)) != 0) {
            return iM130453a2;
        }
        int iCompareTo6 = Boolean.valueOf(m130004f()).compareTo(Boolean.valueOf(c32049gs.m130004f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130004f() && (iM130450a3 = C32075hr.m130450a(this.f123261a, c32049gs.f123261a)) != 0) {
            return iM130450a3;
        }
        int iCompareTo7 = Boolean.valueOf(m130005g()).compareTo(Boolean.valueOf(c32049gs.m130005g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130005g() && (iM130453a = C32075hr.m130453a(this.f123274e, c32049gs.f123274e)) != 0) {
            return iM130453a;
        }
        int iCompareTo8 = Boolean.valueOf(m130006h()).compareTo(Boolean.valueOf(c32049gs.m130006h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130006h() && (iM130450a2 = C32075hr.m130450a(this.f123267b, c32049gs.f123267b)) != 0) {
            return iM130450a2;
        }
        int iCompareTo9 = Boolean.valueOf(m130007i()).compareTo(Boolean.valueOf(c32049gs.m130007i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130007i() && (iM130450a = C32075hr.m130450a(this.f123270c, c32049gs.f123270c)) != 0) {
            return iM130450a;
        }
        int iCompareTo10 = Boolean.valueOf(m130008j()).compareTo(Boolean.valueOf(c32049gs.m130008j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m130008j() && (iM130456a3 = C32075hr.m130456a(this.f123265a, c32049gs.f123265a)) != 0) {
            return iM130456a3;
        }
        int iCompareTo11 = Boolean.valueOf(m130009k()).compareTo(Boolean.valueOf(c32049gs.m130009k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m130009k() && (iM130456a2 = C32075hr.m130456a(this.f123269b, c32049gs.f123269b)) != 0) {
            return iM130456a2;
        }
        int iCompareTo12 = Boolean.valueOf(m130011m()).compareTo(Boolean.valueOf(c32049gs.m130011m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m130011m() && (iM130459a = C32075hr.m130459a(this.f123266a, c32049gs.f123266a)) != 0) {
            return iM130459a;
        }
        int iCompareTo13 = Boolean.valueOf(m130012n()).compareTo(Boolean.valueOf(c32049gs.m130012n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!m130012n() || (iM130456a = C32075hr.m130456a(this.f123272c, c32049gs.f123272c)) == 0) {
            return 0;
        }
        return iM130456a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: a */
    public void mo129487a(AbstractC32085ia abstractC32085ia) throws C32086ib {
        abstractC32085ia.mo130479a();
        while (true) {
            C32081hx c32081hxMo130475a = abstractC32085ia.mo130475a();
            byte b11 = c32081hxMo130475a.f123754a;
            if (b11 == 0) {
                abstractC32085ia.mo130503f();
                if (m129991b()) {
                    m129979a();
                    return;
                }
                throw new C32086ib("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i11 = 0;
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123263a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 10) {
                        this.f123262a = abstractC32085ia.mo130474a();
                        m129981a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123268b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123271c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123273d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 8) {
                        this.f123261a = abstractC32085ia.mo130473a();
                        m129990b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f123274e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 8) {
                        this.f123267b = abstractC32085ia.mo130473a();
                        m129996c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 8) {
                        this.f123270c = abstractC32085ia.mo130473a();
                        m130000d(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                        this.f123265a = new HashMap(c32083hzMo130477a.f123760a * 2);
                        while (i11 < c32083hzMo130477a.f123760a) {
                            this.f123265a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                            i11++;
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a2 = abstractC32085ia.mo130477a();
                        this.f123269b = new HashMap(c32083hzMo130477a2.f123760a * 2);
                        while (i11 < c32083hzMo130477a2.f123760a) {
                            this.f123269b.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                            i11++;
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 12:
                    if (b11 == 2) {
                        this.f123266a = abstractC32085ia.mo130496a();
                        m130002e(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 13:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a3 = abstractC32085ia.mo130477a();
                        this.f123272c = new HashMap(c32083hzMo130477a3.f123760a * 2);
                        while (i11 < c32083hzMo130477a3.f123760a) {
                            this.f123272c.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                            i11++;
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m129979a() throws C32086ib {
        if (this.f123263a != null) {
            return;
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
