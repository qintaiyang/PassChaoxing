package retrofit2;

import android.annotation.TargetApi;
import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39517a0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(24)
    @IgnoreJRERequirement
    /* renamed from: retrofit2.a0$a */
    public static final class a extends C39517a0 {
        @Override // retrofit2.C39517a0
        /* renamed from: b */
        public Object mo160354b(Method method, Class<?> cls, Object obj, @Nullable Object[] objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return C39552r.m160485a(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }

        @Override // retrofit2.C39517a0
        /* renamed from: c */
        public boolean mo160355c(Method method) {
            return method.isDefault();
        }
    }

    /* renamed from: c */
    public boolean mo160355c(Method method) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.a0$b */
    public static class b extends C39517a0 {
        @Override // retrofit2.C39517a0
        /* renamed from: a */
        public String mo160353a(Method method, int i11) {
            Parameter parameter = method.getParameters()[i11];
            if (parameter.isNamePresent()) {
                return "parameter '" + parameter.getName() + '\'';
            }
            return super.mo160353a(method, i11);
        }

        @Override // retrofit2.C39517a0
        /* renamed from: b */
        public Object mo160354b(Method method, Class<?> cls, Object obj, @Nullable Object[] objArr) throws Throwable {
            return C39552r.m160485a(method, cls, obj, objArr);
        }

        @Override // retrofit2.C39517a0
        /* renamed from: c */
        public boolean mo160355c(Method method) {
            return method.isDefault();
        }
    }

    /* renamed from: a */
    public String mo160353a(Method method, int i11) {
        return "parameter #" + (i11 + 1);
    }

    @Nullable
    /* renamed from: b */
    public Object mo160354b(Method method, Class<?> cls, Object obj, @Nullable Object[] objArr) throws Throwable {
        throw new AssertionError();
    }
}
