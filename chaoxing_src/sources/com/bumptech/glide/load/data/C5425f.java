package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC5424e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5425f {

    /* renamed from: b */
    public static final InterfaceC5424e.a<?> f15812b = new a();

    /* renamed from: a */
    public final Map<Class<?>, InterfaceC5424e.a<?>> f15813a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.f$a */
    public class a implements InterfaceC5424e.a<Object> {
        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: a */
        public Class<Object> mo17625a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: b */
        public InterfaceC5424e<Object> mo17626b(@NonNull Object obj) {
            return new b(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.f$b */
    public static final class b implements InterfaceC5424e<Object> {

        /* renamed from: a */
        public final Object f15814a;

        @Override // com.bumptech.glide.load.data.InterfaceC5424e
        @NonNull
        /* renamed from: a */
        public Object mo17622a() {
            return this.f15814a;
        }

        public b(@NonNull Object obj) {
            this.f15814a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5424e
        /* renamed from: b */
        public void mo17623b() {
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T> InterfaceC5424e<T> m17642a(@NonNull T t11) {
        InterfaceC5424e.a<?> aVar;
        try {
            C3114l.m5082d(t11);
            aVar = this.f15813a.get(t11.getClass());
            if (aVar == null) {
                Iterator<InterfaceC5424e.a<?>> it = this.f15813a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC5424e.a<?> next = it.next();
                    if (next.mo17625a().isAssignableFrom(t11.getClass())) {
                        aVar = next;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f15812b;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC5424e<T>) aVar.mo17626b(t11);
    }

    /* renamed from: b */
    public synchronized void m17643b(@NonNull InterfaceC5424e.a<?> aVar) {
        this.f15813a.put(aVar.mo17625a(), aVar);
    }
}
