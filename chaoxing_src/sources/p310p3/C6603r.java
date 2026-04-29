package p310p3;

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
import p028c4.C2669l;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6603r {

    /* renamed from: e */
    public static final c f19957e = new c();

    /* renamed from: f */
    public static final InterfaceC6599n<Object, Object> f19958f = new a();

    /* renamed from: a */
    public final List<b<?, ?>> f19959a;

    /* renamed from: b */
    public final c f19960b;

    /* renamed from: c */
    public final Set<b<?, ?>> f19961c;

    /* renamed from: d */
    public final Pools.Pool<List<Throwable>> f19962d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.r$a */
    public static class a implements InterfaceC6599n<Object, Object> {
        @Override // p310p3.InterfaceC6599n
        @Nullable
        /* renamed from: a */
        public InterfaceC6599n.a<Object> mo21645a(@NonNull Object obj, int i9, int i10, @NonNull C6226e c6226e) {
            return null;
        }

        @Override // p310p3.InterfaceC6599n
        /* renamed from: b */
        public boolean mo21646b(@NonNull Object obj) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.r$b */
    public static class b<Model, Data> {

        /* renamed from: a */
        public final Class<Model> f19963a;

        /* renamed from: b */
        public final Class<Data> f19964b;

        /* renamed from: c */
        public final InterfaceC6600o<? extends Model, ? extends Data> f19965c;

        /* renamed from: a */
        public boolean m21727a(@NonNull Class<?> cls) {
            return this.f19963a.isAssignableFrom(cls);
        }

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
            this.f19963a = cls;
            this.f19964b = cls2;
            this.f19965c = interfaceC6600o;
        }

        /* renamed from: b */
        public boolean m21728b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            if (m21727a(cls) && this.f19964b.isAssignableFrom(cls2)) {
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
        public <Model, Data> C6602q<Model, Data> m21729a(@NonNull List<InterfaceC6599n<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            return new C6602q<>(list, pool);
        }
    }

    public C6603r(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(pool, f19957e);
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m21718b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
        m21717a(cls, cls2, interfaceC6600o, true);
    }

    @NonNull
    /* renamed from: c */
    public synchronized <Model> List<InterfaceC6599n<Model, ?>> m21719c(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f19959a) {
                if (!this.f19961c.contains(bVar) && bVar.m21727a(cls)) {
                    this.f19961c.add(bVar);
                    arrayList.add(m21721e(bVar));
                    this.f19961c.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public synchronized <Model, Data> InterfaceC6599n<Model, Data> m21720d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z9 = false;
            for (b<?, ?> bVar : this.f19959a) {
                if (this.f19961c.contains(bVar)) {
                    z9 = true;
                } else if (bVar.m21728b(cls, cls2)) {
                    this.f19961c.add(bVar);
                    arrayList.add(m21721e(bVar));
                    this.f19961c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f19960b.m21729a(arrayList, this.f19962d);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC6599n) arrayList.get(0);
            }
            if (!z9) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return m21716f();
        } catch (Throwable th) {
            this.f19961c.clear();
            throw th;
        }
    }

    @NonNull
    /* renamed from: g */
    public synchronized List<Class<?>> m21722g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f19959a) {
            if (!arrayList.contains(bVar.f19964b) && bVar.m21727a(cls)) {
                arrayList.add(bVar.f19964b);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public synchronized <Model, Data> void m21724i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
        m21717a(cls, cls2, interfaceC6600o, false);
    }

    @NonNull
    /* renamed from: j */
    public synchronized <Model, Data> List<InterfaceC6600o<? extends Model, ? extends Data>> m21725j(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f19959a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.m21728b(cls, cls2)) {
                it.remove();
                arrayList.add(m21723h(next));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: k */
    public synchronized <Model, Data> List<InterfaceC6600o<? extends Model, ? extends Data>> m21726k(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o) {
        List<InterfaceC6600o<? extends Model, ? extends Data>> listM21725j;
        listM21725j = m21725j(cls, cls2);
        m21718b(cls, cls2, interfaceC6600o);
        return listM21725j;
    }

    @VisibleForTesting
    public C6603r(@NonNull Pools.Pool<List<Throwable>> pool, @NonNull c cVar) {
        this.f19959a = new ArrayList();
        this.f19961c = new HashSet();
        this.f19962d = pool;
        this.f19960b = cVar;
    }

    @NonNull
    /* renamed from: f */
    public static <Model, Data> InterfaceC6599n<Model, Data> m21716f() {
        return (InterfaceC6599n<Model, Data>) f19958f;
    }

    /* renamed from: a */
    public final <Model, Data> void m21717a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC6600o<? extends Model, ? extends Data> interfaceC6600o, boolean z9) {
        b<?, ?> bVar = new b<>(cls, cls2, interfaceC6600o);
        List<b<?, ?>> list = this.f19959a;
        list.add(z9 ? list.size() : 0, bVar);
    }

    @NonNull
    /* renamed from: e */
    public final <Model, Data> InterfaceC6599n<Model, Data> m21721e(@NonNull b<?, ?> bVar) {
        return (InterfaceC6599n) C2669l.m2151d(bVar.f19965c.mo21650b(this));
    }

    @NonNull
    /* renamed from: h */
    public final <Model, Data> InterfaceC6600o<Model, Data> m21723h(@NonNull b<?, ?> bVar) {
        return (InterfaceC6600o<Model, Data>) bVar.f19965c;
    }
}
