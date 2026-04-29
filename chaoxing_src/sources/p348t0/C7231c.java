package p348t0;

import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.serializer.C3256w;
import com.alibaba.fastjson.serializer.InterfaceC3257x;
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
import p317q0.C6666a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Produces({"*/*"})
@Provider
@Consumes({"*/*"})
/* renamed from: t0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7231c implements MessageBodyReader<Object>, MessageBodyWriter<Object> {

    /* renamed from: i */
    public static final Class<?>[] f22683i = {InputStream.class, Reader.class};

    /* renamed from: j */
    public static final Class<?>[] f22684j = {InputStream.class, OutputStream.class, Writer.class, StreamingOutput.class, Response.class};

    /* renamed from: a */
    @Deprecated
    public Charset f22685a;

    /* renamed from: b */
    @Deprecated
    public SerializerFeature[] f22686b;

    /* renamed from: c */
    @Deprecated
    public InterfaceC3257x[] f22687c;

    /* renamed from: d */
    @Deprecated
    public String f22688d;

    /* renamed from: e */
    @Context
    public Providers f22689e;

    /* renamed from: f */
    public C6666a f22690f;

    /* renamed from: g */
    public Class<?>[] f22691g;

    /* renamed from: h */
    public boolean f22692h;

    public C7231c() {
        this.f22685a = Charset.forName("UTF-8");
        this.f22686b = new SerializerFeature[0];
        this.f22687c = new InterfaceC3257x[0];
        this.f22690f = new C6666a();
    }

    /* renamed from: t */
    public static final int m24188t(OutputStream outputStream, Charset charset, Object obj, C3256w c3256w, InterfaceC3257x[] interfaceC3257xArr, String str, int i9, SerializerFeature... serializerFeatureArr) throws IOException {
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i9 |= serializerFeature.mask;
        }
        JSONWriter.C3313a c3313aCreateWriteContext = AbstractC3221g.createWriteContext(c3256w, i9, serializerFeatureArr);
        JSONWriter jSONWriterM6935V0 = JSONWriter.m6935V0(c3313aCreateWriteContext);
        c3313aCreateWriteContext.m7060F(str);
        if (interfaceC3257xArr != null) {
            try {
                for (InterfaceC3257x interfaceC3257x : interfaceC3257xArr) {
                    AbstractC3221g.configFilter(c3313aCreateWriteContext, interfaceC3257x);
                }
            } catch (Throwable th) {
                jSONWriterM6935V0.close();
                throw th;
            }
        }
        jSONWriterM6935V0.mo7009l1(obj);
        int iMo7020p = jSONWriterM6935V0.mo7020p(outputStream, charset);
        jSONWriterM6935V0.close();
        return iMo7020p;
    }

    /* renamed from: g */
    public boolean m24195g(MediaType mediaType) {
        if (mediaType != null) {
            String subtype = mediaType.getSubtype();
            if (!"json".equalsIgnoreCase(subtype) && !subtype.endsWith("+json") && !"javascript".equals(subtype) && !"x-javascript".equals(subtype) && !"x-json".equals(subtype) && !"x-www-form-urlencoded".equalsIgnoreCase(subtype) && !subtype.endsWith("x-www-form-urlencoded")) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m24196h(Class<?> cls, Class<?>[] clsArr) {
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
    public boolean m24198j(Class<?> cls, Annotation[] annotationArr) {
        if (cls == null) {
            return false;
        }
        Class<?>[] clsArr = this.f22691g;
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
    public Charset m24189a() {
        return this.f22690f.m22002a();
    }

    @Deprecated
    /* renamed from: b */
    public String m24190b() {
        return this.f22690f.m22004c();
    }

    /* renamed from: c */
    public C6666a m24191c() {
        return this.f22690f;
    }

    @Deprecated
    /* renamed from: d */
    public SerializerFeature[] m24192d() {
        return this.f22690f.m22010i();
    }

    @Deprecated
    /* renamed from: e */
    public InterfaceC3257x[] m24193e() {
        return this.f22690f.m22009h();
    }

    /* renamed from: f */
    public long m24194f(Object obj, Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
        return -1L;
    }

    /* renamed from: l */
    public C6666a m24200l(Class<?> cls, MediaType mediaType) {
        Providers providers = this.f22689e;
        if (providers != null) {
            ContextResolver contextResolver = providers.getContextResolver(C6666a.class, mediaType);
            if (contextResolver == null) {
                contextResolver = this.f22689e.getContextResolver(C6666a.class, (MediaType) null);
            }
            if (contextResolver != null) {
                return (C6666a) contextResolver.getContext(cls);
            }
        }
        return this.f22690f;
    }

    /* renamed from: m */
    public Object m24201m(Class<Object> cls, Type type, Annotation[] annotationArr, MediaType mediaType, MultivaluedMap<String, String> multivaluedMap, InputStream inputStream) throws WebApplicationException, IOException {
        throw new JSONException("TODO");
    }

    @Deprecated
    /* renamed from: n */
    public void m24202n(Charset charset) {
        this.f22690f.m22012k(charset);
    }

    @Deprecated
    /* renamed from: o */
    public void m24203o(String str) {
        this.f22690f.m22014m(str);
    }

    /* renamed from: p */
    public void m24204p(C6666a c6666a) {
        this.f22690f = c6666a;
    }

    @Deprecated
    /* renamed from: q */
    public void m24205q(SerializerFeature... serializerFeatureArr) {
        this.f22690f.m22020s(serializerFeatureArr);
    }

    @Deprecated
    /* renamed from: r */
    public void m24206r(InterfaceC3257x... interfaceC3257xArr) {
        this.f22690f.m22019r(interfaceC3257xArr);
    }

    /* renamed from: s */
    public C7231c m24207s(boolean z9) {
        this.f22692h = z9;
        return this;
    }

    /* renamed from: i */
    public boolean m24197i(Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
        if (!m24195g(mediaType) || !m24196h(cls, f22683i)) {
            return false;
        }
        return m24198j(cls, annotationArr);
    }

    /* renamed from: k */
    public boolean m24199k(Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType) {
        if (!m24195g(mediaType) || !m24196h(cls, f22684j)) {
            return false;
        }
        return m24198j(cls, annotationArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.ws.rs.WebApplicationException */
    /* renamed from: u */
    public void m24208u(Object obj, Class<?> cls, Type type, Annotation[] annotationArr, MediaType mediaType, MultivaluedMap<String, Object> multivaluedMap, OutputStream outputStream) throws WebApplicationException, IOException {
        SerializerFeature[] serializerFeatureArr;
        C6666a c6666aM24200l = m24200l(cls, mediaType);
        SerializerFeature[] serializerFeatureArrM22010i = c6666aM24200l.m22010i();
        if (this.f22692h) {
            if (serializerFeatureArrM22010i == null) {
                serializerFeatureArr = new SerializerFeature[]{SerializerFeature.PrettyFormat};
            } else {
                ArrayList arrayList = new ArrayList(Arrays.asList(serializerFeatureArrM22010i));
                arrayList.add(SerializerFeature.PrettyFormat);
                serializerFeatureArr = (SerializerFeature[]) arrayList.toArray(serializerFeatureArrM22010i);
            }
            c6666aM24200l.m22020s(serializerFeatureArr);
        }
        try {
            m24188t(outputStream, c6666aM24200l.m22002a(), obj, c6666aM24200l.m22008g(), c6666aM24200l.m22009h(), c6666aM24200l.m22004c(), AbstractC3221g.DEFAULT_GENERATE_FEATURE, c6666aM24200l.m22010i());
            outputStream.flush();
        } catch (JSONException e10) {
            throw new WebApplicationException(e10);
        }
    }

    public C7231c(Class<?>[] clsArr) {
        this.f22685a = Charset.forName("UTF-8");
        this.f22686b = new SerializerFeature[0];
        this.f22687c = new InterfaceC3257x[0];
        this.f22690f = new C6666a();
        this.f22691g = clsArr;
    }

    @Deprecated
    public C7231c(String str) {
        this.f22685a = Charset.forName("UTF-8");
        this.f22686b = new SerializerFeature[0];
        this.f22687c = new InterfaceC3257x[0];
        C6666a c6666a = new C6666a();
        this.f22690f = c6666a;
        c6666a.m22012k(Charset.forName(str));
    }
}
