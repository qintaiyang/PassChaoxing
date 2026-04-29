package p358u0;

import com.alibaba.fastjson.AbstractC3221g;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p317q0.C6666a;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7359a extends InterfaceC6814i.a {

    /* renamed from: b */
    public static final MediaType f22913b = MediaType.parse("application/json; charset=UTF-8");

    /* renamed from: a */
    public C6666a f22914a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u0.a$a */
    public final class a<T> implements InterfaceC6814i<T, RequestBody> {
        public a() {
        }

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody mo15864b(T t9) throws IOException {
            try {
                return RequestBody.create(C7359a.f22913b, AbstractC3221g.toJSONBytes(t9, C7359a.this.f22914a.m22009h(), C7359a.this.f22914a.m22010i()));
            } catch (Exception e10) {
                throw new IOException("Could not write JSON: " + e10.getMessage(), e10);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u0.a$b */
    public final class b<T> implements InterfaceC6814i<ResponseBody, T> {

        /* renamed from: a */
        public final Type f22916a;

        public b(Type type) {
            this.f22916a = type;
        }

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public T mo15864b(ResponseBody responseBody) throws IOException {
            try {
                try {
                    return (T) AbstractC3221g.parseObject(responseBody.bytes(), this.f22916a, C7359a.this.f22914a.m22005d());
                } catch (Exception e10) {
                    throw new IOException("JSON parse error: " + e10.getMessage(), e10);
                }
            } finally {
                responseBody.close();
            }
        }
    }

    public C7359a() {
        this.f22914a = new C6666a();
    }

    /* renamed from: h */
    public static C7359a m24555h() {
        return m24556i(new C6666a());
    }

    /* renamed from: i */
    public static C7359a m24556i(C6666a c6666a) {
        if (c6666a != null) {
            return new C7359a(c6666a);
        }
        throw new NullPointerException("fastJsonConfig == null");
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: c */
    public InterfaceC6814i<Object, RequestBody> mo21618c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C6809f0 c6809f0) {
        return new a();
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: d */
    public InterfaceC6814i<ResponseBody, Object> mo21619d(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        return new b(type);
    }

    /* renamed from: j */
    public C6666a m24557j() {
        return this.f22914a;
    }

    /* renamed from: k */
    public C7359a m24558k(C6666a c6666a) {
        this.f22914a = c6666a;
        return this;
    }

    public C7359a(C6666a c6666a) {
        this.f22914a = c6666a;
    }
}
