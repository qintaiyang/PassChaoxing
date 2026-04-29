package retrofit2;

import anet.channel.request.Request;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.C6817j0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC6827s<ResponseT, ReturnT> extends AbstractC6811g0<ReturnT> {

    /* renamed from: a */
    public final C6805d0 f20496a;

    /* renamed from: b */
    public final Call.Factory f20497b;

    /* renamed from: c */
    public final InterfaceC6814i<ResponseBody, ResponseT> f20498c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.s$a */
    public static final class a<ResponseT, ReturnT> extends AbstractC6827s<ResponseT, ReturnT> {

        /* renamed from: d */
        public final InterfaceC6806e<ResponseT, ReturnT> f20499d;

        @Override // retrofit2.AbstractC6827s
        /* renamed from: c */
        public ReturnT mo22359c(InterfaceC6804d<ResponseT> interfaceC6804d, Object[] objArr) {
            return this.f20499d.mo22234b(interfaceC6804d);
        }

        public a(C6805d0 c6805d0, Call.Factory factory, InterfaceC6814i<ResponseBody, ResponseT> interfaceC6814i, InterfaceC6806e<ResponseT, ReturnT> interfaceC6806e) {
            super(c6805d0, factory, interfaceC6814i);
            this.f20499d = interfaceC6806e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.s$b */
    public static final class b<ResponseT> extends AbstractC6827s<ResponseT, Object> {

        /* renamed from: d */
        public final InterfaceC6806e<ResponseT, InterfaceC6804d<ResponseT>> f20500d;

        /* renamed from: e */
        public final boolean f20501e;

        /* renamed from: f */
        public final boolean f20502f;

        @Override // retrofit2.AbstractC6827s
        /* renamed from: c */
        public Object mo22359c(InterfaceC6804d<ResponseT> interfaceC6804d, Object[] objArr) {
            InterfaceC6804d<ResponseT> interfaceC6804dMo22234b = this.f20500d.mo22234b(interfaceC6804d);
            kotlin.coroutines.e eVar = (kotlin.coroutines.e) objArr[objArr.length - 1];
            try {
                return this.f20502f ? KotlinExtensions.m22216d(interfaceC6804dMo22234b, eVar) : this.f20501e ? KotlinExtensions.m22214b(interfaceC6804dMo22234b, eVar) : KotlinExtensions.m22213a(interfaceC6804dMo22234b, eVar);
            } catch (LinkageError e10) {
                throw e10;
            } catch (ThreadDeath e11) {
                throw e11;
            } catch (VirtualMachineError e12) {
                throw e12;
            } catch (Throwable th) {
                return KotlinExtensions.m22218f(th, eVar);
            }
        }

        public b(C6805d0 c6805d0, Call.Factory factory, InterfaceC6814i<ResponseBody, ResponseT> interfaceC6814i, InterfaceC6806e<ResponseT, InterfaceC6804d<ResponseT>> interfaceC6806e, boolean z9, boolean z10) {
            super(c6805d0, factory, interfaceC6814i);
            this.f20500d = interfaceC6806e;
            this.f20501e = z9;
            this.f20502f = z10;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.s$c */
    public static final class c<ResponseT> extends AbstractC6827s<ResponseT, Object> {

        /* renamed from: d */
        public final InterfaceC6806e<ResponseT, InterfaceC6804d<ResponseT>> f20503d;

        @Override // retrofit2.AbstractC6827s
        /* renamed from: c */
        public Object mo22359c(InterfaceC6804d<ResponseT> interfaceC6804d, Object[] objArr) {
            InterfaceC6804d<ResponseT> interfaceC6804dMo22234b = this.f20503d.mo22234b(interfaceC6804d);
            kotlin.coroutines.e eVar = (kotlin.coroutines.e) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.m22215c(interfaceC6804dMo22234b, eVar);
            } catch (Exception e10) {
                return KotlinExtensions.m22218f(e10, eVar);
            }
        }

        public c(C6805d0 c6805d0, Call.Factory factory, InterfaceC6814i<ResponseBody, ResponseT> interfaceC6814i, InterfaceC6806e<ResponseT, InterfaceC6804d<ResponseT>> interfaceC6806e) {
            super(c6805d0, factory, interfaceC6814i);
            this.f20503d = interfaceC6806e;
        }
    }

    @Nullable
    /* renamed from: c */
    public abstract ReturnT mo22359c(InterfaceC6804d<ResponseT> interfaceC6804d, Object[] objArr);

    /* renamed from: f */
    public static <ResponseT, ReturnT> AbstractC6827s<ResponseT, ReturnT> m22358f(C6809f0 c6809f0, Method method, C6805d0 c6805d0) {
        Type genericReturnType;
        boolean z9;
        boolean z10;
        boolean zM22341m;
        boolean z11 = c6805d0.f20416l;
        Annotation[] annotations = method.getAnnotations();
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeM22334f = C6817j0.m22334f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (C6817j0.m22336h(typeM22334f) == C6807e0.class && (typeM22334f instanceof ParameterizedType)) {
                typeM22334f = C6817j0.m22335g(0, (ParameterizedType) typeM22334f);
                zM22341m = false;
                z9 = true;
            } else {
                if (C6817j0.m22336h(typeM22334f) == InterfaceC6804d.class) {
                    throw C6817j0.m22342n(method, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", C6817j0.m22335g(0, (ParameterizedType) typeM22334f));
                }
                zM22341m = C6817j0.m22341m(typeM22334f);
                z9 = false;
            }
            genericReturnType = new C6817j0.b(null, InterfaceC6804d.class, typeM22334f);
            annotations = C6815i0.m22325a(annotations);
            z10 = zM22341m;
        } else {
            genericReturnType = method.getGenericReturnType();
            z9 = false;
            z10 = false;
        }
        InterfaceC6806e interfaceC6806eM22356d = m22356d(c6809f0, method, genericReturnType, annotations);
        Type typeMo22233a = interfaceC6806eM22356d.mo22233a();
        if (typeMo22233a == Response.class) {
            throw C6817j0.m22342n(method, "'" + C6817j0.m22336h(typeMo22233a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeMo22233a == C6807e0.class) {
            throw C6817j0.m22342n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (c6805d0.f20408d.equals(Request.Method.HEAD) && !Void.class.equals(typeMo22233a) && !C6817j0.m22341m(typeMo22233a)) {
            throw C6817j0.m22342n(method, "HEAD method must use Void or Unit as response type.", new Object[0]);
        }
        InterfaceC6814i interfaceC6814iM22357e = m22357e(c6809f0, method, typeMo22233a);
        Call.Factory factory = c6809f0.f20448b;
        return !z11 ? new a(c6805d0, factory, interfaceC6814iM22357e, interfaceC6806eM22356d) : z9 ? new c(c6805d0, factory, interfaceC6814iM22357e, interfaceC6806eM22356d) : new b(c6805d0, factory, interfaceC6814iM22357e, interfaceC6806eM22356d, false, z10);
    }

    @Override // retrofit2.AbstractC6811g0
    @Nullable
    /* renamed from: a */
    public final ReturnT mo22319a(Object obj, Object[] objArr) {
        return mo22359c(new C6829u(this.f20496a, obj, objArr, this.f20497b, this.f20498c), objArr);
    }

    public AbstractC6827s(C6805d0 c6805d0, Call.Factory factory, InterfaceC6814i<ResponseBody, ResponseT> interfaceC6814i) {
        this.f20496a = c6805d0;
        this.f20497b = factory;
        this.f20498c = interfaceC6814i;
    }

    /* renamed from: d */
    public static <ResponseT, ReturnT> InterfaceC6806e<ResponseT, ReturnT> m22356d(C6809f0 c6809f0, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (InterfaceC6806e<ResponseT, ReturnT>) c6809f0.m22290b(type, annotationArr);
        } catch (RuntimeException e10) {
            throw C6817j0.m22343o(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: e */
    public static <ResponseT> InterfaceC6814i<ResponseBody, ResponseT> m22357e(C6809f0 c6809f0, Method method, Type type) {
        try {
            return c6809f0.m22302n(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw C6817j0.m22343o(method, e10, "Unable to create converter for %s", type);
        }
    }
}
