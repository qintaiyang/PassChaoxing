package ge;

import androidx.lifecycle.LiveData;
import de.C32518b;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33344g extends InterfaceC39532e.a {

    /* renamed from: a */
    public boolean f127891a;

    /* renamed from: d */
    public static C33344g m135163d() {
        return new C33344g(false);
    }

    /* renamed from: e */
    public static C33344g m135164e(boolean mThrowApiDataEmptyException) {
        return new C33344g(mThrowApiDataEmptyException);
    }

    public C33344g(boolean throwApiDataEmptyException) {
        this.f127891a = throwApiDataEmptyException;
    }

    @Override // retrofit2.InterfaceC39532e.a
    /* renamed from: a */
    public InterfaceC39532e<?, ?> mo135165a(Type returnType, Annotation[] annotations, C39535f0 retrofit) {
        if (InterfaceC39532e.a.m160406c(returnType) != LiveData.class) {
            return null;
        }
        Type typeM160405b = InterfaceC39532e.a.m160405b(0, (ParameterizedType) returnType);
        if (InterfaceC39532e.a.m160406c(typeM160405b) == C32518b.class) {
            if (typeM160405b instanceof ParameterizedType) {
                C33343f c33343f = new C33343f(InterfaceC39532e.a.m160405b(0, (ParameterizedType) typeM160405b));
                c33343f.m135160e(this.f127891a);
                return c33343f;
            }
            throw new IllegalArgumentException("resource must be parameterized");
        }
        throw new IllegalArgumentException("type must be a ApiResponse");
    }
}
