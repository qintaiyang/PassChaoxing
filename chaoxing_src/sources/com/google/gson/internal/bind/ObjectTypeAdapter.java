package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26947q;
import com.google.gson.InterfaceC26948r;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {

    /* renamed from: c */
    public static final InterfaceC26948r f101323c = m108112k(ToNumberPolicy.DOUBLE);

    /* renamed from: a */
    public final Gson f101324a;

    /* renamed from: b */
    public final InterfaceC26947q f101325b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$a */
    public static /* synthetic */ class C26882a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101327a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f101327a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101327a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101327a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101327a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101327a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101327a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ObjectTypeAdapter(Gson gson, InterfaceC26947q interfaceC26947q) {
        this.f101324a = gson;
        this.f101325b = interfaceC26947q;
    }

    /* renamed from: j */
    public static InterfaceC26948r m108111j(InterfaceC26947q interfaceC26947q) {
        return interfaceC26947q == ToNumberPolicy.DOUBLE ? f101323c : m108112k(interfaceC26947q);
    }

    /* renamed from: k */
    private static InterfaceC26948r m108112k(final InterfaceC26947q interfaceC26947q) {
        return new InterfaceC26948r() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // com.google.gson.InterfaceC26948r
            /* renamed from: a */
            public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
                if (c2815a.m2968f() != Object.class) {
                    return null;
                }
                return new ObjectTypeAdapter(gson, interfaceC26947q);
            }
        };
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: i */
    public void mo18838i(C3033c c3033c, Object obj) throws IOException {
        if (obj == null) {
            c3033c.mo4761o0();
            return;
        }
        TypeAdapter typeAdapterM107938u = this.f101324a.m107938u(obj.getClass());
        if (!(typeAdapterM107938u instanceof ObjectTypeAdapter)) {
            typeAdapterM107938u.mo18838i(c3033c, obj);
        } else {
            c3033c.mo4757j();
            c3033c.mo4770v();
        }
    }

    /* renamed from: l */
    public final Object m108113l(C3031a c3031a, JsonToken jsonToken) throws IOException {
        int i11 = C26882a.f101327a[jsonToken.ordinal()];
        if (i11 == 3) {
            return c3031a.mo4739w0();
        }
        if (i11 == 4) {
            return this.f101325b.readNumber(c3031a);
        }
        if (i11 == 5) {
            return Boolean.valueOf(c3031a.mo4728o0());
        }
        if (i11 == 6) {
            c3031a.mo4736u0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    /* renamed from: m */
    public final Object m108114m(C3031a c3031a, JsonToken jsonToken) throws IOException {
        int i11 = C26882a.f101327a[jsonToken.ordinal()];
        if (i11 == 1) {
            c3031a.mo4720g();
            return new ArrayList();
        }
        if (i11 != 2) {
            return null;
        }
        c3031a.mo4721h();
        return new LinkedTreeMap();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public Object mo18837e(C3031a c3031a) throws IOException {
        String strMo4734s0;
        boolean z11;
        JsonToken jsonTokenMo4741y0 = c3031a.mo4741y0();
        Object objM108114m = m108114m(c3031a, jsonTokenMo4741y0);
        if (objM108114m == null) {
            return m108113l(c3031a, jsonTokenMo4741y0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c3031a.mo4723i0()) {
                if (objM108114m instanceof Map) {
                    strMo4734s0 = c3031a.mo4734s0();
                } else {
                    strMo4734s0 = null;
                }
                JsonToken jsonTokenMo4741y02 = c3031a.mo4741y0();
                Object objM108114m2 = m108114m(c3031a, jsonTokenMo4741y02);
                if (objM108114m2 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (objM108114m2 == null) {
                    objM108114m2 = m108113l(c3031a, jsonTokenMo4741y02);
                }
                if (objM108114m instanceof List) {
                    ((List) objM108114m).add(objM108114m2);
                } else {
                    ((Map) objM108114m).put(strMo4734s0, objM108114m2);
                }
                if (z11) {
                    arrayDeque.addLast(objM108114m);
                    objM108114m = objM108114m2;
                }
            } else {
                if (objM108114m instanceof List) {
                    c3031a.mo4731q();
                } else {
                    c3031a.mo4737v();
                }
                if (arrayDeque.isEmpty()) {
                    return objM108114m;
                }
                objM108114m = arrayDeque.removeLast();
            }
        }
    }
}
