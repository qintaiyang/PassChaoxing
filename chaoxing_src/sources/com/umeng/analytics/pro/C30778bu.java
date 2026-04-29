package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p865pv.C39136a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bu */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30778bu implements InterfaceC30792ch<C30778bu, e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f118053A = 2;

    /* renamed from: B */
    private static final int f118054B = 3;

    /* renamed from: k */
    public static final Map<e, C30804ct> f118055k;

    /* renamed from: l */
    private static final long f118056l = 420342210744516016L;

    /* renamed from: m */
    private static final C30823dl f118057m = new C30823dl("UMEnvelope");

    /* renamed from: n */
    private static final C30813db f118058n = new C30813db("version", (byte) 11, 1);

    /* renamed from: o */
    private static final C30813db f118059o = new C30813db("address", (byte) 11, 2);

    /* renamed from: p */
    private static final C30813db f118060p = new C30813db("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final C30813db f118061q = new C30813db("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final C30813db f118062r = new C30813db("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final C30813db f118063s = new C30813db(C39136a.f142301d, (byte) 8, 6);

    /* renamed from: t */
    private static final C30813db f118064t = new C30813db("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final C30813db f118065u = new C30813db("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final C30813db f118066v = new C30813db("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final C30813db f118067w = new C30813db("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f118068x;

    /* renamed from: y */
    private static final int f118069y = 0;

    /* renamed from: z */
    private static final int f118070z = 1;

    /* renamed from: C */
    private byte f118071C;

    /* renamed from: D */
    private e[] f118072D;

    /* renamed from: a */
    public String f118073a;

    /* renamed from: b */
    public String f118074b;

    /* renamed from: c */
    public String f118075c;

    /* renamed from: d */
    public int f118076d;

    /* renamed from: e */
    public int f118077e;

    /* renamed from: f */
    public int f118078f;

    /* renamed from: g */
    public ByteBuffer f118079g;

    /* renamed from: h */
    public String f118080h;

    /* renamed from: i */
    public String f118081i;

    /* renamed from: j */
    public int f118082j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bu$a */
    public static class a extends AbstractC30828dq<C30778bu> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30778bu c30778bu) throws C30798cn {
            abstractC30818dg.mo125544j();
            while (true) {
                C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
                byte b11 = c30813dbMo125546l.f118254b;
                if (b11 == 0) {
                    abstractC30818dg.mo125545k();
                    if (!c30778bu.m125340m()) {
                        throw new C30819dh("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!c30778bu.m125343p()) {
                        throw new C30819dh("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (c30778bu.m125346s()) {
                        c30778bu.m125305G();
                        return;
                    }
                    throw new C30819dh("Required field 'length' was not found in serialized data! Struct: " + toString());
                }
                switch (c30813dbMo125546l.f118255c) {
                    case 1:
                        if (b11 != 11) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118073a = abstractC30818dg.mo125560z();
                            c30778bu.m125311a(true);
                            break;
                        }
                    case 2:
                        if (b11 != 11) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118074b = abstractC30818dg.mo125560z();
                            c30778bu.m125315b(true);
                            break;
                        }
                    case 3:
                        if (b11 != 11) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118075c = abstractC30818dg.mo125560z();
                            c30778bu.m125319c(true);
                            break;
                        }
                    case 4:
                        if (b11 != 8) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118076d = abstractC30818dg.mo125557w();
                            c30778bu.m125322d(true);
                            break;
                        }
                    case 5:
                        if (b11 != 8) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118077e = abstractC30818dg.mo125557w();
                            c30778bu.m125327e(true);
                            break;
                        }
                    case 6:
                        if (b11 != 8) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118078f = abstractC30818dg.mo125557w();
                            c30778bu.m125329f(true);
                            break;
                        }
                    case 7:
                        if (b11 != 11) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118079g = abstractC30818dg.mo125517A();
                            c30778bu.m125330g(true);
                            break;
                        }
                    case 8:
                        if (b11 != 11) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118080h = abstractC30818dg.mo125560z();
                            c30778bu.m125333h(true);
                            break;
                        }
                    case 9:
                        if (b11 != 11) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118081i = abstractC30818dg.mo125560z();
                            c30778bu.m125335i(true);
                            break;
                        }
                    case 10:
                        if (b11 != 8) {
                            C30821dj.m125597a(abstractC30818dg, b11);
                            break;
                        } else {
                            c30778bu.f118082j = abstractC30818dg.mo125557w();
                            c30778bu.m125336j(true);
                            break;
                        }
                    default:
                        C30821dj.m125597a(abstractC30818dg, b11);
                        break;
                }
                abstractC30818dg.mo125547m();
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30778bu c30778bu) throws C30798cn {
            c30778bu.m125305G();
            abstractC30818dg.mo125528a(C30778bu.f118057m);
            if (c30778bu.f118073a != null) {
                abstractC30818dg.mo125523a(C30778bu.f118058n);
                abstractC30818dg.mo125529a(c30778bu.f118073a);
                abstractC30818dg.mo125535c();
            }
            if (c30778bu.f118074b != null) {
                abstractC30818dg.mo125523a(C30778bu.f118059o);
                abstractC30818dg.mo125529a(c30778bu.f118074b);
                abstractC30818dg.mo125535c();
            }
            if (c30778bu.f118075c != null) {
                abstractC30818dg.mo125523a(C30778bu.f118060p);
                abstractC30818dg.mo125529a(c30778bu.f118075c);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125523a(C30778bu.f118061q);
            abstractC30818dg.mo125521a(c30778bu.f118076d);
            abstractC30818dg.mo125535c();
            abstractC30818dg.mo125523a(C30778bu.f118062r);
            abstractC30818dg.mo125521a(c30778bu.f118077e);
            abstractC30818dg.mo125535c();
            abstractC30818dg.mo125523a(C30778bu.f118063s);
            abstractC30818dg.mo125521a(c30778bu.f118078f);
            abstractC30818dg.mo125535c();
            if (c30778bu.f118079g != null) {
                abstractC30818dg.mo125523a(C30778bu.f118064t);
                abstractC30818dg.mo125530a(c30778bu.f118079g);
                abstractC30818dg.mo125535c();
            }
            if (c30778bu.f118080h != null) {
                abstractC30818dg.mo125523a(C30778bu.f118065u);
                abstractC30818dg.mo125529a(c30778bu.f118080h);
                abstractC30818dg.mo125535c();
            }
            if (c30778bu.f118081i != null) {
                abstractC30818dg.mo125523a(C30778bu.f118066v);
                abstractC30818dg.mo125529a(c30778bu.f118081i);
                abstractC30818dg.mo125535c();
            }
            if (c30778bu.m125304F()) {
                abstractC30818dg.mo125523a(C30778bu.f118067w);
                abstractC30818dg.mo125521a(c30778bu.f118082j);
                abstractC30818dg.mo125535c();
            }
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bu$b */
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
    /* renamed from: com.umeng.analytics.pro.bu$c */
    public static class c extends AbstractC30829dr<C30778bu> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, C30778bu c30778bu) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30824dm.mo125529a(c30778bu.f118073a);
            c30824dm.mo125529a(c30778bu.f118074b);
            c30824dm.mo125529a(c30778bu.f118075c);
            c30824dm.mo125521a(c30778bu.f118076d);
            c30824dm.mo125521a(c30778bu.f118077e);
            c30824dm.mo125521a(c30778bu.f118078f);
            c30824dm.mo125530a(c30778bu.f118079g);
            c30824dm.mo125529a(c30778bu.f118080h);
            c30824dm.mo125529a(c30778bu.f118081i);
            BitSet bitSet = new BitSet();
            if (c30778bu.m125304F()) {
                bitSet.set(0);
            }
            c30824dm.m125601a(bitSet, 1);
            if (c30778bu.m125304F()) {
                c30824dm.mo125521a(c30778bu.f118082j);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, C30778bu c30778bu) throws C30798cn {
            C30824dm c30824dm = (C30824dm) abstractC30818dg;
            c30778bu.f118073a = c30824dm.mo125560z();
            c30778bu.m125311a(true);
            c30778bu.f118074b = c30824dm.mo125560z();
            c30778bu.m125315b(true);
            c30778bu.f118075c = c30824dm.mo125560z();
            c30778bu.m125319c(true);
            c30778bu.f118076d = c30824dm.mo125557w();
            c30778bu.m125322d(true);
            c30778bu.f118077e = c30824dm.mo125557w();
            c30778bu.m125327e(true);
            c30778bu.f118078f = c30824dm.mo125557w();
            c30778bu.m125329f(true);
            c30778bu.f118079g = c30824dm.mo125517A();
            c30778bu.m125330g(true);
            c30778bu.f118080h = c30824dm.mo125560z();
            c30778bu.m125333h(true);
            c30778bu.f118081i = c30824dm.mo125560z();
            c30778bu.m125335i(true);
            if (c30824dm.m125602b(1).get(0)) {
                c30778bu.f118082j = c30824dm.mo125557w();
                c30778bu.m125336j(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bu$d */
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
    /* renamed from: com.umeng.analytics.pro.bu$e */
    public enum e implements InterfaceC30799co {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, "signature"),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, C39136a.f142301d),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");


        /* renamed from: k */
        private static final Map<String, e> f118093k = new HashMap();

        /* renamed from: l */
        private final short f118095l;

        /* renamed from: m */
        private final String f118096m;

        /* renamed from: a */
        public static e m125363a(int i11) {
            switch (i11) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        /* renamed from: b */
        public static e m125365b(int i11) {
            e eVarM125363a = m125363a(i11);
            if (eVarM125363a != null) {
                return eVarM125363a;
            }
            throw new IllegalArgumentException("Field " + i11 + " doesn't exist!");
        }

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                f118093k.put(eVar.mo125367b(), eVar);
            }
        }

        e(short s11, String str) {
            this.f118095l = s11;
            this.f118096m = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: b */
        public String mo125367b() {
            return this.f118096m;
        }

        /* renamed from: a */
        public static e m125364a(String str) {
            return f118093k.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC30799co
        /* renamed from: a */
        public short mo125366a() {
            return this.f118095l;
        }
    }

    public C30778bu() {
        this.f118071C = (byte) 0;
        this.f118072D = new e[]{e.CODEX};
    }

    /* renamed from: B */
    public void m125300B() {
        this.f118081i = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C30778bu deepCopy() {
        return new C30778bu(this);
    }

    /* renamed from: b */
    public String m125314b() {
        return this.f118073a;
    }

    /* renamed from: c */
    public void m125318c() {
        this.f118073a = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void clear() {
        this.f118073a = null;
        this.f118074b = null;
        this.f118075c = null;
        m125322d(false);
        this.f118076d = 0;
        m125327e(false);
        this.f118077e = 0;
        m125329f(false);
        this.f118078f = 0;
        this.f118079g = null;
        this.f118080h = null;
        this.f118081i = null;
        m125336j(false);
        this.f118082j = 0;
    }

    /* renamed from: d */
    public boolean m125323d() {
        return this.f118073a != null;
    }

    /* renamed from: e */
    public String m125326e() {
        return this.f118074b;
    }

    /* renamed from: f */
    public void m125328f() {
        this.f118074b = null;
    }

    /* renamed from: g */
    public boolean m125331g() {
        return this.f118074b != null;
    }

    /* renamed from: h */
    public String m125332h() {
        return this.f118075c;
    }

    /* renamed from: i */
    public void m125334i() {
        this.f118075c = null;
    }

    /* renamed from: j */
    public boolean m125337j() {
        return this.f118075c != null;
    }

    /* renamed from: v */
    public void m125349v() {
        this.f118079g = null;
    }

    /* renamed from: y */
    public void m125352y() {
        this.f118080h = null;
    }

    static {
        HashMap map = new HashMap();
        f118068x = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.VERSION, (e) new C30804ct("version", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.ADDRESS, (e) new C30804ct("address", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.SIGNATURE, (e) new C30804ct("signature", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.SERIAL_NUM, (e) new C30804ct("serial_num", (byte) 1, new C30805cu((byte) 8)));
        enumMap.put((EnumMap) e.TS_SECS, (e) new C30804ct("ts_secs", (byte) 1, new C30805cu((byte) 8)));
        enumMap.put((EnumMap) e.LENGTH, (e) new C30804ct(C39136a.f142301d, (byte) 1, new C30805cu((byte) 8)));
        enumMap.put((EnumMap) e.ENTITY, (e) new C30804ct("entity", (byte) 1, new C30805cu((byte) 11, true)));
        enumMap.put((EnumMap) e.GUID, (e) new C30804ct("guid", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new C30804ct("checksum", (byte) 1, new C30805cu((byte) 11)));
        enumMap.put((EnumMap) e.CODEX, (e) new C30804ct("codex", (byte) 2, new C30805cu((byte) 8)));
        Map<e, C30804ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f118055k = mapUnmodifiableMap;
        C30804ct.m125510a(C30778bu.class, mapUnmodifiableMap);
    }

    /* renamed from: A */
    public String m125299A() {
        return this.f118081i;
    }

    /* renamed from: C */
    public boolean m125301C() {
        return this.f118081i != null;
    }

    /* renamed from: D */
    public int m125302D() {
        return this.f118082j;
    }

    /* renamed from: E */
    public void m125303E() {
        this.f118071C = C30789ce.m125428b(this.f118071C, 3);
    }

    /* renamed from: F */
    public boolean m125304F() {
        return C30789ce.m125424a(this.f118071C, 3);
    }

    /* renamed from: G */
    public void m125305G() throws C30798cn {
        if (this.f118073a == null) {
            throw new C30819dh("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f118074b == null) {
            throw new C30819dh("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.f118075c == null) {
            throw new C30819dh("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.f118079g == null) {
            throw new C30819dh("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.f118080h == null) {
            throw new C30819dh("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.f118081i != null) {
            return;
        }
        throw new C30819dh("Required field 'checksum' was not present! Struct: " + toString());
    }

    /* renamed from: a */
    public C30778bu m125308a(String str) {
        this.f118073a = str;
        return this;
    }

    /* renamed from: b */
    public C30778bu m125313b(String str) {
        this.f118074b = str;
        return this;
    }

    /* renamed from: c */
    public C30778bu m125317c(String str) {
        this.f118075c = str;
        return this;
    }

    /* renamed from: d */
    public void m125322d(boolean z11) {
        this.f118071C = C30789ce.m125416a(this.f118071C, 0, z11);
    }

    /* renamed from: e */
    public void m125327e(boolean z11) {
        this.f118071C = C30789ce.m125416a(this.f118071C, 1, z11);
    }

    /* renamed from: f */
    public void m125329f(boolean z11) {
        this.f118071C = C30789ce.m125416a(this.f118071C, 2, z11);
    }

    /* renamed from: g */
    public void m125330g(boolean z11) {
        if (z11) {
            return;
        }
        this.f118079g = null;
    }

    /* renamed from: h */
    public void m125333h(boolean z11) {
        if (z11) {
            return;
        }
        this.f118080h = null;
    }

    /* renamed from: i */
    public void m125335i(boolean z11) {
        if (z11) {
            return;
        }
        this.f118081i = null;
    }

    /* renamed from: j */
    public void m125336j(boolean z11) {
        this.f118071C = C30789ce.m125416a(this.f118071C, 3, z11);
    }

    /* renamed from: k */
    public int m125338k() {
        return this.f118076d;
    }

    /* renamed from: l */
    public void m125339l() {
        this.f118071C = C30789ce.m125428b(this.f118071C, 0);
    }

    /* renamed from: m */
    public boolean m125340m() {
        return C30789ce.m125424a(this.f118071C, 0);
    }

    /* renamed from: n */
    public int m125341n() {
        return this.f118077e;
    }

    /* renamed from: o */
    public void m125342o() {
        this.f118071C = C30789ce.m125428b(this.f118071C, 1);
    }

    /* renamed from: p */
    public boolean m125343p() {
        return C30789ce.m125424a(this.f118071C, 1);
    }

    /* renamed from: q */
    public int m125344q() {
        return this.f118078f;
    }

    /* renamed from: r */
    public void m125345r() {
        this.f118071C = C30789ce.m125428b(this.f118071C, 2);
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f118068x.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    /* renamed from: s */
    public boolean m125346s() {
        return C30789ce.m125424a(this.f118071C, 2);
    }

    /* renamed from: t */
    public byte[] m125347t() {
        m125309a(C30793ci.m125459c(this.f118079g));
        ByteBuffer byteBuffer = this.f118079g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UMEnvelope(");
        sb2.append("version:");
        String str = this.f118073a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("address:");
        String str2 = this.f118074b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("signature:");
        String str3 = this.f118075c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("serial_num:");
        sb2.append(this.f118076d);
        sb2.append(", ");
        sb2.append("ts_secs:");
        sb2.append(this.f118077e);
        sb2.append(", ");
        sb2.append("length:");
        sb2.append(this.f118078f);
        sb2.append(", ");
        sb2.append("entity:");
        ByteBuffer byteBuffer = this.f118079g;
        if (byteBuffer == null) {
            sb2.append("null");
        } else {
            C30793ci.m125455a(byteBuffer, sb2);
        }
        sb2.append(", ");
        sb2.append("guid:");
        String str4 = this.f118080h;
        if (str4 == null) {
            sb2.append("null");
        } else {
            sb2.append(str4);
        }
        sb2.append(", ");
        sb2.append("checksum:");
        String str5 = this.f118081i;
        if (str5 == null) {
            sb2.append("null");
        } else {
            sb2.append(str5);
        }
        if (m125304F()) {
            sb2.append(", ");
            sb2.append("codex:");
            sb2.append(this.f118082j);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: u */
    public ByteBuffer m125348u() {
        return this.f118079g;
    }

    /* renamed from: w */
    public boolean m125350w() {
        return this.f118079g != null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f118068x.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    /* renamed from: x */
    public String m125351x() {
        return this.f118080h;
    }

    /* renamed from: z */
    public boolean m125353z() {
        return this.f118080h != null;
    }

    /* renamed from: a */
    public void m125311a(boolean z11) {
        if (z11) {
            return;
        }
        this.f118073a = null;
    }

    /* renamed from: b */
    public void m125315b(boolean z11) {
        if (z11) {
            return;
        }
        this.f118074b = null;
    }

    /* renamed from: c */
    public void m125319c(boolean z11) {
        if (z11) {
            return;
        }
        this.f118075c = null;
    }

    /* renamed from: d */
    public C30778bu m125321d(String str) {
        this.f118080h = str;
        return this;
    }

    /* renamed from: e */
    public C30778bu m125325e(String str) {
        this.f118081i = str;
        return this;
    }

    public C30778bu(String str, String str2, String str3, int i11, int i12, int i13, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f118073a = str;
        this.f118074b = str2;
        this.f118075c = str3;
        this.f118076d = i11;
        m125322d(true);
        this.f118077e = i12;
        m125327e(true);
        this.f118078f = i13;
        m125329f(true);
        this.f118079g = byteBuffer;
        this.f118080h = str4;
        this.f118081i = str5;
    }

    /* renamed from: a */
    public C30778bu m125307a(int i11) {
        this.f118076d = i11;
        m125322d(true);
        return this;
    }

    /* renamed from: b */
    public C30778bu m125312b(int i11) {
        this.f118077e = i11;
        m125327e(true);
        return this;
    }

    /* renamed from: c */
    public C30778bu m125316c(int i11) {
        this.f118078f = i11;
        m125329f(true);
        return this;
    }

    /* renamed from: d */
    public C30778bu m125320d(int i11) {
        this.f118082j = i11;
        m125336j(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i11) {
        return e.m125363a(i11);
    }

    /* renamed from: a */
    public C30778bu m125310a(byte[] bArr) {
        m125309a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public C30778bu m125309a(ByteBuffer byteBuffer) {
        this.f118079g = byteBuffer;
        return this;
    }

    /* renamed from: a */
    private void m125298a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C30812da(new C30830ds(objectOutputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    /* renamed from: a */
    private void m125297a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f118071C = (byte) 0;
            read(new C30812da(new C30830ds(objectInputStream)));
        } catch (C30798cn e11) {
            throw new IOException(e11.getMessage());
        }
    }

    public C30778bu(C30778bu c30778bu) {
        this.f118071C = (byte) 0;
        this.f118072D = new e[]{e.CODEX};
        this.f118071C = c30778bu.f118071C;
        if (c30778bu.m125323d()) {
            this.f118073a = c30778bu.f118073a;
        }
        if (c30778bu.m125331g()) {
            this.f118074b = c30778bu.f118074b;
        }
        if (c30778bu.m125337j()) {
            this.f118075c = c30778bu.f118075c;
        }
        this.f118076d = c30778bu.f118076d;
        this.f118077e = c30778bu.f118077e;
        this.f118078f = c30778bu.f118078f;
        if (c30778bu.m125350w()) {
            this.f118079g = C30793ci.m125460d(c30778bu.f118079g);
        }
        if (c30778bu.m125353z()) {
            this.f118080h = c30778bu.f118080h;
        }
        if (c30778bu.m125301C()) {
            this.f118081i = c30778bu.f118081i;
        }
        this.f118082j = c30778bu.f118082j;
    }
}
