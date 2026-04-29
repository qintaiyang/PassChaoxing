package p1109y3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import p758m3.InterfaceC37611a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41518a {

    /* renamed from: a */
    public final List<a<?>> f150856a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y3.a$a */
    public static final class a<T> {

        /* renamed from: a */
        public final Class<T> f150857a;

        /* renamed from: b */
        public final InterfaceC37611a<T> f150858b;

        /* renamed from: a */
        public boolean m167992a(@NonNull Class<?> cls) {
            return this.f150857a.isAssignableFrom(cls);
        }

        public a(@NonNull Class<T> cls, @NonNull InterfaceC37611a<T> interfaceC37611a) {
            this.f150857a = cls;
            this.f150858b = interfaceC37611a;
        }
    }

    /* renamed from: a */
    public synchronized <T> void m167989a(@NonNull Class<T> cls, @NonNull InterfaceC37611a<T> interfaceC37611a) {
        this.f150856a.add(new a<>(cls, interfaceC37611a));
    }

    @Nullable
    /* renamed from: b */
    public synchronized <T> InterfaceC37611a<T> m167990b(@NonNull Class<T> cls) {
        for (a<?> aVar : this.f150856a) {
            if (aVar.m167992a(cls)) {
                return (InterfaceC37611a<T>) aVar.f150858b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <T> void m167991c(@NonNull Class<T> cls, @NonNull InterfaceC37611a<T> interfaceC37611a) {
        this.f150856a.add(0, new a<>(cls, interfaceC37611a));
    }
}
