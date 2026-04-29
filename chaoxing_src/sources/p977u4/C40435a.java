package p977u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40435a extends InterfaceC39540i.a {

    /* renamed from: a */
    public final InterfaceC39540i<ResponseBody, ?> f147633a;

    /* renamed from: b */
    public final InterfaceC39540i<?, RequestBody> f147634b;

    /* renamed from: c */
    public final InterfaceC39540i<?, String> f147635c;

    /* renamed from: f */
    public static C40435a m164348f(@Nullable InterfaceC39540i<ResponseBody, ?> responseBodyConverter, @Nullable InterfaceC39540i<?, RequestBody> requestBodyConverter, @Nullable InterfaceC39540i<?, String> stringConverter) {
        return new C40435a(responseBodyConverter, requestBodyConverter, stringConverter);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: c */
    public InterfaceC39540i<?, RequestBody> mo135153c(@NonNull Type type, @NonNull Annotation[] parameterAnnotations, @NonNull Annotation[] methodAnnotations, @NonNull C39535f0 retrofit) {
        InterfaceC39540i<?, RequestBody> interfaceC39540i = this.f147634b;
        return interfaceC39540i != null ? interfaceC39540i : super.mo135153c(type, parameterAnnotations, methodAnnotations, retrofit);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(@NonNull Type type, @NonNull Annotation[] annotations, @NonNull C39535f0 retrofit) {
        InterfaceC39540i<ResponseBody, ?> interfaceC39540i = this.f147633a;
        return interfaceC39540i != null ? interfaceC39540i : super.mo135154d(type, annotations, retrofit);
    }

    @Override // retrofit2.InterfaceC39540i.a
    /* renamed from: e */
    public InterfaceC39540i<?, String> mo140441e(@NonNull Type type, @NonNull Annotation[] annotations, @NonNull C39535f0 retrofit) {
        InterfaceC39540i<?, String> interfaceC39540i = this.f147635c;
        return interfaceC39540i != null ? interfaceC39540i : super.mo140441e(type, annotations, retrofit);
    }

    public C40435a(@Nullable InterfaceC39540i<ResponseBody, ?> responseBodyConverter, @Nullable InterfaceC39540i<?, RequestBody> requestBodyConverter, @Nullable InterfaceC39540i<?, String> stringConverter) {
        this.f147633a = responseBodyConverter;
        this.f147634b = requestBodyConverter;
        this.f147635c = stringConverter;
    }
}
