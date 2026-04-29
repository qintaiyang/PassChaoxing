package p1109y3;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.C5466g;
import com.bumptech.glide.load.engine.C5480q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p058c4.C3113k;
import p1037w3.C41115g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41520c {

    /* renamed from: c */
    public static final C5480q<?, ?, ?> f150860c = new C5480q<>(Object.class, Object.class, Object.class, Collections.singletonList(new C5466g(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new C41115g(), null)), null);

    /* renamed from: a */
    public final ArrayMap<C3113k, C5480q<?, ?, ?>> f150861a = new ArrayMap<>();

    /* renamed from: b */
    public final AtomicReference<C3113k> f150862b = new AtomicReference<>();

    /* renamed from: b */
    public final C3113k m167996b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C3113k andSet = this.f150862b.getAndSet(null);
        if (andSet == null) {
            andSet = new C3113k();
        }
        andSet.m5078b(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: c */
    public boolean m167997c(@Nullable C5480q<?, ?, ?> c5480q) {
        return f150860c.equals(c5480q);
    }

    /* renamed from: d */
    public void m167998d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable C5480q<?, ?, ?> c5480q) {
        synchronized (this.f150861a) {
            ArrayMap<C3113k, C5480q<?, ?, ?>> arrayMap = this.f150861a;
            C3113k c3113k = new C3113k(cls, cls2, cls3);
            if (c5480q == null) {
                c5480q = f150860c;
            }
            arrayMap.put(c3113k, c5480q);
        }
    }

    @Nullable
    /* renamed from: a */
    public <Data, TResource, Transcode> C5480q<Data, TResource, Transcode> m167995a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C5480q<Data, TResource, Transcode> c5480q;
        C3113k c3113kM167996b = m167996b(cls, cls2, cls3);
        synchronized (this.f150861a) {
            c5480q = (C5480q) this.f150861a.get(c3113kM167996b);
        }
        this.f150862b.set(c3113kM167996b);
        return c5480q;
    }
}
