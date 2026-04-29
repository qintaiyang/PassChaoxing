package retrofit2;

import anet.channel.request.Request;
import com.android.volley.toolbox.HttpClientStack;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import retrofit2.AbstractC6832x;
import t80.InterfaceC7305a;
import t80.InterfaceC7306b;
import t80.InterfaceC7307c;
import t80.InterfaceC7308d;
import t80.InterfaceC7309e;
import t80.InterfaceC7310f;
import t80.InterfaceC7311g;
import t80.InterfaceC7312h;
import t80.InterfaceC7313i;
import t80.InterfaceC7314j;
import t80.InterfaceC7315k;
import t80.InterfaceC7316l;
import t80.InterfaceC7317m;
import t80.InterfaceC7318n;
import t80.InterfaceC7319o;
import t80.InterfaceC7320p;
import t80.InterfaceC7321q;
import t80.InterfaceC7322r;
import t80.InterfaceC7323s;
import t80.InterfaceC7324t;
import t80.InterfaceC7325u;
import t80.InterfaceC7326v;
import t80.InterfaceC7328x;
import t80.InterfaceC7329y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6805d0 {

    /* renamed from: a */
    public final Class<?> f20405a;

    /* renamed from: b */
    public final Method f20406b;

    /* renamed from: c */
    public final HttpUrl f20407c;

    /* renamed from: d */
    public final String f20408d;

    /* renamed from: e */
    @Nullable
    public final String f20409e;

    /* renamed from: f */
    @Nullable
    public final Headers f20410f;

    /* renamed from: g */
    @Nullable
    public final MediaType f20411g;

    /* renamed from: h */
    public final boolean f20412h;

    /* renamed from: i */
    public final boolean f20413i;

    /* renamed from: j */
    public final boolean f20414j;

    /* renamed from: k */
    public final AbstractC6832x<?>[] f20415k;

    /* renamed from: l */
    public final boolean f20416l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.d0$a */
    public static final class a {

        /* renamed from: a */
        public final C6809f0 f20420a;

        /* renamed from: b */
        public final Class<?> f20421b;

        /* renamed from: c */
        public final Method f20422c;

        /* renamed from: d */
        public final Annotation[] f20423d;

        /* renamed from: e */
        public final Annotation[][] f20424e;

        /* renamed from: f */
        public final Type[] f20425f;

        /* renamed from: g */
        public boolean f20426g;

        /* renamed from: h */
        public boolean f20427h;

        /* renamed from: i */
        public boolean f20428i;

        /* renamed from: j */
        public boolean f20429j;

        /* renamed from: k */
        public boolean f20430k;

        /* renamed from: l */
        public boolean f20431l;

        /* renamed from: m */
        public boolean f20432m;

        /* renamed from: n */
        public boolean f20433n;

        /* renamed from: o */
        @Nullable
        public String f20434o;

        /* renamed from: p */
        public boolean f20435p;

        /* renamed from: q */
        public boolean f20436q;

        /* renamed from: r */
        public boolean f20437r;

        /* renamed from: s */
        @Nullable
        public String f20438s;

        /* renamed from: t */
        @Nullable
        public Headers f20439t;

        /* renamed from: u */
        @Nullable
        public MediaType f20440u;

        /* renamed from: v */
        @Nullable
        public Set<String> f20441v;

        /* renamed from: w */
        @Nullable
        public AbstractC6832x<?>[] f20442w;

        /* renamed from: x */
        public boolean f20443x;

        /* renamed from: z */
        public static final Pattern f20419z = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y */
        public static final String f20418y = "[a-zA-Z][a-zA-Z0-9_-]*";

        /* renamed from: A */
        public static final Pattern f20417A = Pattern.compile(f20418y);

        @Nullable
        /* renamed from: f */
        public final AbstractC6832x<?> m22270f(int i9, Type type, @Nullable Annotation[] annotationArr, boolean z9) {
            AbstractC6832x<?> abstractC6832x;
            if (annotationArr != null) {
                abstractC6832x = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC6832x<?> abstractC6832xM22271g = m22271g(i9, type, annotationArr, annotation);
                    if (abstractC6832xM22271g != null) {
                        if (abstractC6832x != null) {
                            throw C6817j0.m22344p(this.f20422c, i9, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC6832x = abstractC6832xM22271g;
                    }
                }
            } else {
                abstractC6832x = null;
            }
            if (abstractC6832x != null) {
                return abstractC6832x;
            }
            if (z9) {
                try {
                    if (C6817j0.m22336h(type) == kotlin.coroutines.e.class) {
                        this.f20443x = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw C6817j0.m22344p(this.f20422c, i9, "No Retrofit annotation found.", new Object[0]);
        }

        @Nullable
        /* renamed from: g */
        public final AbstractC6832x<?> m22271g(int i9, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof InterfaceC7329y) {
                m22273j(i9, type);
                if (this.f20433n) {
                    throw C6817j0.m22344p(this.f20422c, i9, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f20429j) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f20430k) {
                    throw C6817j0.m22344p(this.f20422c, i9, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f20431l) {
                    throw C6817j0.m22344p(this.f20422c, i9, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f20432m) {
                    throw C6817j0.m22344p(this.f20422c, i9, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f20438s != null) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Url cannot be used with @%s URL", this.f20434o);
                }
                this.f20433n = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new AbstractC6832x.p(this.f20422c, i9);
                }
                throw C6817j0.m22344p(this.f20422c, i9, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof InterfaceC7323s) {
                m22273j(i9, type);
                if (this.f20430k) {
                    throw C6817j0.m22344p(this.f20422c, i9, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f20431l) {
                    throw C6817j0.m22344p(this.f20422c, i9, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f20432m) {
                    throw C6817j0.m22344p(this.f20422c, i9, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f20433n) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f20438s == null) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Path can only be used with relative url on @%s", this.f20434o);
                }
                this.f20429j = true;
                InterfaceC7323s interfaceC7323s = (InterfaceC7323s) annotation;
                String strValue = interfaceC7323s.value();
                m22272i(i9, strValue);
                return new AbstractC6832x.k(this.f20422c, i9, strValue, this.f20420a.m22303o(type, annotationArr), interfaceC7323s.encoded());
            }
            if (annotation instanceof InterfaceC7324t) {
                m22273j(i9, type);
                InterfaceC7324t interfaceC7324t = (InterfaceC7324t) annotation;
                String strValue2 = interfaceC7324t.value();
                boolean zEncoded = interfaceC7324t.encoded();
                Class<?> clsM22336h = C6817j0.m22336h(type);
                this.f20430k = true;
                if (!Iterable.class.isAssignableFrom(clsM22336h)) {
                    return clsM22336h.isArray() ? new AbstractC6832x.l(strValue2, this.f20420a.m22303o(m22264a(clsM22336h.getComponentType()), annotationArr), zEncoded).m22376b() : new AbstractC6832x.l(strValue2, this.f20420a.m22303o(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC6832x.l(strValue2, this.f20420a.m22303o(C6817j0.m22335g(0, (ParameterizedType) type), annotationArr), zEncoded).m22377c();
                }
                throw C6817j0.m22344p(this.f20422c, i9, clsM22336h.getSimpleName() + " must include generic type (e.g., " + clsM22336h.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC7326v) {
                m22273j(i9, type);
                boolean zEncoded2 = ((InterfaceC7326v) annotation).encoded();
                Class<?> clsM22336h2 = C6817j0.m22336h(type);
                this.f20431l = true;
                if (!Iterable.class.isAssignableFrom(clsM22336h2)) {
                    return clsM22336h2.isArray() ? new AbstractC6832x.n(this.f20420a.m22303o(m22264a(clsM22336h2.getComponentType()), annotationArr), zEncoded2).m22376b() : new AbstractC6832x.n(this.f20420a.m22303o(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC6832x.n(this.f20420a.m22303o(C6817j0.m22335g(0, (ParameterizedType) type), annotationArr), zEncoded2).m22377c();
                }
                throw C6817j0.m22344p(this.f20422c, i9, clsM22336h2.getSimpleName() + " must include generic type (e.g., " + clsM22336h2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC7325u) {
                m22273j(i9, type);
                Class<?> clsM22336h3 = C6817j0.m22336h(type);
                this.f20432m = true;
                if (!Map.class.isAssignableFrom(clsM22336h3)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeM22337i = C6817j0.m22337i(type, clsM22336h3, Map.class);
                if (!(typeM22337i instanceof ParameterizedType)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeM22337i;
                Type typeM22335g = C6817j0.m22335g(0, parameterizedType);
                if (String.class == typeM22335g) {
                    return new AbstractC6832x.m(this.f20422c, i9, this.f20420a.m22303o(C6817j0.m22335g(1, parameterizedType), annotationArr), ((InterfaceC7325u) annotation).encoded());
                }
                throw C6817j0.m22344p(this.f20422c, i9, "@QueryMap keys must be of type String: " + typeM22335g, new Object[0]);
            }
            if (annotation instanceof InterfaceC7313i) {
                m22273j(i9, type);
                InterfaceC7313i interfaceC7313i = (InterfaceC7313i) annotation;
                String strValue3 = interfaceC7313i.value();
                Class<?> clsM22336h4 = C6817j0.m22336h(type);
                if (!Iterable.class.isAssignableFrom(clsM22336h4)) {
                    return clsM22336h4.isArray() ? new AbstractC6832x.f(strValue3, this.f20420a.m22303o(m22264a(clsM22336h4.getComponentType()), annotationArr), interfaceC7313i.allowUnsafeNonAsciiValues()).m22376b() : new AbstractC6832x.f(strValue3, this.f20420a.m22303o(type, annotationArr), interfaceC7313i.allowUnsafeNonAsciiValues());
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC6832x.f(strValue3, this.f20420a.m22303o(C6817j0.m22335g(0, (ParameterizedType) type), annotationArr), interfaceC7313i.allowUnsafeNonAsciiValues()).m22377c();
                }
                throw C6817j0.m22344p(this.f20422c, i9, clsM22336h4.getSimpleName() + " must include generic type (e.g., " + clsM22336h4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC7314j) {
                if (type == Headers.class) {
                    return new AbstractC6832x.h(this.f20422c, i9);
                }
                m22273j(i9, type);
                Class<?> clsM22336h5 = C6817j0.m22336h(type);
                if (!Map.class.isAssignableFrom(clsM22336h5)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeM22337i2 = C6817j0.m22337i(type, clsM22336h5, Map.class);
                if (!(typeM22337i2 instanceof ParameterizedType)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeM22337i2;
                Type typeM22335g2 = C6817j0.m22335g(0, parameterizedType2);
                if (String.class == typeM22335g2) {
                    return new AbstractC6832x.g(this.f20422c, i9, this.f20420a.m22303o(C6817j0.m22335g(1, parameterizedType2), annotationArr), ((InterfaceC7314j) annotation).allowUnsafeNonAsciiValues());
                }
                throw C6817j0.m22344p(this.f20422c, i9, "@HeaderMap keys must be of type String: " + typeM22335g2, new Object[0]);
            }
            if (annotation instanceof InterfaceC7307c) {
                m22273j(i9, type);
                if (!this.f20436q) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                InterfaceC7307c interfaceC7307c = (InterfaceC7307c) annotation;
                String strValue4 = interfaceC7307c.value();
                boolean zEncoded3 = interfaceC7307c.encoded();
                this.f20426g = true;
                Class<?> clsM22336h6 = C6817j0.m22336h(type);
                if (!Iterable.class.isAssignableFrom(clsM22336h6)) {
                    return clsM22336h6.isArray() ? new AbstractC6832x.d(strValue4, this.f20420a.m22303o(m22264a(clsM22336h6.getComponentType()), annotationArr), zEncoded3).m22376b() : new AbstractC6832x.d(strValue4, this.f20420a.m22303o(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC6832x.d(strValue4, this.f20420a.m22303o(C6817j0.m22335g(0, (ParameterizedType) type), annotationArr), zEncoded3).m22377c();
                }
                throw C6817j0.m22344p(this.f20422c, i9, clsM22336h6.getSimpleName() + " must include generic type (e.g., " + clsM22336h6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC7308d) {
                m22273j(i9, type);
                if (!this.f20436q) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsM22336h7 = C6817j0.m22336h(type);
                if (!Map.class.isAssignableFrom(clsM22336h7)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeM22337i3 = C6817j0.m22337i(type, clsM22336h7, Map.class);
                if (!(typeM22337i3 instanceof ParameterizedType)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeM22337i3;
                Type typeM22335g3 = C6817j0.m22335g(0, parameterizedType3);
                if (String.class == typeM22335g3) {
                    InterfaceC6814i interfaceC6814iM22303o = this.f20420a.m22303o(C6817j0.m22335g(1, parameterizedType3), annotationArr);
                    this.f20426g = true;
                    return new AbstractC6832x.e(this.f20422c, i9, interfaceC6814iM22303o, ((InterfaceC7308d) annotation).encoded());
                }
                throw C6817j0.m22344p(this.f20422c, i9, "@FieldMap keys must be of type String: " + typeM22335g3, new Object[0]);
            }
            if (annotation instanceof InterfaceC7321q) {
                m22273j(i9, type);
                if (!this.f20437r) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                InterfaceC7321q interfaceC7321q = (InterfaceC7321q) annotation;
                this.f20427h = true;
                String strValue5 = interfaceC7321q.value();
                Class<?> clsM22336h8 = C6817j0.m22336h(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsM22336h8)) {
                        if (clsM22336h8.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(clsM22336h8.getComponentType())) {
                                return AbstractC6832x.o.f20569a.m22376b();
                            }
                            throw C6817j0.m22344p(this.f20422c, i9, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (MultipartBody.Part.class.isAssignableFrom(clsM22336h8)) {
                            return AbstractC6832x.o.f20569a;
                        }
                        throw C6817j0.m22344p(this.f20422c, i9, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (MultipartBody.Part.class.isAssignableFrom(C6817j0.m22336h(C6817j0.m22335g(0, (ParameterizedType) type)))) {
                            return AbstractC6832x.o.f20569a.m22377c();
                        }
                        throw C6817j0.m22344p(this.f20422c, i9, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw C6817j0.m22344p(this.f20422c, i9, clsM22336h8.getSimpleName() + " must include generic type (e.g., " + clsM22336h8.getSimpleName() + "<String>)", new Object[0]);
                }
                Headers headersOf = Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", interfaceC7321q.encoding()});
                if (!Iterable.class.isAssignableFrom(clsM22336h8)) {
                    if (!clsM22336h8.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsM22336h8)) {
                            throw C6817j0.m22344p(this.f20422c, i9, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new AbstractC6832x.i(this.f20422c, i9, headersOf, this.f20420a.m22301m(type, annotationArr, this.f20423d));
                    }
                    Class<?> clsM22264a = m22264a(clsM22336h8.getComponentType());
                    if (MultipartBody.Part.class.isAssignableFrom(clsM22264a)) {
                        throw C6817j0.m22344p(this.f20422c, i9, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC6832x.i(this.f20422c, i9, headersOf, this.f20420a.m22301m(clsM22264a, annotationArr, this.f20423d)).m22376b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeM22335g4 = C6817j0.m22335g(0, (ParameterizedType) type);
                    if (MultipartBody.Part.class.isAssignableFrom(C6817j0.m22336h(typeM22335g4))) {
                        throw C6817j0.m22344p(this.f20422c, i9, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC6832x.i(this.f20422c, i9, headersOf, this.f20420a.m22301m(typeM22335g4, annotationArr, this.f20423d)).m22377c();
                }
                throw C6817j0.m22344p(this.f20422c, i9, clsM22336h8.getSimpleName() + " must include generic type (e.g., " + clsM22336h8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC7322r) {
                m22273j(i9, type);
                if (!this.f20437r) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f20427h = true;
                Class<?> clsM22336h9 = C6817j0.m22336h(type);
                if (!Map.class.isAssignableFrom(clsM22336h9)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeM22337i4 = C6817j0.m22337i(type, clsM22336h9, Map.class);
                if (!(typeM22337i4 instanceof ParameterizedType)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeM22337i4;
                Type typeM22335g5 = C6817j0.m22335g(0, parameterizedType4);
                if (String.class == typeM22335g5) {
                    Type typeM22335g6 = C6817j0.m22335g(1, parameterizedType4);
                    if (MultipartBody.Part.class.isAssignableFrom(C6817j0.m22336h(typeM22335g6))) {
                        throw C6817j0.m22344p(this.f20422c, i9, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC6832x.j(this.f20422c, i9, this.f20420a.m22301m(typeM22335g6, annotationArr, this.f20423d), ((InterfaceC7322r) annotation).encoding());
                }
                throw C6817j0.m22344p(this.f20422c, i9, "@PartMap keys must be of type String: " + typeM22335g5, new Object[0]);
            }
            if (annotation instanceof InterfaceC7305a) {
                m22273j(i9, type);
                if (this.f20436q || this.f20437r) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f20428i) {
                    throw C6817j0.m22344p(this.f20422c, i9, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    InterfaceC6814i interfaceC6814iM22301m = this.f20420a.m22301m(type, annotationArr, this.f20423d);
                    this.f20428i = true;
                    return new AbstractC6832x.c(this.f20422c, i9, interfaceC6814iM22301m);
                } catch (RuntimeException e10) {
                    throw C6817j0.m22345q(this.f20422c, e10, i9, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof InterfaceC7328x)) {
                return null;
            }
            m22273j(i9, type);
            Class<?> clsM22336h10 = C6817j0.m22336h(type);
            for (int i10 = i9 - 1; i10 >= 0; i10--) {
                AbstractC6832x<?> abstractC6832x = this.f20442w[i10];
                if ((abstractC6832x instanceof AbstractC6832x.q) && ((AbstractC6832x.q) abstractC6832x).f20572a.equals(clsM22336h10)) {
                    throw C6817j0.m22344p(this.f20422c, i9, "@Tag type " + clsM22336h10.getName() + " is duplicate of " + C6833y.f20574b.mo22219a(this.f20422c, i10) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new AbstractC6832x.q(clsM22336h10);
        }

        /* renamed from: a */
        public static Class<?> m22264a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: h */
        public static Set<String> m22265h(String str) {
            Matcher matcher = f20419z.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: b */
        public C6805d0 m22266b() {
            for (Annotation annotation : this.f20423d) {
                m22269e(annotation);
            }
            if (this.f20434o == null) {
                throw C6817j0.m22342n(this.f20422c, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f20435p) {
                if (this.f20437r) {
                    throw C6817j0.m22342n(this.f20422c, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f20436q) {
                    throw C6817j0.m22342n(this.f20422c, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f20424e.length;
            this.f20442w = new AbstractC6832x[length];
            int i9 = length - 1;
            int i10 = 0;
            while (true) {
                boolean z9 = true;
                if (i10 >= length) {
                    break;
                }
                AbstractC6832x<?>[] abstractC6832xArr = this.f20442w;
                Type type = this.f20425f[i10];
                Annotation[] annotationArr = this.f20424e[i10];
                if (i10 != i9) {
                    z9 = false;
                }
                abstractC6832xArr[i10] = m22270f(i10, type, annotationArr, z9);
                i10++;
            }
            if (this.f20438s == null && !this.f20433n) {
                throw C6817j0.m22342n(this.f20422c, "Missing either @%s URL or @Url parameter.", this.f20434o);
            }
            boolean z10 = this.f20436q;
            if (!z10 && !this.f20437r && !this.f20435p && this.f20428i) {
                throw C6817j0.m22342n(this.f20422c, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.f20426g) {
                throw C6817j0.m22342n(this.f20422c, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f20437r || this.f20427h) {
                return new C6805d0(this);
            }
            throw C6817j0.m22342n(this.f20422c, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        /* renamed from: c */
        public final Headers m22267c(String[] strArr, boolean z9) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw C6817j0.m22342n(this.f20422c, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f20440u = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e10) {
                        throw C6817j0.m22343o(this.f20422c, e10, "Malformed content type: %s", strTrim);
                    }
                } else if (z9) {
                    builder.addUnsafeNonAscii(strSubstring, strTrim);
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        /* renamed from: d */
        public final void m22268d(String str, String str2, boolean z9) {
            String str3 = this.f20434o;
            if (str3 != null) {
                throw C6817j0.m22342n(this.f20422c, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f20434o = str;
            this.f20435p = z9;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f20419z.matcher(strSubstring).find()) {
                    throw C6817j0.m22342n(this.f20422c, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f20438s = str2;
            this.f20441v = m22265h(str2);
        }

        /* renamed from: e */
        public final void m22269e(Annotation annotation) {
            if (annotation instanceof InterfaceC7306b) {
                m22268d(Request.Method.DELETE, ((InterfaceC7306b) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC7310f) {
                m22268d(Request.Method.GET, ((InterfaceC7310f) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC7311g) {
                m22268d(Request.Method.HEAD, ((InterfaceC7311g) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC7318n) {
                m22268d(HttpClientStack.HttpPatch.METHOD_NAME, ((InterfaceC7318n) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC7319o) {
                m22268d(Request.Method.POST, ((InterfaceC7319o) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC7320p) {
                m22268d(Request.Method.PUT, ((InterfaceC7320p) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC7317m) {
                m22268d(Request.Method.OPTION, ((InterfaceC7317m) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC7312h) {
                InterfaceC7312h interfaceC7312h = (InterfaceC7312h) annotation;
                m22268d(interfaceC7312h.method(), interfaceC7312h.path(), interfaceC7312h.hasBody());
                return;
            }
            if (annotation instanceof InterfaceC7315k) {
                InterfaceC7315k interfaceC7315k = (InterfaceC7315k) annotation;
                String[] strArrValue = interfaceC7315k.value();
                if (strArrValue.length == 0) {
                    throw C6817j0.m22342n(this.f20422c, "@Headers annotation is empty.", new Object[0]);
                }
                this.f20439t = m22267c(strArrValue, interfaceC7315k.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof InterfaceC7316l) {
                if (this.f20436q) {
                    throw C6817j0.m22342n(this.f20422c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f20437r = true;
            } else if (annotation instanceof InterfaceC7309e) {
                if (this.f20437r) {
                    throw C6817j0.m22342n(this.f20422c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f20436q = true;
            }
        }

        /* renamed from: i */
        public final void m22272i(int i9, String str) {
            if (!f20417A.matcher(str).matches()) {
                throw C6817j0.m22344p(this.f20422c, i9, "@Path parameter name must match %s. Found: %s", f20419z.pattern(), str);
            }
            if (!this.f20441v.contains(str)) {
                throw C6817j0.m22344p(this.f20422c, i9, "URL \"%s\" does not contain \"{%s}\".", this.f20438s, str);
            }
        }

        public a(C6809f0 c6809f0, Class<?> cls, Method method) {
            this.f20420a = c6809f0;
            this.f20421b = cls;
            this.f20422c = method;
            this.f20423d = method.getAnnotations();
            this.f20425f = method.getGenericParameterTypes();
            this.f20424e = method.getParameterAnnotations();
        }

        /* renamed from: j */
        public final void m22273j(int i9, Type type) {
            if (!C6817j0.m22338j(type)) {
            } else {
                throw C6817j0.m22344p(this.f20422c, i9, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    /* renamed from: b */
    public static C6805d0 m22262b(C6809f0 c6809f0, Class<?> cls, Method method) {
        return new a(c6809f0, cls, method).m22266b();
    }

    /* renamed from: a */
    public okhttp3.Request m22263a(@Nullable Object obj, Object[] objArr) throws IOException {
        AbstractC6832x<?>[] abstractC6832xArr = this.f20415k;
        int length = objArr.length;
        if (length != abstractC6832xArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC6832xArr.length + ")");
        }
        C6803c0 c6803c0 = new C6803c0(this.f20408d, this.f20407c, this.f20409e, this.f20410f, this.f20411g, this.f20412h, this.f20413i, this.f20414j);
        if (this.f20416l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i9 = 0; i9 < length; i9++) {
            arrayList.add(objArr[i9]);
            abstractC6832xArr[i9].mo22375a(c6803c0, objArr[i9]);
        }
        return c6803c0.m22258k().tag(C6828t.class, new C6828t(this.f20405a, obj, this.f20406b, arrayList)).build();
    }

    public C6805d0(a aVar) {
        this.f20405a = aVar.f20421b;
        this.f20406b = aVar.f20422c;
        this.f20407c = aVar.f20420a.f20449c;
        this.f20408d = aVar.f20434o;
        this.f20409e = aVar.f20438s;
        this.f20410f = aVar.f20439t;
        this.f20411g = aVar.f20440u;
        this.f20412h = aVar.f20435p;
        this.f20413i = aVar.f20436q;
        this.f20414j = aVar.f20437r;
        this.f20415k = aVar.f20442w;
        this.f20416l = aVar.f20443x;
    }
}
