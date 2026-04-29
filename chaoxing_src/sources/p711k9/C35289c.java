package p711k9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p678j9.C35109t;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35289c extends InterfaceC39532e.a {
    /* renamed from: d */
    public static C35289c m140446d() {
        return new C35289c();
    }

    @Override // retrofit2.InterfaceC39532e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC39532e<?, ?> mo135165a(@NonNull Type type, @NonNull Annotation[] annotationArr, @NonNull C39535f0 c39535f0) {
        if (InterfaceC39532e.a.m160406c(type) != LiveData.class) {
            return null;
        }
        Type typeM160405b = InterfaceC39532e.a.m160405b(0, (ParameterizedType) type);
        if (InterfaceC39532e.a.m160406c(typeM160405b) == C35109t.class) {
            if (typeM160405b instanceof ParameterizedType) {
                return new C35288b(InterfaceC39532e.a.m160405b(0, (ParameterizedType) typeM160405b));
            }
            throw new IllegalArgumentException("resource must be parameterized");
        }
        throw new IllegalArgumentException("type must be a Response");
    }
}
