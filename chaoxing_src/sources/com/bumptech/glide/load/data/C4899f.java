package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC4898e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4899f {

    /* renamed from: b */
    public static final InterfaceC4898e.a<?> f14085b = new a();

    /* renamed from: a */
    public final Map<Class<?>, InterfaceC4898e.a<?>> f14086a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.f$a */
    public class a implements InterfaceC4898e.a<Object> {
        @Override // com.bumptech.glide.load.data.InterfaceC4898e.a
        @NonNull
        /* renamed from: a */
        public Class<Object> mo14355a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4898e.a
        @NonNull
        /* renamed from: b */
        public InterfaceC4898e<Object> mo14356b(@NonNull Object obj) {
            return new b(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.f$b */
    public static final class b implements InterfaceC4898e<Object> {

        /* renamed from: a */
        public final Object f14087a;

        @Override // com.bumptech.glide.load.data.InterfaceC4898e
        @NonNull
        /* renamed from: a */
        public Object mo14352a() {
            return this.f14087a;
        }

        public b(@NonNull Object obj) {
            this.f14087a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4898e
        /* renamed from: b */
        public void mo14353b() {
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T> InterfaceC4898e<T> m14372a(@NonNull T t9) {
        InterfaceC4898e.a<?> aVar;
        try {
            C2669l.m2151d(t9);
            aVar = this.f14086a.get(t9.getClass());
            if (aVar == null) {
                Iterator<InterfaceC4898e.a<?>> it = this.f14086a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC4898e.a<?> next = it.next();
                    if (next.mo14355a().isAssignableFrom(t9.getClass())) {
                        aVar = next;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f14085b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (InterfaceC4898e<T>) aVar.mo14356b(t9);
    }

    /* renamed from: b */
    public synchronized void m14373b(@NonNull InterfaceC4898e.a<?> aVar) {
        this.f14086a.put(aVar.mo14355a(), aVar);
    }
}
