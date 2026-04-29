package p401y3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p028c4.C2668k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7806d {

    /* renamed from: a */
    public final AtomicReference<C2668k> f24223a = new AtomicReference<>();

    /* renamed from: b */
    public final ArrayMap<C2668k, List<Class<?>>> f24224b = new ArrayMap<>();

    /* renamed from: a */
    public void m25756a() {
        synchronized (this.f24224b) {
            this.f24224b.clear();
        }
    }

    @Nullable
    /* renamed from: b */
    public List<Class<?>> m25757b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        C2668k andSet = this.f24223a.getAndSet(null);
        if (andSet == null) {
            andSet = new C2668k(cls, cls2, cls3);
        } else {
            andSet.m2147b(cls, cls2, cls3);
        }
        synchronized (this.f24224b) {
            list = this.f24224b.get(andSet);
        }
        this.f24223a.set(andSet);
        return list;
    }

    /* renamed from: c */
    public void m25758c(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f24224b) {
            this.f24224b.put(new C2668k(cls, cls2, cls3), list);
        }
    }
}
