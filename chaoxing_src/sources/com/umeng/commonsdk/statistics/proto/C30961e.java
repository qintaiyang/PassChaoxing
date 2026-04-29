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
/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30961e implements InterfaceC30792ch<C30961e, e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<e, C30804ct> f119358d;

    /* renamed from: e */
    private static final long f119359e = 7501688097813630241L;

    /* renamed from: f */
    private static final C30823dl f119360f = new C30823dl("ImprintValue");

    /* renamed from: g */
    private static final C30813db f119361g = new C30813db("value", (byte) 11, 1);

    /* renamed from: h */
    private static final C30813db f119362h = new C30813db("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C30813db f119363i = new C30813db("guid", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f119364j;

    /* renamed from: k */
    private static final int f119365k = 0;

    /* renamed from: a */
    public String f119366a;

    /* renamed from: b */
    public long f119367b;

    /* renamed from: c */
    public String f119368c;

    /* renamed from: l */
    private byte f119369l;

    /* renamed from: m */
    private e[] f119370m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    public static class a extends AbstractC30828dq<C30961e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30961e c30961e) throws C30798cn {
            abstractC30818dg.mo125544j();
            while (true) {
                C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
                byte b11 = c30813dbMo125546l.f118254b;
                if (b11 == 0) {
                    abstractC30818dg.mo125545k();
                    c30961e.m126473k();
                    return;
                }
                short s11 = c30813dbMo125546l.f118255c;
                if (s11 != 1) {
                    if (s11 != 2) {
                        if (s11 != 3) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        } else if (b11 == 11) {
                            c30961e.f119368c = abstractC30818dg.mo125560z();
                            c30961e.m126465c(true);
                        } else {
                            C30821dj.m125597a(abstractC30818dg, b11);
                        }
                    } else if (b11 == 10) {
                        c30961e.f119367b = abstractC30818dg.mo125558x();
                        c30961e.m126463b(true);
                    } else {
                        C30821dj.m125597a(abstractC30818dg, b11);
                    }
                } else if (b11 == 11) {
                    c30961e.f119366a = abstractC30818dg.mo125560z();
                    c30961e.m126460a(true);
                } else {
                    C30821dj.m125597a(abstractC30818dg, b11);
                }
                abstractC30818dg.mo125547m();
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30961e c30961e) throws C30798cn {
            c30961e.m126473k();
            abstractC30818dg.mo125528a(C30961e.f119360f);
            if (c30961e.f119366a != null && c30961e.m126466d()) {
                abstractC30818dg.mo125523a(C30961e.f119361g);
                abstractC30818dg.mo125529a(c30961e.f119366a);
                abstractC30818dg.mo125535c();
            }
            if (c30961e.m126469g()) {
                abstractC30818dg.mo125523a(C30961e.f119362h);
                abstractC30818dg.mo125522a(c30961e.f119367b);
                abstractC30818dg.mo125535c();
            }
            if (c30961e.f119368c != null && c30961e.m126472j()) {
                abstractC30818dg.mo125523a(C30961e.f119363i);
                abstractC30818dg.mo125529a(c30961e.f119368c);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    public static class c extends AbstractC30829dr<C30961e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30961e c30961e) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            BitSet bitSet = new BitSet();
            if (c30961e.m126466d()) {
                bitSet.set(0);
            }
            if (c30961e.m126469g()) {
                bitSet.set(1);
            }
            if (c30961e.m126472j()) {
                bitSet.set(2);
            }
            c30824dm.m125601a(bitSet, 3);
            if (c30961e.m126466d()) {
                c30824dm.mo125529a(c30961e.f119366a);
            }
            if (c30961e.m126469g()) {
                c30824dm.mo125522a(c30961e.f119367b);
            }
            if (c30961e.m126472j()) {
                c30824dm.mo125529a(c30961e.f119368c);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30961e c30961e) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            BitSet bitSetM125602b = c30824dm.m125602b(3);
            if (bitSetM125602b.get(0)) {
                c30961e.f119366a = c30824dm.mo125560z();
                c30961e.m126460a(true);
            }
            if (bitSetM125602b.get(1)) {
                c30961e.f119367b = c30824dm.mo125558x();
                c30961e.m126463b(true);
            }
            if (bitSetM125602b.get(2)) {
                c30961e.f119368c = c30824dm.mo125560z();
                c30961e.m126465c(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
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
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    public enum e implements InterfaceC30799co {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");


        /* renamed from: d */
        private static final Map<String, e> f119374d = new HashMap();

        /* renamed from: e */
        private final short f119376e;

        /* renamed from: f */
        private final String f119377f;

        /* renamed from: a */
        public static e m126480a(int i11) {
            if (i11 == 1) {
                return VALUE;
            }
            if (i11 == 2) {
                return TS;
            }
            if (i11 != 3) {
                return null;
            }
            return GUID;
        }

        /* renamed from: b */
        public static e m126482b(int i11) {
            e eVarM126480a = m126480a(i11);
            if (eVarM126480a != null) {
                return eVarM126480a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                f119374d.put(eVar.mo125367b(), eVar);
            }
        }

        e(short s11, String str) {
            this.f119376e = s11;
            this.f119377f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f119377f;
        }

        /* renamed from: a */
        public static e m126481a(String str) {
            return f119374d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f119376e;
        }
    }

    public C30961e() {
        this.f119369l = (byte) 0;
        this.f119370m = new e[]{e.VALUE, e.TS, e.GUID};
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C30961e deepCopy() {
        return new C30961e(this);
    }

    /* renamed from: b */
    public String m126462b() {
        return this.f119366a;
    }

    /* renamed from: c */
    public void m126464c() {
        this.f119366a = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        this.f119366a = null;
        m126463b(false);
        this.f119367b = 0L;
        this.f119368c = null;
    }

    /* renamed from: i */
    public void m126471i() {
        this.f119368c = null;
    }

    static {
        HashMap map = new HashMap();
        f119364j = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.VALUE, (e) new C30804ct("value", (byte) 2, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.TS, (e) new C30804ct("ts", (byte) 2, new C30805cu((byte) 10)));
        enumMap.put((EnumMap) e.GUID, (e) new C30804ct("guid", (byte) 2, new C30805cu((byte) 11)));
        Map<e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f119358d = mapUnmodifiableMap;
        C30804ct.m125510a(C30961e.class, mapUnmodifiableMap);
    }

    /* renamed from: a */
    public C30961e m126459a(String str) {
        this.f119366a = str;
        return this;
    }

    /* renamed from: b */
    public void m126463b(boolean z11) {
        this.f119369l = C30789ce.m125416a(this.f119369l, 0, z11);
    }

    /* renamed from: c */
    public void m126465c(boolean z11) {
        if (z11) {
            return;
        }
        this.f119368c = null;
    }

    /* renamed from: d */
    public boolean m126466d() {
        return this.f119366a != null;
    }

    /* renamed from: e */
    public long m126467e() {
        return this.f119367b;
    }

    /* renamed from: f */
    public void m126468f() {
        this.f119369l = C30789ce.m125428b(this.f119369l, 0);
    }

    /* renamed from: g */
    public boolean m126469g() {
        return C30789ce.m125424a(this.f119369l, 0);
    }

    /* renamed from: h */
    public String m126470h() {
        return this.f119368c;
    }

    /* renamed from: j */
    public boolean m126472j() {
        return this.f119368c != null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119364j.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImprintValue(");
        if (m126466d()) {
            sb2.append("value:");
            String str = this.f119366a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            sb2.append(", ");
        }
        sb2.append("ts:");
        sb2.append(this.f119367b);
        sb2.append(", ");
        sb2.append("guid:");
        String str2 = this.f119368c;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f119364j.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    /* renamed from: a */
    public void m126460a(boolean z11) {
        if (z11) {
            return;
        }
        this.f119366a = null;
    }

    /* renamed from: b */
    public C30961e m126461b(String str) {
        this.f119368c = str;
        return this;
    }

    public C30961e(long j11, String str) {
        this();
        this.f119367b = j11;
        m126463b(true);
        this.f119368c = str;
    }

    /* renamed from: a */
    public C30961e m126458a(long j11) {
        this.f119367b = j11;
        m126463b(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i11) {
        return e.m126480a(i11);
    }

    /* renamed from: a */
    private void m126451a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    public C30961e(C30961e c30961e) {
        this.f119369l = (byte) 0;
        this.f119370m = new e[]{e.VALUE, e.TS, e.GUID};
        this.f119369l = c30961e.f119369l;
        if (c30961e.m126466d()) {
            this.f119366a = c30961e.f119366a;
        }
        this.f119367b = c30961e.f119367b;
        if (c30961e.m126472j()) {
            this.f119368c = c30961e.f119368c;
        }
    }

    /* renamed from: a */
    private void m126450a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f119369l = (byte) 0;
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    /* renamed from: k */
    public void m126473k() throws C30798cn {
    }
}
