package p310p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p028c4.C2669l;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6602q<Model, Data> implements InterfaceC6599n<Model, Data> {

    /* renamed from: a */
    public final List<InterfaceC6599n<Model, Data>> f19948a;

    /* renamed from: b */
    public final Pools.Pool<List<Throwable>> f19949b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.q$a */
    public static class a<Data> implements InterfaceC4897d<Data>, InterfaceC4897d.a<Data> {

        /* renamed from: a */
        public final List<InterfaceC4897d<Data>> f19950a;

        /* renamed from: b */
        public final Pools.Pool<List<Throwable>> f19951b;

        /* renamed from: c */
        public int f19952c;

        /* renamed from: d */
        public Priority f19953d;

        /* renamed from: e */
        public InterfaceC4897d.a<? super Data> f19954e;

        /* renamed from: f */
        @Nullable
        public List<Throwable> f19955f;

        /* renamed from: g */
        public boolean f19956g;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
            this.f19956g = true;
            Iterator<InterfaceC4897d<Data>> it = this.f19950a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo14358a() {
            return this.f19950a.get(0).mo14358a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
            List<Throwable> list = this.f19955f;
            if (list != null) {
                this.f19951b.release(list);
            }
            this.f19955f = null;
            Iterator<InterfaceC4897d<Data>> it = this.f19950a.iterator();
            while (it.hasNext()) {
                it.next().mo14363b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super Data> aVar) {
            this.f19953d = priority;
            this.f19954e = aVar;
            this.f19955f = this.f19951b.acquire();
            this.f19950a.get(this.f19952c).mo14364c(priority, this);
            if (this.f19956g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
        /* renamed from: d */
        public void mo14370d(@Nullable Data data) {
            if (data != null) {
                this.f19954e.mo14370d(data);
            } else {
                m21715f();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
        /* renamed from: e */
        public void mo14371e(@NonNull Exception exc) {
            ((List) C2669l.m2151d(this.f19955f)).add(exc);
            m21715f();
        }

        /* renamed from: f */
        public final void m21715f() {
            if (this.f19956g) {
                return;
            }
            if (this.f19952c < this.f19950a.size() - 1) {
                this.f19952c++;
                mo14364c(this.f19953d, this.f19954e);
            } else {
                C2669l.m2151d(this.f19955f);
                this.f19954e.mo14371e(new GlideException("Fetch failed", new ArrayList(this.f19955f)));
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return this.f19950a.get(0).getDataSource();
        }

        public a(@NonNull List<InterfaceC4897d<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.f19951b = pool;
            C2669l.m2150c(list);
            this.f19950a = list;
            this.f19952c = 0;
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: a */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull Model model, int i9, int i10, @NonNull C6226e c6226e) {
        InterfaceC6599n.a<Data> aVarMo21645a;
        int size = this.f19948a.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC6223b interfaceC6223b = null;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC6599n<Model, Data> interfaceC6599n = this.f19948a.get(i11);
            if (interfaceC6599n.mo21646b(model) && (aVarMo21645a = interfaceC6599n.mo21645a(model, i9, i10, c6226e)) != null) {
                interfaceC6223b = aVarMo21645a.f19941a;
                arrayList.add(aVarMo21645a.f19943c);
            }
        }
        if (arrayList.isEmpty() || interfaceC6223b == null) {
            return null;
        }
        return new InterfaceC6599n.a<>(interfaceC6223b, new a(arrayList, this.f19949b));
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: b */
    public boolean mo21646b(@NonNull Model model) {
        Iterator<InterfaceC6599n<Model, Data>> it = this.f19948a.iterator();
        while (it.hasNext()) {
            if (it.next().mo21646b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f19948a.toArray()) + '}';
    }

    public C6602q(@NonNull List<InterfaceC6599n<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.f19948a = list;
        this.f19949b = pool;
    }
}
