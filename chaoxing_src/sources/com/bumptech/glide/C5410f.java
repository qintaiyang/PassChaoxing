package com.bumptech.glide;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5410f {

    /* renamed from: a */
    public final Map<Class<?>, b> f15735a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.f$a */
    public static final class a {

        /* renamed from: a */
        public final Map<Class<?>, b> f15736a = new HashMap();

        /* renamed from: b */
        public a m17488b(b bVar) {
            this.f15736a.put(bVar.getClass(), bVar);
            return this;
        }

        /* renamed from: c */
        public C5410f m17489c() {
            return new C5410f(this);
        }

        /* renamed from: d */
        public a m17490d(b bVar, boolean z11) {
            if (z11) {
                m17488b(bVar);
                return this;
            }
            this.f15736a.remove(bVar.getClass());
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.f$b */
    public interface b {
    }

    @Nullable
    /* renamed from: a */
    public <T extends b> T m17485a(Class<T> cls) {
        return (T) this.f15735a.get(cls);
    }

    /* renamed from: b */
    public boolean m17486b(Class<? extends b> cls) {
        return this.f15735a.containsKey(cls);
    }

    public C5410f(a aVar) {
        this.f15735a = Collections.unmodifiableMap(new HashMap(aVar.f15736a));
    }
}
