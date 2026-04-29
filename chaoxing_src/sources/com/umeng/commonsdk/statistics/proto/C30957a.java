package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC30818dg;
import com.umeng.analytics.pro.AbstractC30828dq;
import com.umeng.analytics.pro.AbstractC30829dr;
import com.umeng.analytics.pro.C30789ce;
import com.umeng.analytics.pro.C30798cn;
import com.umeng.analytics.pro.C30804ct;
import com.umeng.analytics.pro.C30805cu;
import com.umeng.analytics.pro.C30812da;
import com.umeng.analytics.pro.C30813db;
import com.umeng.analytics.pro.C30819dh;
import com.umeng.analytics.pro.C30821dj;
import com.umeng.analytics.pro.C30823dl;
import com.umeng.analytics.pro.C30824dm;
import com.umeng.analytics.pro.C30830ds;
import com.umeng.analytics.pro.InterfaceC30792ch;
import com.umeng.analytics.pro.InterfaceC30799co;
import com.umeng.analytics.pro.InterfaceC30826do;
import com.umeng.analytics.pro.InterfaceC30827dp;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.proto.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30957a implements InterfaceC30792ch<C30957a, e>, Serializable, Cloneable {

    /* renamed from: e */
    public static final Map<e, C30804ct> f119278e;

    /* renamed from: f */
    private static final long f119279f = 9132678615281394583L;

    /* renamed from: g */
    private static final C30823dl f119280g = new C30823dl("IdJournal");

    /* renamed from: h */
    private static final C30813db f119281h = new C30813db("domain", (byte) 11, 1);

    /* renamed from: i */
    private static final C30813db f119282i = new C30813db("old_id", (byte) 11, 2);

    /* renamed from: j */
    private static final C30813db f119283j = new C30813db("new_id", (byte) 11, 3);

    /* renamed from: k */
    private static final C30813db f119284k = new C30813db("ts", (byte) 10, 4);

    /* renamed from: l */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f119285l;

    /* renamed from: m */
    private static final int f119286m = 0;

    /* renamed from: a */
    public String f119287a;

    /* renamed from: b */
    public String f119288b;

    /* renamed from: c */
    public String f119289c;

    /* renamed from: d */
    public long f119290d;

    /* renamed from: n */
    private byte f119291n;

    /* renamed from: o */
    private e[] f119292o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    public static class a extends AbstractC30828dq<C30957a> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30957a c30957a) throws C30798cn {
            abstractC30818dg.mo125544j();
            while (true) {
                C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
                byte b11 = c30813dbMo125546l.f118254b;
                if (b11 == 0) {
                    break;
                }
                short s11 = c30813dbMo125546l.f118255c;
                if (s11 != 1) {
                    if (s11 != 2) {
                        if (s11 != 3) {
                            if (s11 != 4) {
                                C30821dj.m125597a(abstractC30818dg, b11);
                            } else if (b11 == 10) {
                                c30957a.f119290d = abstractC30818dg.mo125558x();
                                c30957a.m126323d(true);
                            } else {
                                C30821dj.m125597a(abstractC30818dg, b11);
                            }
                        } else if (b11 == 11) {
                            c30957a.f119289c = abstractC30818dg.mo125560z();
                            c30957a.m126322c(true);
                        } else {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        }
                    } else if (b11 == 11) {
                        c30957a.f119288b = abstractC30818dg.mo125560z();
                        c30957a.m126319b(true);
                    } else {
                        C30821dj.m125597a(abstractC30818dg, b11);
                    }
                } else if (b11 == 11) {
                    c30957a.f119287a = abstractC30818dg.mo125560z();
                    c30957a.m126316a(true);
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
                abstractC30818dg.mo125547m();
            }
            abstractC30818dg.mo125545k();
            if (c30957a.m126333m()) {
                c30957a.m126334n();
                return;
            }
            throw new C30819dh("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30957a c30957a) throws C30798cn {
            c30957a.m126334n();
            abstractC30818dg.mo125528a(C30957a.f119280g);
            if (c30957a.f119287a != null) {
                abstractC30818dg.mo125523a(C30957a.f119281h);
                abstractC30818dg.mo125529a(c30957a.f119287a);
                abstractC30818dg.mo125535c();
            }
            if (c30957a.f119288b != null && c30957a.m126327g()) {
                abstractC30818dg.mo125523a(C30957a.f119282i);
                abstractC30818dg.mo125529a(c30957a.f119288b);
                abstractC30818dg.mo125535c();
            }
            if (c30957a.f119289c != null) {
                abstractC30818dg.mo125523a(C30957a.f119283j);
                abstractC30818dg.mo125529a(c30957a.f119289c);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125523a(C30957a.f119284k);
            abstractC30818dg.mo125522a(c30957a.f119290d);
            abstractC30818dg.mo125535c();
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    public static class b implements InterfaceC30827dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30827dp
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo125359b() {
            return new a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    public static class c extends AbstractC30829dr<C30957a> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30957a c30957a) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30824dm.mo125529a(c30957a.f119287a);
            c30824dm.mo125529a(c30957a.f119289c);
            c30824dm.mo125522a(c30957a.f119290d);
            BitSet bitSet = new BitSet();
            if (c30957a.m126327g()) {
                bitSet.set(0);
            }
            c30824dm.m125601a(bitSet, 1);
            if (c30957a.m126327g()) {
                c30824dm.mo125529a(c30957a.f119288b);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30957a c30957a) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30957a.f119287a = c30824dm.mo125560z();
            c30957a.m126316a(true);
            c30957a.f119289c = c30824dm.mo125560z();
            c30957a.m126322c(true);
            c30957a.f119290d = c30824dm.mo125558x();
            c30957a.m126323d(true);
            if (c30824dm.m125602b(1).get(0)) {
                c30957a.f119288b = c30824dm.mo125560z();
                c30957a.m126319b(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    public static class d implements InterfaceC30827dp {
        private d() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30827dp
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo125359b() {
            return new c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    public enum e implements InterfaceC30799co {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");


        /* renamed from: e */
        private static final Map<String, e> f119297e = new HashMap();

        /* renamed from: f */
        private final short f119299f;

        /* renamed from: g */
        private final String f119300g;

        /* renamed from: a */
        public static e m126341a(int i11) {
            if (i11 == 1) {
                return DOMAIN;
            }
            if (i11 == 2) {
                return OLD_ID;
            }
            if (i11 == 3) {
                return NEW_ID;
            }
            if (i11 != 4) {
                return null;
            }
            return TS;
        }

        /* renamed from: b */
        public static e m126343b(int i11) {
            e eVarM126341a = m126341a(i11);
            if (eVarM126341a != null) {
                return eVarM126341a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                f119297e.put(eVar.mo125367b(), eVar);
            }
        }

        e(short s11, String str) {
            this.f119299f = s11;
            this.f119300g = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f119300g;
        }

        /* renamed from: a */
        public static e m126342a(String str) {
            return f119297e.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f119299f;
        }
    }

    public C30957a() {
        this.f119291n = (byte) 0;
        this.f119292o = new e[]{e.OLD_ID};
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C30957a deepCopy() {
        return new C30957a(this);
    }

    /* renamed from: b */
    public String m126318b() {
        return this.f119287a;
    }

    /* renamed from: c */
    public void m126321c() {
        this.f119287a = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        this.f119287a = null;
        this.f119288b = null;
        this.f119289c = null;
        m126323d(false);
        this.f119290d = 0L;
    }

    /* renamed from: d */
    public boolean m126324d() {
        return this.f119287a != null;
    }

    /* renamed from: f */
    public void m126326f() {
        this.f119288b = null;
    }

    /* renamed from: i */
    public void m126329i() {
        this.f119289c = null;
    }

    static {
        HashMap map = new HashMap();
        f119285l = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.DOMAIN, (e) new C30804ct("domain", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.OLD_ID, (e) new C30804ct("old_id", (byte) 2, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.NEW_ID, (e) new C30804ct("new_id", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.TS, (e) new C30804ct("ts", (byte) 1, new C30805cu((byte) 10)));
        Map<e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f119278e = mapUnmodifiableMap;
        C30804ct.m125510a(C30957a.class, mapUnmodifiableMap);
    }

    /* renamed from: a */
    public C30957a m126315a(String str) {
        this.f119287a = str;
        return this;
    }

    /* renamed from: b */
    public C30957a m126317b(String str) {
        this.f119288b = str;
        return this;
    }

    /* renamed from: c */
    public C30957a m126320c(String str) {
        this.f119289c = str;
        return this;
    }

    /* renamed from: d */
    public void m126323d(boolean z11) {
        this.f119291n = C30789ce.m125416a(this.f119291n, 0, z11);
    }

    /* renamed from: e */
    public String m126325e() {
        return this.f119288b;
    }

    /* renamed from: g */
    public boolean m126327g() {
        return this.f119288b != null;
    }

    /* renamed from: h */
    public String m126328h() {
        return this.f119289c;
    }

    /* renamed from: j */
    public boolean m126330j() {
        return this.f119289c != null;
    }

    /* renamed from: k */
    public long m126331k() {
        return this.f119290d;
    }

    /* renamed from: l */
    public void m126332l() {
        this.f119291n = C30789ce.m125428b(this.f119291n, 0);
    }

    /* renamed from: m */
    public boolean m126333m() {
        return C30789ce.m125424a(this.f119291n, 0);
    }

    /* renamed from: n */
    public void m126334n() throws C30798cn {
        if (this.f119287a == null) {
            throw new C30819dh("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.f119289c != null) {
            return;
        }
        throw new C30819dh("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119285l.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdJournal(");
        sb2.append("domain:");
        String str = this.f119287a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        if (m126327g()) {
            sb2.append(", ");
            sb2.append("old_id:");
            String str2 = this.f119288b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        sb2.append(", ");
        sb2.append("new_id:");
        String str3 = this.f119289c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("ts:");
        sb2.append(this.f119290d);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119285l.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    /* renamed from: a */
    public void m126316a(boolean z11) {
        if (z11) {
            return;
        }
        this.f119287a = null;
    }

    /* renamed from: b */
    public void m126319b(boolean z11) {
        if (z11) {
            return;
        }
        this.f119288b = null;
    }

    /* renamed from: c */
    public void m126322c(boolean z11) {
        if (z11) {
            return;
        }
        this.f119289c = null;
    }

    public C30957a(String str, String str2, long j11) {
        this();
        this.f119287a = str;
        this.f119289c = str2;
        this.f119290d = j11;
        m126323d(true);
    }

    /* renamed from: a */
    public C30957a m126314a(long j11) {
        this.f119290d = j11;
        m126323d(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i11) {
        return e.m126341a(i11);
    }

    /* renamed from: a */
    private void m126306a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    public C30957a(C30957a c30957a) {
        this.f119291n = (byte) 0;
        this.f119292o = new e[]{e.OLD_ID};
        this.f119291n = c30957a.f119291n;
        if (c30957a.m126324d()) {
            this.f119287a = c30957a.f119287a;
        }
        if (c30957a.m126327g()) {
            this.f119288b = c30957a.f119288b;
        }
        if (c30957a.m126330j()) {
            this.f119289c = c30957a.f119289c;
        }
        this.f119290d = c30957a.f119290d;
    }

    /* renamed from: a */
    private void m126305a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f119291n = (byte) 0;
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }
}
