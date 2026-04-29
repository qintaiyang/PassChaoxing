package retrofit2;

import android.annotation.TargetApi;
import com.alibaba.fastjson2.reader.C4019j;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(24)
@IgnoreJRERequirement
/* renamed from: retrofit2.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39557w extends InterfaceC39540i.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.w$a */
    public static final class a<T> implements InterfaceC39540i<ResponseBody, Optional<T>> {

        /* renamed from: a */
        public final InterfaceC39540i<ResponseBody, T> f143511a;

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional<T> mo19124b(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f143511a.mo19124b(responseBody));
        }

        public a(InterfaceC39540i<ResponseBody, T> interfaceC39540i) {
            this.f143511a = interfaceC39540i;
        }
    }

    /* renamed from: f */
    public static C39557w m160503f() {
        return new C39557w();
    }

    @Override // retrofit2.InterfaceC39540i.a
    @Nullable
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        if (InterfaceC39540i.a.m160454b(type) != C4019j.m10860a()) {
            return null;
        }
        return new a(c39535f0.m160433n(InterfaceC39540i.a.m160453a(0, (ParameterizedType) type), annotationArr));
    }
}
