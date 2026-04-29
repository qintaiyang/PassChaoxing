package p310p3;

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
public class C6601p {

    /* renamed from: a */
    public final C6603r f19944a;

    /* renamed from: b */
    public final a f19945b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.p$a */
    public static class a {

        /* renamed from: a */
        public final Map<Class<?>, C7991a<?>> f19946a = new HashMap();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.p$a$a, reason: collision with other inner class name */
        public static class C7991a<Model> {

            /* renamed from: a */
            public final List<InterfaceC6599n<Model, ?>> f19947a;

            public C7991a(List<InterfaceC6599n<Model, ?>> list) {
                this.f19947a = list;
            }
        }

        /* renamed from: a */
        public void m21712a() {
            this.f19946a.clear();
        }

        @Nullable
        /* renamed from: b */
        public <Model> List<InterfaceC6599n<Model, ?>> m21713b(Class<Model> cls) {
            C7991a<?> c7991a = this.f19946a.get(cls);
            if (c7991a == null) {
                return null;
            }
            return (List<InterfaceC6599n<Model, ?>>) c7991a.f19947a;
        }

        /* renamed from: c */
        public <Model> void m21714c(Class<Model> cls, List<InterfaceC6599n<Model, ?>> list) {
            if (this.f19946a.put(cls, new C7991a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C6601p(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new C6603r(pool));
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m21703a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
        this.f19944a.m21718b(cls, cls2, interfaceC6600o);
        this.f19945b.m21712a();
    }

    /* renamed from: b */
    public synchronized <Model, Data> InterfaceC6599n<Model, Data> m21704b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f19944a.m21720d(cls, cls2);
    }

    @NonNull
    /* renamed from: d */
    public synchronized List<Class<?>> m21705d(@NonNull Class<?> cls) {
        return this.f19944a.m21722g(cls);
    }

    @NonNull
    /* renamed from: f */
    public final synchronized <A> List<InterfaceC6599n<A, ?>> m21707f(@NonNull Class<A> cls) {
        List<InterfaceC6599n<A, ?>> listM21713b;
        listM21713b = this.f19945b.m21713b(cls);
        if (listM21713b == null) {
            listM21713b = Collections.unmodifiableList(this.f19944a.m21719c(cls));
            this.f19945b.m21714c(cls, listM21713b);
        }
        return listM21713b;
    }

    /* renamed from: g */
    public synchronized <Model, Data> void m21708g(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
        this.f19944a.m21724i(cls, cls2, interfaceC6600o);
        this.f19945b.m21712a();
    }

    /* renamed from: h */
    public synchronized <Model, Data> void m21709h(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        m21711j(this.f19944a.m21725j(cls, cls2));
        this.f19945b.m21712a();
    }

    /* renamed from: i */
    public synchronized <Model, Data> void m21710i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
        m21711j(this.f19944a.m21726k(cls, cls2, interfaceC6600o));
        this.f19945b.m21712a();
    }

    public C6601p(@NonNull C6603r c6603r) {
        this.f19945b = new a();
        this.f19944a = c6603r;
    }

    @NonNull
    /* renamed from: c */
    public static <A> Class<A> m21702c(@NonNull A a2) {
        return (Class<A>) a2.getClass();
    }

    @NonNull
    /* renamed from: e */
    public <A> List<InterfaceC6599n<A, ?>> m21706e(@NonNull A a2) {
        List<InterfaceC6599n<A, ?>> listM21707f = m21707f(m21702c(a2));
        if (!listM21707f.isEmpty()) {
            int size = listM21707f.size();
            List<InterfaceC6599n<A, ?>> arrayList = Collections.EMPTY_LIST;
            boolean z9 = true;
            for (int i9 = 0; i9 < size; i9++) {
                InterfaceC6599n<A, ?> interfaceC6599n = listM21707f.get(i9);
                if (interfaceC6599n.mo21646b(a2)) {
                    if (z9) {
                        arrayList = new ArrayList<>(size - i9);
                        z9 = false;
                    }
                    arrayList.add(interfaceC6599n);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new Registry.NoModelLoaderAvailableException(a2, listM21707f);
        }
        throw new Registry.NoModelLoaderAvailableException(a2);
    }

    /* renamed from: j */
    public final <Model, Data> void m21711j(@NonNull List<InterfaceC6600o<? extends Model, ? extends Data>> list) {
        Iterator<InterfaceC6600o<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo21651c();
        }
    }
}
