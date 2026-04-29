package com.google.gson;

import ax.C2815a;
import com.google.gson.internal.C26873a;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.C26939a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26861d {

    /* renamed from: a */
    public Excluder f101223a;

    /* renamed from: b */
    public LongSerializationPolicy f101224b;

    /* renamed from: c */
    public InterfaceC26860c f101225c;

    /* renamed from: d */
    public final Map<Type, InterfaceC26862e<?>> f101226d;

    /* renamed from: e */
    public final List<InterfaceC26948r> f101227e;

    /* renamed from: f */
    public final List<InterfaceC26948r> f101228f;

    /* renamed from: g */
    public boolean f101229g;

    /* renamed from: h */
    public String f101230h;

    /* renamed from: i */
    public int f101231i;

    /* renamed from: j */
    public int f101232j;

    /* renamed from: k */
    public boolean f101233k;

    /* renamed from: l */
    public boolean f101234l;

    /* renamed from: m */
    public boolean f101235m;

    /* renamed from: n */
    public boolean f101236n;

    /* renamed from: o */
    public boolean f101237o;

    /* renamed from: p */
    public boolean f101238p;

    /* renamed from: q */
    public boolean f101239q;

    /* renamed from: r */
    public InterfaceC26947q f101240r;

    /* renamed from: s */
    public InterfaceC26947q f101241s;

    /* renamed from: t */
    public final LinkedList<ReflectionAccessFilter> f101242t;

    public C26861d() {
        this.f101223a = Excluder.f101247h;
        this.f101224b = LongSerializationPolicy.DEFAULT;
        this.f101225c = FieldNamingPolicy.IDENTITY;
        this.f101226d = new HashMap();
        this.f101227e = new ArrayList();
        this.f101228f = new ArrayList();
        this.f101229g = false;
        this.f101230h = Gson.f101181H;
        this.f101231i = 2;
        this.f101232j = 2;
        this.f101233k = false;
        this.f101234l = false;
        this.f101235m = true;
        this.f101236n = false;
        this.f101237o = false;
        this.f101238p = false;
        this.f101239q = true;
        this.f101240r = Gson.f101183J;
        this.f101241s = Gson.f101184K;
        this.f101242t = new LinkedList<>();
    }

    /* renamed from: B */
    public C26861d m107973B() {
        this.f101236n = true;
        return this;
    }

    /* renamed from: f */
    public C26861d m107980f() {
        this.f101235m = false;
        return this;
    }

    /* renamed from: h */
    public C26861d m107982h() {
        this.f101239q = false;
        return this;
    }

    /* renamed from: i */
    public C26861d m107983i() {
        this.f101233k = true;
        return this;
    }

    /* renamed from: l */
    public C26861d m107986l() {
        this.f101237o = true;
        return this;
    }

    /* renamed from: p */
    public C26861d m107990p() {
        this.f101229g = true;
        return this;
    }

    /* renamed from: q */
    public C26861d m107991q() {
        this.f101234l = true;
        return this;
    }

    /* renamed from: x */
    public C26861d m107998x() {
        this.f101238p = true;
        return this;
    }

    /* renamed from: d */
    public final void m107978d(String str, int i11, int i12, List<InterfaceC26948r> list) {
        InterfaceC26948r interfaceC26948rM108098c;
        InterfaceC26948r interfaceC26948rM108098c2;
        boolean z11 = C26939a.f101480a;
        InterfaceC26948r interfaceC26948rM108097b = null;
        if (str != null && !str.trim().isEmpty()) {
            interfaceC26948rM108098c = DefaultDateTypeAdapter.AbstractC26878b.f101310b.m108098c(str);
            if (z11) {
                interfaceC26948rM108097b = C26939a.f101482c.m108098c(str);
                interfaceC26948rM108098c2 = C26939a.f101481b.m108098c(str);
            } else {
                interfaceC26948rM108098c2 = null;
            }
        } else {
            if (i11 == 2 || i12 == 2) {
                return;
            }
            InterfaceC26948r interfaceC26948rM108097b2 = DefaultDateTypeAdapter.AbstractC26878b.f101310b.m108097b(i11, i12);
            if (z11) {
                interfaceC26948rM108097b = C26939a.f101482c.m108097b(i11, i12);
                InterfaceC26948r interfaceC26948rM108097b3 = C26939a.f101481b.m108097b(i11, i12);
                interfaceC26948rM108098c = interfaceC26948rM108097b2;
                interfaceC26948rM108098c2 = interfaceC26948rM108097b3;
            } else {
                interfaceC26948rM108098c = interfaceC26948rM108097b2;
                interfaceC26948rM108098c2 = null;
            }
        }
        list.add(interfaceC26948rM108098c);
        if (z11) {
            list.add(interfaceC26948rM108097b);
            list.add(interfaceC26948rM108098c2);
        }
    }

    /* renamed from: e */
    public Gson m107979e() {
        List<InterfaceC26948r> arrayList = new ArrayList<>(this.f101227e.size() + this.f101228f.size() + 3);
        arrayList.addAll(this.f101227e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f101228f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m107978d(this.f101230h, this.f101231i, this.f101232j, arrayList);
        return new Gson(this.f101223a, this.f101225c, new HashMap(this.f101226d), this.f101229g, this.f101233k, this.f101237o, this.f101235m, this.f101236n, this.f101238p, this.f101234l, this.f101239q, this.f101224b, this.f101230h, this.f101231i, this.f101232j, new ArrayList(this.f101227e), new ArrayList(this.f101228f), arrayList, this.f101240r, this.f101241s, new ArrayList(this.f101242t));
    }

    /* renamed from: g */
    public C26861d m107981g() {
        this.f101223a = this.f101223a.m108059c();
        return this;
    }

    /* renamed from: k */
    public C26861d m107985k() {
        this.f101223a = this.f101223a.m108064j();
        return this;
    }

    /* renamed from: r */
    public C26861d m107992r(int i11) {
        this.f101231i = i11;
        this.f101230h = null;
        return this;
    }

    /* renamed from: s */
    public C26861d m107993s(int i11, int i12) {
        this.f101231i = i11;
        this.f101232j = i12;
        this.f101230h = null;
        return this;
    }

    /* renamed from: t */
    public C26861d m107994t(String str) {
        this.f101230h = str;
        return this;
    }

    /* renamed from: A */
    public C26861d m107972A(InterfaceC26947q interfaceC26947q) {
        Objects.requireNonNull(interfaceC26947q);
        this.f101240r = interfaceC26947q;
        return this;
    }

    /* renamed from: C */
    public C26861d m107974C(double d11) {
        if (!Double.isNaN(d11) && d11 >= 0.0d) {
            this.f101223a = this.f101223a.m108073s(d11);
            return this;
        }
        throw new IllegalArgumentException("Invalid version: " + d11);
    }

    /* renamed from: a */
    public C26861d m107975a(InterfaceC26858a interfaceC26858a) {
        Objects.requireNonNull(interfaceC26858a);
        this.f101223a = this.f101223a.m108071q(interfaceC26858a, false, true);
        return this;
    }

    /* renamed from: b */
    public C26861d m107976b(ReflectionAccessFilter reflectionAccessFilter) {
        Objects.requireNonNull(reflectionAccessFilter);
        this.f101242t.addFirst(reflectionAccessFilter);
        return this;
    }

    /* renamed from: c */
    public C26861d m107977c(InterfaceC26858a interfaceC26858a) {
        Objects.requireNonNull(interfaceC26858a);
        this.f101223a = this.f101223a.m108071q(interfaceC26858a, true, false);
        return this;
    }

    /* renamed from: j */
    public C26861d m107984j(int... iArr) {
        Objects.requireNonNull(iArr);
        this.f101223a = this.f101223a.m108072r(iArr);
        return this;
    }

    /* renamed from: m */
    public C26861d m107987m(Type type, Object obj) {
        boolean z11;
        Objects.requireNonNull(type);
        boolean z12 = obj instanceof InterfaceC26945o;
        if (!z12 && !(obj instanceof InterfaceC26865h) && !(obj instanceof InterfaceC26862e) && !(obj instanceof TypeAdapter)) {
            z11 = false;
        } else {
            z11 = true;
        }
        C26873a.m108080a(z11);
        if (obj instanceof InterfaceC26862e) {
            this.f101226d.put(type, (InterfaceC26862e) obj);
        }
        if (z12 || (obj instanceof InterfaceC26865h)) {
            this.f101227e.add(TreeTypeAdapter.m108133m(C2815a.m2961c(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f101227e.add(TypeAdapters.m108137a(C2815a.m2961c(type), (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: n */
    public C26861d m107988n(InterfaceC26948r interfaceC26948r) {
        Objects.requireNonNull(interfaceC26948r);
        this.f101227e.add(interfaceC26948r);
        return this;
    }

    /* renamed from: o */
    public C26861d m107989o(Class<?> cls, Object obj) {
        boolean z11;
        Objects.requireNonNull(cls);
        boolean z12 = obj instanceof InterfaceC26945o;
        if (!z12 && !(obj instanceof InterfaceC26865h) && !(obj instanceof TypeAdapter)) {
            z11 = false;
        } else {
            z11 = true;
        }
        C26873a.m108080a(z11);
        if ((obj instanceof InterfaceC26865h) || z12) {
            this.f101228f.add(TreeTypeAdapter.m108134n(cls, obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f101227e.add(TypeAdapters.m108141e(cls, (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: u */
    public C26861d m107995u(InterfaceC26858a... interfaceC26858aArr) {
        Objects.requireNonNull(interfaceC26858aArr);
        for (InterfaceC26858a interfaceC26858a : interfaceC26858aArr) {
            this.f101223a = this.f101223a.m108071q(interfaceC26858a, true, true);
        }
        return this;
    }

    /* renamed from: v */
    public C26861d m107996v(FieldNamingPolicy fieldNamingPolicy) {
        return m107997w(fieldNamingPolicy);
    }

    /* renamed from: w */
    public C26861d m107997w(InterfaceC26860c interfaceC26860c) {
        Objects.requireNonNull(interfaceC26860c);
        this.f101225c = interfaceC26860c;
        return this;
    }

    /* renamed from: y */
    public C26861d m107999y(LongSerializationPolicy longSerializationPolicy) {
        Objects.requireNonNull(longSerializationPolicy);
        this.f101224b = longSerializationPolicy;
        return this;
    }

    /* renamed from: z */
    public C26861d m108000z(InterfaceC26947q interfaceC26947q) {
        Objects.requireNonNull(interfaceC26947q);
        this.f101241s = interfaceC26947q;
        return this;
    }

    public C26861d(Gson gson) {
        this.f101223a = Excluder.f101247h;
        this.f101224b = LongSerializationPolicy.DEFAULT;
        this.f101225c = FieldNamingPolicy.IDENTITY;
        HashMap map = new HashMap();
        this.f101226d = map;
        ArrayList arrayList = new ArrayList();
        this.f101227e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f101228f = arrayList2;
        this.f101229g = false;
        this.f101230h = Gson.f101181H;
        this.f101231i = 2;
        this.f101232j = 2;
        this.f101233k = false;
        this.f101234l = false;
        this.f101235m = true;
        this.f101236n = false;
        this.f101237o = false;
        this.f101238p = false;
        this.f101239q = true;
        this.f101240r = Gson.f101183J;
        this.f101241s = Gson.f101184K;
        LinkedList<ReflectionAccessFilter> linkedList = new LinkedList<>();
        this.f101242t = linkedList;
        this.f101223a = gson.f101192f;
        this.f101225c = gson.f101193g;
        map.putAll(gson.f101194h);
        this.f101229g = gson.f101195i;
        this.f101233k = gson.f101196j;
        this.f101237o = gson.f101197k;
        this.f101235m = gson.f101198l;
        this.f101236n = gson.f101199m;
        this.f101238p = gson.f101200n;
        this.f101234l = gson.f101201o;
        this.f101224b = gson.f101206t;
        this.f101230h = gson.f101203q;
        this.f101231i = gson.f101204r;
        this.f101232j = gson.f101205s;
        arrayList.addAll(gson.f101207u);
        arrayList2.addAll(gson.f101208v);
        this.f101239q = gson.f101202p;
        this.f101240r = gson.f101209w;
        this.f101241s = gson.f101210x;
        linkedList.addAll(gson.f101211y);
    }
}
