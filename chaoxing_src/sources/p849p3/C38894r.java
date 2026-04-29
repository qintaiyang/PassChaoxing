package p849p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p058c4.C3114l;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38894r {

    /* renamed from: e */
    public static final c f141857e = new c();

    /* renamed from: f */
    public static final InterfaceC38890n<Object, Object> f141858f = new a();

    /* renamed from: a */
    public final List<b<?, ?>> f141859a;

    /* renamed from: b */
    public final c f141860b;

    /* renamed from: c */
    public final Set<b<?, ?>> f141861c;

    /* renamed from: d */
    public final Pools.Pool<List<Throwable>> f141862d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.r$a */
    public static class a implements InterfaceC38890n<Object, Object> {
        @Override // p849p3.InterfaceC38890n
        @Nullable
        /* renamed from: a */
        public InterfaceC38890n.a<Object> mo105579a(@NonNull Object obj, int i11, int i12, @NonNull C37615e c37615e) {
            return null;
        }

        @Override // p849p3.InterfaceC38890n
        /* renamed from: b */
        public boolean mo105580b(@NonNull Object obj) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.r$b */
    public static class b<Model, Data> {

        /* renamed from: a */
        public final Class<Model> f141863a;

        /* renamed from: b */
        public final Class<Data> f141864b;

        /* renamed from: c */
        public final InterfaceC38891o<? extends Model, ? extends Data> f141865c;

        /* renamed from: a */
        public boolean m158833a(@NonNull Class<?> cls) {
            return this.f141863a.isAssignableFrom(cls);
        }

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
            this.f141863a = cls;
            this.f141864b = cls2;
            this.f141865c = interfaceC38891o;
        }

        /* renamed from: b */
        public boolean m158834b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            if (m158833a(cls) && this.f141864b.isAssignableFrom(cls2)) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.r$c */
    public static class c {
        @NonNull
        /* renamed from: a */
        public <Model, Data> C38893q<Model, Data> m158835a(@NonNull List<InterfaceC38890n<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            return new C38893q<>(list, pool);
        }
    }

    public C38894r(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(pool, f141857e);
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m158824b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        m158823a(cls, cls2, interfaceC38891o, true);
    }

    @NonNull
    /* renamed from: c */
    public synchronized <Model> List<InterfaceC38890n<Model, ?>> m158825c(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f141859a) {
                if (!this.f141861c.contains(bVar) && bVar.m158833a(cls)) {
                    this.f141861c.add(bVar);
                    arrayList.add(m158827e(bVar));
                    this.f141861c.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public synchronized <Model, Data> InterfaceC38890n<Model, Data> m158826d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z11 = false;
            for (b<?, ?> bVar : this.f141859a) {
                if (this.f141861c.contains(bVar)) {
                    z11 = true;
                } else if (bVar.m158834b(cls, cls2)) {
                    this.f141861c.add(bVar);
                    arrayList.add(m158827e(bVar));
                    this.f141861c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f141860b.m158835a(arrayList, this.f141862d);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC38890n) arrayList.get(0);
            }
            if (!z11) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return m158822f();
        } catch (Throwable th2) {
            this.f141861c.clear();
            throw th2;
        }
    }

    @NonNull
    /* renamed from: g */
    public synchronized List<Class<?>> m158828g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f141859a) {
            if (!arrayList.contains(bVar.f141864b) && bVar.m158833a(cls)) {
                arrayList.add(bVar.f141864b);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public synchronized <Model, Data> void m158830i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        m158823a(cls, cls2, interfaceC38891o, false);
    }

    @NonNull
    /* renamed from: j */
    public synchronized <Model, Data> List<InterfaceC38891o<? extends Model, ? extends Data>> m158831j(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f141859a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.m158834b(cls, cls2)) {
                it.remove();
                arrayList.add(m158829h(next));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: k */
    public synchronized <Model, Data> List<InterfaceC38891o<? extends Model, ? extends Data>> m158832k(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        List<InterfaceC38891o<? extends Model, ? extends Data>> listM158831j;
        listM158831j = m158831j(cls, cls2);
        m158824b(cls, cls2, interfaceC38891o);
        return listM158831j;
    }

    @VisibleForTesting
    public C38894r(@NonNull Pools.Pool<List<Throwable>> pool, @NonNull c cVar) {
        this.f141859a = new ArrayList();
        this.f141861c = new HashSet();
        this.f141862d = pool;
        this.f141860b = cVar;
    }

    @NonNull
    /* renamed from: f */
    public static <Model, Data> InterfaceC38890n<Model, Data> m158822f() {
        return (InterfaceC38890n<Model, Data>) f141858f;
    }

    /* renamed from: a */
    public final <Model, Data> void m158823a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o, boolean z11) {
        b<?, ?> bVar = new b<>(cls, cls2, interfaceC38891o);
        List<b<?, ?>> list = this.f141859a;
        list.add(z11 ? list.size() : 0, bVar);
    }

    @NonNull
    /* renamed from: e */
    public final <Model, Data> InterfaceC38890n<Model, Data> m158827e(@NonNull b<?, ?> bVar) {
        return (InterfaceC38890n) C3114l.m5082d(bVar.f141865c.mo105584b(this));
    }

    @NonNull
    /* renamed from: h */
    public final <Model, Data> InterfaceC38891o<Model, Data> m158829h(@NonNull b<?, ?> bVar) {
        return (InterfaceC38891o<Model, Data>) bVar.f141865c;
    }
}
