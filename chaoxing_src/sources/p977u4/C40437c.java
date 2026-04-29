package p977u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p956t4.C40175r;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40437c extends InterfaceC39532e.a {
    /* renamed from: d */
    public static C40437c m164353d() {
        return new C40437c();
    }

    @Override // retrofit2.InterfaceC39532e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC39532e<?, ?> mo135165a(@NonNull Type returnType, @NonNull Annotation[] annotations, @NonNull C39535f0 retrofit) {
        if (InterfaceC39532e.a.m160406c(returnType) != LiveData.class) {
            return null;
        }
        Type typeM160405b = InterfaceC39532e.a.m160405b(0, (ParameterizedType) returnType);
        if (InterfaceC39532e.a.m160406c(typeM160405b) == C40175r.class) {
            if (typeM160405b instanceof ParameterizedType) {
                return new C40436b(InterfaceC39532e.a.m160405b(0, (ParameterizedType) typeM160405b));
            }
            throw new IllegalArgumentException("resource must be parameterized");
        }
        throw new IllegalArgumentException("type must be a Response");
    }
}
