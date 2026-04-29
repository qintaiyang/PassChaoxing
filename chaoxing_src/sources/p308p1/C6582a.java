package p308p1;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3347i;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p263l1.C6119a;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6582a extends InterfaceC6814i.a {

    /* renamed from: b */
    public static final MediaType f19859b = MediaType.parse("application/json; charset=UTF-8");

    /* renamed from: a */
    public C6119a f19860a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p1.a$a */
    public final class a<T> implements InterfaceC6814i<T, RequestBody> {
        public a() {
        }

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody mo15864b(T t9) throws IOException {
            try {
                return RequestBody.create(C6582a.f19859b, C6582a.this.f19860a.m20506h() ? C3347i.m7265E(t9, C6582a.this.f19860a.m20503e(), C6582a.this.f19860a.m20505g(), C6582a.this.f19860a.m20504f()) : C3327d.m7172V0(t9, C6582a.this.f19860a.m20500b(), C6582a.this.f19860a.m20505g(), C6582a.this.f19860a.m20504f()));
            } catch (Exception e10) {
                throw new IOException("Could not write JSON: " + e10.getMessage(), e10);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p1.a$b */
    public final class b<T> implements InterfaceC6814i<ResponseBody, T> {

        /* renamed from: a */
        public Type f19862a;

        public b(Type type) {
            this.f19862a = type;
        }

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public T mo15864b(ResponseBody responseBody) throws IOException {
            try {
                try {
                    return C6582a.this.f19860a.m20506h() ? (T) C3347i.m7297v(responseBody.bytes(), this.f19862a, C6582a.this.f19860a.m20503e(), C6582a.this.f19860a.m20502d(), C6582a.this.f19860a.m20501c()) : (T) C3327d.m7134C0(responseBody.bytes(), this.f19862a, C6582a.this.f19860a.m20500b(), C6582a.this.f19860a.m20502d(), C6582a.this.f19860a.m20501c());
                } catch (Exception e10) {
                    throw new IOException("JSON parse error: " + e10.getMessage(), e10);
                }
            } finally {
                responseBody.close();
            }
        }
    }

    public C6582a() {
        this.f19860a = new C6119a();
    }

    /* renamed from: h */
    public static C6582a m21616h() {
        return m21617i(new C6119a());
    }

    /* renamed from: i */
    public static C6582a m21617i(C6119a c6119a) {
        if (c6119a != null) {
            return new C6582a(c6119a);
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
    public C6119a m21620j() {
        return this.f19860a;
    }

    /* renamed from: k */
    public C6582a m21621k(C6119a c6119a) {
        this.f19860a = c6119a;
        return this;
    }

    public C6582a(C6119a c6119a) {
        this.f19860a = c6119a;
    }
}
