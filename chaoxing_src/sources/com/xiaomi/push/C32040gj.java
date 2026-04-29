package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32040gj implements InterfaceC32074hq<C32040gj, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f122960a;

    /* renamed from: a */
    public String f122961a;

    /* renamed from: a */
    private BitSet f122962a = new BitSet(3);

    /* renamed from: a */
    public Map<String, String> f122963a;

    /* renamed from: a */
    public boolean f122964a;

    /* renamed from: b */
    public long f122965b;

    /* renamed from: b */
    public String f122966b;

    /* renamed from: c */
    public String f122967c;

    /* renamed from: d */
    public String f122968d;

    /* renamed from: e */
    public String f122969e;

    /* renamed from: f */
    public String f122970f;

    /* renamed from: g */
    public String f122971g;

    /* renamed from: a */
    private static final C32090if f122949a = new C32090if("ClientUploadDataItem");

    /* renamed from: a */
    private static final C32081hx f122948a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f122950b = new C32081hx("", (byte) 11, 2);

    /* renamed from: c */
    private static final C32081hx f122951c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f122952d = new C32081hx("", (byte) 10, 4);

    /* renamed from: e */
    private static final C32081hx f122953e = new C32081hx("", (byte) 10, 5);

    /* renamed from: f */
    private static final C32081hx f122954f = new C32081hx("", (byte) 2, 6);

    /* renamed from: g */
    private static final C32081hx f122955g = new C32081hx("", (byte) 11, 7);

    /* renamed from: h */
    private static final C32081hx f122956h = new C32081hx("", (byte) 11, 8);

    /* renamed from: i */
    private static final C32081hx f122957i = new C32081hx("", (byte) 11, 9);

    /* renamed from: j */
    private static final C32081hx f122958j = new C32081hx("", (byte) 13, 10);

    /* renamed from: k */
    private static final C32081hx f122959k = new C32081hx("", (byte) 11, 11);

    /* renamed from: a */
    public void m129867a() {
    }

    /* renamed from: b */
    public C32040gj m129873b(String str) {
        this.f122966b = str;
        return this;
    }

    /* renamed from: c */
    public C32040gj m129877c(String str) {
        this.f122967c = str;
        return this;
    }

    /* renamed from: d */
    public boolean m129883d() {
        return this.f122962a.get(0);
    }

    /* renamed from: e */
    public boolean m129886e() {
        return this.f122962a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32040gj)) {
            return m129871a((C32040gj) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m129888f() {
        return this.f122962a.get(2);
    }

    /* renamed from: g */
    public boolean m129890g() {
        return this.f122968d != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public String m129865a() {
        return this.f122961a;
    }

    /* renamed from: b */
    public boolean m129876b() {
        return this.f122966b != null;
    }

    /* renamed from: c */
    public boolean m129880c() {
        return this.f122967c != null;
    }

    /* renamed from: d */
    public C32040gj m129881d(String str) {
        this.f122968d = str;
        return this;
    }

    /* renamed from: e */
    public C32040gj m129884e(String str) {
        this.f122969e = str;
        return this;
    }

    /* renamed from: f */
    public C32040gj m129887f(String str) {
        this.f122970f = str;
        return this;
    }

    /* renamed from: g */
    public C32040gj m129889g(String str) {
        this.f122971g = str;
        return this;
    }

    /* renamed from: h */
    public boolean m129891h() {
        return this.f122969e != null;
    }

    /* renamed from: i */
    public boolean m129892i() {
        return this.f122970f != null;
    }

    /* renamed from: j */
    public boolean m129893j() {
        return this.f122963a != null;
    }

    /* renamed from: k */
    public boolean m129894k() {
        return this.f122971g != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("ClientUploadDataItem(");
        boolean z12 = false;
        if (m129870a()) {
            sb2.append("channel:");
            String str = this.f122961a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m129876b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("data:");
            String str2 = this.f122966b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
            z11 = false;
        }
        if (m129880c()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("name:");
            String str3 = this.f122967c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
            z11 = false;
        }
        if (m129883d()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("counter:");
            sb2.append(this.f122960a);
            z11 = false;
        }
        if (m129886e()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("timestamp:");
            sb2.append(this.f122965b);
            z11 = false;
        }
        if (m129888f()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("fromSdk:");
            sb2.append(this.f122964a);
            z11 = false;
        }
        if (m129890g()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("category:");
            String str4 = this.f122968d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
            z11 = false;
        }
        if (m129891h()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("sourcePackage:");
            String str5 = this.f122969e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
            z11 = false;
        }
        if (m129892i()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("id:");
            String str6 = this.f122970f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
            z11 = false;
        }
        if (m129893j()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("extra:");
            Map<String, String> map = this.f122963a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        } else {
            z12 = z11;
        }
        if (m129894k()) {
            if (!z12) {
                sb2.append(", ");
            }
            sb2.append("pkgName:");
            String str7 = this.f122971g;
            if (str7 == null) {
                sb2.append("null");
            } else {
                sb2.append(str7);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public C32040gj m129862a(String str) {
        this.f122961a = str;
        return this;
    }

    /* renamed from: b */
    public String m129874b() {
        return this.f122967c;
    }

    /* renamed from: c */
    public void m129879c(boolean z11) {
        this.f122962a.set(2, z11);
    }

    /* renamed from: d */
    public String m129882d() {
        return this.f122970f;
    }

    /* renamed from: e */
    public String m129885e() {
        return this.f122971g;
    }

    /* renamed from: a */
    public boolean m129870a() {
        return this.f122961a != null;
    }

    /* renamed from: b */
    public C32040gj m129872b(long j11) {
        this.f122965b = j11;
        m129875b(true);
        return this;
    }

    /* renamed from: c */
    public String m129878c() {
        return this.f122969e;
    }

    /* renamed from: a */
    public C32040gj m129861a(long j11) {
        this.f122960a = j11;
        m129869a(true);
        return this;
    }

    /* renamed from: b */
    public void m129875b(boolean z11) {
        this.f122962a.set(1, z11);
    }

    /* renamed from: a */
    public void m129869a(boolean z11) {
        this.f122962a.set(0, z11);
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) {
        m129867a();
        abstractC32085ia.mo130491a(f122949a);
        if (this.f122961a != null && m129870a()) {
            abstractC32085ia.mo130488a(f122948a);
            abstractC32085ia.mo130492a(this.f122961a);
            abstractC32085ia.mo130497b();
        }
        if (this.f122966b != null && m129876b()) {
            abstractC32085ia.mo130488a(f122950b);
            abstractC32085ia.mo130492a(this.f122966b);
            abstractC32085ia.mo130497b();
        }
        if (this.f122967c != null && m129880c()) {
            abstractC32085ia.mo130488a(f122951c);
            abstractC32085ia.mo130492a(this.f122967c);
            abstractC32085ia.mo130497b();
        }
        if (m129883d()) {
            abstractC32085ia.mo130488a(f122952d);
            abstractC32085ia.mo130487a(this.f122960a);
            abstractC32085ia.mo130497b();
        }
        if (m129886e()) {
            abstractC32085ia.mo130488a(f122953e);
            abstractC32085ia.mo130487a(this.f122965b);
            abstractC32085ia.mo130497b();
        }
        if (m129888f()) {
            abstractC32085ia.mo130488a(f122954f);
            abstractC32085ia.mo130495a(this.f122964a);
            abstractC32085ia.mo130497b();
        }
        if (this.f122968d != null && m129890g()) {
            abstractC32085ia.mo130488a(f122955g);
            abstractC32085ia.mo130492a(this.f122968d);
            abstractC32085ia.mo130497b();
        }
        if (this.f122969e != null && m129891h()) {
            abstractC32085ia.mo130488a(f122956h);
            abstractC32085ia.mo130492a(this.f122969e);
            abstractC32085ia.mo130497b();
        }
        if (this.f122970f != null && m129892i()) {
            abstractC32085ia.mo130488a(f122957i);
            abstractC32085ia.mo130492a(this.f122970f);
            abstractC32085ia.mo130497b();
        }
        if (this.f122963a != null && m129893j()) {
            abstractC32085ia.mo130488a(f122958j);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f122963a.size()));
            for (Map.Entry<String, String> entry : this.f122963a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (this.f122971g != null && m129894k()) {
            abstractC32085ia.mo130488a(f122959k);
            abstractC32085ia.mo130492a(this.f122971g);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public long m129860a() {
        return this.f122965b;
    }

    /* renamed from: a */
    public C32040gj m129864a(boolean z11) {
        this.f122964a = z11;
        m129879c(true);
        return this;
    }

    /* renamed from: a */
    public void m129868a(String str, String str2) {
        if (this.f122963a == null) {
            this.f122963a = new HashMap();
        }
        this.f122963a.put(str, str2);
    }

    /* renamed from: a */
    public Map<String, String> m129866a() {
        return this.f122963a;
    }

    /* renamed from: a */
    public C32040gj m129863a(Map<String, String> map) {
        this.f122963a = map;
        return this;
    }

    /* renamed from: a */
    public boolean m129871a(C32040gj c32040gj) {
        if (c32040gj == null) {
            return false;
        }
        boolean zM129870a = m129870a();
        boolean zM129870a2 = c32040gj.m129870a();
        if ((zM129870a || zM129870a2) && !(zM129870a && zM129870a2 && this.f122961a.equals(c32040gj.f122961a))) {
            return false;
        }
        boolean zM129876b = m129876b();
        boolean zM129876b2 = c32040gj.m129876b();
        if ((zM129876b || zM129876b2) && !(zM129876b && zM129876b2 && this.f122966b.equals(c32040gj.f122966b))) {
            return false;
        }
        boolean zM129880c = m129880c();
        boolean zM129880c2 = c32040gj.m129880c();
        if ((zM129880c || zM129880c2) && !(zM129880c && zM129880c2 && this.f122967c.equals(c32040gj.f122967c))) {
            return false;
        }
        boolean zM129883d = m129883d();
        boolean zM129883d2 = c32040gj.m129883d();
        if ((zM129883d || zM129883d2) && !(zM129883d && zM129883d2 && this.f122960a == c32040gj.f122960a)) {
            return false;
        }
        boolean zM129886e = m129886e();
        boolean zM129886e2 = c32040gj.m129886e();
        if ((zM129886e || zM129886e2) && !(zM129886e && zM129886e2 && this.f122965b == c32040gj.f122965b)) {
            return false;
        }
        boolean zM129888f = m129888f();
        boolean zM129888f2 = c32040gj.m129888f();
        if ((zM129888f || zM129888f2) && !(zM129888f && zM129888f2 && this.f122964a == c32040gj.f122964a)) {
            return false;
        }
        boolean zM129890g = m129890g();
        boolean zM129890g2 = c32040gj.m129890g();
        if ((zM129890g || zM129890g2) && !(zM129890g && zM129890g2 && this.f122968d.equals(c32040gj.f122968d))) {
            return false;
        }
        boolean zM129891h = m129891h();
        boolean zM129891h2 = c32040gj.m129891h();
        if ((zM129891h || zM129891h2) && !(zM129891h && zM129891h2 && this.f122969e.equals(c32040gj.f122969e))) {
            return false;
        }
        boolean zM129892i = m129892i();
        boolean zM129892i2 = c32040gj.m129892i();
        if ((zM129892i || zM129892i2) && !(zM129892i && zM129892i2 && this.f122970f.equals(c32040gj.f122970f))) {
            return false;
        }
        boolean zM129893j = m129893j();
        boolean zM129893j2 = c32040gj.m129893j();
        if ((zM129893j || zM129893j2) && !(zM129893j && zM129893j2 && this.f122963a.equals(c32040gj.f122963a))) {
            return false;
        }
        boolean zM129894k = m129894k();
        boolean zM129894k2 = c32040gj.m129894k();
        if (zM129894k || zM129894k2) {
            return zM129894k && zM129894k2 && this.f122971g.equals(c32040gj.f122971g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32040gj c32040gj) {
        int iM130453a;
        int iM130456a;
        int iM130453a2;
        int iM130453a3;
        int iM130453a4;
        int iM130459a;
        int iM130451a;
        int iM130451a2;
        int iM130453a5;
        int iM130453a6;
        int iM130453a7;
        if (!getClass().equals(c32040gj.getClass())) {
            return getClass().getName().compareTo(c32040gj.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129870a()).compareTo(Boolean.valueOf(c32040gj.m129870a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129870a() && (iM130453a7 = C32075hr.m130453a(this.f122961a, c32040gj.f122961a)) != 0) {
            return iM130453a7;
        }
        int iCompareTo2 = Boolean.valueOf(m129876b()).compareTo(Boolean.valueOf(c32040gj.m129876b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129876b() && (iM130453a6 = C32075hr.m130453a(this.f122966b, c32040gj.f122966b)) != 0) {
            return iM130453a6;
        }
        int iCompareTo3 = Boolean.valueOf(m129880c()).compareTo(Boolean.valueOf(c32040gj.m129880c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m129880c() && (iM130453a5 = C32075hr.m130453a(this.f122967c, c32040gj.f122967c)) != 0) {
            return iM130453a5;
        }
        int iCompareTo4 = Boolean.valueOf(m129883d()).compareTo(Boolean.valueOf(c32040gj.m129883d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m129883d() && (iM130451a2 = C32075hr.m130451a(this.f122960a, c32040gj.f122960a)) != 0) {
            return iM130451a2;
        }
        int iCompareTo5 = Boolean.valueOf(m129886e()).compareTo(Boolean.valueOf(c32040gj.m129886e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m129886e() && (iM130451a = C32075hr.m130451a(this.f122965b, c32040gj.f122965b)) != 0) {
            return iM130451a;
        }
        int iCompareTo6 = Boolean.valueOf(m129888f()).compareTo(Boolean.valueOf(c32040gj.m129888f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m129888f() && (iM130459a = C32075hr.m130459a(this.f122964a, c32040gj.f122964a)) != 0) {
            return iM130459a;
        }
        int iCompareTo7 = Boolean.valueOf(m129890g()).compareTo(Boolean.valueOf(c32040gj.m129890g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m129890g() && (iM130453a4 = C32075hr.m130453a(this.f122968d, c32040gj.f122968d)) != 0) {
            return iM130453a4;
        }
        int iCompareTo8 = Boolean.valueOf(m129891h()).compareTo(Boolean.valueOf(c32040gj.m129891h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m129891h() && (iM130453a3 = C32075hr.m130453a(this.f122969e, c32040gj.f122969e)) != 0) {
            return iM130453a3;
        }
        int iCompareTo9 = Boolean.valueOf(m129892i()).compareTo(Boolean.valueOf(c32040gj.m129892i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m129892i() && (iM130453a2 = C32075hr.m130453a(this.f122970f, c32040gj.f122970f)) != 0) {
            return iM130453a2;
        }
        int iCompareTo10 = Boolean.valueOf(m129893j()).compareTo(Boolean.valueOf(c32040gj.m129893j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m129893j() && (iM130456a = C32075hr.m130456a(this.f122963a, c32040gj.f122963a)) != 0) {
            return iM130456a;
        }
        int iCompareTo11 = Boolean.valueOf(m129894k()).compareTo(Boolean.valueOf(c32040gj.m129894k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (!m129894k() || (iM130453a = C32075hr.m130453a(this.f122971g, c32040gj.f122971g)) == 0) {
            return 0;
        }
        return iM130453a;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: a */
    public void mo129487a(AbstractC32085ia abstractC32085ia) {
        abstractC32085ia.mo130479a();
        while (true) {
            C32081hx c32081hxMo130475a = abstractC32085ia.mo130475a();
            byte b11 = c32081hxMo130475a.f123754a;
            if (b11 == 0) {
                abstractC32085ia.mo130503f();
                m129867a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f122961a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 11) {
                        this.f122966b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f122967c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 10) {
                        this.f122960a = abstractC32085ia.mo130474a();
                        m129869a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 10) {
                        this.f122965b = abstractC32085ia.mo130474a();
                        m129875b(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                    if (b11 == 2) {
                        this.f122964a = abstractC32085ia.mo130496a();
                        m129879c(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 7:
                    if (b11 == 11) {
                        this.f122968d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f122969e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 11) {
                        this.f122970f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                        this.f122963a = new HashMap(c32083hzMo130477a.f123760a * 2);
                        for (int i11 = 0; i11 < c32083hzMo130477a.f123760a; i11++) {
                            this.f122963a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 11) {
                        this.f122971g = abstractC32085ia.mo130480a();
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
}
