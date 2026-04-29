package p849p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38892p {

    /* renamed from: a */
    public final C38894r f141844a;

    /* renamed from: b */
    public final a f141845b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.p$a */
    public static class a {

        /* renamed from: a */
        public final Map<Class<?>, C42279a<?>> f141846a = new HashMap();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.p$a$a, reason: collision with other inner class name */
        public static class C42279a<Model> {

            /* renamed from: a */
            public final List<InterfaceC38890n<Model, ?>> f141847a;

            public C42279a(List<InterfaceC38890n<Model, ?>> list) {
                this.f141847a = list;
            }
        }

        /* renamed from: a */
        public void m158818a() {
            this.f141846a.clear();
        }

        @Nullable
        /* renamed from: b */
        public <Model> List<InterfaceC38890n<Model, ?>> m158819b(Class<Model> cls) {
            C42279a<?> c42279a = this.f141846a.get(cls);
            if (c42279a == null) {
                return null;
            }
            return (List<InterfaceC38890n<Model, ?>>) c42279a.f141847a;
        }

        /* renamed from: c */
        public <Model> void m158820c(Class<Model> cls, List<InterfaceC38890n<Model, ?>> list) {
            if (this.f141846a.put(cls, new C42279a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C38892p(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new C38894r(pool));
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m158809a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        this.f141844a.m158824b(cls, cls2, interfaceC38891o);
        this.f141845b.m158818a();
    }

    /* renamed from: b */
    public synchronized <Model, Data> InterfaceC38890n<Model, Data> m158810b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f141844a.m158826d(cls, cls2);
    }

    @NonNull
    /* renamed from: d */
    public synchronized List<Class<?>> m158811d(@NonNull Class<?> cls) {
        return this.f141844a.m158828g(cls);
    }

    @NonNull
    /* renamed from: f */
    public final synchronized <A> List<InterfaceC38890n<A, ?>> m158813f(@NonNull Class<A> cls) {
        List<InterfaceC38890n<A, ?>> listM158819b;
        listM158819b = this.f141845b.m158819b(cls);
        if (listM158819b == null) {
            listM158819b = Collections.unmodifiableList(this.f141844a.m158825c(cls));
            this.f141845b.m158820c(cls, listM158819b);
        }
        return listM158819b;
    }

    /* renamed from: g */
    public synchronized <Model, Data> void m158814g(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        this.f141844a.m158830i(cls, cls2, interfaceC38891o);
        this.f141845b.m158818a();
    }

    /* renamed from: h */
    public synchronized <Model, Data> void m158815h(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        m158817j(this.f141844a.m158831j(cls, cls2));
        this.f141845b.m158818a();
    }

    /* renamed from: i */
    public synchronized <Model, Data> void m158816i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        m158817j(this.f141844a.m158832k(cls, cls2, interfaceC38891o));
        this.f141845b.m158818a();
    }

    public C38892p(@NonNull C38894r c38894r) {
        this.f141845b = new a();
        this.f141844a = c38894r;
    }

    @NonNull
    /* renamed from: c */
    public static <A> Class<A> m158808c(@NonNull A a11) {
        return (Class<A>) a11.getClass();
    }

    @NonNull
    /* renamed from: e */
    public <A> List<InterfaceC38890n<A, ?>> m158812e(@NonNull A a11) {
        List<InterfaceC38890n<A, ?>> listM158813f = m158813f(m158808c(a11));
        if (!listM158813f.isEmpty()) {
            int size = listM158813f.size();
            List<InterfaceC38890n<A, ?>> arrayList = Collections.EMPTY_LIST;
            boolean z11 = true;
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC38890n<A, ?> interfaceC38890n = listM158813f.get(i11);
                if (interfaceC38890n.mo105580b(a11)) {
                    if (z11) {
                        arrayList = new ArrayList<>(size - i11);
                        z11 = false;
                    }
                    arrayList.add(interfaceC38890n);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new Registry.NoModelLoaderAvailableException(a11, listM158813f);
        }
        throw new Registry.NoModelLoaderAvailableException(a11);
    }

    /* renamed from: j */
    public final <Model, Data> void m158817j(@NonNull List<InterfaceC38891o<? extends Model, ? extends Data>> list) {
        Iterator<InterfaceC38891o<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo105585c();
        }
    }
}
