package p339s1;

import com.alibaba.fastjson2.C3327d;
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
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7171a extends AbstractHttpMessageConverter<Object> implements GenericHttpMessageConverter<Object> {

    /* renamed from: a */
    public C6119a f22506a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s1.a$a */
    public static class a {

        /* renamed from: a */
        public static boolean f22507a;

        static {
            try {
                Class.forName("org.springframework.core.ResolvableType");
                f22507a = true;
            } catch (ClassNotFoundException unused) {
                f22507a = false;
            }
        }

        /* renamed from: c */
        public static Type m23994c(Type type, Class<?> cls) {
            if (cls == null) {
                return type;
            }
            ResolvableType resolvableTypeForType = ResolvableType.forType(type);
            if (type instanceof TypeVariable) {
                ResolvableType resolvableTypeM23996e = m23996e((TypeVariable) type, ResolvableType.forClass(cls));
                return resolvableTypeM23996e != ResolvableType.NONE ? resolvableTypeM23996e.resolve() : type;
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
                    ResolvableType resolvableTypeM23996e2 = m23996e((TypeVariable) type2, ResolvableType.forClass(cls));
                    if (resolvableTypeM23996e2 != ResolvableType.NONE) {
                        clsArr[i9] = resolvableTypeM23996e2.resolve();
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
        public static boolean m23995d() {
            return f22507a;
        }

        /* renamed from: e */
        public static ResolvableType m23996e(TypeVariable<?> typeVariable, ResolvableType resolvableType) {
            if (resolvableType.hasGenerics()) {
                ResolvableType resolvableTypeForType = ResolvableType.forType(typeVariable, resolvableType);
                if (resolvableTypeForType.resolve() != null) {
                    return resolvableTypeForType;
                }
            }
            ResolvableType superType = resolvableType.getSuperType();
            if (superType != ResolvableType.NONE) {
                ResolvableType resolvableTypeM23996e = m23996e(typeVariable, superType);
                if (resolvableTypeM23996e.resolve() != null) {
                    return resolvableTypeM23996e;
                }
            }
            for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
                ResolvableType resolvableTypeM23996e2 = m23996e(typeVariable, resolvableType2);
                if (resolvableTypeM23996e2.resolve() != null) {
                    return resolvableTypeM23996e2;
                }
            }
            return ResolvableType.NONE;
        }
    }

    /* renamed from: f */
    public Object m23986f(Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m23987g(m23984d(cls, null), httpInputMessage);
    }

    /* renamed from: i */
    public boolean m23989i(Class<?> cls) {
        return true;
    }

    public C7171a() {
        super(MediaType.ALL);
        this.f22506a = new C6119a();
    }

    /* renamed from: c */
    public C6119a m23983c() {
        return this.f22506a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotReadableException */
    /* renamed from: g */
    public final Object m23987g(Type type, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                InputStream body = httpInputMessage.getBody();
                byte[] bArr = new byte[65536];
                while (true) {
                    int i9 = body.read(bArr);
                    if (i9 == -1) {
                        Object objM7134C0 = C3327d.m7134C0(byteArrayOutputStream.toByteArray(), type, this.f22506a.m20500b(), this.f22506a.m20502d(), this.f22506a.m20501c());
                        byteArrayOutputStream.close();
                        return objM7134C0;
                    }
                    if (i9 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i9);
                    }
                }
            } finally {
            }
        } catch (JSONException e10) {
            throw new HttpMessageNotReadableException("JSON parse error: " + e10.getMessage(), e10, httpInputMessage);
        } catch (IOException e11) {
            throw new HttpMessageNotReadableException("I/O error while reading input message", e11, httpInputMessage);
        }
    }

    /* renamed from: h */
    public void m23988h(C6119a c6119a) {
        this.f22506a = c6119a;
    }

    /* renamed from: a */
    public boolean m23981a(Type type, Class<?> cls, MediaType mediaType) {
        return super.canRead(cls, mediaType);
    }

    /* renamed from: b */
    public boolean m23982b(Type type, Class<?> cls, MediaType mediaType) {
        return super.canWrite(cls, mediaType);
    }

    /* renamed from: d */
    public Type m23984d(Type type, Class<?> cls) {
        if (a.m23995d()) {
            return a.m23994c(type, cls);
        }
        return type;
    }

    /* renamed from: e */
    public Object m23985e(Type type, Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return m23987g(m23984d(type, cls), httpInputMessage);
    }

    /* renamed from: j */
    public void m23990j(Object obj, Type type, MediaType mediaType, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        super.write(obj, mediaType, httpOutputMessage);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotWritableException */
    /* renamed from: k */
    public void m23991k(Object obj, HttpOutputMessage httpOutputMessage) throws Throwable {
        int iM7204h1;
        HttpHeaders headers = httpOutputMessage.getHeaders();
        try {
            if ((obj instanceof String) && C3327d.m7219o((String) obj)) {
                byte[] bytes = ((String) obj).getBytes(this.f22506a.m20499a());
                iM7204h1 = bytes.length;
                httpOutputMessage.getBody().write(bytes, 0, bytes.length);
            } else {
                iM7204h1 = C3327d.m7204h1(httpOutputMessage.getBody(), obj, this.f22506a.m20500b(), this.f22506a.m20505g(), this.f22506a.m20504f());
            }
            if (headers.getContentLength() < 0 && this.f22506a.m20507i()) {
                headers.setContentLength(iM7204h1);
            }
        } catch (JSONException e10) {
            throw new HttpMessageNotWritableException("Could not write JSON: " + e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new HttpMessageNotWritableException("I/O error while writing output message", e11);
        }
    }
}
