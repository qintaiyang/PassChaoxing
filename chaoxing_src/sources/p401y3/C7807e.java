package p401y3;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7807e {

    /* renamed from: a */
    public final List<String> f24225a = new ArrayList();

    /* renamed from: b */
    public final Map<String, List<a<?, ?>>> f24226b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y3.e$a */
    public static class a<T, R> {

        /* renamed from: a */
        public final Class<T> f24227a;

        /* renamed from: b */
        public final Class<R> f24228b;

        /* renamed from: c */
        public final InterfaceC6227f<T, R> f24229c;

        /* renamed from: a */
        public boolean m25765a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f24227a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f24228b);
        }

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, InterfaceC6227f<T, R> interfaceC6227f) {
            this.f24227a = cls;
            this.f24228b = cls2;
            this.f24229c = interfaceC6227f;
        }
    }

    /* renamed from: a */
    public synchronized <T, R> void m25759a(@NonNull String str, @NonNull InterfaceC6227f<T, R> interfaceC6227f, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m25761c(str).add(new a<>(cls, cls2, interfaceC6227f));
    }

    @NonNull
    /* renamed from: b */
    public synchronized <T, R> List<InterfaceC6227f<T, R>> m25760b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f24225a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f24226b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m25765a(cls, cls2)) {
                        arrayList.add(aVar.f24229c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: c */
    public final synchronized List<a<?, ?>> m25761c(@NonNull String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f24225a.contains(str)) {
                this.f24225a.add(str);
            }
            arrayList = this.f24226b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f24226b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> m25762d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f24225a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f24226b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m25765a(cls, cls2) && !arrayList.contains(aVar.f24228b)) {
                        arrayList.add(aVar.f24228b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized <T, R> void m25763e(@NonNull String str, @NonNull InterfaceC6227f<T, R> interfaceC6227f, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m25761c(str).add(0, new a<>(cls, cls2, interfaceC6227f));
    }

    /* renamed from: f */
    public synchronized void m25764f(@NonNull List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f24225a);
            this.f24225a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f24225a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f24225a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
