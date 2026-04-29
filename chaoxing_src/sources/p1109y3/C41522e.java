package p1109y3;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41522e {

    /* renamed from: a */
    public final List<String> f150865a = new ArrayList();

    /* renamed from: b */
    public final Map<String, List<a<?, ?>>> f150866b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y3.e$a */
    public static class a<T, R> {

        /* renamed from: a */
        public final Class<T> f150867a;

        /* renamed from: b */
        public final Class<R> f150868b;

        /* renamed from: c */
        public final InterfaceC37616f<T, R> f150869c;

        /* renamed from: a */
        public boolean m168008a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f150867a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f150868b);
        }

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, InterfaceC37616f<T, R> interfaceC37616f) {
            this.f150867a = cls;
            this.f150868b = cls2;
            this.f150869c = interfaceC37616f;
        }
    }

    /* renamed from: a */
    public synchronized <T, R> void m168002a(@NonNull String str, @NonNull InterfaceC37616f<T, R> interfaceC37616f, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m168004c(str).add(new a<>(cls, cls2, interfaceC37616f));
    }

    @NonNull
    /* renamed from: b */
    public synchronized <T, R> List<InterfaceC37616f<T, R>> m168003b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f150865a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f150866b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m168008a(cls, cls2)) {
                        arrayList.add(aVar.f150869c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: c */
    public final synchronized List<a<?, ?>> m168004c(@NonNull String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f150865a.contains(str)) {
                this.f150865a.add(str);
            }
            arrayList = this.f150866b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f150866b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> m168005d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f150865a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f150866b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m168008a(cls, cls2) && !arrayList.contains(aVar.f150868b)) {
                        arrayList.add(aVar.f150868b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized <T, R> void m168006e(@NonNull String str, @NonNull InterfaceC37616f<T, R> interfaceC37616f, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m168004c(str).add(0, new a<>(cls, cls2, interfaceC37616f));
    }

    /* renamed from: f */
    public synchronized void m168007f(@NonNull List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f150865a);
            this.f150865a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f150865a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f150865a.add(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
