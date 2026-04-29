package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32044gn implements InterfaceC32074hq<C32044gn, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f123118a;

    /* renamed from: a */
    public EnumC32038gh f123119a;

    /* renamed from: a */
    public String f123120a;

    /* renamed from: a */
    private BitSet f123121a = new BitSet(1);

    /* renamed from: a */
    private static final C32090if f123115a = new C32090if("DataCollectionItem");

    /* renamed from: a */
    private static final C32081hx f123114a = new C32081hx("", (byte) 10, 1);

    /* renamed from: b */
    private static final C32081hx f123116b = new C32081hx("", (byte) 8, 2);

    /* renamed from: c */
    private static final C32081hx f123117c = new C32081hx("", (byte) 11, 3);

    /* renamed from: a */
    public C32044gn m129900a(long j11) {
        this.f123118a = j11;
        m129905a(true);
        return this;
    }

    /* renamed from: b */
    public boolean m129908b() {
        return this.f123119a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C32044gn)) {
            return m129907a((C32044gn) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.xiaomi.push.InterfaceC32074hq
    /* renamed from: b */
    public void mo129493b(AbstractC32085ia abstractC32085ia) throws C32086ib {
        m129904a();
        abstractC32085ia.mo130491a(f123115a);
        abstractC32085ia.mo130488a(f123114a);
        abstractC32085ia.mo130487a(this.f123118a);
        abstractC32085ia.mo130497b();
        if (this.f123119a != null) {
            abstractC32085ia.mo130488a(f123116b);
            abstractC32085ia.mo130486a(this.f123119a.m129852a());
            abstractC32085ia.mo130497b();
        }
        if (this.f123120a != null) {
            abstractC32085ia.mo130488a(f123117c);
            abstractC32085ia.mo130492a(this.f123120a);
            abstractC32085ia.mo130497b();
        }
        abstractC32085ia.mo130499c();
        abstractC32085ia.mo130484a();
    }

    /* renamed from: c */
    public boolean m129909c() {
        return this.f123120a != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataCollectionItem(");
        sb2.append("collectedAt:");
        sb2.append(this.f123118a);
        sb2.append(", ");
        sb2.append("collectionType:");
        EnumC32038gh enumC32038gh = this.f123119a;
        if (enumC32038gh == null) {
            sb2.append("null");
        } else {
            sb2.append(enumC32038gh);
        }
        sb2.append(", ");
        sb2.append("content:");
        String str = this.f123120a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: a */
    public boolean m129906a() {
        return this.f123121a.get(0);
    }

    /* renamed from: a */
    public void m129905a(boolean z11) {
        this.f123121a.set(0, z11);
    }

    /* renamed from: a */
    public C32044gn m129901a(EnumC32038gh enumC32038gh) {
        this.f123119a = enumC32038gh;
        return this;
    }

    /* renamed from: a */
    public String m129903a() {
        return this.f123120a;
    }

    /* renamed from: a */
    public C32044gn m129902a(String str) {
        this.f123120a = str;
        return this;
    }

    /* renamed from: a */
    public boolean m129907a(C32044gn c32044gn) {
        if (c32044gn == null || this.f123118a != c32044gn.f123118a) {
            return false;
        }
        boolean zM129908b = m129908b();
        boolean zM129908b2 = c32044gn.m129908b();
        if ((zM129908b || zM129908b2) && !(zM129908b && zM129908b2 && this.f123119a.equals(c32044gn.f123119a))) {
            return false;
        }
        boolean zM129909c = m129909c();
        boolean zM129909c2 = c32044gn.m129909c();
        if (zM129909c || zM129909c2) {
            return zM129909c && zM129909c2 && this.f123120a.equals(c32044gn.f123120a);
        }
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C32044gn c32044gn) {
        int iM130453a;
        int iM130452a;
        int iM130451a;
        if (!getClass().equals(c32044gn.getClass())) {
            return getClass().getName().compareTo(c32044gn.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m129906a()).compareTo(Boolean.valueOf(c32044gn.m129906a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m129906a() && (iM130451a = C32075hr.m130451a(this.f123118a, c32044gn.f123118a)) != 0) {
            return iM130451a;
        }
        int iCompareTo2 = Boolean.valueOf(m129908b()).compareTo(Boolean.valueOf(c32044gn.m129908b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m129908b() && (iM130452a = C32075hr.m130452a(this.f123119a, c32044gn.f123119a)) != 0) {
            return iM130452a;
        }
        int iCompareTo3 = Boolean.valueOf(m129909c()).compareTo(Boolean.valueOf(c32044gn.m129909c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!m129909c() || (iM130453a = C32075hr.m130453a(this.f123120a, c32044gn.f123120a)) == 0) {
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
                break;
            }
            short s11 = c32081hxMo130475a.f123756a;
            if (s11 != 1) {
                if (s11 != 2) {
                    if (s11 != 3) {
                        C32088id.m130541a(abstractC32085ia, b11);
                    } else if (b11 == 11) {
                        this.f123120a = abstractC32085ia.mo130480a();
                    } else {
                        C32088id.m130541a(abstractC32085ia, b11);
                    }
                } else if (b11 == 8) {
                    this.f123119a = EnumC32038gh.m129851a(abstractC32085ia.mo130473a());
                } else {
                    C32088id.m130541a(abstractC32085ia, b11);
                }
            } else if (b11 == 10) {
                this.f123118a = abstractC32085ia.mo130474a();
                m129905a(true);
            } else {
                C32088id.m130541a(abstractC32085ia, b11);
            }
            abstractC32085ia.mo130504g();
        }
        abstractC32085ia.mo130503f();
        if (m129906a()) {
            m129904a();
            return;
        }
        throw new C32086ib("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
    }

    /* renamed from: a */
    public void m129904a() throws C32086ib {
        if (this.f123119a != null) {
            if (this.f123120a != null) {
                return;
            }
            throw new C32086ib("Required field 'content' was not present! Struct: " + toString());
        }
        throw new C32086ib("Required field 'collectionType' was not present! Struct: " + toString());
    }
}
