package p1109y3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p058c4.C3113k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41521d {

    /* renamed from: a */
    public final AtomicReference<C3113k> f150863a = new AtomicReference<>();

    /* renamed from: b */
    public final ArrayMap<C3113k, List<Class<?>>> f150864b = new ArrayMap<>();

    /* renamed from: a */
    public void m167999a() {
        synchronized (this.f150864b) {
            this.f150864b.clear();
        }
    }

    @Nullable
    /* renamed from: b */
    public List<Class<?>> m168000b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        C3113k andSet = this.f150863a.getAndSet(null);
        if (andSet == null) {
            andSet = new C3113k(cls, cls2, cls3);
        } else {
            andSet.m5078b(cls, cls2, cls3);
        }
        synchronized (this.f150864b) {
            list = this.f150864b.get(andSet);
        }
        this.f150863a.set(andSet);
        return list;
    }

    /* renamed from: c */
    public void m168001c(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f150864b) {
            this.f150864b.put(new C3113k(cls, cls2, cls3), list);
        }
    }
}
