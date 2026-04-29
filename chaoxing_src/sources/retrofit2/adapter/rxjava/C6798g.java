package retrofit2.adapter.rxjava;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p336rx.AbstractC6889h;
import p336rx.C6839b;
import p336rx.C6842e;
import p336rx.C6890i;
import retrofit2.C6807e0;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6806e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.adapter.rxjava.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6798g extends InterfaceC6806e.a {

    /* renamed from: a */
    @Nullable
    public final AbstractC6889h f20381a;

    /* renamed from: b */
    public final boolean f20382b;

    /* renamed from: d */
    public static C6798g m22235d() {
        return new C6798g(null, false);
    }

    /* renamed from: e */
    public static C6798g m22236e() {
        return new C6798g(null, true);
    }

    /* renamed from: f */
    public static C6798g m22237f(AbstractC6889h abstractC6889h) {
        if (abstractC6889h != null) {
            return new C6798g(abstractC6889h, false);
        }
        throw new NullPointerException("scheduler == null");
    }

    public C6798g(@Nullable AbstractC6889h abstractC6889h, boolean z9) {
        this.f20381a = abstractC6889h;
        this.f20382b = z9;
    }

    @Override // retrofit2.InterfaceC6806e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC6806e<?, ?> mo22238a(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        boolean z9;
        boolean z10;
        Type typeM22274b;
        boolean z11;
        boolean z12;
        String str;
        Class<?> clsM22275c = InterfaceC6806e.a.m22275c(type);
        if (clsM22275c == C6890i.class) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (clsM22275c == C6839b.class) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (clsM22275c != C6842e.class && !z9 && !z10) {
            return null;
        }
        if (z10) {
            return new C6797f(Void.class, this.f20381a, this.f20382b, false, true, false, true);
        }
        if (!(type instanceof ParameterizedType)) {
            if (z9) {
                str = "Single";
            } else {
                str = "Observable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeM22274b2 = InterfaceC6806e.a.m22274b(0, (ParameterizedType) type);
        Class<?> clsM22275c2 = InterfaceC6806e.a.m22275c(typeM22274b2);
        if (clsM22275c2 == C6807e0.class) {
            if (typeM22274b2 instanceof ParameterizedType) {
                typeM22274b = InterfaceC6806e.a.m22274b(0, (ParameterizedType) typeM22274b2);
                z11 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (clsM22275c2 == C6795d.class) {
            if (typeM22274b2 instanceof ParameterizedType) {
                typeM22274b = InterfaceC6806e.a.m22274b(0, (ParameterizedType) typeM22274b2);
                z11 = true;
            } else {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
        } else {
            typeM22274b = typeM22274b2;
            z11 = false;
            z12 = true;
            return new C6797f(typeM22274b, this.f20381a, this.f20382b, z11, z12, z9, false);
        }
        z12 = false;
        return new C6797f(typeM22274b, this.f20381a, this.f20382b, z11, z12, z9, false);
    }
}
