package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC30818dg;
import com.umeng.analytics.pro.AbstractC30828dq;
import com.umeng.analytics.pro.AbstractC30829dr;
import com.umeng.analytics.pro.C30798cn;
import com.umeng.analytics.pro.C30804ct;
import com.umeng.analytics.pro.C30805cu;
import com.umeng.analytics.pro.C30806cv;
import com.umeng.analytics.pro.C30807cw;
import com.umeng.analytics.pro.C30809cy;
import com.umeng.analytics.pro.C30812da;
import com.umeng.analytics.pro.C30813db;
import com.umeng.analytics.pro.C30814dc;
import com.umeng.analytics.pro.C30815dd;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.proto.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30959c implements InterfaceC30792ch<C30959c, e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<e, C30804ct> f119321d;

    /* renamed from: e */
    private static final long f119322e = -5764118265293965743L;

    /* renamed from: f */
    private static final C30823dl f119323f = new C30823dl("IdTracking");

    /* renamed from: g */
    private static final C30813db f119324g = new C30813db("snapshots", (byte) 13, 1);

    /* renamed from: h */
    private static final C30813db f119325h = new C30813db("journals", (byte) 15, 2);

    /* renamed from: i */
    private static final C30813db f119326i = new C30813db("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f119327j;

    /* renamed from: a */
    public Map<String, C30958b> f119328a;

    /* renamed from: b */
    public List<C30957a> f119329b;

    /* renamed from: c */
    public String f119330c;

    /* renamed from: k */
    private e[] f119331k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    public static class a extends AbstractC30828dq<C30959c> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30959c c30959c) throws C30798cn {
            abstractC30818dg.mo125544j();
            while (true) {
                C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
                byte b11 = c30813dbMo125546l.f118254b;
                if (b11 == 0) {
                    abstractC30818dg.mo125545k();
                    c30959c.m126405n();
                    return;
                }
                short s11 = c30813dbMo125546l.f118255c;
                int i11 = 0;
                if (s11 != 1) {
                    if (s11 != 2) {
                        if (s11 != 3) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        } else if (b11 == 11) {
                            c30959c.f119330c = abstractC30818dg.mo125560z();
                            c30959c.m126394c(true);
                        } else {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        }
                    } else if (b11 == 15) {
                        C30814dc c30814dcMo125550p = abstractC30818dg.mo125550p();
                        c30959c.f119329b = new ArrayList(c30814dcMo125550p.f118257b);
                        while (i11 < c30814dcMo125550p.f118257b) {
                            C30957a c30957a = new C30957a();
                            c30957a.read(abstractC30818dg);
                            c30959c.f119329b.add(c30957a);
                            i11++;
                        }
                        abstractC30818dg.mo125551q();
                        c30959c.m126392b(true);
                    } else {
                        C30821dj.m125597a(abstractC30818dg, b11);
                    }
                } else if (b11 == 13) {
                    C30815dd c30815ddMo125548n = abstractC30818dg.mo125548n();
                    c30959c.f119328a = new HashMap(c30815ddMo125548n.f118260c * 2);
                    while (i11 < c30815ddMo125548n.f118260c) {
                        String strMo125560z = abstractC30818dg.mo125560z();
                        C30958b c30958b = new C30958b();
                        c30958b.read(abstractC30818dg);
                        c30959c.f119328a.put(strMo125560z, c30958b);
                        i11++;
                    }
                    abstractC30818dg.mo125549o();
                    c30959c.m126390a(true);
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
                abstractC30818dg.mo125547m();
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30959c c30959c) throws C30798cn {
            c30959c.m126405n();
            abstractC30818dg.mo125528a(C30959c.f119323f);
            if (c30959c.f119328a != null) {
                abstractC30818dg.mo125523a(C30959c.f119324g);
                abstractC30818dg.mo125525a(new C30815dd((byte) 11, (byte) 12, c30959c.f119328a.size()));
                for (Map.Entry<String, C30958b> entry : c30959c.f119328a.entrySet()) {
                    abstractC30818dg.mo125529a(entry.getKey());
                    entry.getValue().write(abstractC30818dg);
                }
                abstractC30818dg.mo125539e();
                abstractC30818dg.mo125535c();
            }
            if (c30959c.f119329b != null && c30959c.m126401j()) {
                abstractC30818dg.mo125523a(C30959c.f119325h);
                abstractC30818dg.mo125524a(new C30814dc((byte) 12, c30959c.f119329b.size()));
                Iterator<C30957a> it = c30959c.f119329b.iterator();
                while (it.hasNext()) {
                    it.next().write(abstractC30818dg);
                }
                abstractC30818dg.mo125540f();
                abstractC30818dg.mo125535c();
            }
            if (c30959c.f119330c != null && c30959c.m126404m()) {
                abstractC30818dg.mo125523a(C30959c.f119326i);
                abstractC30818dg.mo125529a(c30959c.f119330c);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    public static class c extends AbstractC30829dr<C30959c> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30959c c30959c) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30824dm.mo125521a(c30959c.f119328a.size());
            for (Map.Entry<String, C30958b> entry : c30959c.f119328a.entrySet()) {
                c30824dm.mo125529a(entry.getKey());
                entry.getValue().write(c30824dm);
            }
            BitSet bitSet = new BitSet();
            if (c30959c.m126401j()) {
                bitSet.set(0);
            }
            if (c30959c.m126404m()) {
                bitSet.set(1);
            }
            c30824dm.m125601a(bitSet, 2);
            if (c30959c.m126401j()) {
                c30824dm.mo125521a(c30959c.f119329b.size());
                Iterator<C30957a> it = c30959c.f119329b.iterator();
                while (it.hasNext()) {
                    it.next().write(c30824dm);
                }
            }
            if (c30959c.m126404m()) {
                c30824dm.mo125529a(c30959c.f119330c);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30959c c30959c) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            C30815dd c30815dd = new C30815dd((byte) 11, (byte) 12, c30824dm.mo125557w());
            c30959c.f119328a = new HashMap(c30815dd.f118260c * 2);
            for (int i11 = 0; i11 < c30815dd.f118260c; i11++) {
                String strMo125560z = c30824dm.mo125560z();
                C30958b c30958b = new C30958b();
                c30958b.read(c30824dm);
                c30959c.f119328a.put(strMo125560z, c30958b);
            }
            c30959c.m126390a(true);
            BitSet bitSetM125602b = c30824dm.m125602b(2);
            if (bitSetM125602b.get(0)) {
                C30814dc c30814dc = new C30814dc((byte) 12, c30824dm.mo125557w());
                c30959c.f119329b = new ArrayList(c30814dc.f118257b);
                for (int i12 = 0; i12 < c30814dc.f118257b; i12++) {
                    C30957a c30957a = new C30957a();
                    c30957a.read(c30824dm);
                    c30959c.f119329b.add(c30957a);
                }
                c30959c.m126392b(true);
            }
            if (bitSetM125602b.get(1)) {
                c30959c.f119330c = c30824dm.mo125560z();
                c30959c.m126394c(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    public enum e implements InterfaceC30799co {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");


        /* renamed from: d */
        private static final Map<String, e> f119335d = new HashMap();

        /* renamed from: e */
        private final short f119337e;

        /* renamed from: f */
        private final String f119338f;

        /* renamed from: a */
        public static e m126412a(int i11) {
            if (i11 == 1) {
                return SNAPSHOTS;
            }
            if (i11 == 2) {
                return JOURNALS;
            }
            if (i11 != 3) {
                return null;
            }
            return CHECKSUM;
        }

        /* renamed from: b */
        public static e m126414b(int i11) {
            e eVarM126412a = m126412a(i11);
            if (eVarM126412a != null) {
                return eVarM126412a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                f119335d.put(eVar.mo125367b(), eVar);
            }
        }

        e(short s11, String str) {
            this.f119337e = s11;
            this.f119338f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f119338f;
        }

        /* renamed from: a */
        public static e m126413a(String str) {
            return f119335d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f119337e;
        }
    }

    public C30959c() {
        this.f119331k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C30959c deepCopy() {
        return new C30959c(this);
    }

    /* renamed from: b */
    public int m126391b() {
        Map<String, C30958b> map = this.f119328a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: c */
    public Map<String, C30958b> m126393c() {
        return this.f119328a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        this.f119328a = null;
        this.f119329b = null;
        this.f119330c = null;
    }

    /* renamed from: d */
    public void m126395d() {
        this.f119328a = null;
    }

    /* renamed from: i */
    public void m126400i() {
        this.f119329b = null;
    }

    /* renamed from: l */
    public void m126403l() {
        this.f119330c = null;
    }

    static {
        HashMap map = new HashMap();
        f119327j = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.SNAPSHOTS, (e) new C30804ct("snapshots", (byte) 1, new C30807cw((byte) 13, new C30805cu((byte) 11), new C30809cy((byte) 12, C30958b.class))));
        enumMap.put((EnumMap) e.JOURNALS, (e) new C30804ct("journals", (byte) 2, new C30806cv((byte) 15, new C30809cy((byte) 12, C30957a.class))));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new C30804ct("checksum", (byte) 2, new C30805cu((byte) 11)));
        Map<e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f119321d = mapUnmodifiableMap;
        C30804ct.m125510a(C30959c.class, mapUnmodifiableMap);
    }

    /* renamed from: a */
    public void m126389a(String str, C30958b c30958b) {
        if (this.f119328a == null) {
            this.f119328a = new HashMap();
        }
        this.f119328a.put(str, c30958b);
    }

    /* renamed from: b */
    public void m126392b(boolean z11) {
        if (z11) {
            return;
        }
        this.f119329b = null;
    }

    /* renamed from: c */
    public void m126394c(boolean z11) {
        if (z11) {
            return;
        }
        this.f119330c = null;
    }

    /* renamed from: e */
    public boolean m126396e() {
        return this.f119328a != null;
    }

    /* renamed from: f */
    public int m126397f() {
        List<C30957a> list = this.f119329b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: g */
    public Iterator<C30957a> m126398g() {
        List<C30957a> list = this.f119329b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: h */
    public List<C30957a> m126399h() {
        return this.f119329b;
    }

    /* renamed from: j */
    public boolean m126401j() {
        return this.f119329b != null;
    }

    /* renamed from: k */
    public String m126402k() {
        return this.f119330c;
    }

    /* renamed from: m */
    public boolean m126404m() {
        return this.f119330c != null;
    }

    /* renamed from: n */
    public void m126405n() throws C30798cn {
        if (this.f119328a != null) {
            return;
        }
        throw new C30819dh("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119327j.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdTracking(");
        sb2.append("snapshots:");
        Map<String, C30958b> map = this.f119328a;
        if (map == null) {
            sb2.append("null");
        } else {
            sb2.append(map);
        }
        if (m126401j()) {
            sb2.append(", ");
            sb2.append("journals:");
            List<C30957a> list = this.f119329b;
            if (list == null) {
                sb2.append("null");
            } else {
                sb2.append(list);
            }
        }
        if (m126404m()) {
            sb2.append(", ");
            sb2.append("checksum:");
            String str = this.f119330c;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119327j.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    public C30959c(Map<String, C30958b> map) {
        this();
        this.f119328a = map;
    }

    public C30959c(C30959c c30959c) {
        this.f119331k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (c30959c.m126396e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C30958b> entry : c30959c.f119328a.entrySet()) {
                map.put(entry.getKey(), new C30958b(entry.getValue()));
            }
            this.f119328a = map;
        }
        if (c30959c.m126401j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C30957a> it = c30959c.f119329b.iterator();
            while (it.hasNext()) {
                arrayList.add(new C30957a(it.next()));
            }
            this.f119329b = arrayList;
        }
        if (c30959c.m126404m()) {
            this.f119330c = c30959c.f119330c;
        }
    }

    /* renamed from: a */
    public C30959c m126387a(Map<String, C30958b> map) {
        this.f119328a = map;
        return this;
    }

    /* renamed from: a */
    public void m126390a(boolean z11) {
        if (z11) {
            return;
        }
        this.f119328a = null;
    }

    /* renamed from: a */
    public void m126388a(C30957a c30957a) {
        if (this.f119329b == null) {
            this.f119329b = new ArrayList();
        }
        this.f119329b.add(c30957a);
    }

    /* renamed from: a */
    public C30959c m126386a(List<C30957a> list) {
        this.f119329b = list;
        return this;
    }

    /* renamed from: a */
    public C30959c m126385a(String str) {
        this.f119330c = str;
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i11) {
        return e.m126412a(i11);
    }

    /* renamed from: a */
    private void m126378a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    /* renamed from: a */
    private void m126377a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }
}
