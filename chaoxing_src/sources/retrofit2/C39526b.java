package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.C35487h2;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39540i;
import t80.InterfaceC40259w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39526b extends InterfaceC39540i.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$a */
    public static final class a implements InterfaceC39540i<ResponseBody, ResponseBody> {

        /* renamed from: a */
        public static final a f143369a = new a();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody mo19124b(ResponseBody responseBody) throws IOException {
            try {
                return C39543j0.m160459a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$d */
    public static final class d implements InterfaceC39540i<Object, String> {

        /* renamed from: a */
        public static final d f143372a = new d();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String mo19124b(Object obj) {
            return obj.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$e */
    public static final class e implements InterfaceC39540i<ResponseBody, C35487h2> {

        /* renamed from: a */
        public static final e f143373a = new e();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C35487h2 mo19124b(ResponseBody responseBody) throws IOException {
            responseBody.close();
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$f */
    public static final class f implements InterfaceC39540i<ResponseBody, Void> {

        /* renamed from: a */
        public static final f f143374a = new f();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void mo19124b(ResponseBody responseBody) throws IOException {
            responseBody.close();
            return null;
        }
    }

    @Override // retrofit2.InterfaceC39540i.a
    @Nullable
    /* renamed from: c */
    public InterfaceC39540i<?, RequestBody> mo135153c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C39535f0 c39535f0) {
        if (RequestBody.class.isAssignableFrom(C39543j0.m160466h(type))) {
            return b.f143370a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC39540i.a
    @Nullable
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        if (type == ResponseBody.class) {
            return C39543j0.m160470l(annotationArr, InterfaceC40259w.class) ? c.f143371a : a.f143369a;
        }
        if (type == Void.class) {
            return f.f143374a;
        }
        if (C39543j0.m160471m(type)) {
            return e.f143373a;
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$b */
    public static final class b implements InterfaceC39540i<RequestBody, RequestBody> {

        /* renamed from: a */
        public static final b f143370a = new b();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestBody mo19124b(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.b$c */
    public static final class c implements InterfaceC39540i<ResponseBody, ResponseBody> {

        /* renamed from: a */
        public static final c f143371a = new c();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseBody mo19124b(ResponseBody responseBody) {
            return responseBody;
        }
    }
}
