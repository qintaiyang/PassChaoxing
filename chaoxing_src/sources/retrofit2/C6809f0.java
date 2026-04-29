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
import retrofit2.C6800b;
import retrofit2.InterfaceC6806e;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6809f0 {

    /* renamed from: a */
    public final ConcurrentHashMap<Method, Object> f20447a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public final Call.Factory f20448b;

    /* renamed from: c */
    public final HttpUrl f20449c;

    /* renamed from: d */
    public final List<InterfaceC6814i.a> f20450d;

    /* renamed from: e */
    public final int f20451e;

    /* renamed from: f */
    public final List<InterfaceC6806e.a> f20452f;

    /* renamed from: g */
    public final int f20453g;

    /* renamed from: h */
    @Nullable
    public final Executor f20454h;

    /* renamed from: i */
    public final boolean f20455i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.f0$a */
    public class a implements InvocationHandler {

        /* renamed from: a */
        public final Object[] f20456a = new Object[0];

        /* renamed from: b */
        public final /* synthetic */ Class f20457b;

        public a(Class cls) {
            this.f20457b = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f20456a;
            }
            C6791a0 c6791a0 = C6833y.f20574b;
            if (c6791a0.mo22221c(method)) {
                return c6791a0.mo22220b(method, this.f20457b, obj, objArr);
            }
            return C6809f0.this.m22296h(this.f20457b, method).mo22319a(obj, objArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: retrofit2.f0$b */
    public static final class b {

        /* renamed from: a */
        @Nullable
        public Call.Factory f20459a;

        /* renamed from: b */
        @Nullable
        public HttpUrl f20460b;

        /* renamed from: c */
        public final List<InterfaceC6814i.a> f20461c = new ArrayList();

        /* renamed from: d */
        public final List<InterfaceC6806e.a> f20462d = new ArrayList();

        /* renamed from: e */
        @Nullable
        public Executor f20463e;

        /* renamed from: f */
        public boolean f20464f;

        public b() {
        }

        /* renamed from: a */
        public b m22305a(InterfaceC6806e.a aVar) {
            List<InterfaceC6806e.a> list = this.f20462d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* renamed from: b */
        public b m22306b(InterfaceC6814i.a aVar) {
            List<InterfaceC6814i.a> list = this.f20461c;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        /* renamed from: c */
        public b m22307c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m22309e(HttpUrl.get(str));
        }

        /* renamed from: d */
        public b m22308d(URL url) {
            Objects.requireNonNull(url, "baseUrl == null");
            return m22309e(HttpUrl.get(url.toString()));
        }

        /* renamed from: e */
        public b m22309e(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            if ("".equals(httpUrl.pathSegments().get(r0.size() - 1))) {
                this.f20460b = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        /* renamed from: f */
        public C6809f0 m22310f() {
            if (this.f20460b == null) {
                throw new IllegalStateException("Base URL required.");
            }
            OkHttpClient okHttpClientInit = this.f20459a;
            if (okHttpClientInit == null) {
                okHttpClientInit = NBSOkHttp3Instrumentation.init();
            }
            OkHttpClient okHttpClient = okHttpClientInit;
            Executor executor = this.f20463e;
            if (executor == null) {
                executor = C6833y.f20573a;
            }
            Executor executor2 = executor;
            C6802c c6802c = C6833y.f20575c;
            ArrayList arrayList = new ArrayList(this.f20462d);
            List<? extends InterfaceC6806e.a> listMo22246a = c6802c.mo22246a(executor2);
            arrayList.addAll(listMo22246a);
            List<? extends InterfaceC6814i.a> listMo22247b = c6802c.mo22247b();
            int size = listMo22247b.size();
            ArrayList arrayList2 = new ArrayList(this.f20461c.size() + 1 + size);
            arrayList2.add(new C6800b());
            arrayList2.addAll(this.f20461c);
            arrayList2.addAll(listMo22247b);
            return new C6809f0(okHttpClient, this.f20460b, Collections.unmodifiableList(arrayList2), size, Collections.unmodifiableList(arrayList), listMo22246a.size(), executor2, this.f20464f);
        }

        /* renamed from: g */
        public List<InterfaceC6806e.a> m22311g() {
            return this.f20462d;
        }

        /* renamed from: h */
        public b m22312h(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f20459a = factory;
            return this;
        }

        /* renamed from: i */
        public b m22313i(Executor executor) {
            Objects.requireNonNull(executor, "executor == null");
            this.f20463e = executor;
            return this;
        }

        /* renamed from: j */
        public b m22314j(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return m22312h((Call.Factory) okHttpClient);
        }

        /* renamed from: k */
        public List<InterfaceC6814i.a> m22315k() {
            return this.f20461c;
        }

        /* renamed from: l */
        public b m22316l(boolean z9) {
            this.f20464f = z9;
            return this;
        }

        public b(C6809f0 c6809f0) {
            this.f20459a = c6809f0.f20448b;
            this.f20460b = c6809f0.f20449c;
            int size = c6809f0.f20450d.size() - c6809f0.f20451e;
            for (int i9 = 1; i9 < size; i9++) {
                this.f20461c.add(c6809f0.f20450d.get(i9));
            }
            int size2 = c6809f0.f20452f.size() - c6809f0.f20453g;
            for (int i10 = 0; i10 < size2; i10++) {
                this.f20462d.add(c6809f0.f20452f.get(i10));
            }
            this.f20463e = c6809f0.f20454h;
            this.f20464f = c6809f0.f20455i;
        }
    }

    /* renamed from: b */
    public InterfaceC6806e<?, ?> m22290b(Type type, Annotation[] annotationArr) {
        return m22298j(null, type, annotationArr);
    }

    /* renamed from: m */
    public <T> InterfaceC6814i<T, RequestBody> m22301m(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m22299k(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: n */
    public <T> InterfaceC6814i<ResponseBody, T> m22302n(Type type, Annotation[] annotationArr) {
        return m22300l(null, type, annotationArr);
    }

    /* renamed from: a */
    public HttpUrl m22289a() {
        return this.f20449c;
    }

    /* renamed from: c */
    public List<InterfaceC6806e.a> m22291c() {
        return this.f20452f;
    }

    /* renamed from: d */
    public Call.Factory m22292d() {
        return this.f20448b;
    }

    @Nullable
    /* renamed from: e */
    public Executor m22293e() {
        return this.f20454h;
    }

    /* renamed from: f */
    public List<InterfaceC6814i.a> m22294f() {
        return this.f20450d;
    }

    /* renamed from: h */
    public AbstractC6811g0<?> m22296h(Class<?> cls, Method method) {
        while (true) {
            Object objPutIfAbsent = this.f20447a.get(method);
            if (objPutIfAbsent instanceof AbstractC6811g0) {
                return (AbstractC6811g0) objPutIfAbsent;
            }
            if (objPutIfAbsent == null) {
                Object obj = new Object();
                synchronized (obj) {
                    try {
                        objPutIfAbsent = this.f20447a.putIfAbsent(method, obj);
                        if (objPutIfAbsent == null) {
                            try {
                                AbstractC6811g0<?> abstractC6811g0M22318b = AbstractC6811g0.m22318b(this, cls, method);
                                this.f20447a.put(method, abstractC6811g0M22318b);
                                return abstractC6811g0M22318b;
                            } catch (Throwable th) {
                                this.f20447a.remove(method);
                                throw th;
                            }
                        }
                    } finally {
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    Object obj2 = this.f20447a.get(method);
                    if (obj2 != null) {
                        return (AbstractC6811g0) obj2;
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: i */
    public b m22297i() {
        return new b(this);
    }

    /* renamed from: j */
    public InterfaceC6806e<?, ?> m22298j(@Nullable InterfaceC6806e.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f20452f.indexOf(aVar) + 1;
        int size = this.f20452f.size();
        for (int i9 = iIndexOf; i9 < size; i9++) {
            InterfaceC6806e<?, ?> interfaceC6806eMo22238a = this.f20452f.get(i9).mo22238a(type, annotationArr, this);
            if (interfaceC6806eMo22238a != null) {
                return interfaceC6806eMo22238a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i10 = 0; i10 < iIndexOf; i10++) {
                sb.append("\n   * ");
                sb.append(this.f20452f.get(i10).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f20452f.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f20452f.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: k */
    public <T> InterfaceC6814i<T, RequestBody> m22299k(@Nullable InterfaceC6814i.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f20450d.indexOf(aVar) + 1;
        int size = this.f20450d.size();
        for (int i9 = iIndexOf; i9 < size; i9++) {
            InterfaceC6814i<T, RequestBody> interfaceC6814i = (InterfaceC6814i<T, RequestBody>) this.f20450d.get(i9).mo21618c(type, annotationArr, annotationArr2, this);
            if (interfaceC6814i != null) {
                return interfaceC6814i;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i10 = 0; i10 < iIndexOf; i10++) {
                sb.append("\n   * ");
                sb.append(this.f20450d.get(i10).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f20450d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f20450d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: l */
    public <T> InterfaceC6814i<ResponseBody, T> m22300l(@Nullable InterfaceC6814i.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f20450d.indexOf(aVar) + 1;
        int size = this.f20450d.size();
        for (int i9 = iIndexOf; i9 < size; i9++) {
            InterfaceC6814i<ResponseBody, T> interfaceC6814i = (InterfaceC6814i<ResponseBody, T>) this.f20450d.get(i9).mo21619d(type, annotationArr, this);
            if (interfaceC6814i != null) {
                return interfaceC6814i;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i10 = 0; i10 < iIndexOf; i10++) {
                sb.append("\n   * ");
                sb.append(this.f20450d.get(i10).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f20450d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f20450d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: o */
    public <T> InterfaceC6814i<T, String> m22303o(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f20450d.size();
        for (int i9 = 0; i9 < size; i9++) {
            InterfaceC6814i<T, String> interfaceC6814i = (InterfaceC6814i<T, String>) this.f20450d.get(i9).mo22324e(type, annotationArr, this);
            if (interfaceC6814i != null) {
                return interfaceC6814i;
            }
        }
        return C6800b.d.f20386a;
    }

    public C6809f0(Call.Factory factory, HttpUrl httpUrl, List<InterfaceC6814i.a> list, int i9, List<InterfaceC6806e.a> list2, int i10, @Nullable Executor executor, boolean z9) {
        this.f20448b = factory;
        this.f20449c = httpUrl;
        this.f20450d = list;
        this.f20451e = i9;
        this.f20452f = list2;
        this.f20453g = i10;
        this.f20454h = executor;
        this.f20455i = z9;
    }

    /* renamed from: g */
    public <T> T m22295g(Class<T> cls) throws SecurityException {
        m22304p(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* renamed from: p */
    public final void m22304p(Class<?> cls) throws SecurityException {
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<?> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                    sb.append(cls2.getName());
                    if (cls2 != cls) {
                        sb.append(" which is an interface of ");
                        sb.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.f20455i) {
                C6791a0 c6791a0 = C6833y.f20574b;
                for (Method method : cls.getDeclaredMethods()) {
                    if (!c6791a0.mo22221c(method) && !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                        m22296h(cls, method);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }
}
