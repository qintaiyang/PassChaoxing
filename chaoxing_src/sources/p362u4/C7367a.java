package p362u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7367a extends InterfaceC6814i.a {

    /* renamed from: a */
    public final InterfaceC6814i<ResponseBody, ?> f22935a;

    /* renamed from: b */
    public final InterfaceC6814i<?, RequestBody> f22936b;

    /* renamed from: c */
    public final InterfaceC6814i<?, String> f22937c;

    /* renamed from: f */
    public static C7367a m24582f(@Nullable InterfaceC6814i<ResponseBody, ?> responseBodyConverter, @Nullable InterfaceC6814i<?, RequestBody> requestBodyConverter, @Nullable InterfaceC6814i<?, String> stringConverter) {
        return new C7367a(responseBodyConverter, requestBodyConverter, stringConverter);
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: c */
    public InterfaceC6814i<?, RequestBody> mo21618c(@NonNull Type type, @NonNull Annotation[] parameterAnnotations, @NonNull Annotation[] methodAnnotations, @NonNull C6809f0 retrofit) {
        InterfaceC6814i<?, RequestBody> interfaceC6814i = this.f22936b;
        return interfaceC6814i != null ? interfaceC6814i : super.mo21618c(type, parameterAnnotations, methodAnnotations, retrofit);
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: d */
    public InterfaceC6814i<ResponseBody, ?> mo21619d(@NonNull Type type, @NonNull Annotation[] annotations, @NonNull C6809f0 retrofit) {
        InterfaceC6814i<ResponseBody, ?> interfaceC6814i = this.f22935a;
        return interfaceC6814i != null ? interfaceC6814i : super.mo21619d(type, annotations, retrofit);
    }

    @Override // retrofit2.InterfaceC6814i.a
    /* renamed from: e */
    public InterfaceC6814i<?, String> mo22324e(@NonNull Type type, @NonNull Annotation[] annotations, @NonNull C6809f0 retrofit) {
        InterfaceC6814i<?, String> interfaceC6814i = this.f22937c;
        return interfaceC6814i != null ? interfaceC6814i : super.mo22324e(type, annotations, retrofit);
    }

    public C7367a(@Nullable InterfaceC6814i<ResponseBody, ?> responseBodyConverter, @Nullable InterfaceC6814i<?, RequestBody> requestBodyConverter, @Nullable InterfaceC6814i<?, String> stringConverter) {
        this.f22935a = responseBodyConverter;
        this.f22936b = requestBodyConverter;
        this.f22937c = stringConverter;
    }
}
