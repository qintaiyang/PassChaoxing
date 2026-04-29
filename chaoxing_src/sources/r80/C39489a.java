package r80;

import ax.C2815a;
import com.google.gson.Gson;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39489a extends InterfaceC39540i.a {

    /* renamed from: a */
    public final Gson f143281a;

    /* renamed from: f */
    public static C39489a m160290f() {
        return m160291g(new Gson());
    }

    /* renamed from: g */
    public static C39489a m160291g(Gson gson) {
        if (gson != null) {
            return new C39489a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: c */
    public InterfaceC39540i<?, RequestBody> mo135153c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C39535f0 c39535f0) {
        return new C39490b(this.f143281a, this.f143281a.m107937t(C2815a.m2961c(type)));
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        return new C39491c(this.f143281a, this.f143281a.m107937t(C2815a.m2961c(type)));
    }

    public C39489a(Gson gson) {
        this.f143281a = gson;
    }
}
