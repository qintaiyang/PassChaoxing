package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32053gw implements InterfaceC32074hq<C32053gw, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C32051gu f123348a;

    /* renamed from: a */
    public String f123349a;

    /* renamed from: a */
    public Map<String, String> f123351a;

    /* renamed from: b */
    public String f123352b;

    /* renamed from: c */
    public String f123353c;

    /* renamed from: d */
    public String f123354d;

    /* renamed from: e */
    public String f123355e;

    /* renamed from: f */
    public String f123356f;

    /* renamed from: g */
    public String f123357g;

    /* renamed from: a */
    private static final C32090if f123337a = new C32090if("XmPushActionAckNotification");

    /* renamed from: a */
    private static final C32081hx f123336a = new C32081hx("", (byte) 11, 1);

    /* renamed from: b */
    private static final C32081hx f123338b = new C32081hx("", (byte) 12, 2);

    /* renamed from: c */
    private static final C32081hx f123339c = new C32081hx("", (byte) 11, 3);

    /* renamed from: d */
    private static final C32081hx f123340d = new C32081hx("", (byte) 11, 4);

    /* renamed from: e */
    private static final C32081hx f123341e = new C32081hx("", (byte) 11, 5);

    /* renamed from: f */
    private static final C32081hx f123342f = new C32081hx("", (byte) 10, 7);

    /* renamed from: g */
    private static final C32081hx f123343g = new C32081hx("", (byte) 11, 8);

    /* renamed from: h */
    private static final C32081hx f123344h = new C32081hx("", (byte) 13, 9);

    /* renamed from: i */
    private static final C32081hx f123345i = new C32081hx("", (byte) 11, 10);

    /* renamed from: j */
    private static final C32081hx f123346j = new C32081hx("", (byte) 11, 11);

    /* renamed from: a */
    private BitSet f123350a = new BitSet(1);

    /* renamed from: a */
    public long f123347a = 0;

    /* renamed from: a */
    public boolean m130068a() {
        return this.f123349a != null;
    }

    /* renamed from: b */
    public boolean m130072b() {
        return this.f123348a != null;
    }

    /* renamed from: c */
    public boolean m130074c() {
        return this.f123352b != null;
    }

    /* renamed from: d */
    public boolean m130076d() {
        return this.f123353c != null;
    }

    /* renamed from: e */
    public boolean m130078e() {
        return this.f123354d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32053gw)) {
            return m130069a((C32053gw) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: a */
    public C32053gw m130062a(C32051gu c32051gu) {
        this.f123348a = c32051gu;
        return this;
    }

    /* renamed from: b */
    public C32053gw m130070b(String str) {
        this.f123353c = str;
        return this;
    }

    /* renamed from: c */
    public C32053gw m130073c(String str) {
        this.f123354d = str;
        return this;
    }

    /* renamed from: d */
    public C32053gw m130075d(String str) {
        this.f123355e = str;
        return this;
    }

    /* renamed from: e */
    public C32053gw m130077e(String str) {
        this.f123356f = str;
        return this;
    }

    /* renamed from: f */
    public boolean m130079f() {
        return this.f123350a.get(0);
    }

    /* renamed from: g */
    public boolean m130080g() {
        return this.f123355e != null;
    }

    /* renamed from: h */
    public boolean m130081h() {
        return this.f123351a != null;
    }

    /* renamed from: i */
    public boolean m130082i() {
        return this.f123356f != null;
    }

    /* renamed from: j */
    public boolean m130083j() {
        return this.f123357g != null;
    }

    public String toString() {
        boolean z11;
        StringBuilder sb2 = new StringBuilder("XmPushActionAckNotification(");
        boolean z12 = false;
        if (m130068a()) {
            sb2.append("debug:");
            String str = this.f123349a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (m130072b()) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append("target:");
            C32051gu c32051gu = this.f123348a;
            if (c32051gu == null) {
                sb2.append("null");
            } else {
                sb2.append(c32051gu);
            }
        } else {
            z12 = z11;
        }
        if (!z12) {
            sb2.append(", ");
        }
        sb2.append("id:");
        String str2 = this.f123352b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        if (m130076d()) {
            sb2.append(", ");
            sb2.append("appId:");
            String str3 = this.f123353c;
            if (str3 == null) {
                sb2.append("null");
            } else {
                sb2.append(str3);
            }
        }
        if (m130078e()) {
            sb2.append(", ");
            sb2.append("type:");
            String str4 = this.f123354d;
            if (str4 == null) {
                sb2.append("null");
            } else {
                sb2.append(str4);
            }
        }
        if (m130079f()) {
            sb2.append(", ");
            sb2.append("errorCode:");
            sb2.append(this.f123347a);
        }
        if (m130080g()) {
            sb2.append(", ");
            sb2.append("reason:");
            String str5 = this.f123355e;
            if (str5 == null) {
                sb2.append("null");
            } else {
                sb2.append(str5);
            }
        }
        if (m130081h()) {
            sb2.append(", ");
            sb2.append("extra:");
            Map<String, String> map = this.f123351a;
            if (map == null) {
                sb2.append("null");
            } else {
                sb2.append(map);
            }
        }
        if (m130082i()) {
            sb2.append(", ");
            sb2.append("packageName:");
            String str6 = this.f123356f;
            if (str6 == null) {
                sb2.append("null");
            } else {
                sb2.append(str6);
            }
        }
        if (m130083j()) {
            sb2.append(", ");
            sb2.append("category:");
            String str7 = this.f123357g;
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
    public String m130064a() {
        return this.f123352b;
    }

    /* renamed from: b */
    public String m130071b() {
        return this.f123354d;
    }

    /* renamed from: a */
    public C32053gw m130063a(String str) {
        this.f123352b = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m130066a();
        abstractC32085ia.mo130491a(f123337a);
        if (this.f123349a != null && m130068a()) {
            abstractC32085ia.mo130488a(f123336a);
            abstractC32085ia.mo130492a(this.f123349a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123348a != null && m130072b()) {
            abstractC32085ia.mo130488a(f123338b);
            this.f123348a.mo129493b(abstractC32085ia);
            abstractC32085ia.mo130497b();
        }
        if (this.f123352b != null) {
            abstractC32085ia.mo130488a(f123339c);
            abstractC32085ia.mo130492a(this.f123352b);
            abstractC32085ia.mo130497b();
        }
        if (this.f123353c != null && m130076d()) {
            abstractC32085ia.mo130488a(f123340d);
            abstractC32085ia.mo130492a(this.f123353c);
            abstractC32085ia.mo130497b();
        }
        if (this.f123354d != null && m130078e()) {
            abstractC32085ia.mo130488a(f123341e);
            abstractC32085ia.mo130492a(this.f123354d);
            abstractC32085ia.mo130497b();
        }
        if (m130079f()) {
            abstractC32085ia.mo130488a(f123342f);
            abstractC32085ia.mo130487a(this.f123347a);
            abstractC32085ia.mo130497b();
        }
        if (this.f123355e != null && m130080g()) {
            abstractC32085ia.mo130488a(f123343g);
            abstractC32085ia.mo130492a(this.f123355e);
            abstractC32085ia.mo130497b();
        }
        if (this.f123351a != null && m130081h()) {
            abstractC32085ia.mo130488a(f123344h);
            abstractC32085ia.mo130490a(new C32083hz((byte) 11, (byte) 11, this.f123351a.size()));
            for (Map.Entry<String, String> entry : this.f123351a.entrySet()) {
                abstractC32085ia.mo130492a(entry.getKey());
                abstractC32085ia.mo130492a(entry.getValue());
            }
            abstractC32085ia.mo130501d();
            abstractC32085ia.mo130497b();
        }
        if (this.f123356f != null && m130082i()) {
            abstractC32085ia.mo130488a(f123345i);
            abstractC32085ia.mo130492a(this.f123356f);
            abstractC32085ia.mo130497b();
        }
        if (this.f123357g != null && m130083j()) {
            abstractC32085ia.mo130488a(f123346j);
            abstractC32085ia.mo130492a(this.f123357g);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: a */
    public C32053gw m130061a(long j11) {
        this.f123347a = j11;
        m130067a(true);
        return this;
    }

    /* renamed from: a */
    public void m130067a(boolean z11) {
        this.f123350a.set(0, z11);
    }

    /* renamed from: a */
    public Map<String, String> m130065a() {
        return this.f123351a;
    }

    /* renamed from: a */
    public boolean m130069a(C32053gw c32053gw) {
        if (c32053gw == null) {
            return false;
        }
        boolean zM130068a = m130068a();
        boolean zM130068a2 = c32053gw.m130068a();
        if ((zM130068a || zM130068a2) && !(zM130068a && zM130068a2 && this.f123349a.equals(c32053gw.f123349a))) {
            return false;
        }
        boolean zM130072b = m130072b();
        boolean zM130072b2 = c32053gw.m130072b();
        if ((zM130072b || zM130072b2) && !(zM130072b && zM130072b2 && this.f123348a.m130019a(c32053gw.f123348a))) {
            return false;
        }
        boolean zM130074c = m130074c();
        boolean zM130074c2 = c32053gw.m130074c();
        if ((zM130074c || zM130074c2) && !(zM130074c && zM130074c2 && this.f123352b.equals(c32053gw.f123352b))) {
            return false;
        }
        boolean zM130076d = m130076d();
        boolean zM130076d2 = c32053gw.m130076d();
        if ((zM130076d || zM130076d2) && !(zM130076d && zM130076d2 && this.f123353c.equals(c32053gw.f123353c))) {
            return false;
        }
        boolean zM130078e = m130078e();
        boolean zM130078e2 = c32053gw.m130078e();
        if ((zM130078e || zM130078e2) && !(zM130078e && zM130078e2 && this.f123354d.equals(c32053gw.f123354d))) {
            return false;
        }
        boolean zM130079f = m130079f();
        boolean zM130079f2 = c32053gw.m130079f();
        if ((zM130079f || zM130079f2) && !(zM130079f && zM130079f2 && this.f123347a == c32053gw.f123347a)) {
            return false;
        }
        boolean zM130080g = m130080g();
        boolean zM130080g2 = c32053gw.m130080g();
        if ((zM130080g || zM130080g2) && !(zM130080g && zM130080g2 && this.f123355e.equals(c32053gw.f123355e))) {
            return false;
        }
        boolean zM130081h = m130081h();
        boolean zM130081h2 = c32053gw.m130081h();
        if ((zM130081h || zM130081h2) && !(zM130081h && zM130081h2 && this.f123351a.equals(c32053gw.f123351a))) {
            return false;
        }
        boolean zM130082i = m130082i();
        boolean zM130082i2 = c32053gw.m130082i();
        if ((zM130082i || zM130082i2) && !(zM130082i && zM130082i2 && this.f123356f.equals(c32053gw.f123356f))) {
            return false;
        }
        boolean zM130083j = m130083j();
        boolean zM130083j2 = c32053gw.m130083j();
        if (zM130083j || zM130083j2) {
            return zM130083j && zM130083j2 && this.f123357g.equals(c32053gw.f123357g);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32053gw c32053gw) {
        int iM130453a;
        int iM130453a2;
        int iM130456a;
        int iM130453a3;
        int iM130451a;
        int iM130453a4;
        int iM130453a5;
        int iM130453a6;
        int iM130452a;
        int iM130453a7;
        if (!getClass().equals(c32053gw.getClass())) {
            return getClass().getName().compareTo(c32053gw.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m130068a()).compareTo(Boolean.valueOf(c32053gw.m130068a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m130068a() && (iM130453a7 = C32075hr.m130453a(this.f123349a, c32053gw.f123349a)) != 0) {
            return iM130453a7;
        }
        int iCompareTo2 = Boolean.valueOf(m130072b()).compareTo(Boolean.valueOf(c32053gw.m130072b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m130072b() && (iM130452a = C32075hr.m130452a(this.f123348a, c32053gw.f123348a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m130074c()).compareTo(Boolean.valueOf(c32053gw.m130074c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m130074c() && (iM130453a6 = C32075hr.m130453a(this.f123352b, c32053gw.f123352b)) != 0) {
            return iM130453a6;
        }
        int iCompareTo4 = Boolean.valueOf(m130076d()).compareTo(Boolean.valueOf(c32053gw.m130076d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m130076d() && (iM130453a5 = C32075hr.m130453a(this.f123353c, c32053gw.f123353c)) != 0) {
            return iM130453a5;
        }
        int iCompareTo5 = Boolean.valueOf(m130078e()).compareTo(Boolean.valueOf(c32053gw.m130078e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m130078e() && (iM130453a4 = C32075hr.m130453a(this.f123354d, c32053gw.f123354d)) != 0) {
            return iM130453a4;
        }
        int iCompareTo6 = Boolean.valueOf(m130079f()).compareTo(Boolean.valueOf(c32053gw.m130079f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m130079f() && (iM130451a = C32075hr.m130451a(this.f123347a, c32053gw.f123347a)) != 0) {
            return iM130451a;
        }
        int iCompareTo7 = Boolean.valueOf(m130080g()).compareTo(Boolean.valueOf(c32053gw.m130080g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m130080g() && (iM130453a3 = C32075hr.m130453a(this.f123355e, c32053gw.f123355e)) != 0) {
            return iM130453a3;
        }
        int iCompareTo8 = Boolean.valueOf(m130081h()).compareTo(Boolean.valueOf(c32053gw.m130081h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m130081h() && (iM130456a = C32075hr.m130456a(this.f123351a, c32053gw.f123351a)) != 0) {
            return iM130456a;
        }
        int iCompareTo9 = Boolean.valueOf(m130082i()).compareTo(Boolean.valueOf(c32053gw.m130082i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m130082i() && (iM130453a2 = C32075hr.m130453a(this.f123356f, c32053gw.f123356f)) != 0) {
            return iM130453a2;
        }
        int iCompareTo10 = Boolean.valueOf(m130083j()).compareTo(Boolean.valueOf(c32053gw.m130083j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m130083j() || (iM130453a = C32075hr.m130453a(this.f123357g, c32053gw.f123357g)) == 0) {
            return 0;
        }
        return iM130453a;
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
                m130066a();
                return;
            }
            switch (c32081hxMo130475a.f123756a) {
                case 1:
                    if (b11 == 11) {
                        this.f123349a = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 2:
                    if (b11 == 12) {
                        C32051gu c32051gu = new C32051gu();
                        this.f123348a = c32051gu;
                        c32051gu.mo129487a(abstractC32085ia);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 3:
                    if (b11 == 11) {
                        this.f123352b = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 4:
                    if (b11 == 11) {
                        this.f123353c = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 5:
                    if (b11 == 11) {
                        this.f123354d = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 6:
                default:
                    C32088id.m130541a(abstractC32085ia, b11);
                    break;
                case 7:
                    if (b11 == 10) {
                        this.f123347a = abstractC32085ia.mo130474a();
                        m130067a(true);
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 8:
                    if (b11 == 11) {
                        this.f123355e = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 9:
                    if (b11 == 13) {
                        C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                        this.f123351a = new HashMap(c32083hzMo130477a.f123760a * 2);
                        for (int i11 = 0; i11 < c32083hzMo130477a.f123760a; i11++) {
                            this.f123351a.put(abstractC32085ia.mo130480a(), abstractC32085ia.mo130480a());
                        }
                        abstractC32085ia.mo130505h();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 10:
                    if (b11 == 11) {
                        this.f123356f = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
                case 11:
                    if (b11 == 11) {
                        this.f123357g = abstractC32085ia.mo130480a();
                        break;
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                        break;
                    }
            }
            abstractC32085ia.mo130504g();
        }
    }

    /* renamed from: a */
    public void m130066a() throws C32086ib {
        if (this.f123352b != null) {
            return;
        }
        throw new C32086ib("Required field 'id' was not present! Struct: " + toString());
    }
}
