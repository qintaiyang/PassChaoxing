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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30958b implements InterfaceC30792ch<C30958b, e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<e, C30804ct> f119301d;

    /* renamed from: e */
    private static final long f119302e = -6496538196005191531L;

    /* renamed from: f */
    private static final C30823dl f119303f = new C30823dl("IdSnapshot");

    /* renamed from: g */
    private static final C30813db f119304g = new C30813db(HTTP.IDENTITY_CODING, (byte) 11, 1);

    /* renamed from: h */
    private static final C30813db f119305h = new C30813db("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C30813db f119306i = new C30813db("version", (byte) 8, 3);

    /* renamed from: j */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f119307j;

    /* renamed from: k */
    private static final int f119308k = 0;

    /* renamed from: l */
    private static final int f119309l = 1;

    /* renamed from: a */
    public String f119310a;

    /* renamed from: b */
    public long f119311b;

    /* renamed from: c */
    public int f119312c;

    /* renamed from: m */
    private byte f119313m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    public static class a extends AbstractC30828dq<C30958b> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30958b c30958b) throws C30798cn {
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
                        } else if (b11 == 8) {
                            c30958b.f119312c = abstractC30818dg.mo125557w();
                            c30958b.m126359c(true);
                        } else {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        }
                    } else if (b11 == 10) {
                        c30958b.f119311b = abstractC30818dg.mo125558x();
                        c30958b.m126357b(true);
                    } else {
                        C30821dj.m125597a(abstractC30818dg, b11);
                    }
                } else if (b11 == 11) {
                    c30958b.f119310a = abstractC30818dg.mo125560z();
                    c30958b.m126354a(true);
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
                abstractC30818dg.mo125547m();
            }
            abstractC30818dg.mo125545k();
            if (!c30958b.m126363g()) {
                throw new C30819dh("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
            if (c30958b.m126366j()) {
                c30958b.m126367k();
                return;
            }
            throw new C30819dh("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30958b c30958b) throws C30798cn {
            c30958b.m126367k();
            abstractC30818dg.mo125528a(C30958b.f119303f);
            if (c30958b.f119310a != null) {
                abstractC30818dg.mo125523a(C30958b.f119304g);
                abstractC30818dg.mo125529a(c30958b.f119310a);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125523a(C30958b.f119305h);
            abstractC30818dg.mo125522a(c30958b.f119311b);
            abstractC30818dg.mo125535c();
            abstractC30818dg.mo125523a(C30958b.f119306i);
            abstractC30818dg.mo125521a(c30958b.f119312c);
            abstractC30818dg.mo125535c();
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    public static class c extends AbstractC30829dr<C30958b> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30958b c30958b) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30824dm.mo125529a(c30958b.f119310a);
            c30824dm.mo125522a(c30958b.f119311b);
            c30824dm.mo125521a(c30958b.f119312c);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30958b c30958b) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30958b.f119310a = c30824dm.mo125560z();
            c30958b.m126354a(true);
            c30958b.f119311b = c30824dm.mo125558x();
            c30958b.m126357b(true);
            c30958b.f119312c = c30824dm.mo125557w();
            c30958b.m126359c(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    public enum e implements InterfaceC30799co {
        IDENTITY(1, HTTP.IDENTITY_CODING),
        TS(2, "ts"),
        VERSION(3, "version");


        /* renamed from: d */
        private static final Map<String, e> f119317d = new HashMap();

        /* renamed from: e */
        private final short f119319e;

        /* renamed from: f */
        private final String f119320f;

        /* renamed from: a */
        public static e m126374a(int i11) {
            if (i11 == 1) {
                return IDENTITY;
            }
            if (i11 == 2) {
                return TS;
            }
            if (i11 != 3) {
                return null;
            }
            return VERSION;
        }

        /* renamed from: b */
        public static e m126376b(int i11) {
            e eVarM126374a = m126374a(i11);
            if (eVarM126374a != null) {
                return eVarM126374a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                f119317d.put(eVar.mo125367b(), eVar);
            }
        }

        e(short s11, String str) {
            this.f119319e = s11;
            this.f119320f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f119320f;
        }

        /* renamed from: a */
        public static e m126375a(String str) {
            return f119317d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f119319e;
        }
    }

    public C30958b() {
        this.f119313m = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C30958b deepCopy() {
        return new C30958b(this);
    }

    /* renamed from: b */
    public String m126356b() {
        return this.f119310a;
    }

    /* renamed from: c */
    public void m126358c() {
        this.f119310a = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        this.f119310a = null;
        m126357b(false);
        this.f119311b = 0L;
        m126359c(false);
        this.f119312c = 0;
    }

    static {
        HashMap map = new HashMap();
        f119307j = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.IDENTITY, (e) new C30804ct(HTTP.IDENTITY_CODING, (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.TS, (e) new C30804ct("ts", (byte) 1, new C30805cu((byte) 10)));
        enumMap.put((EnumMap) e.VERSION, (e) new C30804ct("version", (byte) 1, new C30805cu((byte) 8)));
        Map<e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f119301d = mapUnmodifiableMap;
        C30804ct.m125510a(C30958b.class, mapUnmodifiableMap);
    }

    /* renamed from: a */
    public C30958b m126353a(String str) {
        this.f119310a = str;
        return this;
    }

    /* renamed from: b */
    public void m126357b(boolean z11) {
        this.f119313m = C30789ce.m125416a(this.f119313m, 0, z11);
    }

    /* renamed from: c */
    public void m126359c(boolean z11) {
        this.f119313m = C30789ce.m125416a(this.f119313m, 1, z11);
    }

    /* renamed from: d */
    public boolean m126360d() {
        return this.f119310a != null;
    }

    /* renamed from: e */
    public long m126361e() {
        return this.f119311b;
    }

    /* renamed from: f */
    public void m126362f() {
        this.f119313m = C30789ce.m125428b(this.f119313m, 0);
    }

    /* renamed from: g */
    public boolean m126363g() {
        return C30789ce.m125424a(this.f119313m, 0);
    }

    /* renamed from: h */
    public int m126364h() {
        return this.f119312c;
    }

    /* renamed from: i */
    public void m126365i() {
        this.f119313m = C30789ce.m125428b(this.f119313m, 1);
    }

    /* renamed from: j */
    public boolean m126366j() {
        return C30789ce.m125424a(this.f119313m, 1);
    }

    /* renamed from: k */
    public void m126367k() throws C30798cn {
        if (this.f119310a != null) {
            return;
        }
        throw new C30819dh("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119307j.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdSnapshot(");
        sb2.append("identity:");
        String str = this.f119310a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("ts:");
        sb2.append(this.f119311b);
        sb2.append(", ");
        sb2.append("version:");
        sb2.append(this.f119312c);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119307j.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    public C30958b(String str, long j11, int i11) {
        this();
        this.f119310a = str;
        this.f119311b = j11;
        m126357b(true);
        this.f119312c = i11;
        m126359c(true);
    }

    /* renamed from: a */
    public void m126354a(boolean z11) {
        if (z11) {
            return;
        }
        this.f119310a = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i11) {
        return e.m126374a(i11);
    }

    /* renamed from: a */
    public C30958b m126352a(long j11) {
        this.f119311b = j11;
        m126357b(true);
        return this;
    }

    /* renamed from: a */
    public C30958b m126351a(int i11) {
        this.f119312c = i11;
        m126359c(true);
        return this;
    }

    /* renamed from: a */
    private void m126345a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    public C30958b(C30958b c30958b) {
        this.f119313m = (byte) 0;
        this.f119313m = c30958b.f119313m;
        if (c30958b.m126360d()) {
            this.f119310a = c30958b.f119310a;
        }
        this.f119311b = c30958b.f119311b;
        this.f119312c = c30958b.f119312c;
    }

    /* renamed from: a */
    private void m126344a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f119313m = (byte) 0;
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }
}
