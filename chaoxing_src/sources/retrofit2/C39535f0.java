package retrofit2;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C39526b;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39535f0 {

    /* renamed from: a */
    public final ConcurrentHashMap<Method, Object> f143433a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public final Call.Factory f143434b;

    /* renamed from: c */
    public final HttpUrl f143435c;

    /* renamed from: d */
    public final List<InterfaceC39540i.a> f143436d;

    /* renamed from: e */
    public final int f143437e;

    /* renamed from: f */
    public final List<InterfaceC39532e.a> f143438f;

    /* renamed from: g */
    public final int f143439g;

    /* renamed from: h */
    @Nullable
    public final Executor f143440h;

    /* renamed from: i */
    public final boolean f143441i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.f0$a */
    public class a implements InvocationHandler {

        /* renamed from: a */
        public final Object[] f143442a = new Object[0];

        /* renamed from: b */
        public final /* synthetic */ Class f143443b;

        public a(Class cls) {
            this.f143443b = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f143442a;
            }
            C39517a0 c39517a0 = C39559y.f143560b;
            if (c39517a0.mo160355c(method)) {
                return c39517a0.mo160354b(method, this.f143443b, obj, objArr);
            }
            return C39535f0.this.m160427h(this.f143443b, method).mo160450a(obj, objArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: retrofit2.f0$b */
    public static final class b {

        /* renamed from: a */
        @Nullable
        public Call.Factory f143445a;

        /* renamed from: b */
        @Nullable
        public HttpUrl f143446b;

        /* renamed from: c */
        public final List<InterfaceC39540i.a> f143447c = new ArrayList();

        /* renamed from: d */
        public final List<InterfaceC39532e.a> f143448d = new ArrayList();

        /* renamed from: e */
        @Nullable
        public Executor f143449e;

        /* renamed from: f */
        public boolean f143450f;

        public b() {
        }

        /* renamed from: a */
        public b m160436a(InterfaceC39532e.a aVar) {
            List<InterfaceC39532e.a> list = this.f143448d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* renamed from: b */
        public b m160437b(InterfaceC39540i.a aVar) {
            List<InterfaceC39540i.a> list = this.f143447c;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* renamed from: c */
        public b m160438c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m160440e(HttpUrl.get(str));
        }

        /* renamed from: d */
        public b m160439d(URL url) {
            Objects.requireNonNull(url, "baseUrl == null");
            return m160440e(HttpUrl.get(url.toString()));
        }

        /* renamed from: e */
        public b m160440e(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            if ("".equals(httpUrl.pathSegments().get(r0.size() - 1))) {
                this.f143446b = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        /* renamed from: f */
        public C39535f0 m160441f() {
            if (this.f143446b == null) {
                throw new IllegalStateException("Base URL required.");
            }
            Call.Factory factoryInit = this.f143445a;
            if (factoryInit == null) {
                factoryInit = NBSOkHttp3Instrumentation.init();
            }
            Call.Factory factory = factoryInit;
            Executor executor = this.f143449e;
            if (executor == null) {
                executor = C39559y.f143559a;
            }
            Executor executor2 = executor;
            C39528c c39528c = C39559y.f143561c;
            ArrayList arrayList = new ArrayList(this.f143448d);
            List<? extends InterfaceC39532e.a> listMo160377a = c39528c.mo160377a(executor2);
            arrayList.addAll(listMo160377a);
            List<? extends InterfaceC39540i.a> listMo160378b = c39528c.mo160378b();
            int size = listMo160378b.size();
            ArrayList arrayList2 = new ArrayList(this.f143447c.size() + 1 + size);
            arrayList2.add(new C39526b());
            arrayList2.addAll(this.f143447c);
            arrayList2.addAll(listMo160378b);
            return new C39535f0(factory, this.f143446b, Collections.unmodifiableList(arrayList2), size, Collections.unmodifiableList(arrayList), listMo160377a.size(), executor2, this.f143450f);
        }

        /* renamed from: g */
        public List<InterfaceC39532e.a> m160442g() {
            return this.f143448d;
        }

        /* renamed from: h */
        public b m160443h(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f143445a = factory;
            return this;
        }

        /* renamed from: i */
        public b m160444i(Executor executor) {
            Objects.requireNonNull(executor, "executor == null");
            this.f143449e = executor;
            return this;
        }

        /* renamed from: j */
        public b m160445j(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return m160443h(okHttpClient);
        }

        /* renamed from: k */
        public List<InterfaceC39540i.a> m160446k() {
            return this.f143447c;
        }

        /* renamed from: l */
        public b m160447l(boolean z11) {
            this.f143450f = z11;
            return this;
        }

        public b(C39535f0 c39535f0) {
            this.f143445a = c39535f0.f143434b;
            this.f143446b = c39535f0.f143435c;
            int size = c39535f0.f143436d.size() - c39535f0.f143437e;
            for (int i11 = 1; i11 < size; i11++) {
                this.f143447c.add(c39535f0.f143436d.get(i11));
            }
            int size2 = c39535f0.f143438f.size() - c39535f0.f143439g;
            for (int i12 = 0; i12 < size2; i12++) {
                this.f143448d.add(c39535f0.f143438f.get(i12));
            }
            this.f143449e = c39535f0.f143440h;
            this.f143450f = c39535f0.f143441i;
        }
    }

    /* renamed from: b */
    public InterfaceC39532e<?, ?> m160421b(Type type, Annotation[] annotationArr) {
        return m160429j(null, type, annotationArr);
    }

    /* renamed from: m */
    public <T> InterfaceC39540i<T, RequestBody> m160432m(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m160430k(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: n */
    public <T> InterfaceC39540i<ResponseBody, T> m160433n(Type type, Annotation[] annotationArr) {
        return m160431l(null, type, annotationArr);
    }

    /* renamed from: a */
    public HttpUrl m160420a() {
        return this.f143435c;
    }

    /* renamed from: c */
    public List<InterfaceC39532e.a> m160422c() {
        return this.f143438f;
    }

    /* renamed from: d */
    public Call.Factory m160423d() {
        return this.f143434b;
    }

    @Nullable
    /* renamed from: e */
    public Executor m160424e() {
        return this.f143440h;
    }

    /* renamed from: f */
    public List<InterfaceC39540i.a> m160425f() {
        return this.f143436d;
    }

    /* renamed from: h */
    public AbstractC39537g0<?> m160427h(Class<?> cls, Method method) {
        while (true) {
            Object objPutIfAbsent = this.f143433a.get(method);
            if (objPutIfAbsent instanceof AbstractC39537g0) {
                return (AbstractC39537g0) objPutIfAbsent;
            }
            if (objPutIfAbsent == null) {
                Object obj = new Object();
                synchronized (obj) {
                    try {
                        objPutIfAbsent = this.f143433a.putIfAbsent(method, obj);
                        if (objPutIfAbsent == null) {
                            try {
                                AbstractC39537g0<?> abstractC39537g0M160449b = AbstractC39537g0.m160449b(this, cls, method);
                                this.f143433a.put(method, abstractC39537g0M160449b);
                                return abstractC39537g0M160449b;
                            } catch (Throwable th2) {
                                this.f143433a.remove(method);
                                throw th2;
                            }
                        }
                    } finally {
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    Object obj2 = this.f143433a.get(method);
                    if (obj2 != null) {
                        return (AbstractC39537g0) obj2;
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: i */
    public b m160428i() {
        return new b(this);
    }

    /* renamed from: j */
    public InterfaceC39532e<?, ?> m160429j(@Nullable InterfaceC39532e.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f143438f.indexOf(aVar) + 1;
        int size = this.f143438f.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC39532e<?, ?> interfaceC39532eMo135165a = this.f143438f.get(i11).mo135165a(type, annotationArr, this);
            if (interfaceC39532eMo135165a != null) {
                return interfaceC39532eMo135165a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f143438f.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f143438f.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f143438f.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: k */
    public <T> InterfaceC39540i<T, RequestBody> m160430k(@Nullable InterfaceC39540i.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f143436d.indexOf(aVar) + 1;
        int size = this.f143436d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC39540i<T, RequestBody> interfaceC39540i = (InterfaceC39540i<T, RequestBody>) this.f143436d.get(i11).mo135153c(type, annotationArr, annotationArr2, this);
            if (interfaceC39540i != null) {
                return interfaceC39540i;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f143436d.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f143436d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f143436d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: l */
    public <T> InterfaceC39540i<ResponseBody, T> m160431l(@Nullable InterfaceC39540i.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f143436d.indexOf(aVar) + 1;
        int size = this.f143436d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC39540i<ResponseBody, T> interfaceC39540i = (InterfaceC39540i<ResponseBody, T>) this.f143436d.get(i11).mo135154d(type, annotationArr, this);
            if (interfaceC39540i != null) {
                return interfaceC39540i;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f143436d.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f143436d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f143436d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: o */
    public <T> InterfaceC39540i<T, String> m160434o(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f143436d.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC39540i<T, String> interfaceC39540i = (InterfaceC39540i<T, String>) this.f143436d.get(i11).mo140441e(type, annotationArr, this);
            if (interfaceC39540i != null) {
                return interfaceC39540i;
            }
        }
        return C39526b.d.f143372a;
    }

    public C39535f0(Call.Factory factory, HttpUrl httpUrl, List<InterfaceC39540i.a> list, int i11, List<InterfaceC39532e.a> list2, int i12, @Nullable Executor executor, boolean z11) {
        this.f143434b = factory;
        this.f143435c = httpUrl;
        this.f143436d = list;
        this.f143437e = i11;
        this.f143438f = list2;
        this.f143439g = i12;
        this.f143440h = executor;
        this.f143441i = z11;
    }

    /* renamed from: g */
    public <T> T m160426g(Class<T> cls) throws SecurityException {
        m160435p(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* renamed from: p */
    public final void m160435p(Class<?> cls) throws SecurityException {
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<?> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                    sb2.append(cls2.getName());
                    if (cls2 != cls) {
                        sb2.append(" which is an interface of ");
                        sb2.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb2.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.f143441i) {
                C39517a0 c39517a0 = C39559y.f143560b;
                for (Method method : cls.getDeclaredMethods()) {
                    if (!c39517a0.mo160355c(method) && !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                        m160427h(cls, method);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }
}
