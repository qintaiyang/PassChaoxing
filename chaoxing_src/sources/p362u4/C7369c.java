package p362u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p352t4.C7271r;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6806e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7369c extends InterfaceC6806e.a {
    /* renamed from: d */
    public static C7369c m24587d() {
        return new C7369c();
    }

    @Override // retrofit2.InterfaceC6806e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC6806e<?, ?> mo22238a(@NonNull Type returnType, @NonNull Annotation[] annotations, @NonNull C6809f0 retrofit) {
        if (InterfaceC6806e.a.m22275c(returnType) != LiveData.class) {
            return null;
        }
        Type typeM22274b = InterfaceC6806e.a.m22274b(0, (ParameterizedType) returnType);
        if (InterfaceC6806e.a.m22275c(typeM22274b) == C7271r.class) {
            if (typeM22274b instanceof ParameterizedType) {
                return new C7368b(InterfaceC6806e.a.m22274b(0, (ParameterizedType) typeM22274b));
            }
            throw new IllegalArgumentException("resource must be parameterized");
        }
        throw new IllegalArgumentException("type must be a Response");
    }
}
