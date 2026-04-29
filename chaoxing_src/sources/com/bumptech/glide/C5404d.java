package com.bumptech.glide;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.C5410f;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.C5468i;
import com.bumptech.glide.load.engine.bitmap_recycle.C5448f;
import com.bumptech.glide.load.engine.bitmap_recycle.C5452j;
import com.bumptech.glide.load.engine.bitmap_recycle.C5454l;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.bumptech.glide.manager.C5552f;
import com.bumptech.glide.manager.C5564r;
import com.bumptech.glide.manager.InterfaceC5550d;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p058c4.C3114l;
import p1072x3.AbstractC41286a;
import p1072x3.InterfaceC41288c;
import p800o3.C38079h;
import p800o3.C38080i;
import p800o3.C38083l;
import p800o3.InterfaceC38072a;
import p800o3.InterfaceC38081j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5404d {

    /* renamed from: c */
    public C5468i f15654c;

    /* renamed from: d */
    public InterfaceC5447e f15655d;

    /* renamed from: e */
    public InterfaceC5444b f15656e;

    /* renamed from: f */
    public InterfaceC38081j f15657f;

    /* renamed from: g */
    public ExecutorServiceC5463a f15658g;

    /* renamed from: h */
    public ExecutorServiceC5463a f15659h;

    /* renamed from: i */
    public InterfaceC38072a.a f15660i;

    /* renamed from: j */
    public C38083l f15661j;

    /* renamed from: k */
    public InterfaceC5550d f15662k;

    /* renamed from: n */
    @Nullable
    public C5564r.b f15665n;

    /* renamed from: o */
    public ExecutorServiceC5463a f15666o;

    /* renamed from: p */
    public boolean f15667p;

    /* renamed from: q */
    @Nullable
    public List<InterfaceC5575g<Object>> f15668q;

    /* renamed from: a */
    public final Map<Class<?>, AbstractC5416l<?, ?>> f15652a = new ArrayMap();

    /* renamed from: b */
    public final C5410f.a f15653b = new C5410f.a();

    /* renamed from: l */
    public int f15663l = 4;

    /* renamed from: m */
    public ComponentCallbacks2C5403c.a f15664m = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$a */
    public class a implements ComponentCallbacks2C5403c.a {
        public a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C5403c.a
        @NonNull
        public C5576h build() {
            return new C5576h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$b */
    public class b implements ComponentCallbacks2C5403c.a {

        /* renamed from: a */
        public final /* synthetic */ C5576h f15670a;

        public b(C5576h c5576h) {
            this.f15670a = c5576h;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C5403c.a
        @NonNull
        public C5576h build() {
            C5576h c5576h = this.f15670a;
            return c5576h != null ? c5576h : new C5576h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$c */
    public static final class c implements C5410f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$d */
    public static final class d implements C5410f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$e */
    public static final class e implements C5410f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$g */
    public static final class g implements C5410f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$h */
    public static final class h implements C5410f.b {
    }

    @NonNull
    /* renamed from: o */
    public C5404d m17400o(int i11) {
        if (i11 < 2 || i11 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f15663l = i11;
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$f */
    public static final class f implements C5410f.b {

        /* renamed from: a */
        public final int f15672a;

        public f(int i11) {
            this.f15672a = i11;
        }
    }

    @NonNull
    /* renamed from: a */
    public C5404d m17386a(@NonNull InterfaceC5575g<Object> interfaceC5575g) {
        if (this.f15668q == null) {
            this.f15668q = new ArrayList();
        }
        this.f15668q.add(interfaceC5575g);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public ComponentCallbacks2C5403c m17387b(@NonNull Context context, List<InterfaceC41288c> list, AbstractC41286a abstractC41286a) {
        if (this.f15658g == null) {
            this.f15658g = ExecutorServiceC5463a.m17792j();
        }
        if (this.f15659h == null) {
            this.f15659h = ExecutorServiceC5463a.m17788f();
        }
        if (this.f15666o == null) {
            this.f15666o = ExecutorServiceC5463a.m17785c();
        }
        if (this.f15661j == null) {
            this.f15661j = new C38083l.a(context).m156802a();
        }
        if (this.f15662k == null) {
            this.f15662k = new C5552f();
        }
        if (this.f15655d == null) {
            int iM156799b = this.f15661j.m156799b();
            if (iM156799b > 0) {
                this.f15655d = new C5454l(iM156799b);
            } else {
                this.f15655d = new C5448f();
            }
        }
        if (this.f15656e == null) {
            this.f15656e = new C5452j(this.f15661j.m156798a());
        }
        if (this.f15657f == null) {
            this.f15657f = new C38080i(this.f15661j.m156800d());
        }
        if (this.f15660i == null) {
            this.f15660i = new C38079h(context);
        }
        if (this.f15654c == null) {
            this.f15654c = new C5468i(this.f15657f, this.f15660i, this.f15659h, this.f15658g, ExecutorServiceC5463a.m17795m(), this.f15666o, this.f15667p);
        }
        List<InterfaceC5575g<Object>> list2 = this.f15668q;
        if (list2 == null) {
            this.f15668q = Collections.EMPTY_LIST;
        } else {
            this.f15668q = Collections.unmodifiableList(list2);
        }
        C5410f c5410fM17489c = this.f15653b.m17489c();
        return new ComponentCallbacks2C5403c(context, this.f15654c, this.f15657f, this.f15655d, this.f15656e, new C5564r(this.f15665n, c5410fM17489c), this.f15662k, this.f15663l, this.f15664m, this.f15652a, this.f15668q, list, abstractC41286a, c5410fM17489c);
    }

    @NonNull
    /* renamed from: c */
    public C5404d m17388c(@Nullable ExecutorServiceC5463a executorServiceC5463a) {
        this.f15666o = executorServiceC5463a;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public C5404d m17389d(@Nullable InterfaceC5444b interfaceC5444b) {
        this.f15656e = interfaceC5444b;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public C5404d m17390e(@Nullable InterfaceC5447e interfaceC5447e) {
        this.f15655d = interfaceC5447e;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public C5404d m17391f(@Nullable InterfaceC5550d interfaceC5550d) {
        this.f15662k = interfaceC5550d;
        return this;
    }

    @NonNull
    /* renamed from: h */
    public C5404d m17393h(@Nullable C5576h c5576h) {
        return m17392g(new b(c5576h));
    }

    @NonNull
    /* renamed from: i */
    public <T> C5404d m17394i(@NonNull Class<T> cls, @Nullable AbstractC5416l<?, T> abstractC5416l) {
        this.f15652a.put(cls, abstractC5416l);
        return this;
    }

    @NonNull
    /* renamed from: j */
    public C5404d m17395j(@Nullable InterfaceC38072a.a aVar) {
        this.f15660i = aVar;
        return this;
    }

    @NonNull
    /* renamed from: k */
    public C5404d m17396k(@Nullable ExecutorServiceC5463a executorServiceC5463a) {
        this.f15659h = executorServiceC5463a;
        return this;
    }

    /* renamed from: l */
    public C5404d m17397l(C5468i c5468i) {
        this.f15654c = c5468i;
        return this;
    }

    /* renamed from: m */
    public C5404d m17398m(boolean z11) {
        this.f15653b.m17490d(new c(), z11 && Build.VERSION.SDK_INT >= 29);
        return this;
    }

    @NonNull
    /* renamed from: n */
    public C5404d m17399n(boolean z11) {
        this.f15667p = z11;
        return this;
    }

    /* renamed from: p */
    public C5404d m17401p(boolean z11) {
        this.f15653b.m17490d(new e(), z11);
        return this;
    }

    @NonNull
    /* renamed from: q */
    public C5404d m17402q(@Nullable InterfaceC38081j interfaceC38081j) {
        this.f15657f = interfaceC38081j;
        return this;
    }

    @NonNull
    /* renamed from: s */
    public C5404d m17404s(@Nullable C38083l c38083l) {
        this.f15661j = c38083l;
        return this;
    }

    /* renamed from: t */
    public void m17405t(@Nullable C5564r.b bVar) {
        this.f15665n = bVar;
    }

    @NonNull
    /* renamed from: v */
    public C5404d m17407v(@Nullable ExecutorServiceC5463a executorServiceC5463a) {
        this.f15658g = executorServiceC5463a;
        return this;
    }

    /* renamed from: w */
    public C5404d m17408w(boolean z11) {
        this.f15653b.m17490d(new g(), z11);
        return this;
    }

    @NonNull
    /* renamed from: g */
    public C5404d m17392g(@NonNull ComponentCallbacks2C5403c.a aVar) {
        this.f15664m = (ComponentCallbacks2C5403c.a) C3114l.m5082d(aVar);
        return this;
    }

    @NonNull
    /* renamed from: r */
    public C5404d m17403r(@NonNull C38083l.a aVar) {
        return m17404s(aVar.m156802a());
    }

    @Deprecated
    /* renamed from: u */
    public C5404d m17406u(@Nullable ExecutorServiceC5463a executorServiceC5463a) {
        return m17407v(executorServiceC5463a);
    }
}
