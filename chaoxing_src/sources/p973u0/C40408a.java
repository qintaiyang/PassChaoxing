package p973u0;

import com.alibaba.fastjson.AbstractC3746g;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p869q0.C39157a;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40408a extends InterfaceC39540i.a {

    /* renamed from: b */
    public static final MediaType f147327b = MediaType.parse("application/json; charset=UTF-8");

    /* renamed from: a */
    public C39157a f147328a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u0.a$a */
    public final class a<T> implements InterfaceC39540i<T, RequestBody> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody mo19124b(T t11) throws IOException {
            try {
                return RequestBody.create(C40408a.f147327b, AbstractC3746g.toJSONBytes(t11, C40408a.this.f147328a.m159493h(), C40408a.this.f147328a.m159494i()));
            } catch (Exception e11) {
                throw new IOException("Could not write JSON: " + e11.getMessage(), e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u0.a$b */
    public final class b<T> implements InterfaceC39540i<ResponseBody, T> {

        /* renamed from: a */
        public final Type f147330a;

        public b(Type type) {
            this.f147330a = type;
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public T mo19124b(ResponseBody responseBody) throws IOException {
            try {
                try {
                    return (T) AbstractC3746g.parseObject(responseBody.bytes(), this.f147330a, C40408a.this.f147328a.m159489d());
                } catch (Exception e11) {
                    throw new IOException("JSON parse error: " + e11.getMessage(), e11);
                }
            } finally {
                responseBody.close();
            }
        }
    }

    public C40408a() {
        this.f147328a = new C39157a();
    }

    /* renamed from: h */
    public static C40408a m164243h() {
        return m164244i(new C39157a());
    }

    /* renamed from: i */
    public static C40408a m164244i(C39157a c39157a) {
        if (c39157a != null) {
            return new C40408a(c39157a);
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
    public C39157a m164245j() {
        return this.f147328a;
    }

    /* renamed from: k */
    public C40408a m164246k(C39157a c39157a) {
        this.f147328a = c39157a;
        return this;
    }

    public C40408a(C39157a c39157a) {
        this.f147328a = c39157a;
    }
}
