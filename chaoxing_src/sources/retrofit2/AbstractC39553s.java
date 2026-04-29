package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.coroutines.InterfaceC35446e;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.C39543j0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39553s<ResponseT, ReturnT> extends AbstractC39537g0<ReturnT> {

    /* renamed from: a */
    public final C39531d0 f143482a;

    /* renamed from: b */
    public final Call.Factory f143483b;

    /* renamed from: c */
    public final InterfaceC39540i<ResponseBody, ResponseT> f143484c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.s$a */
    public static final class a<ResponseT, ReturnT> extends AbstractC39553s<ResponseT, ReturnT> {

        /* renamed from: d */
        public final InterfaceC39532e<ResponseT, ReturnT> f143485d;

        @Override // retrofit2.AbstractC39553s
        /* renamed from: c */
        public ReturnT mo160489c(InterfaceC39530d<ResponseT> interfaceC39530d, Object[] objArr) {
            return this.f143485d.mo135158b(interfaceC39530d);
        }

        public a(C39531d0 c39531d0, Call.Factory factory, InterfaceC39540i<ResponseBody, ResponseT> interfaceC39540i, InterfaceC39532e<ResponseT, ReturnT> interfaceC39532e) {
            super(c39531d0, factory, interfaceC39540i);
            this.f143485d = interfaceC39532e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.s$b */
    public static final class b<ResponseT> extends AbstractC39553s<ResponseT, Object> {

        /* renamed from: d */
        public final InterfaceC39532e<ResponseT, InterfaceC39530d<ResponseT>> f143486d;

        /* renamed from: e */
        public final boolean f143487e;

        /* renamed from: f */
        public final boolean f143488f;

        @Override // retrofit2.AbstractC39553s
        /* renamed from: c */
        public Object mo160489c(InterfaceC39530d<ResponseT> interfaceC39530d, Object[] objArr) {
            InterfaceC39530d<ResponseT> interfaceC39530dMo135158b = this.f143486d.mo135158b(interfaceC39530d);
            InterfaceC35446e interfaceC35446e = (InterfaceC35446e) objArr[objArr.length - 1];
            try {
                return this.f143488f ? KotlinExtensions.m160350d(interfaceC39530dMo135158b, interfaceC35446e) : this.f143487e ? KotlinExtensions.m160348b(interfaceC39530dMo135158b, interfaceC35446e) : KotlinExtensions.m160347a(interfaceC39530dMo135158b, interfaceC35446e);
            } catch (LinkageError e11) {
                throw e11;
            } catch (ThreadDeath e12) {
                throw e12;
            } catch (VirtualMachineError e13) {
                throw e13;
            } catch (Throwable th2) {
                return KotlinExtensions.m160352f(th2, interfaceC35446e);
            }
        }

        public b(C39531d0 c39531d0, Call.Factory factory, InterfaceC39540i<ResponseBody, ResponseT> interfaceC39540i, InterfaceC39532e<ResponseT, InterfaceC39530d<ResponseT>> interfaceC39532e, boolean z11, boolean z12) {
            super(c39531d0, factory, interfaceC39540i);
            this.f143486d = interfaceC39532e;
            this.f143487e = z11;
            this.f143488f = z12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.s$c */
    public static final class c<ResponseT> extends AbstractC39553s<ResponseT, Object> {

        /* renamed from: d */
        public final InterfaceC39532e<ResponseT, InterfaceC39530d<ResponseT>> f143489d;

        @Override // retrofit2.AbstractC39553s
        /* renamed from: c */
        public Object mo160489c(InterfaceC39530d<ResponseT> interfaceC39530d, Object[] objArr) {
            InterfaceC39530d<ResponseT> interfaceC39530dMo135158b = this.f143489d.mo135158b(interfaceC39530d);
            InterfaceC35446e interfaceC35446e = (InterfaceC35446e) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.m160349c(interfaceC39530dMo135158b, interfaceC35446e);
            } catch (Exception e11) {
                return KotlinExtensions.m160352f(e11, interfaceC35446e);
            }
        }

        public c(C39531d0 c39531d0, Call.Factory factory, InterfaceC39540i<ResponseBody, ResponseT> interfaceC39540i, InterfaceC39532e<ResponseT, InterfaceC39530d<ResponseT>> interfaceC39532e) {
            super(c39531d0, factory, interfaceC39540i);
            this.f143489d = interfaceC39532e;
        }
    }

    @Nullable
    /* renamed from: c */
    public abstract ReturnT mo160489c(InterfaceC39530d<ResponseT> interfaceC39530d, Object[] objArr);

    /* renamed from: f */
    public static <ResponseT, ReturnT> AbstractC39553s<ResponseT, ReturnT> m160488f(C39535f0 c39535f0, Method method, C39531d0 c39531d0) {
        Type genericReturnType;
        boolean z11;
        boolean z12;
        boolean zM160471m;
        boolean z13 = c39531d0.f143402l;
        Annotation[] annotations = method.getAnnotations();
        if (z13) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeM160464f = C39543j0.m160464f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (C39543j0.m160466h(typeM160464f) == C39533e0.class && (typeM160464f instanceof ParameterizedType)) {
                typeM160464f = C39543j0.m160465g(0, (ParameterizedType) typeM160464f);
                zM160471m = false;
                z11 = true;
            } else {
                if (C39543j0.m160466h(typeM160464f) == InterfaceC39530d.class) {
                    throw C39543j0.m160472n(method, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", C39543j0.m160465g(0, (ParameterizedType) typeM160464f));
                }
                zM160471m = C39543j0.m160471m(typeM160464f);
                z11 = false;
            }
            genericReturnType = new C39543j0.b(null, InterfaceC39530d.class, typeM160464f);
            annotations = C39541i0.m160455a(annotations);
            z12 = zM160471m;
        } else {
            genericReturnType = method.getGenericReturnType();
            z11 = false;
            z12 = false;
        }
        InterfaceC39532e interfaceC39532eM160486d = m160486d(c39535f0, method, genericReturnType, annotations);
        Type typeMo135157a = interfaceC39532eM160486d.mo135157a();
        if (typeMo135157a == Response.class) {
            throw C39543j0.m160472n(method, "'" + C39543j0.m160466h(typeMo135157a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeMo135157a == C39533e0.class) {
            throw C39543j0.m160472n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (c39531d0.f143394d.equals("HEAD") && !Void.class.equals(typeMo135157a) && !C39543j0.m160471m(typeMo135157a)) {
            throw C39543j0.m160472n(method, "HEAD method must use Void or Unit as response type.", new Object[0]);
        }
        InterfaceC39540i interfaceC39540iM160487e = m160487e(c39535f0, method, typeMo135157a);
        Call.Factory factory = c39535f0.f143434b;
        return !z13 ? new a(c39531d0, factory, interfaceC39540iM160487e, interfaceC39532eM160486d) : z11 ? new c(c39531d0, factory, interfaceC39540iM160487e, interfaceC39532eM160486d) : new b(c39531d0, factory, interfaceC39540iM160487e, interfaceC39532eM160486d, false, z12);
    }

    @Override // retrofit2.AbstractC39537g0
    @Nullable
    /* renamed from: a */
    public final ReturnT mo160450a(Object obj, Object[] objArr) {
        return mo160489c(new C39555u(this.f143482a, obj, objArr, this.f143483b, this.f143484c), objArr);
    }

    public AbstractC39553s(C39531d0 c39531d0, Call.Factory factory, InterfaceC39540i<ResponseBody, ResponseT> interfaceC39540i) {
        this.f143482a = c39531d0;
        this.f143483b = factory;
        this.f143484c = interfaceC39540i;
    }

    /* renamed from: d */
    public static <ResponseT, ReturnT> InterfaceC39532e<ResponseT, ReturnT> m160486d(C39535f0 c39535f0, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (InterfaceC39532e<ResponseT, ReturnT>) c39535f0.m160421b(type, annotationArr);
        } catch (RuntimeException e11) {
            throw C39543j0.m160473o(method, e11, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: e */
    public static <ResponseT> InterfaceC39540i<ResponseBody, ResponseT> m160487e(C39535f0 c39535f0, Method method, Type type) {
        try {
            return c39535f0.m160433n(type, method.getAnnotations());
        } catch (RuntimeException e11) {
            throw C39543j0.m160473o(method, e11, "Unable to create converter for %s", type);
        }
    }
}
