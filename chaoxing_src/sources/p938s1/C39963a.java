package p938s1;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.JSONException;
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
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39963a extends AbstractHttpMessageConverter<Object> implements GenericHttpMessageConverter<Object> {

    /* renamed from: a */
    public C37292a f145751a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s1.a$a */
    public static class a {

        /* renamed from: a */
        public static boolean f145752a;

        static {
            try {
                Class.forName("org.springframework.core.ResolvableType");
                f145752a = true;
            } catch (ClassNotFoundException unused) {
                f145752a = false;
            }
        }

        /* renamed from: c */
        public static Type m162481c(Type type, Class<?> cls) {
            if (cls == null) {
                return type;
            }
            ResolvableType resolvableTypeForType = ResolvableType.forType(type);
            if (type instanceof TypeVariable) {
                ResolvableType resolvableTypeM162483e = m162483e((TypeVariable) type, ResolvableType.forClass(cls));
                return resolvableTypeM162483e != ResolvableType.NONE ? resolvableTypeM162483e.resolve() : type;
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
                    ResolvableType resolvableTypeM162483e2 = m162483e((TypeVariable) type2, ResolvableType.forClass(cls));
                    if (resolvableTypeM162483e2 != ResolvableType.NONE) {
                        clsArr[i11] = resolvableTypeM162483e2.resolve();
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
        public static boolean m162482d() {
            return f145752a;
        }

        /* renamed from: e */
        public static ResolvableType m162483e(TypeVariable<?> typeVariable, ResolvableType resolvableType) {
            if (resolvableType.hasGenerics()) {
                ResolvableType resolvableTypeForType = ResolvableType.forType(typeVariable, resolvableType);
                if (resolvableTypeForType.resolve() != null) {
                    return resolvableTypeForType;
                }
            }
            ResolvableType superType = resolvableType.getSuperType();
            if (superType != ResolvableType.NONE) {
                ResolvableType resolvableTypeM162483e = m162483e(typeVariable, superType);
                if (resolvableTypeM162483e.resolve() != null) {
                    return resolvableTypeM162483e;
                }
            }
            for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
                ResolvableType resolvableTypeM162483e2 = m162483e(typeVariable, resolvableType2);
                if (resolvableTypeM162483e2.resolve() != null) {
                    return resolvableTypeM162483e2;
                }
            }
            return ResolvableType.NONE;
        }
    }

    /* renamed from: f */
    public Object m162473f(Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m162474g(m162471d(cls, null), httpInputMessage);
    }

    /* renamed from: i */
    public boolean m162476i(Class<?> cls) {
        return true;
    }

    public C39963a() {
        super(MediaType.ALL);
        this.f145751a = new C37292a();
    }

    /* renamed from: c */
    public C37292a m162470c() {
        return this.f145751a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotReadableException */
    /* renamed from: g */
    public final Object m162474g(Type type, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                InputStream body = httpInputMessage.getBody();
                byte[] bArr = new byte[65536];
                while (true) {
                    int i11 = body.read(bArr);
                    if (i11 == -1) {
                        Object objM10416C0 = C3853d.m10416C0(byteArrayOutputStream.toByteArray(), type, this.f145751a.m153271b(), this.f145751a.m153273d(), this.f145751a.m153272c());
                        byteArrayOutputStream.close();
                        return objM10416C0;
                    }
                    if (i11 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                }
            } finally {
            }
        } catch (JSONException e11) {
            throw new HttpMessageNotReadableException("JSON parse error: " + e11.getMessage(), e11, httpInputMessage);
        } catch (IOException e12) {
            throw new HttpMessageNotReadableException("I/O error while reading input message", e12, httpInputMessage);
        }
    }

    /* renamed from: h */
    public void m162475h(C37292a c37292a) {
        this.f145751a = c37292a;
    }

    /* renamed from: a */
    public boolean m162468a(Type type, Class<?> cls, MediaType mediaType) {
        return super.canRead(cls, mediaType);
    }

    /* renamed from: b */
    public boolean m162469b(Type type, Class<?> cls, MediaType mediaType) {
        return super.canWrite(cls, mediaType);
    }

    /* renamed from: d */
    public Type m162471d(Type type, Class<?> cls) {
        if (a.m162482d()) {
            return a.m162481c(type, cls);
        }
        return type;
    }

    /* renamed from: e */
    public Object m162472e(Type type, Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m162474g(m162471d(type, cls), httpInputMessage);
    }

    /* renamed from: j */
    public void m162477j(Object obj, Type type, MediaType mediaType, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        super.write(obj, mediaType, httpOutputMessage);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotWritableException */
    /* renamed from: k */
    public void m162478k(Object obj, HttpOutputMessage httpOutputMessage) throws Throwable {
        int iM10486h1;
        HttpHeaders headers = httpOutputMessage.getHeaders();
        try {
            if ((obj instanceof String) && C3853d.m10501o((String) obj)) {
                byte[] bytes = ((String) obj).getBytes(this.f145751a.m153270a());
                iM10486h1 = bytes.length;
                httpOutputMessage.getBody().write(bytes, 0, bytes.length);
            } else {
                iM10486h1 = C3853d.m10486h1(httpOutputMessage.getBody(), obj, this.f145751a.m153271b(), this.f145751a.m153276g(), this.f145751a.m153275f());
            }
            if (headers.getContentLength() < 0 && this.f145751a.m153278i()) {
                headers.setContentLength(iM10486h1);
            }
        } catch (JSONException e11) {
            throw new HttpMessageNotWritableException("Could not write JSON: " + e11.getMessage(), e11);
        } catch (IOException e12) {
            throw new HttpMessageNotWritableException("I/O error while writing output message", e12);
        }
    }
}
