package p952t0;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.serializer.C3781w;
import com.alibaba.fastjson.serializer.InterfaceC3782x;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.JSONWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;
import javax.ws.rs.ext.ContextResolver;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;
import javax.ws.rs.ext.Provider;
import javax.ws.rs.ext.Providers;
import p869q0.C39157a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Produces({"*/*"})
@Provider
@Consumes({"*/*"})
/* renamed from: t0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40115c implements MessageBodyReader<Object>, MessageBodyWriter<Object> {

    /* renamed from: i */
    public static final Class<?>[] f146213i = {InputStream.class, Reader.class};

    /* renamed from: j */
    public static final Class<?>[] f146214j = {InputStream.class, OutputStream.class, Writer.class, StreamingOutput.class, Response.class};

    /* renamed from: a */
    @Deprecated
    public Charset f146215a;

    /* renamed from: b */
    @Deprecated
    public SerializerFeature[] f146216b;

    /* renamed from: c */
    @Deprecated
    public InterfaceC3782x[] f146217c;

    /* renamed from: d */
    @Deprecated
    public String f146218d;

    /* renamed from: e */
    @Context
    public Providers f146219e;

    /* renamed from: f */
    public C39157a f146220f;

    /* renamed from: g */
    public Class<?>[] f146221g;

    /* renamed from: h */
    public boolean f146222h;

    public C40115c() {
        this.f146215a = Charset.forName("UTF-8");
        this.f146216b = new SerializerFeature[0];
        this.f146217c = new InterfaceC3782x[0];
        this.f146220f = new C39157a();
    }

    /* renamed from: t */
    public static final int m163071t(OutputStream outputStream, Charset charset, Object obj, C3781w c3781w, InterfaceC3782x[] interfaceC3782xArr, String str, int i11, SerializerFeature... serializerFeatureArr) throws IOException {
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i11 |= serializerFeature.mask;
        }
        JSONWriter.C3839a c3839aCreateWriteContext = AbstractC3746g.createWriteContext(c3781w, i11, serializerFeatureArr);
        JSONWriter jSONWriterM10217V0 = JSONWriter.m10217V0(c3839aCreateWriteContext);
        c3839aCreateWriteContext.m10342F(str);
        if (interfaceC3782xArr != null) {
            try {
                for (InterfaceC3782x interfaceC3782x : interfaceC3782xArr) {
                    AbstractC3746g.configFilter(c3839aCreateWriteContext, interfaceC3782x);
                }
            } catch (Throwable th2) {
                jSONWriterM10217V0.close();
                throw th2;
            }
        }
        jSONWriterM10217V0.mo10291l1(obj);
        int iMo10302p = jSONWriterM10217V0.mo10302p(outputStream, charset);
        jSONWriterM10217V0.close();
        return iMo10302p;
    }

    /* renamed from: g */
    public boolean m163078g(MediaType mediaType) {
        if (mediaType != null) {
            String subtype = mediaType.getSubtype();
            if (!"json".equalsIgnoreCase(subtype) && !subtype.endsWith("+json") && !"javascript".equals(subtype) && !"x-javascript".equals(subtype) && !"x-json".equals(subtype) && !"x-www-form-urlencoded".equalsIgnoreCase(subtype) && !subtype.endsWith("x-www-form-urlencoded")) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m163079h(Class<?> cls, Class<?>[] clsArr) {
        if (cls == null) {
            return false;
        }
        for (Class<?> cls2 : clsArr) {
            if (cls2.isAssignableFrom(cls)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public boolean m163081j(Class<?> cls, Annotation[] annotationArr) {
        if (cls == null) {
            return false;
        }
        Class<?>[] clsArr = this.f146221g;
        if (clsArr == null) {
            return true;
        }
        for (Class<?> cls2 : clsArr) {
            if (cls2 == cls) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    /* renamed from: a */
    public Charset m163072a() {
        return this.f146220f.m159486a();
    }

    @Deprecated
    /* renamed from: b */
    public String m163073b() {
        return this.f146220f.m159488c();
    }

    /* renamed from: c */
    public C39157a m163074c() {
        return this.f146220f;
    }

    @Deprecated
    /* renamed from: d */
    public SerializerFeature[] m163075d() {
        return this.f146220f.m159494i();
    }

    @Deprecated
    /* renamed from: e */
    public InterfaceC3782x[] m163076e() {
        return this.f146220f.m159493h();
    }

    /* renamed from: f */
    public long m163077f(Object obj, Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
        return -1L;
    }

    /* renamed from: l */
    public C39157a m163083l(Class<?> cls, MediaType mediaType) {
        Providers providers = this.f146219e;
        if (providers != null) {
            ContextResolver contextResolver = providers.getContextResolver(C39157a.class, mediaType);
            if (contextResolver == null) {
                contextResolver = this.f146219e.getContextResolver(C39157a.class, (MediaType) null);
            }
            if (contextResolver != null) {
                return (C39157a) contextResolver.getContext(cls);
            }
        }
        return this.f146220f;
    }

    /* renamed from: m */
    public Object m163084m(Class<Object> cls, Type type, Annotation[] annotationArr, MediaType mediaType, MultivaluedMap<String, String> multivaluedMap, InputStream inputStream) throws WebApplicationException, IOException {
        throw new JSONException("TODO");
    }

    @Deprecated
    /* renamed from: n */
    public void m163085n(Charset charset) {
        this.f146220f.m159496k(charset);
    }

    @Deprecated
    /* renamed from: o */
    public void m163086o(String str) {
        this.f146220f.m159498m(str);
    }

    /* renamed from: p */
    public void m163087p(C39157a c39157a) {
        this.f146220f = c39157a;
    }

    @Deprecated
    /* renamed from: q */
    public void m163088q(SerializerFeature... serializerFeatureArr) {
        this.f146220f.m159504s(serializerFeatureArr);
    }

    @Deprecated
    /* renamed from: r */
    public void m163089r(InterfaceC3782x... interfaceC3782xArr) {
        this.f146220f.m159503r(interfaceC3782xArr);
    }

    /* renamed from: s */
    public C40115c m163090s(boolean z11) {
        this.f146222h = z11;
        return this;
    }

    /* renamed from: i */
    public boolean m163080i(Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
        if (!m163078g(mediaType) || !m163079h(cls, f146213i)) {
            return false;
        }
        return m163081j(cls, annotationArr);
    }

    /* renamed from: k */
    public boolean m163082k(Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
        if (!m163078g(mediaType) || !m163079h(cls, f146214j)) {
            return false;
        }
        return m163081j(cls, annotationArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.ws.rs.WebApplicationException */
    /* renamed from: u */
    public void m163091u(Object obj, Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType, MultivaluedMap<String, Object> multivaluedMap, OutputStream outputStream) throws WebApplicationException, IOException {
        SerializerFeature[] serializerFeatureArr;
        C39157a c39157aM163083l = m163083l(cls, mediaType);
        SerializerFeature[] serializerFeatureArrM159494i = c39157aM163083l.m159494i();
        if (this.f146222h) {
            if (serializerFeatureArrM159494i == null) {
                serializerFeatureArr = new SerializerFeature[]{SerializerFeature.PrettyFormat};
            } else {
                ArrayList arrayList = new ArrayList(Arrays.asList(serializerFeatureArrM159494i));
                arrayList.add(SerializerFeature.PrettyFormat);
                serializerFeatureArr = (SerializerFeature[]) arrayList.toArray(serializerFeatureArrM159494i);
            }
            c39157aM163083l.m159504s(serializerFeatureArr);
        }
        try {
            m163071t(outputStream, c39157aM163083l.m159486a(), obj, c39157aM163083l.m159492g(), c39157aM163083l.m159493h(), c39157aM163083l.m159488c(), AbstractC3746g.DEFAULT_GENERATE_FEATURE, c39157aM163083l.m159494i());
            outputStream.flush();
        } catch (JSONException e11) {
            throw new WebApplicationException(e11);
        }
    }

    public C40115c(Class<?>[] clsArr) {
        this.f146215a = Charset.forName("UTF-8");
        this.f146216b = new SerializerFeature[0];
        this.f146217c = new InterfaceC3782x[0];
        this.f146220f = new C39157a();
        this.f146221g = clsArr;
    }

    @Deprecated
    public C40115c(String str) {
        this.f146215a = Charset.forName("UTF-8");
        this.f146216b = new SerializerFeature[0];
        this.f146217c = new InterfaceC3782x[0];
        C39157a c39157a = new C39157a();
        this.f146220f = c39157a;
        c39157a.m159496k(Charset.forName(str));
    }
}
