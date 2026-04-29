package r80;

import com.google.gson.Gson;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6782a extends InterfaceC6814i.a {

    /* renamed from: a */
    public final Gson f20353a;

    /* renamed from: f */
    public static C6782a m22209f() {
        return m22210g(new Gson());
    }

    /* renamed from: g */
    public static C6782a m22210g(Gson gson) {
        if (gson != null) {
            return new C6782a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: c */
    public InterfaceC6814i<?, RequestBody> mo21618c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C6809f0 c6809f0) {
        return new C6783b(this.f20353a, this.f20353a.t(ax.a.c(type)));
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: d */
    public InterfaceC6814i<ResponseBody, ?> mo21619d(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        return new C6784c(this.f20353a, this.f20353a.t(ax.a.c(type)));
    }

    public C6782a(Gson gson) {
        this.f20353a = gson;
    }
}
