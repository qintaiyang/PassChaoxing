package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.h2;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC6814i;
import t80.InterfaceC7327w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6800b extends InterfaceC6814i.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$a */
    public static final class a implements InterfaceC6814i<ResponseBody, ResponseBody> {

        /* renamed from: a */
        public static final a f20383a = new a();

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody mo15864b(ResponseBody responseBody) throws IOException {
            try {
                return C6817j0.m22329a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$d */
    public static final class d implements InterfaceC6814i<Object, String> {

        /* renamed from: a */
        public static final d f20386a = new d();

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String mo15864b(Object obj) {
            return obj.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$e */
    public static final class e implements InterfaceC6814i<ResponseBody, h2> {

        /* renamed from: a */
        public static final e f20387a = new e();

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h2 mo15864b(ResponseBody responseBody) {
            responseBody.close();
            return h2.a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$f */
    public static final class f implements InterfaceC6814i<ResponseBody, Void> {

        /* renamed from: a */
        public static final f f20388a = new f();

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void mo15864b(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // retrofit2.InterfaceC6814i.a
    @Nullable
    /* renamed from: c */
    public InterfaceC6814i<?, RequestBody> mo21618c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C6809f0 c6809f0) {
        if (RequestBody.class.isAssignableFrom(C6817j0.m22336h(type))) {
            return b.f20384a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC6814i.a
    @Nullable
    /* renamed from: d */
    public InterfaceC6814i<ResponseBody, ?> mo21619d(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        if (type == ResponseBody.class) {
            return C6817j0.m22340l(annotationArr, InterfaceC7327w.class) ? c.f20385a : a.f20383a;
        }
        if (type == Void.class) {
            return f.f20388a;
        }
        if (C6817j0.m22341m(type)) {
            return e.f20387a;
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$b */
    public static final class b implements InterfaceC6814i<RequestBody, RequestBody> {

        /* renamed from: a */
        public static final b f20384a = new b();

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody mo15864b(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$c */
    public static final class c implements InterfaceC6814i<ResponseBody, ResponseBody> {

        /* renamed from: a */
        public static final c f20385a = new c();

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody mo15864b(ResponseBody responseBody) {
            return responseBody;
        }
    }
}
