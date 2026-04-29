package p1037w3;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41114f {

    /* renamed from: a */
    public final List<a<?, ?>> f149284a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w3.f$a */
    public static final class a<Z, R> {

        /* renamed from: a */
        public final Class<Z> f149285a;

        /* renamed from: b */
        public final Class<R> f149286b;

        /* renamed from: c */
        public final InterfaceC41113e<Z, R> f149287c;

        /* renamed from: a */
        public boolean m166215a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f149285a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f149286b);
        }

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull InterfaceC41113e<Z, R> interfaceC41113e) {
            this.f149285a = cls;
            this.f149286b = cls2;
            this.f149287c = interfaceC41113e;
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Z, R> InterfaceC41113e<Z, R> m166212a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C41115g.m166216b();
        }
        for (a<?, ?> aVar : this.f149284a) {
            if (aVar.m166215a(cls, cls2)) {
                return (InterfaceC41113e<Z, R>) aVar.f149287c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m166213b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f149284a) {
            if (aVar.m166215a(cls, cls2) && !arrayList.contains(aVar.f149286b)) {
                arrayList.add(aVar.f149286b);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void m166214c(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull InterfaceC41113e<Z, R> interfaceC41113e) {
        this.f149284a.add(new a<>(cls, cls2, interfaceC41113e));
    }
}
