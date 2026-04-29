package k40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC35252c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.c$b */
    public static class b extends AbstractC35252c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: k40.c$b$a */
        public interface a {
            /* renamed from: a */
            void mo140275a(@NonNull C35258i.c cVar, @NonNull C35258i.c cVar2);

            /* renamed from: b */
            void mo140276b(@NonNull C35258i.f fVar, @NonNull C35258i.f fVar2);

            @Nullable
            /* renamed from: c */
            C35258i.a mo140277c(@NonNull C35258i.a aVar);

            /* renamed from: d */
            void mo140278d(@NonNull C35258i.a aVar, @NonNull C35258i.a aVar2);

            @Nullable
            /* renamed from: e */
            C35258i.f mo140279e(@NonNull C35258i.f fVar);

            @Nullable
            /* renamed from: f */
            C35258i.c mo140280f(@NonNull C35258i.c cVar);
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: k40.c$b$b, reason: collision with other inner class name */
        public static class C42249b implements a {

            /* renamed from: a */
            public final Map<Integer, Object> f133153a;

            public C42249b() {
                this.f133153a = new HashMap(3);
            }

            @Override // k40.AbstractC35252c.b.a
            /* renamed from: a */
            public void mo140275a(@NonNull C35258i.c cVar, @NonNull C35258i.c cVar2) {
                this.f133153a.put(Integer.valueOf(m140281g(cVar)), cVar2);
            }

            @Override // k40.AbstractC35252c.b.a
            /* renamed from: b */
            public void mo140276b(@NonNull C35258i.f fVar, @NonNull C35258i.f fVar2) {
                this.f133153a.put(Integer.valueOf(m140281g(fVar)), fVar2);
            }

            @Override // k40.AbstractC35252c.b.a
            @Nullable
            /* renamed from: c */
            public C35258i.a mo140277c(@NonNull C35258i.a aVar) {
                return (C35258i.a) this.f133153a.get(Integer.valueOf(m140281g(aVar)));
            }

            @Override // k40.AbstractC35252c.b.a
            /* renamed from: d */
            public void mo140278d(@NonNull C35258i.a aVar, @NonNull C35258i.a aVar2) {
                this.f133153a.put(Integer.valueOf(m140281g(aVar)), aVar2);
            }

            @Override // k40.AbstractC35252c.b.a
            @Nullable
            /* renamed from: e */
            public C35258i.f mo140279e(@NonNull C35258i.f fVar) {
                return (C35258i.f) this.f133153a.get(Integer.valueOf(m140281g(fVar)));
            }

            @Override // k40.AbstractC35252c.b.a
            @Nullable
            /* renamed from: f */
            public C35258i.c mo140280f(@NonNull C35258i.c cVar) {
                return (C35258i.c) this.f133153a.get(Integer.valueOf(m140281g(cVar)));
            }

            /* renamed from: g */
            public static int m140281g(@NonNull Object obj) {
                return System.identityHashCode(obj);
            }
        }

        @Override // k40.AbstractC35252c
        @NonNull
        /* renamed from: a */
        public C35258i.a mo140269a(@NonNull C35258i.a aVar) {
            return m140272e(new C42249b(), aVar);
        }

        @Override // k40.AbstractC35252c
        @NonNull
        /* renamed from: b */
        public C35258i.c mo140270b(@NonNull C35258i.c cVar) {
            return m140273f(new C42249b(), cVar);
        }

        @Override // k40.AbstractC35252c
        @NonNull
        /* renamed from: c */
        public C35258i.f mo140271c(@NonNull C35258i.f fVar) {
            return m140274g(new C42249b(), fVar);
        }

        @NonNull
        /* renamed from: e */
        public final C35258i.a m140272e(@NonNull a aVar, @NonNull C35258i.a aVar2) {
            C35258i.a aVarMo140277c = aVar.mo140277c(aVar2);
            if (aVarMo140277c != null) {
                return aVarMo140277c;
            }
            List<C35258i.f> listMo140282a = aVar2.mo140282a();
            ArrayList arrayList = new ArrayList(listMo140282a.size());
            C35253d c35253d = new C35253d(aVar2.name(), arrayList);
            aVar.mo140278d(aVar2, c35253d);
            Iterator<C35258i.f> it = listMo140282a.iterator();
            while (it.hasNext()) {
                arrayList.add(m140274g(aVar, it.next()));
            }
            return c35253d;
        }

        @NonNull
        /* renamed from: f */
        public final C35258i.c m140273f(@NonNull a aVar, @NonNull C35258i.c cVar) {
            C35258i.a aVarM140272e;
            C35258i.c cVarMo140280f = aVar.mo140280f(cVar);
            if (cVarMo140280f != null) {
                return cVarMo140280f;
            }
            C35258i.a aVarMo140303d = cVar.mo140303d();
            Pattern patternMo140304e = cVar.mo140304e();
            boolean zMo140305f = cVar.mo140305f();
            boolean zMo140302c = cVar.mo140302c();
            String strMo140301a = cVar.mo140301a();
            if (aVarMo140303d != null) {
                aVarM140272e = m140272e(aVar, aVarMo140303d);
            } else {
                aVarM140272e = null;
            }
            C35257h c35257h = new C35257h(patternMo140304e, zMo140305f, zMo140302c, strMo140301a, aVarM140272e);
            aVar.mo140275a(cVar, c35257h);
            return c35257h;
        }

        @NonNull
        /* renamed from: g */
        public final C35258i.f m140274g(@NonNull a aVar, @NonNull C35258i.f fVar) {
            C35258i.f fVarMo140279e = aVar.mo140279e(fVar);
            if (fVarMo140279e != null) {
                return fVarMo140279e;
            }
            List<C35258i.c> listMo140328a = fVar.mo140328a();
            ArrayList arrayList = new ArrayList(listMo140328a.size());
            C35262m c35262m = new C35262m(fVar.name(), arrayList);
            aVar.mo140276b(fVar, c35262m);
            Iterator<C35258i.c> it = listMo140328a.iterator();
            while (it.hasNext()) {
                arrayList.add(m140273f(aVar, it.next()));
            }
            return c35262m;
        }
    }

    @NonNull
    /* renamed from: a */
    public abstract C35258i.a mo140269a(@NonNull C35258i.a aVar);

    @NonNull
    /* renamed from: b */
    public abstract C35258i.c mo140270b(@NonNull C35258i.c cVar);

    @NonNull
    /* renamed from: c */
    public abstract C35258i.f mo140271c(@NonNull C35258i.f fVar);

    @NonNull
    /* renamed from: d */
    public static AbstractC35252c m140268d() {
        return new b();
    }
}
