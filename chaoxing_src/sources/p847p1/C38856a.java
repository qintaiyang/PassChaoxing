package p847p1;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3873i;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p730l1.C37292a;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38856a extends InterfaceC39540i.a {

    /* renamed from: b */
    public static final MediaType f141682b = MediaType.parse("application/json; charset=UTF-8");

    /* renamed from: a */
    public C37292a f141683a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p1.a$a */
    public final class a<T> implements InterfaceC39540i<T, RequestBody> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody mo19124b(T t11) throws IOException {
            try {
                return RequestBody.create(C38856a.f141682b, C38856a.this.f141683a.m153277h() ? C3873i.m10547E(t11, C38856a.this.f141683a.m153274e(), C38856a.this.f141683a.m153276g(), C38856a.this.f141683a.m153275f()) : C3853d.m10454V0(t11, C38856a.this.f141683a.m153271b(), C38856a.this.f141683a.m153276g(), C38856a.this.f141683a.m153275f()));
            } catch (Exception e11) {
                throw new IOException("Could not write JSON: " + e11.getMessage(), e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p1.a$b */
    public final class b<T> implements InterfaceC39540i<ResponseBody, T> {

        /* renamed from: a */
        public Type f141685a;

        public b(Type type) {
            this.f141685a = type;
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public T mo19124b(ResponseBody responseBody) throws IOException {
            try {
                try {
                    return C38856a.this.f141683a.m153277h() ? (T) C3873i.m10579v(responseBody.bytes(), this.f141685a, C38856a.this.f141683a.m153274e(), C38856a.this.f141683a.m153273d(), C38856a.this.f141683a.m153272c()) : (T) C3853d.m10416C0(responseBody.bytes(), this.f141685a, C38856a.this.f141683a.m153271b(), C38856a.this.f141683a.m153273d(), C38856a.this.f141683a.m153272c());
                } catch (Exception e11) {
                    throw new IOException("JSON parse error: " + e11.getMessage(), e11);
                }
            } finally {
                responseBody.close();
            }
        }
    }

    public C38856a() {
        this.f141683a = new C37292a();
    }

    /* renamed from: h */
    public static C38856a m158657h() {
        return m158658i(new C37292a());
    }

    /* renamed from: i */
    public static C38856a m158658i(C37292a c37292a) {
        if (c37292a != null) {
            return new C38856a(c37292a);
        }
        throw new NullPointerException("fastJsonConfig == null");
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: c */
    public InterfaceC39540i<Object, RequestBody> mo135153c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C39535f0 c39535f0) {
        return new a();
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, Object> mo135154d(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        return new b(type);
    }

    /* renamed from: j */
    public C37292a m158659j() {
        return this.f141683a;
    }

    /* renamed from: k */
    public C38856a m158660k(C37292a c37292a) {
        this.f141683a = c37292a;
        return this;
    }

    public C38856a(C37292a c37292a) {
        this.f141683a = c37292a;
    }
}
