package p401y3;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.C4940g;
import com.bumptech.glide.load.engine.C4954q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p028c4.C2668k;
import p381w3.C7677g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7805c {

    /* renamed from: c */
    public static final C4954q<?, ?, ?> f24220c = new C4954q<>(Object.class, Object.class, Object.class, Collections.singletonList(new C4940g(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new C7677g(), null)), null);

    /* renamed from: a */
    public final ArrayMap<C2668k, C4954q<?, ?, ?>> f24221a = new ArrayMap<>();

    /* renamed from: b */
    public final AtomicReference<C2668k> f24222b = new AtomicReference<>();

    /* renamed from: b */
    public final C2668k m25753b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C2668k andSet = this.f24222b.getAndSet(null);
        if (andSet == null) {
            andSet = new C2668k();
        }
        andSet.m2147b(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: c */
    public boolean m25754c(@Nullable C4954q<?, ?, ?> c4954q) {
        return f24220c.equals(c4954q);
    }

    /* renamed from: d */
    public void m25755d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable C4954q<?, ?, ?> c4954q) {
        synchronized (this.f24221a) {
            ArrayMap<C2668k, C4954q<?, ?, ?>> arrayMap = this.f24221a;
            C2668k c2668k = new C2668k(cls, cls2, cls3);
            if (c4954q == null) {
                c4954q = f24220c;
            }
            arrayMap.put(c2668k, c4954q);
        }
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> C4954q<Data, TResource, Transcode> m25752a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C4954q<Data, TResource, Transcode> c4954q;
        C2668k c2668kM25753b = m25753b(cls, cls2, cls3);
        synchronized (this.f24221a) {
            c4954q = (C4954q) this.f24221a.get(c2668kM25753b);
        }
        this.f24222b.set(c2668kM25753b);
        return c4954q;
    }
}
