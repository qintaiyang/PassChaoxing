package com.google.gson.internal;

import ax.C2815a;
import com.google.gson.C26859b;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26858a;
import com.google.gson.InterfaceC26948r;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p052bx.C3031a;
import p052bx.C3033c;
import p1101xw.InterfaceC41489a;
import p1101xw.InterfaceC41492d;
import p1101xw.InterfaceC41493e;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Excluder implements InterfaceC26948r, Cloneable {

    /* renamed from: g */
    public static final double f101246g = -1.0d;

    /* renamed from: h */
    public static final Excluder f101247h = new Excluder();

    /* renamed from: a */
    public double f101248a = -1.0d;

    /* renamed from: b */
    public int f101249b = InterfaceC32369r.f125245u0;

    /* renamed from: c */
    public boolean f101250c = true;

    /* renamed from: d */
    public boolean f101251d;

    /* renamed from: e */
    public List<InterfaceC26858a> f101252e;

    /* renamed from: f */
    public List<InterfaceC26858a> f101253f;

    /* renamed from: n */
    public final boolean m108068n(InterfaceC41492d interfaceC41492d) {
        if (interfaceC41492d != null) {
            return this.f101248a >= interfaceC41492d.value();
        }
        return true;
    }

    /* renamed from: o */
    public final boolean m108069o(InterfaceC41493e interfaceC41493e) {
        if (interfaceC41493e != null) {
            return this.f101248a < interfaceC41493e.value();
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m108061e(Class<?> cls) {
        if (this.f101248a != -1.0d && !m108070p((InterfaceC41492d) cls.getAnnotation(InterfaceC41492d.class), (InterfaceC41493e) cls.getAnnotation(InterfaceC41493e.class))) {
            return true;
        }
        if (this.f101250c || !m108066l(cls)) {
            return m108065k(cls);
        }
        return true;
    }

    /* renamed from: f */
    public final boolean m108062f(Class<?> cls, boolean z11) {
        Iterator<InterfaceC26858a> it = (z11 ? this.f101252e : this.f101253f).iterator();
        while (it.hasNext()) {
            if (it.next().shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m108063g(Field field, boolean z11) {
        InterfaceC41489a interfaceC41489a;
        if ((this.f101249b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f101248a != -1.0d && !m108070p((InterfaceC41492d) field.getAnnotation(InterfaceC41492d.class), (InterfaceC41493e) field.getAnnotation(InterfaceC41493e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f101251d && ((interfaceC41489a = (InterfaceC41489a) field.getAnnotation(InterfaceC41489a.class)) == null || (!z11 ? interfaceC41489a.deserialize() : interfaceC41489a.serialize()))) {
            return true;
        }
        if ((!this.f101250c && m108066l(field.getType())) || m108065k(field.getType())) {
            return true;
        }
        List<InterfaceC26858a> list = z11 ? this.f101252e : this.f101253f;
        if (list.isEmpty()) {
            return false;
        }
        C26859b c26859b = new C26859b(field);
        Iterator<InterfaceC26858a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().m107964a(c26859b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m108065k(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || m108067m(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public Excluder() {
        List<InterfaceC26858a> list = Collections.EMPTY_LIST;
        this.f101252e = list;
        this.f101253f = list;
    }

    @Override // com.google.gson.InterfaceC26948r
    /* renamed from: a */
    public <T> TypeAdapter<T> mo108057a(final Gson gson, final C2815a<T> c2815a) {
        final boolean z11;
        final boolean z12;
        Class<? super T> clsM2968f = c2815a.m2968f();
        boolean zM108061e = m108061e(clsM2968f);
        if (!zM108061e && !m108062f(clsM2968f, true)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!zM108061e && !m108062f(clsM2968f, false)) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (!z11 && !z12) {
            return null;
        }
        return new TypeAdapter<T>() { // from class: com.google.gson.internal.Excluder.1

            /* renamed from: a */
            public TypeAdapter<T> f101254a;

            @Override // com.google.gson.TypeAdapter
            /* renamed from: e */
            public T mo18837e(C3031a c3031a) throws IOException {
                if (!z12) {
                    return m108074j().mo18837e(c3031a);
                }
                c3031a.mo4717I0();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: i */
            public void mo18838i(C3033c c3033c, T t11) throws IOException {
                if (z11) {
                    c3033c.mo4761o0();
                } else {
                    m108074j().mo18838i(c3033c, t11);
                }
            }

            /* renamed from: j */
            public final TypeAdapter<T> m108074j() {
                TypeAdapter<T> typeAdapter = this.f101254a;
                if (typeAdapter != null) {
                    return typeAdapter;
                }
                TypeAdapter<T> typeAdapterM107939v = gson.m107939v(Excluder.this, c2815a);
                this.f101254a = typeAdapterM107939v;
                return typeAdapterM107939v;
            }
        };
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: c */
    public Excluder m108059c() {
        Excluder excluderClone = clone();
        excluderClone.f101250c = false;
        return excluderClone;
    }

    /* renamed from: d */
    public boolean m108060d(Class<?> cls, boolean z11) {
        if (!m108061e(cls) && !m108062f(cls, z11)) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public Excluder m108064j() {
        Excluder excluderClone = clone();
        excluderClone.f101251d = true;
        return excluderClone;
    }

    /* renamed from: l */
    public final boolean m108066l(Class<?> cls) {
        if (cls.isMemberClass() && !m108067m(cls)) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m108067m(Class<?> cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m108070p(InterfaceC41492d interfaceC41492d, InterfaceC41493e interfaceC41493e) {
        if (m108068n(interfaceC41492d) && m108069o(interfaceC41493e)) {
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public Excluder m108071q(InterfaceC26858a interfaceC26858a, boolean z11, boolean z12) {
        Excluder excluderClone = clone();
        if (z11) {
            ArrayList arrayList = new ArrayList(this.f101252e);
            excluderClone.f101252e = arrayList;
            arrayList.add(interfaceC26858a);
        }
        if (z12) {
            ArrayList arrayList2 = new ArrayList(this.f101253f);
            excluderClone.f101253f = arrayList2;
            arrayList2.add(interfaceC26858a);
        }
        return excluderClone;
    }

    /* renamed from: r */
    public Excluder m108072r(int... iArr) {
        Excluder excluderClone = clone();
        excluderClone.f101249b = 0;
        for (int i11 : iArr) {
            excluderClone.f101249b = i11 | excluderClone.f101249b;
        }
        return excluderClone;
    }

    /* renamed from: s */
    public Excluder m108073s(double d11) {
        Excluder excluderClone = clone();
        excluderClone.f101248a = d11;
        return excluderClone;
    }
}
