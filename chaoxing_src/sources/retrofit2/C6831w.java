package retrofit2;

import android.annotation.TargetApi;
import com.alibaba.fastjson2.reader.C3493j;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(24)
@IgnoreJRERequirement
/* renamed from: retrofit2.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6831w extends InterfaceC6814i.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.w$a */
    public static final class a<T> implements InterfaceC6814i<ResponseBody, Optional<T>> {

        /* renamed from: a */
        public final InterfaceC6814i<ResponseBody, T> f20525a;

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional<T> mo15864b(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f20525a.mo15864b(responseBody));
        }

        public a(InterfaceC6814i<ResponseBody, T> interfaceC6814i) {
            this.f20525a = interfaceC6814i;
        }
    }

    /* renamed from: f */
    public static C6831w m22373f() {
        return new C6831w();
    }

    @Override // retrofit2.InterfaceC6814i.a
    @Nullable
    /* renamed from: d */
    public InterfaceC6814i<ResponseBody, ?> mo21619d(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        if (InterfaceC6814i.a.m22323b(type) != C3493j.m7578a()) {
            return null;
        }
        return new a(c6809f0.m22302n(InterfaceC6814i.a.m22322a(0, (ParameterizedType) type), annotationArr));
    }
}
