package p1109y3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import p758m3.InterfaceC37617g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41523f {

    /* renamed from: a */
    public final List<a<?>> f150870a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y3.f$a */
    public static final class a<T> {

        /* renamed from: a */
        public final Class<T> f150871a;

        /* renamed from: b */
        public final InterfaceC37617g<T> f150872b;

        /* renamed from: a */
        public boolean m168012a(@NonNull Class<?> cls) {
            return this.f150871a.isAssignableFrom(cls);
        }

        public a(@NonNull Class<T> cls, @NonNull InterfaceC37617g<T> interfaceC37617g) {
            this.f150871a = cls;
            this.f150872b = interfaceC37617g;
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m168009a(@NonNull Class<Z> cls, @NonNull InterfaceC37617g<Z> interfaceC37617g) {
        this.f150870a.add(new a<>(cls, interfaceC37617g));
    }

    @Nullable
    /* renamed from: b */
    public synchronized <Z> InterfaceC37617g<Z> m168010b(@NonNull Class<Z> cls) {
        int size = this.f150870a.size();
        for (int i11 = 0; i11 < size; i11++) {
            a<?> aVar = this.f150870a.get(i11);
            if (aVar.m168012a(cls)) {
                return (InterfaceC37617g<Z>) aVar.f150872b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <Z> void m168011c(@NonNull Class<Z> cls, @NonNull InterfaceC37617g<Z> interfaceC37617g) {
        this.f150870a.add(0, new a<>(cls, interfaceC37617g));
    }
}
