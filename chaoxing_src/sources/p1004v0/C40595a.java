package p1004v0;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.JSONException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import org.springframework.core.ResolvableType;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import p869q0.C39157a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40595a extends AbstractHttpMessageConverter<Object> implements GenericHttpMessageConverter<Object> {

    /* renamed from: a */
    public C39157a f148102a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v0.a$a */
    public static class a {

        /* renamed from: a */
        public static boolean f148103a;

        static {
            try {
                Class.forName("org.springframework.core.ResolvableType");
                f148103a = true;
            } catch (ClassNotFoundException unused) {
                f148103a = false;
            }
        }

        /* renamed from: c */
        public static Type m165192c(Type type, Class<?> cls) {
            if (cls == null) {
                return type;
            }
            ResolvableType resolvableTypeForType = ResolvableType.forType(type);
            if (type instanceof TypeVariable) {
                ResolvableType resolvableTypeM165194e = m165194e((TypeVariable) type, ResolvableType.forClass(cls));
                return resolvableTypeM165194e != ResolvableType.NONE ? resolvableTypeM165194e.resolve() : type;
            }
            if (!(type instanceof ParameterizedType) || !resolvableTypeForType.hasUnresolvableGenerics()) {
                return type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class[] clsArr = new Class[parameterizedType.getActualTypeArguments().length];
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                Type type2 = actualTypeArguments[i11];
                if (type2 instanceof TypeVariable) {
                    ResolvableType resolvableTypeM165194e2 = m165194e((TypeVariable) type2, ResolvableType.forClass(cls));
                    if (resolvableTypeM165194e2 != ResolvableType.NONE) {
                        clsArr[i11] = resolvableTypeM165194e2.resolve();
                    } else {
                        clsArr[i11] = ResolvableType.forType(type2).resolve();
                    }
                } else {
                    clsArr[i11] = ResolvableType.forType(type2).resolve();
                }
            }
            return ResolvableType.forClassWithGenerics(resolvableTypeForType.getRawClass(), clsArr).getType();
        }

        /* renamed from: d */
        public static boolean m165193d() {
            return f148103a;
        }

        /* renamed from: e */
        public static ResolvableType m165194e(TypeVariable<?> typeVariable, ResolvableType resolvableType) {
            if (resolvableType.hasGenerics()) {
                ResolvableType resolvableTypeForType = ResolvableType.forType(typeVariable, resolvableType);
                if (resolvableTypeForType.resolve() != null) {
                    return resolvableTypeForType;
                }
            }
            ResolvableType superType = resolvableType.getSuperType();
            if (superType != ResolvableType.NONE) {
                ResolvableType resolvableTypeM165194e = m165194e(typeVariable, superType);
                if (resolvableTypeM165194e.resolve() != null) {
                    return resolvableTypeM165194e;
                }
            }
            for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
                ResolvableType resolvableTypeM165194e2 = m165194e(typeVariable, resolvableType2);
                if (resolvableTypeM165194e2.resolve() != null) {
                    return resolvableTypeM165194e2;
                }
            }
            return ResolvableType.NONE;
        }
    }

    /* renamed from: f */
    public Object m165184f(Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m165185g(m165182d(cls, null), httpInputMessage);
    }

    /* renamed from: i */
    public boolean m165187i(Class<?> cls) {
        return true;
    }

    public C40595a() {
        super(MediaType.ALL);
        this.f148102a = new C39157a();
    }

    /* renamed from: c */
    public C39157a m165181c() {
        return this.f148102a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotReadableException */
    /* renamed from: g */
    public final Object m165185g(Type type, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                InputStream body = httpInputMessage.getBody();
                byte[] bArr = new byte[65536];
                while (true) {
                    int i11 = body.read(bArr);
                    if (i11 == -1) {
                        Object object = AbstractC3746g.parseObject(byteArrayOutputStream.toByteArray(), type, this.f148102a.m159489d());
                        byteArrayOutputStream.close();
                        return object;
                    }
                    if (i11 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                }
            } finally {
            }
        } catch (JSONException e11) {
            throw new HttpMessageNotReadableException("JSON parse error: " + e11.getMessage(), e11);
        } catch (IOException e12) {
            throw new HttpMessageNotReadableException("I/O error while reading input message", e12);
        }
    }

    /* renamed from: h */
    public void m165186h(C39157a c39157a) {
        this.f148102a = c39157a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotWritableException */
    /* renamed from: k */
    public void m165189k(Object obj, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                HttpHeaders headers = httpOutputMessage.getHeaders();
                int iWriteJSONString = AbstractC3746g.writeJSONString(byteArrayOutputStream, obj, this.f148102a.m159493h(), this.f148102a.m159494i());
                if (headers.getContentLength() < 0 && this.f148102a.m159495j()) {
                    headers.setContentLength(iWriteJSONString);
                }
                byteArrayOutputStream.writeTo(httpOutputMessage.getBody());
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (JSONException e11) {
            throw new HttpMessageNotWritableException("Could not write JSON: " + e11.getMessage(), e11);
        } catch (IOException e12) {
            throw new HttpMessageNotWritableException("I/O error while writing output message", e12);
        }
    }

    /* renamed from: a */
    public boolean m165179a(Type type, Class<?> cls, MediaType mediaType) {
        return super.canRead(cls, mediaType);
    }

    /* renamed from: b */
    public boolean m165180b(Type type, Class<?> cls, MediaType mediaType) {
        return super.canWrite(cls, mediaType);
    }

    /* renamed from: d */
    public Type m165182d(Type type, Class<?> cls) {
        if (a.m165193d()) {
            return a.m165192c(type, cls);
        }
        return type;
    }

    /* renamed from: e */
    public Object m165183e(Type type, Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m165185g(m165182d(type, cls), httpInputMessage);
    }

    /* renamed from: j */
    public void m165188j(Object obj, Type type, MediaType mediaType, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        super.write(obj, mediaType, httpOutputMessage);
    }
}
