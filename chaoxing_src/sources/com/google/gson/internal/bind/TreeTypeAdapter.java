package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.AbstractC26866i;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26864g;
import com.google.gson.InterfaceC26865h;
import com.google.gson.InterfaceC26944n;
import com.google.gson.InterfaceC26945o;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C26873a;
import com.google.gson.internal.C26933k;
import java.io.IOException;
import java.lang.reflect.Type;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    /* renamed from: a */
    public final InterfaceC26945o<T> f101353a;

    /* renamed from: b */
    public final InterfaceC26865h<T> f101354b;

    /* renamed from: c */
    public final Gson f101355c;

    /* renamed from: d */
    public final C2815a<T> f101356d;

    /* renamed from: e */
    public final InterfaceC26948r f101357e;

    /* renamed from: f */
    public final TreeTypeAdapter<T>.C26886b f101358f;

    /* renamed from: g */
    public final boolean f101359g;

    /* renamed from: h */
    public volatile TypeAdapter<T> f101360h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleTypeFactory implements InterfaceC26948r {

        /* renamed from: a */
        public final C2815a<?> f101361a;

        /* renamed from: b */
        public final boolean f101362b;

        /* renamed from: c */
        public final Class<?> f101363c;

        /* renamed from: d */
        public final InterfaceC26945o<?> f101364d;

        /* renamed from: e */
        public final InterfaceC26865h<?> f101365e;

        @Override // com.google.gson.InterfaceC26948r
        /* renamed from: a */
        public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
            C2815a<?> c2815a2 = this.f101361a;
            if (c2815a2 != null ? c2815a2.equals(c2815a) || (this.f101362b && this.f101361a.m2969g() == c2815a.m2968f()) : this.f101363c.isAssignableFrom(c2815a.m2968f())) {
                return new TreeTypeAdapter(this.f101364d, this.f101365e, gson, c2815a, this);
            }
            return null;
        }

        public SingleTypeFactory(Object obj, C2815a<?> c2815a, boolean z11, Class<?> cls) {
            InterfaceC26945o<?> interfaceC26945o;
            boolean z12;
            if (obj instanceof InterfaceC26945o) {
                interfaceC26945o = (InterfaceC26945o) obj;
            } else {
                interfaceC26945o = null;
            }
            this.f101364d = interfaceC26945o;
            InterfaceC26865h<?> interfaceC26865h = obj instanceof InterfaceC26865h ? (InterfaceC26865h) obj : null;
            this.f101365e = interfaceC26865h;
            if (interfaceC26945o == null && interfaceC26865h == null) {
                z12 = false;
            } else {
                z12 = true;
            }
            C26873a.m108080a(z12);
            this.f101361a = c2815a;
            this.f101362b = z11;
            this.f101363c = cls;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.TreeTypeAdapter$b */
    public final class C26886b implements InterfaceC26944n, InterfaceC26864g {
        public C26886b() {
        }

        @Override // com.google.gson.InterfaceC26944n
        public AbstractC26866i serialize(Object obj) {
            return TreeTypeAdapter.this.f101355c.m107920K(obj);
        }

        @Override // com.google.gson.InterfaceC26864g
        /* renamed from: a */
        public <R> R mo108028a(AbstractC26866i abstractC26866i, Type type) throws JsonParseException {
            return (R) TreeTypeAdapter.this.f101355c.m107930m(abstractC26866i, type);
        }

        @Override // com.google.gson.InterfaceC26944n
        public AbstractC26866i serialize(Object obj, Type type) {
            return TreeTypeAdapter.this.f101355c.m107921L(obj, type);
        }
    }

    public TreeTypeAdapter(InterfaceC26945o<T> interfaceC26945o, InterfaceC26865h<T> interfaceC26865h, Gson gson, C2815a<T> c2815a, InterfaceC26948r interfaceC26948r, boolean z11) {
        this.f101358f = new C26886b();
        this.f101353a = interfaceC26945o;
        this.f101354b = interfaceC26865h;
        this.f101355c = gson;
        this.f101356d = c2815a;
        this.f101357e = interfaceC26948r;
        this.f101359g = z11;
    }

    /* renamed from: k */
    private TypeAdapter<T> m108131k() {
        TypeAdapter<T> typeAdapter = this.f101360h;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter<T> typeAdapterM107939v = this.f101355c.m107939v(this.f101357e, this.f101356d);
        this.f101360h = typeAdapterM107939v;
        return typeAdapterM107939v;
    }

    /* renamed from: l */
    public static InterfaceC26948r m108132l(C2815a<?> c2815a, Object obj) {
        return new SingleTypeFactory(obj, c2815a, false, null);
    }

    /* renamed from: n */
    public static InterfaceC26948r m108134n(Class<?> cls, Object obj) {
        return new SingleTypeFactory(obj, null, false, cls);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public T mo18837e(C3031a c3031a) throws JsonParseException, IOException {
        if (this.f101354b == null) {
            return m108131k().mo18837e(c3031a);
        }
        AbstractC26866i abstractC26866iM108239a = C26933k.m108239a(c3031a);
        if (this.f101359g && abstractC26866iM108239a.m108035y()) {
            return null;
        }
        return this.f101354b.mo52048a(abstractC26866iM108239a, this.f101356d.m2969g(), this.f101358f);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: i */
    public void mo18838i(C3033c c3033c, T t11) throws IOException {
        InterfaceC26945o<T> interfaceC26945o = this.f101353a;
        if (interfaceC26945o == null) {
            m108131k().mo18838i(c3033c, t11);
        } else if (this.f101359g && t11 == null) {
            c3033c.mo4761o0();
        } else {
            C26933k.m108240b(interfaceC26945o.m108282a(t11, this.f101356d.m2969g(), this.f101358f), c3033c);
        }
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    /* renamed from: j */
    public TypeAdapter<T> mo107954j() {
        return this.f101353a != null ? this : m108131k();
    }

    /* renamed from: m */
    public static InterfaceC26948r m108133m(C2815a<?> c2815a, Object obj) {
        boolean z11;
        if (c2815a.m2969g() == c2815a.m2968f()) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new SingleTypeFactory(obj, c2815a, z11, null);
    }

    public TreeTypeAdapter(InterfaceC26945o<T> interfaceC26945o, InterfaceC26865h<T> interfaceC26865h, Gson gson, C2815a<T> c2815a, InterfaceC26948r interfaceC26948r) {
        this(interfaceC26945o, interfaceC26865h, gson, c2815a, interfaceC26948r, true);
    }
}
