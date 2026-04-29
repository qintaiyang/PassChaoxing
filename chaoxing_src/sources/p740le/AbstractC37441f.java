package p740le;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: le.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC37441f<K, V> {

    /* renamed from: a */
    public int f138169a;

    /* renamed from: b */
    public int f138170b;

    /* renamed from: c */
    public Map<K, AbstractC37441f<K, V>.b> f138171c = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: le.f$a */
    public class a implements Comparator<AbstractC37441f<K, V>.b> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC37441f<K, V>.b lhs, AbstractC37441f<K, V>.b rhs) {
            return Long.compare(lhs.m153797b(), rhs.m153797b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: le.f$b */
    public class b {

        /* renamed from: a */
        public V f138173a;

        /* renamed from: b */
        public K f138174b;

        /* renamed from: c */
        public long f138175c;

        public b() {
        }

        public /* synthetic */ b(AbstractC37441f abstractC37441f, a aVar) {
            this();
        }

        /* renamed from: b */
        public long m153797b() {
            return this.f138175c;
        }

        /* renamed from: c */
        public K m153798c() {
            return this.f138174b;
        }

        /* renamed from: d */
        public V m153799d() {
            return this.f138173a;
        }

        /* renamed from: e */
        public void m153800e(long cacheTime) {
            this.f138175c = cacheTime;
        }

        /* renamed from: f */
        public void m153801f(K key) {
            this.f138174b = key;
        }

        /* renamed from: g */
        public void m153802g(V obj) {
            this.f138173a = obj;
        }
    }

    /* renamed from: a */
    public void mo38185a(K key, V obj) {
        AbstractC37441f<K, V>.b bVar = new b(this, null);
        bVar.m153801f(key);
        bVar.m153800e(System.currentTimeMillis());
        bVar.m153802g(obj);
        synchronized (this.f138171c) {
            this.f138171c.put(key, bVar);
        }
        m153791b();
    }

    /* renamed from: b */
    public final void m153791b() {
        if (this.f138171c.size() > this.f138169a) {
            synchronized (this.f138171c) {
                try {
                    ArrayList arrayList = new ArrayList(this.f138171c.values());
                    System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
                    Collections.sort(arrayList, new a());
                    for (int i11 = 0; i11 < this.f138169a - this.f138170b; i11++) {
                        this.f138171c.remove(((b) arrayList.get(i11)).m153798c());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: c */
    public void mo29272c() {
        synchronized (this.f138171c) {
            this.f138171c.clear();
        }
    }

    /* renamed from: d */
    public List<V> m153792d() {
        ArrayList arrayList;
        synchronized (this.f138171c) {
            try {
                Collection<AbstractC37441f<K, V>.b> collectionValues = this.f138171c.values();
                arrayList = new ArrayList();
                Iterator<AbstractC37441f<K, V>.b> it = collectionValues.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().f138173a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public V m153793e(K key) {
        V vM153799d;
        AbstractC37441f<K, V>.b bVar = this.f138171c.get(key);
        if (bVar == null) {
            return null;
        }
        synchronized (this.f138171c) {
            bVar.m153800e(System.currentTimeMillis());
            vM153799d = bVar.m153799d();
        }
        return vM153799d;
    }

    /* renamed from: f */
    public V m153794f(K key) {
        V vM153799d;
        AbstractC37441f<K, V>.b bVarRemove = this.f138171c.remove(key);
        if (bVarRemove == null) {
            return null;
        }
        synchronized (this.f138171c) {
            vM153799d = bVarRemove.m153799d();
        }
        return vM153799d;
    }

    public AbstractC37441f(int maxCacheSize, int keepCacheSize) {
        this.f138169a = maxCacheSize;
        this.f138170b = keepCacheSize;
        if (maxCacheSize > keepCacheSize) {
        } else {
            throw new RuntimeException("最大缓存数量小于等于保留缓存数量");
        }
    }
}
