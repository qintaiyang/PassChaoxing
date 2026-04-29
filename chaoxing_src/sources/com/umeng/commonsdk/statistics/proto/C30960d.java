package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC30818dg;
import com.umeng.analytics.pro.AbstractC30828dq;
import com.umeng.analytics.pro.AbstractC30829dr;
import com.umeng.analytics.pro.C30789ce;
import com.umeng.analytics.pro.C30798cn;
import com.umeng.analytics.pro.C30804ct;
import com.umeng.analytics.pro.C30805cu;
import com.umeng.analytics.pro.C30807cw;
import com.umeng.analytics.pro.C30809cy;
import com.umeng.analytics.pro.C30812da;
import com.umeng.analytics.pro.C30813db;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30960d implements InterfaceC30792ch<C30960d, e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<e, C30804ct> f119339d;

    /* renamed from: e */
    private static final long f119340e = 2846460275012375038L;

    /* renamed from: f */
    private static final C30823dl f119341f = new C30823dl("Imprint");

    /* renamed from: g */
    private static final C30813db f119342g = new C30813db("property", (byte) 13, 1);

    /* renamed from: h */
    private static final C30813db f119343h = new C30813db("version", (byte) 8, 2);

    /* renamed from: i */
    private static final C30813db f119344i = new C30813db("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f119345j;

    /* renamed from: k */
    private static final int f119346k = 0;

    /* renamed from: a */
    public Map<String, C30961e> f119347a;

    /* renamed from: b */
    public int f119348b;

    /* renamed from: c */
    public String f119349c;

    /* renamed from: l */
    private byte f119350l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    public static class a extends AbstractC30828dq<C30960d> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30960d c30960d) throws C30798cn {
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
                            C30821dj.m125597a(abstractC30818dg, b11);
                        } else if (b11 == 11) {
                            c30960d.f119349c = abstractC30818dg.mo125560z();
                            c30960d.m126431c(true);
                        } else {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        }
                    } else if (b11 == 8) {
                        c30960d.f119348b = abstractC30818dg.mo125557w();
                        c30960d.m126429b(true);
                    } else {
                        C30821dj.m125597a(abstractC30818dg, b11);
                    }
                } else if (b11 == 13) {
                    C30815dd c30815ddMo125548n = abstractC30818dg.mo125548n();
                    c30960d.f119347a = new HashMap(c30815ddMo125548n.f118260c * 2);
                    for (int i11 = 0; i11 < c30815ddMo125548n.f118260c; i11++) {
                        String strMo125560z = abstractC30818dg.mo125560z();
                        C30961e c30961e = new C30961e();
                        c30961e.read(abstractC30818dg);
                        c30960d.f119347a.put(strMo125560z, c30961e);
                    }
                    abstractC30818dg.mo125549o();
                    c30960d.m126426a(true);
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
                abstractC30818dg.mo125547m();
            }
            abstractC30818dg.mo125545k();
            if (c30960d.m126436h()) {
                c30960d.m126440l();
                return;
            }
            throw new C30819dh("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30960d c30960d) throws C30798cn {
            c30960d.m126440l();
            abstractC30818dg.mo125528a(C30960d.f119341f);
            if (c30960d.f119347a != null) {
                abstractC30818dg.mo125523a(C30960d.f119342g);
                abstractC30818dg.mo125525a(new C30815dd((byte) 11, (byte) 12, c30960d.f119347a.size()));
                for (Map.Entry<String, C30961e> entry : c30960d.f119347a.entrySet()) {
                    abstractC30818dg.mo125529a(entry.getKey());
                    entry.getValue().write(abstractC30818dg);
                }
                abstractC30818dg.mo125539e();
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125523a(C30960d.f119343h);
            abstractC30818dg.mo125521a(c30960d.f119348b);
            abstractC30818dg.mo125535c();
            if (c30960d.f119349c != null) {
                abstractC30818dg.mo125523a(C30960d.f119344i);
                abstractC30818dg.mo125529a(c30960d.f119349c);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    public static class c extends AbstractC30829dr<C30960d> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30960d c30960d) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30824dm.mo125521a(c30960d.f119347a.size());
            for (Map.Entry<String, C30961e> entry : c30960d.f119347a.entrySet()) {
                c30824dm.mo125529a(entry.getKey());
                entry.getValue().write(c30824dm);
            }
            c30824dm.mo125521a(c30960d.f119348b);
            c30824dm.mo125529a(c30960d.f119349c);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30960d c30960d) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            C30815dd c30815dd = new C30815dd((byte) 11, (byte) 12, c30824dm.mo125557w());
            c30960d.f119347a = new HashMap(c30815dd.f118260c * 2);
            for (int i11 = 0; i11 < c30815dd.f118260c; i11++) {
                String strMo125560z = c30824dm.mo125560z();
                C30961e c30961e = new C30961e();
                c30961e.read(c30824dm);
                c30960d.f119347a.put(strMo125560z, c30961e);
            }
            c30960d.m126426a(true);
            c30960d.f119348b = c30824dm.mo125557w();
            c30960d.m126429b(true);
            c30960d.f119349c = c30824dm.mo125560z();
            c30960d.m126431c(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    public enum e implements InterfaceC30799co {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");


        /* renamed from: d */
        private static final Map<String, e> f119354d = new HashMap();

        /* renamed from: e */
        private final short f119356e;

        /* renamed from: f */
        private final String f119357f;

        /* renamed from: a */
        public static e m126447a(int i11) {
            if (i11 == 1) {
                return PROPERTY;
            }
            if (i11 == 2) {
                return VERSION;
            }
            if (i11 != 3) {
                return null;
            }
            return CHECKSUM;
        }

        /* renamed from: b */
        public static e m126449b(int i11) {
            e eVarM126447a = m126447a(i11);
            if (eVarM126447a != null) {
                return eVarM126447a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                f119354d.put(eVar.mo125367b(), eVar);
            }
        }

        e(short s11, String str) {
            this.f119356e = s11;
            this.f119357f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f119357f;
        }

        /* renamed from: a */
        public static e m126448a(String str) {
            return f119354d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f119356e;
        }
    }

    public C30960d() {
        this.f119350l = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C30960d deepCopy() {
        return new C30960d(this);
    }

    /* renamed from: b */
    public int m126427b() {
        Map<String, C30961e> map = this.f119347a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: c */
    public Map<String, C30961e> m126430c() {
        return this.f119347a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        this.f119347a = null;
        m126429b(false);
        this.f119348b = 0;
        this.f119349c = null;
    }

    /* renamed from: d */
    public void m126432d() {
        this.f119347a = null;
    }

    /* renamed from: j */
    public void m126438j() {
        this.f119349c = null;
    }

    static {
        HashMap map = new HashMap();
        f119345j = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.PROPERTY, (e) new C30804ct("property", (byte) 1, new C30807cw((byte) 13, new C30805cu((byte) 11), new C30809cy((byte) 12, C30961e.class))));
        enumMap.put((EnumMap) e.VERSION, (e) new C30804ct("version", (byte) 1, new C30805cu((byte) 8)));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new C30804ct("checksum", (byte) 1, new C30805cu((byte) 11)));
        Map<e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f119339d = mapUnmodifiableMap;
        C30804ct.m125510a(C30960d.class, mapUnmodifiableMap);
    }

    /* renamed from: a */
    public void m126425a(String str, C30961e c30961e) {
        if (this.f119347a == null) {
            this.f119347a = new HashMap();
        }
        this.f119347a.put(str, c30961e);
    }

    /* renamed from: b */
    public void m126429b(boolean z11) {
        this.f119350l = C30789ce.m125416a(this.f119350l, 0, z11);
    }

    /* renamed from: c */
    public void m126431c(boolean z11) {
        if (z11) {
            return;
        }
        this.f119349c = null;
    }

    /* renamed from: e */
    public boolean m126433e() {
        return this.f119347a != null;
    }

    /* renamed from: f */
    public int m126434f() {
        return this.f119348b;
    }

    /* renamed from: g */
    public void m126435g() {
        this.f119350l = C30789ce.m125428b(this.f119350l, 0);
    }

    /* renamed from: h */
    public boolean m126436h() {
        return C30789ce.m125424a(this.f119350l, 0);
    }

    /* renamed from: i */
    public String m126437i() {
        return this.f119349c;
    }

    /* renamed from: k */
    public boolean m126439k() {
        return this.f119349c != null;
    }

    /* renamed from: l */
    public void m126440l() throws C30798cn {
        if (this.f119347a == null) {
            throw new C30819dh("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.f119349c != null) {
            return;
        }
        throw new C30819dh("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119345j.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Imprint(");
        sb2.append("property:");
        Map<String, C30961e> map = this.f119347a;
        if (map == null) {
            sb2.append("null");
        } else {
            sb2.append(map);
        }
        sb2.append(", ");
        sb2.append("version:");
        sb2.append(this.f119348b);
        sb2.append(", ");
        sb2.append("checksum:");
        String str = this.f119349c;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119345j.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    public C30960d(Map<String, C30961e> map, int i11, String str) {
        this();
        this.f119347a = map;
        this.f119348b = i11;
        m126429b(true);
        this.f119349c = str;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i11) {
        return e.m126447a(i11);
    }

    /* renamed from: a */
    public C30960d m126424a(Map<String, C30961e> map) {
        this.f119347a = map;
        return this;
    }

    /* renamed from: a */
    public void m126426a(boolean z11) {
        if (z11) {
            return;
        }
        this.f119347a = null;
    }

    /* renamed from: a */
    public C30960d m126422a(int i11) {
        this.f119348b = i11;
        m126429b(true);
        return this;
    }

    public C30960d(C30960d c30960d) {
        this.f119350l = (byte) 0;
        this.f119350l = c30960d.f119350l;
        if (c30960d.m126433e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C30961e> entry : c30960d.f119347a.entrySet()) {
                map.put(entry.getKey(), new C30961e(entry.getValue()));
            }
            this.f119347a = map;
        }
        this.f119348b = c30960d.f119348b;
        if (c30960d.m126439k()) {
            this.f119349c = c30960d.f119349c;
        }
    }

    /* renamed from: a */
    public C30960d m126423a(String str) {
        this.f119349c = str;
        return this;
    }

    /* renamed from: a */
    private void m126416a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    /* renamed from: a */
    private void m126415a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f119350l = (byte) 0;
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }
}
