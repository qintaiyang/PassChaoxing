package retrofit2.adapter.rxjava;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p933rx.AbstractC39672h;
import p933rx.C39622b;
import p933rx.C39625e;
import p933rx.C39673i;
import retrofit2.C39533e0;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39532e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.adapter.rxjava.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39524g extends InterfaceC39532e.a {

    /* renamed from: a */
    @Nullable
    public final AbstractC39672h f143367a;

    /* renamed from: b */
    public final boolean f143368b;

    /* renamed from: d */
    public static C39524g m160367d() {
        return new C39524g(null, false);
    }

    /* renamed from: e */
    public static C39524g m160368e() {
        return new C39524g(null, true);
    }

    /* renamed from: f */
    public static C39524g m160369f(AbstractC39672h abstractC39672h) {
        if (abstractC39672h != null) {
            return new C39524g(abstractC39672h, false);
        }
        throw new NullPointerException("scheduler == null");
    }

    public C39524g(@Nullable AbstractC39672h abstractC39672h, boolean z11) {
        this.f143367a = abstractC39672h;
        this.f143368b = z11;
    }

    @Override // retrofit2.InterfaceC39532e.a
    @Nullable
    /* renamed from: a */
    public InterfaceC39532e<?, ?> mo135165a(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        boolean z11;
        boolean z12;
        Type typeM160405b;
        boolean z13;
        boolean z14;
        String str;
        Class<?> clsM160406c = InterfaceC39532e.a.m160406c(type);
        if (clsM160406c == C39673i.class) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (clsM160406c == C39622b.class) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (clsM160406c != C39625e.class && !z11 && !z12) {
            return null;
        }
        if (z12) {
            return new C39523f(Void.class, this.f143367a, this.f143368b, false, true, false, true);
        }
        if (!(type instanceof ParameterizedType)) {
            if (z11) {
                str = "Single";
            } else {
                str = "Observable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeM160405b2 = InterfaceC39532e.a.m160405b(0, (ParameterizedType) type);
        Class<?> clsM160406c2 = InterfaceC39532e.a.m160406c(typeM160405b2);
        if (clsM160406c2 == C39533e0.class) {
            if (typeM160405b2 instanceof ParameterizedType) {
                typeM160405b = InterfaceC39532e.a.m160405b(0, (ParameterizedType) typeM160405b2);
                z13 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (clsM160406c2 == C39521d.class) {
            if (typeM160405b2 instanceof ParameterizedType) {
                typeM160405b = InterfaceC39532e.a.m160405b(0, (ParameterizedType) typeM160405b2);
                z13 = true;
            } else {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
        } else {
            typeM160405b = typeM160405b2;
            z13 = false;
            z14 = true;
            return new C39523f(typeM160405b, this.f143367a, this.f143368b, z13, z14, z11, false);
        }
        z14 = false;
        return new C39523f(typeM160405b, this.f143367a, this.f143368b, z13, z14, z11, false);
    }
}
