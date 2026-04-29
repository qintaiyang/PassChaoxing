package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC30802cr;
import com.umeng.analytics.pro.InterfaceC30799co;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cr */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30802cr<T extends AbstractC30802cr<?, ?>, F extends InterfaceC30799co> implements InterfaceC30792ch<T, F> {

    /* renamed from: c */
    private static final Map<Class<? extends InterfaceC30826do>, InterfaceC30827dp> f118182c;

    /* renamed from: a */
    protected Object f118183a;

    /* renamed from: b */
    protected F f118184b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.cr$a */
    public static class a extends AbstractC30828dq<AbstractC30802cr> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, AbstractC30802cr abstractC30802cr) throws C30798cn {
            abstractC30802cr.f118184b = null;
            abstractC30802cr.f118183a = null;
            abstractC30818dg.mo125544j();
            C30813db c30813dbMo125546l = abstractC30818dg.mo125546l();
            Object objM125490a = abstractC30802cr.m125490a(abstractC30818dg, c30813dbMo125546l);
            abstractC30802cr.f118183a = objM125490a;
            if (objM125490a != null) {
                abstractC30802cr.f118184b = (F) abstractC30802cr.m125487a(c30813dbMo125546l.f118255c);
            }
            abstractC30818dg.mo125547m();
            abstractC30818dg.mo125546l();
            abstractC30818dg.mo125545k();
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, AbstractC30802cr abstractC30802cr) throws C30798cn {
            if (abstractC30802cr.m125486a() == null || abstractC30802cr.m125495b() == null) {
                throw new C30819dh("Cannot write a TUnion with no set value!");
            }
            abstractC30818dg.mo125528a(abstractC30802cr.m125502d());
            abstractC30818dg.mo125523a(abstractC30802cr.m125500c(abstractC30802cr.f118184b));
            abstractC30802cr.m125494a(abstractC30818dg);
            abstractC30818dg.mo125535c();
            abstractC30818dg.mo125537d();
            abstractC30818dg.mo125534b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.cr$b */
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
    /* renamed from: com.umeng.analytics.pro.cr$c */
    public static class c extends AbstractC30829dr<AbstractC30802cr> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo125357b(AbstractC30818dg abstractC30818dg, AbstractC30802cr abstractC30802cr) throws C30798cn {
            abstractC30802cr.f118184b = null;
            abstractC30802cr.f118183a = null;
            short sMo125556v = abstractC30818dg.mo125556v();
            Object objM125491a = abstractC30802cr.m125491a(abstractC30818dg, sMo125556v);
            abstractC30802cr.f118183a = objM125491a;
            if (objM125491a != null) {
                abstractC30802cr.f118184b = (F) abstractC30802cr.m125487a(sMo125556v);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC30826do
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo125355a(AbstractC30818dg abstractC30818dg, AbstractC30802cr abstractC30802cr) throws C30798cn {
            if (abstractC30802cr.m125486a() == null || abstractC30802cr.m125495b() == null) {
                throw new C30819dh("Cannot write a TUnion with no set value!");
            }
            abstractC30818dg.mo125531a(abstractC30802cr.f118184b.mo125366a());
            abstractC30802cr.m125497b(abstractC30818dg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.cr$d */
    public static class d implements InterfaceC30827dp {
        private d() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30827dp
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo125359b() {
            return new c();
        }
    }

    public AbstractC30802cr() {
        this.f118184b = null;
        this.f118183a = null;
    }

    /* renamed from: a */
    private static Object m125482a(Object obj) {
        return obj instanceof InterfaceC30792ch ? ((InterfaceC30792ch) obj).deepCopy() : obj instanceof ByteBuffer ? C30793ci.m125460d((ByteBuffer) obj) : obj instanceof List ? m125483a((List) obj) : obj instanceof Set ? m125485a((Set) obj) : obj instanceof Map ? m125484a((Map<Object, Object>) obj) : obj;
    }

    /* renamed from: a */
    public abstract F m125487a(short s11);

    /* renamed from: a */
    public abstract Object m125490a(AbstractC30818dg abstractC30818dg, C30813db c30813db) throws C30798cn;

    /* renamed from: a */
    public abstract Object m125491a(AbstractC30818dg abstractC30818dg, short s11) throws C30798cn;

    /* renamed from: a */
    public abstract void m125494a(AbstractC30818dg abstractC30818dg) throws C30798cn;

    /* renamed from: b */
    public Object m125495b() {
        return this.f118183a;
    }

    /* renamed from: b */
    public abstract void m125496b(F f11, Object obj) throws ClassCastException;

    /* renamed from: b */
    public abstract void m125497b(AbstractC30818dg abstractC30818dg) throws C30798cn;

    /* renamed from: c */
    public abstract C30813db m125500c(F f11);

    /* renamed from: c */
    public boolean m125501c() {
        return this.f118184b != null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public final void clear() {
        this.f118184b = null;
        this.f118183a = null;
    }

    /* renamed from: d */
    public abstract C30823dl m125502d();

    static {
        HashMap map = new HashMap();
        f118182c = map;
        map.put(AbstractC30828dq.class, new b());
        map.put(AbstractC30829dr.class, new d());
    }

    /* renamed from: b */
    public boolean m125499b(F f11) {
        return this.f118184b == f11;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void read(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f118182c.get(abstractC30818dg.mo125593D()).mo125359b().mo125357b(abstractC30818dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(getClass().getSimpleName());
        sb2.append(" ");
        if (m125486a() != null) {
            Object objM125495b = m125495b();
            sb2.append(m125500c(m125486a()).f118253a);
            sb2.append(Constants.COLON_SEPARATOR);
            if (objM125495b instanceof ByteBuffer) {
                C30793ci.m125455a((ByteBuffer) objM125495b, sb2);
            } else {
                sb2.append(objM125495b.toString());
            }
        }
        sb2.append(">");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC30792ch
    public void write(AbstractC30818dg abstractC30818dg) throws C30798cn {
        f118182c.get(abstractC30818dg.mo125593D()).mo125359b().mo125355a(abstractC30818dg, this);
    }

    /* renamed from: b */
    public boolean m125498b(int i11) {
        return m125499b((AbstractC30802cr<T, F>) m125487a((short) i11));
    }

    public AbstractC30802cr(F f11, Object obj) throws ClassCastException {
        m125493a((AbstractC30802cr<T, F>) f11, obj);
    }

    public AbstractC30802cr(AbstractC30802cr<T, F> abstractC30802cr) {
        if (abstractC30802cr.getClass().equals(getClass())) {
            this.f118184b = abstractC30802cr.f118184b;
            this.f118183a = m125482a(abstractC30802cr.f118183a);
            return;
        }
        throw new ClassCastException();
    }

    /* renamed from: a */
    private static Map m125484a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(m125482a(entry.getKey()), m125482a(entry.getValue()));
        }
        return map2;
    }

    /* renamed from: a */
    private static Set m125485a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(m125482a(it.next()));
        }
        return hashSet;
    }

    /* renamed from: a */
    private static List m125483a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m125482a(it.next()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public F m125486a() {
        return this.f118184b;
    }

    /* renamed from: a */
    public Object m125489a(F f11) {
        if (f11 == this.f118184b) {
            return m125495b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f11 + " because union's set field is " + this.f118184b);
    }

    /* renamed from: a */
    public Object m125488a(int i11) {
        return m125489a((AbstractC30802cr<T, F>) m125487a((short) i11));
    }

    /* renamed from: a */
    public void m125493a(F f11, Object obj) throws ClassCastException {
        m125496b(f11, obj);
        this.f118184b = f11;
        this.f118183a = obj;
    }

    /* renamed from: a */
    public void m125492a(int i11, Object obj) throws ClassCastException {
        m125493a((AbstractC30802cr<T, F>) m125487a((short) i11), obj);
    }
}
