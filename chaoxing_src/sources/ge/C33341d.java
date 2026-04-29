package ge;

import ax.C2815a;
import com.google.gson.Gson;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33341d extends InterfaceC39540i.a {

    /* renamed from: a */
    public Gson f127882a = new Gson();

    /* renamed from: b */
    public AbstractC33340c<?> f127883b;

    /* renamed from: f */
    public static C33341d m135152f(AbstractC33340c<?> converter) {
        return new C33341d(converter);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: c */
    public InterfaceC39540i<?, RequestBody> mo135153c(Type type, Annotation[] parameterAnnotations, Annotation[] methodAnnotations, C39535f0 retrofit) {
        return new C33339b(this.f127882a, this.f127882a.m107937t(C2815a.m2961c(type)));
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(Type type, Annotation[] annotations, C39535f0 retrofit) {
        return new C33342e(this.f127883b);
    }

    public C33341d(AbstractC33340c<?> converter) {
        this.f127883b = converter;
    }
}
