package p401y3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import p275m3.InterfaceC6222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7803a {

    /* renamed from: a */
    public final List<a<?>> f24216a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y3.a$a */
    public static final class a<T> {

        /* renamed from: a */
        public final Class<T> f24217a;

        /* renamed from: b */
        public final InterfaceC6222a<T> f24218b;

        /* renamed from: a */
        public boolean m25749a(@NonNull Class<?> cls) {
            return this.f24217a.isAssignableFrom(cls);
        }

        public a(@NonNull Class<T> cls, @NonNull InterfaceC6222a<T> interfaceC6222a) {
            this.f24217a = cls;
            this.f24218b = interfaceC6222a;
        }
    }

    /* renamed from: a */
    public synchronized <T> void m25746a(@NonNull Class<T> cls, @NonNull InterfaceC6222a<T> interfaceC6222a) {
        this.f24216a.add(new a<>(cls, interfaceC6222a));
    }

    @Nullable
    /* renamed from: b */
    public synchronized <T> InterfaceC6222a<T> m25747b(@NonNull Class<T> cls) {
        for (a<?> aVar : this.f24216a) {
            if (aVar.m25749a(cls)) {
                return (InterfaceC6222a<T>) aVar.f24218b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public synchronized <T> void m25748c(@NonNull Class<T> cls, @NonNull InterfaceC6222a<T> interfaceC6222a) {
        this.f24216a.add(0, new a<>(cls, interfaceC6222a));
    }
}
