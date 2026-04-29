package p711k9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35287a extends InterfaceC39540i.a {

    /* renamed from: a */
    public final InterfaceC39540i<ResponseBody, ?> f133274a;

    /* renamed from: b */
    public final InterfaceC39540i<?, RequestBody> f133275b;

    /* renamed from: c */
    public final InterfaceC39540i<?, String> f133276c;

    /* renamed from: f */
    public static C35287a m140440f(@Nullable InterfaceC39540i<ResponseBody, ?> interfaceC39540i, @Nullable InterfaceC39540i<?, RequestBody> interfaceC39540i2, @Nullable InterfaceC39540i<?, String> interfaceC39540i3) {
        return new C35287a(interfaceC39540i, interfaceC39540i2, interfaceC39540i3);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: c */
    public InterfaceC39540i<?, RequestBody> mo135153c(@NonNull Type type, @NonNull Annotation[] annotationArr, @NonNull Annotation[] annotationArr2, @NonNull C39535f0 c39535f0) {
        InterfaceC39540i<?, RequestBody> interfaceC39540i = this.f133275b;
        return interfaceC39540i != null ? interfaceC39540i : super.mo135153c(type, annotationArr, annotationArr2, c39535f0);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(@NonNull Type type, @NonNull Annotation[] annotationArr, @NonNull C39535f0 c39535f0) {
        InterfaceC39540i<ResponseBody, ?> interfaceC39540i = this.f133274a;
        return interfaceC39540i != null ? interfaceC39540i : super.mo135154d(type, annotationArr, c39535f0);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: e */
    public InterfaceC39540i<?, String> mo140441e(@NonNull Type type, @NonNull Annotation[] annotationArr, @NonNull C39535f0 c39535f0) {
        InterfaceC39540i<?, String> interfaceC39540i = this.f133276c;
        return interfaceC39540i != null ? interfaceC39540i : super.mo140441e(type, annotationArr, c39535f0);
    }

    public C35287a(@Nullable InterfaceC39540i<ResponseBody, ?> interfaceC39540i, @Nullable InterfaceC39540i<?, RequestBody> interfaceC39540i2, @Nullable InterfaceC39540i<?, String> interfaceC39540i3) {
        this.f133274a = interfaceC39540i;
        this.f133275b = interfaceC39540i2;
        this.f133276c = interfaceC39540i3;
    }
}
