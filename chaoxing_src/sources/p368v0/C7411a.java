package p368v0;

import com.alibaba.fastjson.AbstractC3221g;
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
import p317q0.C6666a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7411a extends AbstractHttpMessageConverter<Object> implements GenericHttpMessageConverter<Object> {

    /* renamed from: a */
    public C6666a f23072a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v0.a$a */
    public static class a {

        /* renamed from: a */
        public static boolean f23073a;

        static {
            try {
                Class.forName("org.springframework.core.ResolvableType");
                f23073a = true;
            } catch (ClassNotFoundException unused) {
                f23073a = false;
            }
        }

        /* renamed from: c */
        public static Type m24814c(Type type, Class<?> cls) {
            if (cls == null) {
                return type;
            }
            ResolvableType resolvableTypeForType = ResolvableType.forType(type);
            if (type instanceof TypeVariable) {
                ResolvableType resolvableTypeM24816e = m24816e((TypeVariable) type, ResolvableType.forClass(cls));
                return resolvableTypeM24816e != ResolvableType.NONE ? resolvableTypeM24816e.resolve() : type;
            }
            if (!(type instanceof ParameterizedType) || !resolvableTypeForType.hasUnresolvableGenerics()) {
                return type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class[] clsArr = new Class[parameterizedType.getActualTypeArguments().length];
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i9 = 0; i9 < actualTypeArguments.length; i9++) {
                Type type2 = actualTypeArguments[i9];
                if (type2 instanceof TypeVariable) {
                    ResolvableType resolvableTypeM24816e2 = m24816e((TypeVariable) type2, ResolvableType.forClass(cls));
                    if (resolvableTypeM24816e2 != ResolvableType.NONE) {
                        clsArr[i9] = resolvableTypeM24816e2.resolve();
                    } else {
                        clsArr[i9] = ResolvableType.forType(type2).resolve();
                    }
                } else {
                    clsArr[i9] = ResolvableType.forType(type2).resolve();
                }
            }
            return ResolvableType.forClassWithGenerics(resolvableTypeForType.getRawClass(), clsArr).getType();
        }

        /* renamed from: d */
        public static boolean m24815d() {
            return f23073a;
        }

        /* renamed from: e */
        public static ResolvableType m24816e(TypeVariable<?> typeVariable, ResolvableType resolvableType) {
            if (resolvableType.hasGenerics()) {
                ResolvableType resolvableTypeForType = ResolvableType.forType(typeVariable, resolvableType);
                if (resolvableTypeForType.resolve() != null) {
                    return resolvableTypeForType;
                }
            }
            ResolvableType superType = resolvableType.getSuperType();
            if (superType != ResolvableType.NONE) {
                ResolvableType resolvableTypeM24816e = m24816e(typeVariable, superType);
                if (resolvableTypeM24816e.resolve() != null) {
                    return resolvableTypeM24816e;
                }
            }
            for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
                ResolvableType resolvableTypeM24816e2 = m24816e(typeVariable, resolvableType2);
                if (resolvableTypeM24816e2.resolve() != null) {
                    return resolvableTypeM24816e2;
                }
            }
            return ResolvableType.NONE;
        }
    }

    /* renamed from: f */
    public Object m24806f(Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m24807g(m24804d(cls, null), httpInputMessage);
    }

    /* renamed from: i */
    public boolean m24809i(Class<?> cls) {
        return true;
    }

    public C7411a() {
        super(MediaType.ALL);
        this.f23072a = new C6666a();
    }

    /* renamed from: c */
    public C6666a m24803c() {
        return this.f23072a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotReadableException */
    /* renamed from: g */
    public final Object m24807g(Type type, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                InputStream body = httpInputMessage.getBody();
                byte[] bArr = new byte[65536];
                while (true) {
                    int i9 = body.read(bArr);
                    if (i9 == -1) {
                        Object object = AbstractC3221g.parseObject(byteArrayOutputStream.toByteArray(), type, this.f23072a.m22005d());
                        byteArrayOutputStream.close();
                        return object;
                    }
                    if (i9 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i9);
                    }
                }
            } finally {
            }
        } catch (JSONException e10) {
            throw new HttpMessageNotReadableException("JSON parse error: " + e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new HttpMessageNotReadableException("I/O error while reading input message", e11);
        }
    }

    /* renamed from: h */
    public void m24808h(C6666a c6666a) {
        this.f23072a = c6666a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotWritableException */
    /* renamed from: k */
    public void m24811k(Object obj, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                HttpHeaders headers = httpOutputMessage.getHeaders();
                int iWriteJSONString = AbstractC3221g.writeJSONString(byteArrayOutputStream, obj, this.f23072a.m22009h(), this.f23072a.m22010i());
                if (headers.getContentLength() < 0 && this.f23072a.m22011j()) {
                    headers.setContentLength(iWriteJSONString);
                }
                byteArrayOutputStream.writeTo(httpOutputMessage.getBody());
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (JSONException e10) {
            throw new HttpMessageNotWritableException("Could not write JSON: " + e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new HttpMessageNotWritableException("I/O error while writing output message", e11);
        }
    }

    /* renamed from: a */
    public boolean m24801a(Type type, Class<?> cls, MediaType mediaType) {
        return super.canRead(cls, mediaType);
    }

    /* renamed from: b */
    public boolean m24802b(Type type, Class<?> cls, MediaType mediaType) {
        return super.canWrite(cls, mediaType);
    }

    /* renamed from: d */
    public Type m24804d(Type type, Class<?> cls) {
        if (a.m24815d()) {
            return a.m24814c(type, cls);
        }
        return type;
    }

    /* renamed from: e */
    public Object m24805e(Type type, Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m24807g(m24804d(type, cls), httpInputMessage);
    }

    /* renamed from: j */
    public void m24810j(Object obj, Type type, MediaType mediaType, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        super.write(obj, mediaType, httpOutputMessage);
    }
}
