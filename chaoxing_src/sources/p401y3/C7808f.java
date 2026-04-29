package p401y3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import p275m3.InterfaceC6228g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7808f {

    /* renamed from: a */
    public final List<a<?>> f24230a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y3.f$a */
    public static final class a<T> {

        /* renamed from: a */
        public final Class<T> f24231a;

        /* renamed from: b */
        public final InterfaceC6228g<T> f24232b;

        /* renamed from: a */
        public boolean m25769a(@NonNull Class<?> cls) {
            return this.f24231a.isAssignableFrom(cls);
        }

        public a(@NonNull Class<T> cls, @NonNull InterfaceC6228g<T> interfaceC6228g) {
            this.f24231a = cls;
            this.f24232b = interfaceC6228g;
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m25766a(@NonNull Class<Z> cls, @NonNull InterfaceC6228g<Z> interfaceC6228g) {
        this.f24230a.add(new a<>(cls, interfaceC6228g));
    }

    @Nullable
    /* renamed from: b */
    public synchronized <Z> InterfaceC6228g<Z> m25767b(@NonNull Class<Z> cls) {
        int size = this.f24230a.size();
        for (int i9 = 0; i9 < size; i9++) {
            a<?> aVar = this.f24230a.get(i9);
            if (aVar.m25769a(cls)) {
                return (InterfaceC6228g<Z>) aVar.f24232b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <Z> void m25768c(@NonNull Class<Z> cls, @NonNull InterfaceC6228g<Z> interfaceC6228g) {
        this.f24230a.add(0, new a<>(cls, interfaceC6228g));
    }
}
