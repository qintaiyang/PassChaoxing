package p849p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p058c4.C3114l;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38893q<Model, Data> implements InterfaceC38890n<Model, Data> {

    /* renamed from: a */
    public final List<InterfaceC38890n<Model, Data>> f141848a;

    /* renamed from: b */
    public final Pools.Pool<List<Throwable>> f141849b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.q$a */
    public static class a<Data> implements InterfaceC5423d<Data>, InterfaceC5423d.a<Data> {

        /* renamed from: a */
        public final List<InterfaceC5423d<Data>> f141850a;

        /* renamed from: b */
        public final Pools.Pool<List<Throwable>> f141851b;

        /* renamed from: c */
        public int f141852c;

        /* renamed from: d */
        public Priority f141853d;

        /* renamed from: e */
        public InterfaceC5423d.a<? super Data> f141854e;

        /* renamed from: f */
        @Nullable
        public List<Throwable> f141855f;

        /* renamed from: g */
        public boolean f141856g;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
            this.f141856g = true;
            Iterator<InterfaceC5423d<Data>> it = this.f141850a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo17628a() {
            return this.f141850a.get(0).mo17628a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
            List<Throwable> list = this.f141855f;
            if (list != null) {
                this.f141851b.release(list);
            }
            this.f141855f = null;
            Iterator<InterfaceC5423d<Data>> it = this.f141850a.iterator();
            while (it.hasNext()) {
                it.next().mo17633b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super Data> aVar) {
            this.f141853d = priority;
            this.f141854e = aVar;
            this.f141855f = this.f141851b.acquire();
            this.f141850a.get(this.f141852c).mo17634c(priority, this);
            if (this.f141856g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
        /* renamed from: d */
        public void mo17640d(@Nullable Data data) {
            if (data != null) {
                this.f141854e.mo17640d(data);
            } else {
                m158821f();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
        /* renamed from: e */
        public void mo17641e(@NonNull Exception exc) {
            ((List) C3114l.m5082d(this.f141855f)).add(exc);
            m158821f();
        }

        /* renamed from: f */
        public final void m158821f() {
            if (this.f141856g) {
                return;
            }
            if (this.f141852c < this.f141850a.size() - 1) {
                this.f141852c++;
                mo17634c(this.f141853d, this.f141854e);
            } else {
                C3114l.m5082d(this.f141855f);
                this.f141854e.mo17641e(new GlideException("Fetch failed", new ArrayList(this.f141855f)));
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return this.f141850a.get(0).getDataSource();
        }

        public a(@NonNull List<InterfaceC5423d<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.f141851b = pool;
            C3114l.m5081c(list);
            this.f141850a = list;
            this.f141852c = 0;
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: a */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull Model model, int i11, int i12, @NonNull C37615e c37615e) {
        InterfaceC38890n.a<Data> aVarMo105579a;
        int size = this.f141848a.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC37612b interfaceC37612b = null;
        for (int i13 = 0; i13 < size; i13++) {
            InterfaceC38890n<Model, Data> interfaceC38890n = this.f141848a.get(i13);
            if (interfaceC38890n.mo105580b(model) && (aVarMo105579a = interfaceC38890n.mo105579a(model, i11, i12, c37615e)) != null) {
                interfaceC37612b = aVarMo105579a.f141841a;
                arrayList.add(aVarMo105579a.f141843c);
            }
        }
        if (arrayList.isEmpty() || interfaceC37612b == null) {
            return null;
        }
        return new InterfaceC38890n.a<>(interfaceC37612b, new a(arrayList, this.f141849b));
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: b */
    public boolean mo105580b(@NonNull Model model) {
        Iterator<InterfaceC38890n<Model, Data>> it = this.f141848a.iterator();
        while (it.hasNext()) {
            if (it.next().mo105580b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f141848a.toArray()) + '}';
    }

    public C38893q(@NonNull List<InterfaceC38890n<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.f141848a = list;
        this.f141849b = pool;
    }
}
