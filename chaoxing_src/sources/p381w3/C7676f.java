package p381w3;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7676f {

    /* renamed from: a */
    public final List<a<?, ?>> f23596a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w3.f$a */
    public static final class a<Z, R> {

        /* renamed from: a */
        public final Class<Z> f23597a;

        /* renamed from: b */
        public final Class<R> f23598b;

        /* renamed from: c */
        public final InterfaceC7675e<Z, R> f23599c;

        /* renamed from: a */
        public boolean m25138a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f23597a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f23598b);
        }

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull InterfaceC7675e<Z, R> interfaceC7675e) {
            this.f23597a = cls;
            this.f23598b = cls2;
            this.f23599c = interfaceC7675e;
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Z, R> InterfaceC7675e<Z, R> m25135a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C7677g.m25139b();
        }
        for (a<?, ?> aVar : this.f23596a) {
            if (aVar.m25138a(cls, cls2)) {
                return (InterfaceC7675e<Z, R>) aVar.f23599c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m25136b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f23596a) {
            if (aVar.m25138a(cls, cls2) && !arrayList.contains(aVar.f23598b)) {
                arrayList.add(aVar.f23598b);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void m25137c(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull InterfaceC7675e<Z, R> interfaceC7675e) {
        this.f23596a.add(new a<>(cls, cls2, interfaceC7675e));
    }
}
