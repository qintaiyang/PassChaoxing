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
import kotlin.coroutines.InterfaceC35446e;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import retrofit2.AbstractC39558x;
import t80.InterfaceC40237a;
import t80.InterfaceC40238b;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40243g;
import t80.InterfaceC40244h;
import t80.InterfaceC40245i;
import t80.InterfaceC40246j;
import t80.InterfaceC40247k;
import t80.InterfaceC40248l;
import t80.InterfaceC40249m;
import t80.InterfaceC40250n;
import t80.InterfaceC40251o;
import t80.InterfaceC40252p;
import t80.InterfaceC40253q;
import t80.InterfaceC40254r;
import t80.InterfaceC40255s;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40258v;
import t80.InterfaceC40260x;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39531d0 {

    /* renamed from: a */
    public final Class<?> f143391a;

    /* renamed from: b */
    public final Method f143392b;

    /* renamed from: c */
    public final HttpUrl f143393c;

    /* renamed from: d */
    public final String f143394d;

    /* renamed from: e */
    @Nullable
    public final String f143395e;

    /* renamed from: f */
    @Nullable
    public final Headers f143396f;

    /* renamed from: g */
    @Nullable
    public final MediaType f143397g;

    /* renamed from: h */
    public final boolean f143398h;

    /* renamed from: i */
    public final boolean f143399i;

    /* renamed from: j */
    public final boolean f143400j;

    /* renamed from: k */
    public final AbstractC39558x<?>[] f143401k;

    /* renamed from: l */
    public final boolean f143402l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.d0$a */
    public static final class a {

        /* renamed from: a */
        public final C39535f0 f143406a;

        /* renamed from: b */
        public final Class<?> f143407b;

        /* renamed from: c */
        public final Method f143408c;

        /* renamed from: d */
        public final Annotation[] f143409d;

        /* renamed from: e */
        public final Annotation[][] f143410e;

        /* renamed from: f */
        public final Type[] f143411f;

        /* renamed from: g */
        public boolean f143412g;

        /* renamed from: h */
        public boolean f143413h;

        /* renamed from: i */
        public boolean f143414i;

        /* renamed from: j */
        public boolean f143415j;

        /* renamed from: k */
        public boolean f143416k;

        /* renamed from: l */
        public boolean f143417l;

        /* renamed from: m */
        public boolean f143418m;

        /* renamed from: n */
        public boolean f143419n;

        /* renamed from: o */
        @Nullable
        public String f143420o;

        /* renamed from: p */
        public boolean f143421p;

        /* renamed from: q */
        public boolean f143422q;

        /* renamed from: r */
        public boolean f143423r;

        /* renamed from: s */
        @Nullable
        public String f143424s;

        /* renamed from: t */
        @Nullable
        public Headers f143425t;

        /* renamed from: u */
        @Nullable
        public MediaType f143426u;

        /* renamed from: v */
        @Nullable
        public Set<String> f143427v;

        /* renamed from: w */
        @Nullable
        public AbstractC39558x<?>[] f143428w;

        /* renamed from: x */
        public boolean f143429x;

        /* renamed from: z */
        public static final Pattern f143405z = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y */
        public static final String f143404y = "[a-zA-Z][a-zA-Z0-9_-]*";

        /* renamed from: A */
        public static final Pattern f143403A = Pattern.compile(f143404y);

        @Nullable
        /* renamed from: f */
        public final AbstractC39558x<?> m160401f(int i11, Type type, @Nullable Annotation[] annotationArr, boolean z11) {
            AbstractC39558x<?> abstractC39558x;
            if (annotationArr != null) {
                abstractC39558x = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC39558x<?> abstractC39558xM160402g = m160402g(i11, type, annotationArr, annotation);
                    if (abstractC39558xM160402g != null) {
                        if (abstractC39558x != null) {
                            throw C39543j0.m160474p(this.f143408c, i11, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC39558x = abstractC39558xM160402g;
                    }
                }
            } else {
                abstractC39558x = null;
            }
            if (abstractC39558x != null) {
                return abstractC39558x;
            }
            if (z11) {
                try {
                    if (C39543j0.m160466h(type) == InterfaceC35446e.class) {
                        this.f143429x = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw C39543j0.m160474p(this.f143408c, i11, "No Retrofit annotation found.", new Object[0]);
        }

        @Nullable
        /* renamed from: g */
        public final AbstractC39558x<?> m160402g(int i11, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof InterfaceC40261y) {
                m160404j(i11, type);
                if (this.f143419n) {
                    throw C39543j0.m160474p(this.f143408c, i11, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f143415j) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f143416k) {
                    throw C39543j0.m160474p(this.f143408c, i11, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f143417l) {
                    throw C39543j0.m160474p(this.f143408c, i11, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f143418m) {
                    throw C39543j0.m160474p(this.f143408c, i11, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f143424s != null) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Url cannot be used with @%s URL", this.f143420o);
                }
                this.f143419n = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new AbstractC39558x.p(this.f143408c, i11);
                }
                throw C39543j0.m160474p(this.f143408c, i11, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof InterfaceC40255s) {
                m160404j(i11, type);
                if (this.f143416k) {
                    throw C39543j0.m160474p(this.f143408c, i11, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f143417l) {
                    throw C39543j0.m160474p(this.f143408c, i11, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f143418m) {
                    throw C39543j0.m160474p(this.f143408c, i11, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f143419n) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f143424s == null) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Path can only be used with relative url on @%s", this.f143420o);
                }
                this.f143415j = true;
                InterfaceC40255s interfaceC40255s = (InterfaceC40255s) annotation;
                String strValue = interfaceC40255s.value();
                m160403i(i11, strValue);
                return new AbstractC39558x.k(this.f143408c, i11, strValue, this.f143406a.m160434o(type, annotationArr), interfaceC40255s.encoded());
            }
            if (annotation instanceof InterfaceC40256t) {
                m160404j(i11, type);
                InterfaceC40256t interfaceC40256t = (InterfaceC40256t) annotation;
                String strValue2 = interfaceC40256t.value();
                boolean zEncoded = interfaceC40256t.encoded();
                Class<?> clsM160466h = C39543j0.m160466h(type);
                this.f143416k = true;
                if (!Iterable.class.isAssignableFrom(clsM160466h)) {
                    return clsM160466h.isArray() ? new AbstractC39558x.l(strValue2, this.f143406a.m160434o(m160395a(clsM160466h.getComponentType()), annotationArr), zEncoded).m160506b() : new AbstractC39558x.l(strValue2, this.f143406a.m160434o(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC39558x.l(strValue2, this.f143406a.m160434o(C39543j0.m160465g(0, (ParameterizedType) type), annotationArr), zEncoded).m160507c();
                }
                throw C39543j0.m160474p(this.f143408c, i11, clsM160466h.getSimpleName() + " must include generic type (e.g., " + clsM160466h.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC40258v) {
                m160404j(i11, type);
                boolean zEncoded2 = ((InterfaceC40258v) annotation).encoded();
                Class<?> clsM160466h2 = C39543j0.m160466h(type);
                this.f143417l = true;
                if (!Iterable.class.isAssignableFrom(clsM160466h2)) {
                    return clsM160466h2.isArray() ? new AbstractC39558x.n(this.f143406a.m160434o(m160395a(clsM160466h2.getComponentType()), annotationArr), zEncoded2).m160506b() : new AbstractC39558x.n(this.f143406a.m160434o(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC39558x.n(this.f143406a.m160434o(C39543j0.m160465g(0, (ParameterizedType) type), annotationArr), zEncoded2).m160507c();
                }
                throw C39543j0.m160474p(this.f143408c, i11, clsM160466h2.getSimpleName() + " must include generic type (e.g., " + clsM160466h2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC40257u) {
                m160404j(i11, type);
                Class<?> clsM160466h3 = C39543j0.m160466h(type);
                this.f143418m = true;
                if (!Map.class.isAssignableFrom(clsM160466h3)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeM160467i = C39543j0.m160467i(type, clsM160466h3, Map.class);
                if (!(typeM160467i instanceof ParameterizedType)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeM160467i;
                Type typeM160465g = C39543j0.m160465g(0, parameterizedType);
                if (String.class == typeM160465g) {
                    return new AbstractC39558x.m(this.f143408c, i11, this.f143406a.m160434o(C39543j0.m160465g(1, parameterizedType), annotationArr), ((InterfaceC40257u) annotation).encoded());
                }
                throw C39543j0.m160474p(this.f143408c, i11, "@QueryMap keys must be of type String: " + typeM160465g, new Object[0]);
            }
            if (annotation instanceof InterfaceC40245i) {
                m160404j(i11, type);
                InterfaceC40245i interfaceC40245i = (InterfaceC40245i) annotation;
                String strValue3 = interfaceC40245i.value();
                Class<?> clsM160466h4 = C39543j0.m160466h(type);
                if (!Iterable.class.isAssignableFrom(clsM160466h4)) {
                    return clsM160466h4.isArray() ? new AbstractC39558x.f(strValue3, this.f143406a.m160434o(m160395a(clsM160466h4.getComponentType()), annotationArr), interfaceC40245i.allowUnsafeNonAsciiValues()).m160506b() : new AbstractC39558x.f(strValue3, this.f143406a.m160434o(type, annotationArr), interfaceC40245i.allowUnsafeNonAsciiValues());
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC39558x.f(strValue3, this.f143406a.m160434o(C39543j0.m160465g(0, (ParameterizedType) type), annotationArr), interfaceC40245i.allowUnsafeNonAsciiValues()).m160507c();
                }
                throw C39543j0.m160474p(this.f143408c, i11, clsM160466h4.getSimpleName() + " must include generic type (e.g., " + clsM160466h4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC40246j) {
                if (type == Headers.class) {
                    return new AbstractC39558x.h(this.f143408c, i11);
                }
                m160404j(i11, type);
                Class<?> clsM160466h5 = C39543j0.m160466h(type);
                if (!Map.class.isAssignableFrom(clsM160466h5)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeM160467i2 = C39543j0.m160467i(type, clsM160466h5, Map.class);
                if (!(typeM160467i2 instanceof ParameterizedType)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeM160467i2;
                Type typeM160465g2 = C39543j0.m160465g(0, parameterizedType2);
                if (String.class == typeM160465g2) {
                    return new AbstractC39558x.g(this.f143408c, i11, this.f143406a.m160434o(C39543j0.m160465g(1, parameterizedType2), annotationArr), ((InterfaceC40246j) annotation).allowUnsafeNonAsciiValues());
                }
                throw C39543j0.m160474p(this.f143408c, i11, "@HeaderMap keys must be of type String: " + typeM160465g2, new Object[0]);
            }
            if (annotation instanceof InterfaceC40239c) {
                m160404j(i11, type);
                if (!this.f143422q) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                InterfaceC40239c interfaceC40239c = (InterfaceC40239c) annotation;
                String strValue4 = interfaceC40239c.value();
                boolean zEncoded3 = interfaceC40239c.encoded();
                this.f143412g = true;
                Class<?> clsM160466h6 = C39543j0.m160466h(type);
                if (!Iterable.class.isAssignableFrom(clsM160466h6)) {
                    return clsM160466h6.isArray() ? new AbstractC39558x.d(strValue4, this.f143406a.m160434o(m160395a(clsM160466h6.getComponentType()), annotationArr), zEncoded3).m160506b() : new AbstractC39558x.d(strValue4, this.f143406a.m160434o(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new AbstractC39558x.d(strValue4, this.f143406a.m160434o(C39543j0.m160465g(0, (ParameterizedType) type), annotationArr), zEncoded3).m160507c();
                }
                throw C39543j0.m160474p(this.f143408c, i11, clsM160466h6.getSimpleName() + " must include generic type (e.g., " + clsM160466h6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC40240d) {
                m160404j(i11, type);
                if (!this.f143422q) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsM160466h7 = C39543j0.m160466h(type);
                if (!Map.class.isAssignableFrom(clsM160466h7)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeM160467i3 = C39543j0.m160467i(type, clsM160466h7, Map.class);
                if (!(typeM160467i3 instanceof ParameterizedType)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeM160467i3;
                Type typeM160465g3 = C39543j0.m160465g(0, parameterizedType3);
                if (String.class == typeM160465g3) {
                    InterfaceC39540i interfaceC39540iM160434o = this.f143406a.m160434o(C39543j0.m160465g(1, parameterizedType3), annotationArr);
                    this.f143412g = true;
                    return new AbstractC39558x.e(this.f143408c, i11, interfaceC39540iM160434o, ((InterfaceC40240d) annotation).encoded());
                }
                throw C39543j0.m160474p(this.f143408c, i11, "@FieldMap keys must be of type String: " + typeM160465g3, new Object[0]);
            }
            if (annotation instanceof InterfaceC40253q) {
                m160404j(i11, type);
                if (!this.f143423r) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                InterfaceC40253q interfaceC40253q = (InterfaceC40253q) annotation;
                this.f143413h = true;
                String strValue5 = interfaceC40253q.value();
                Class<?> clsM160466h8 = C39543j0.m160466h(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsM160466h8)) {
                        if (clsM160466h8.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(clsM160466h8.getComponentType())) {
                                return AbstractC39558x.o.f143555a.m160506b();
                            }
                            throw C39543j0.m160474p(this.f143408c, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (MultipartBody.Part.class.isAssignableFrom(clsM160466h8)) {
                            return AbstractC39558x.o.f143555a;
                        }
                        throw C39543j0.m160474p(this.f143408c, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (MultipartBody.Part.class.isAssignableFrom(C39543j0.m160466h(C39543j0.m160465g(0, (ParameterizedType) type)))) {
                            return AbstractC39558x.o.f143555a.m160507c();
                        }
                        throw C39543j0.m160474p(this.f143408c, i11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw C39543j0.m160474p(this.f143408c, i11, clsM160466h8.getSimpleName() + " must include generic type (e.g., " + clsM160466h8.getSimpleName() + "<String>)", new Object[0]);
                }
                Headers headersM157125of = Headers.m157125of("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", interfaceC40253q.encoding());
                if (!Iterable.class.isAssignableFrom(clsM160466h8)) {
                    if (!clsM160466h8.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsM160466h8)) {
                            throw C39543j0.m160474p(this.f143408c, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new AbstractC39558x.i(this.f143408c, i11, headersM157125of, this.f143406a.m160432m(type, annotationArr, this.f143409d));
                    }
                    Class<?> clsM160395a = m160395a(clsM160466h8.getComponentType());
                    if (MultipartBody.Part.class.isAssignableFrom(clsM160395a)) {
                        throw C39543j0.m160474p(this.f143408c, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC39558x.i(this.f143408c, i11, headersM157125of, this.f143406a.m160432m(clsM160395a, annotationArr, this.f143409d)).m160506b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeM160465g4 = C39543j0.m160465g(0, (ParameterizedType) type);
                    if (MultipartBody.Part.class.isAssignableFrom(C39543j0.m160466h(typeM160465g4))) {
                        throw C39543j0.m160474p(this.f143408c, i11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC39558x.i(this.f143408c, i11, headersM157125of, this.f143406a.m160432m(typeM160465g4, annotationArr, this.f143409d)).m160507c();
                }
                throw C39543j0.m160474p(this.f143408c, i11, clsM160466h8.getSimpleName() + " must include generic type (e.g., " + clsM160466h8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof InterfaceC40254r) {
                m160404j(i11, type);
                if (!this.f143423r) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f143413h = true;
                Class<?> clsM160466h9 = C39543j0.m160466h(type);
                if (!Map.class.isAssignableFrom(clsM160466h9)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeM160467i4 = C39543j0.m160467i(type, clsM160466h9, Map.class);
                if (!(typeM160467i4 instanceof ParameterizedType)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeM160467i4;
                Type typeM160465g5 = C39543j0.m160465g(0, parameterizedType4);
                if (String.class == typeM160465g5) {
                    Type typeM160465g6 = C39543j0.m160465g(1, parameterizedType4);
                    if (MultipartBody.Part.class.isAssignableFrom(C39543j0.m160466h(typeM160465g6))) {
                        throw C39543j0.m160474p(this.f143408c, i11, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC39558x.j(this.f143408c, i11, this.f143406a.m160432m(typeM160465g6, annotationArr, this.f143409d), ((InterfaceC40254r) annotation).encoding());
                }
                throw C39543j0.m160474p(this.f143408c, i11, "@PartMap keys must be of type String: " + typeM160465g5, new Object[0]);
            }
            if (annotation instanceof InterfaceC40237a) {
                m160404j(i11, type);
                if (this.f143422q || this.f143423r) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f143414i) {
                    throw C39543j0.m160474p(this.f143408c, i11, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    InterfaceC39540i interfaceC39540iM160432m = this.f143406a.m160432m(type, annotationArr, this.f143409d);
                    this.f143414i = true;
                    return new AbstractC39558x.c(this.f143408c, i11, interfaceC39540iM160432m);
                } catch (RuntimeException e11) {
                    throw C39543j0.m160475q(this.f143408c, e11, i11, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof InterfaceC40260x)) {
                return null;
            }
            m160404j(i11, type);
            Class<?> clsM160466h10 = C39543j0.m160466h(type);
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                AbstractC39558x<?> abstractC39558x = this.f143428w[i12];
                if ((abstractC39558x instanceof AbstractC39558x.q) && ((AbstractC39558x.q) abstractC39558x).f143558a.equals(clsM160466h10)) {
                    throw C39543j0.m160474p(this.f143408c, i11, "@Tag type " + clsM160466h10.getName() + " is duplicate of " + C39559y.f143560b.mo160353a(this.f143408c, i12) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new AbstractC39558x.q(clsM160466h10);
        }

        /* renamed from: a */
        public static Class<?> m160395a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: h */
        public static Set<String> m160396h(String str) {
            Matcher matcher = f143405z.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: b */
        public C39531d0 m160397b() {
            for (Annotation annotation : this.f143409d) {
                m160400e(annotation);
            }
            if (this.f143420o == null) {
                throw C39543j0.m160472n(this.f143408c, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f143421p) {
                if (this.f143423r) {
                    throw C39543j0.m160472n(this.f143408c, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f143422q) {
                    throw C39543j0.m160472n(this.f143408c, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f143410e.length;
            this.f143428w = new AbstractC39558x[length];
            int i11 = length - 1;
            int i12 = 0;
            while (true) {
                boolean z11 = true;
                if (i12 >= length) {
                    break;
                }
                AbstractC39558x<?>[] abstractC39558xArr = this.f143428w;
                Type type = this.f143411f[i12];
                Annotation[] annotationArr = this.f143410e[i12];
                if (i12 != i11) {
                    z11 = false;
                }
                abstractC39558xArr[i12] = m160401f(i12, type, annotationArr, z11);
                i12++;
            }
            if (this.f143424s == null && !this.f143419n) {
                throw C39543j0.m160472n(this.f143408c, "Missing either @%s URL or @Url parameter.", this.f143420o);
            }
            boolean z12 = this.f143422q;
            if (!z12 && !this.f143423r && !this.f143421p && this.f143414i) {
                throw C39543j0.m160472n(this.f143408c, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z12 && !this.f143412g) {
                throw C39543j0.m160472n(this.f143408c, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f143423r || this.f143413h) {
                return new C39531d0(this);
            }
            throw C39543j0.m160472n(this.f143408c, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        /* renamed from: c */
        public final Headers m160398c(String[] strArr, boolean z11) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw C39543j0.m160472n(this.f143408c, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f143426u = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e11) {
                        throw C39543j0.m160473o(this.f143408c, e11, "Malformed content type: %s", strTrim);
                    }
                } else if (z11) {
                    builder.addUnsafeNonAscii(strSubstring, strTrim);
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        /* renamed from: d */
        public final void m160399d(String str, String str2, boolean z11) {
            String str3 = this.f143420o;
            if (str3 != null) {
                throw C39543j0.m160472n(this.f143408c, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f143420o = str;
            this.f143421p = z11;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f143405z.matcher(strSubstring).find()) {
                    throw C39543j0.m160472n(this.f143408c, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f143424s = str2;
            this.f143427v = m160396h(str2);
        }

        /* renamed from: e */
        public final void m160400e(Annotation annotation) {
            if (annotation instanceof InterfaceC40238b) {
                m160399d(Request.Method.DELETE, ((InterfaceC40238b) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC40242f) {
                m160399d("GET", ((InterfaceC40242f) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC40243g) {
                m160399d("HEAD", ((InterfaceC40243g) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC40250n) {
                m160399d(HttpClientStack.HttpPatch.METHOD_NAME, ((InterfaceC40250n) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC40251o) {
                m160399d("POST", ((InterfaceC40251o) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC40252p) {
                m160399d(Request.Method.PUT, ((InterfaceC40252p) annotation).value(), true);
                return;
            }
            if (annotation instanceof InterfaceC40249m) {
                m160399d(Request.Method.OPTION, ((InterfaceC40249m) annotation).value(), false);
                return;
            }
            if (annotation instanceof InterfaceC40244h) {
                InterfaceC40244h interfaceC40244h = (InterfaceC40244h) annotation;
                m160399d(interfaceC40244h.method(), interfaceC40244h.path(), interfaceC40244h.hasBody());
                return;
            }
            if (annotation instanceof InterfaceC40247k) {
                InterfaceC40247k interfaceC40247k = (InterfaceC40247k) annotation;
                String[] strArrValue = interfaceC40247k.value();
                if (strArrValue.length == 0) {
                    throw C39543j0.m160472n(this.f143408c, "@Headers annotation is empty.", new Object[0]);
                }
                this.f143425t = m160398c(strArrValue, interfaceC40247k.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof InterfaceC40248l) {
                if (this.f143422q) {
                    throw C39543j0.m160472n(this.f143408c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f143423r = true;
            } else if (annotation instanceof InterfaceC40241e) {
                if (this.f143423r) {
                    throw C39543j0.m160472n(this.f143408c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f143422q = true;
            }
        }

        /* renamed from: i */
        public final void m160403i(int i11, String str) {
            if (!f143403A.matcher(str).matches()) {
                throw C39543j0.m160474p(this.f143408c, i11, "@Path parameter name must match %s. Found: %s", f143405z.pattern(), str);
            }
            if (!this.f143427v.contains(str)) {
                throw C39543j0.m160474p(this.f143408c, i11, "URL \"%s\" does not contain \"{%s}\".", this.f143424s, str);
            }
        }

        public a(C39535f0 c39535f0, Class<?> cls, Method method) {
            this.f143406a = c39535f0;
            this.f143407b = cls;
            this.f143408c = method;
            this.f143409d = method.getAnnotations();
            this.f143411f = method.getGenericParameterTypes();
            this.f143410e = method.getParameterAnnotations();
        }

        /* renamed from: j */
        public final void m160404j(int i11, Type type) {
            if (!C39543j0.m160468j(type)) {
            } else {
                throw C39543j0.m160474p(this.f143408c, i11, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    /* renamed from: b */
    public static C39531d0 m160393b(C39535f0 c39535f0, Class<?> cls, Method method) {
        return new a(c39535f0, cls, method).m160397b();
    }

    /* renamed from: a */
    public okhttp3.Request m160394a(@Nullable Object obj, Object[] objArr) throws IOException {
        AbstractC39558x<?>[] abstractC39558xArr = this.f143401k;
        int length = objArr.length;
        if (length != abstractC39558xArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC39558xArr.length + ")");
        }
        C39529c0 c39529c0 = new C39529c0(this.f143394d, this.f143393c, this.f143395e, this.f143396f, this.f143397g, this.f143398h, this.f143399i, this.f143400j);
        if (this.f143402l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
            abstractC39558xArr[i11].mo160505a(c39529c0, objArr[i11]);
        }
        return c39529c0.m160389k().tag(C39554t.class, new C39554t(this.f143391a, obj, this.f143392b, arrayList)).build();
    }

    public C39531d0(a aVar) {
        this.f143391a = aVar.f143407b;
        this.f143392b = aVar.f143408c;
        this.f143393c = aVar.f143406a.f143435c;
        this.f143394d = aVar.f143420o;
        this.f143395e = aVar.f143424s;
        this.f143396f = aVar.f143425t;
        this.f143397g = aVar.f143426u;
        this.f143398h = aVar.f143421p;
        this.f143399i = aVar.f143422q;
        this.f143400j = aVar.f143423r;
        this.f143401k = aVar.f143428w;
        this.f143402l = aVar.f143429x;
    }
}
