package com.bumptech.glide;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4884f {

    /* renamed from: a */
    public final Map<Class<?>, b> f14008a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.f$a */
    public static final class a {

        /* renamed from: a */
        public final Map<Class<?>, b> f14009a = new HashMap();

        /* renamed from: b */
        public a m14218b(b bVar) {
            this.f14009a.put(bVar.getClass(), bVar);
            return this;
        }

        /* renamed from: c */
        public C4884f m14219c() {
            return new C4884f(this);
        }

        /* renamed from: d */
        public a m14220d(b bVar, boolean z9) {
            if (z9) {
                m14218b(bVar);
                return this;
            }
            this.f14009a.remove(bVar.getClass());
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.f$b */
    public interface b {
    }

    @Nullable
    /* renamed from: a */
    public <T extends b> T m14215a(Class<T> cls) {
        return (T) this.f14008a.get(cls);
    }

    /* renamed from: b */
    public boolean m14216b(Class<? extends b> cls) {
        return this.f14008a.containsKey(cls);
    }

    public C4884f(a aVar) {
        this.f14008a = Collections.unmodifiableMap(new HashMap(aVar.f14009a));
    }
}
