package com.bumptech.glide;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.C4884f;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.C4942i;
import com.bumptech.glide.load.engine.bitmap_recycle.C4922f;
import com.bumptech.glide.load.engine.bitmap_recycle.C4926j;
import com.bumptech.glide.load.engine.bitmap_recycle.C4928l;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.bumptech.glide.manager.C5026f;
import com.bumptech.glide.manager.C5038r;
import com.bumptech.glide.manager.InterfaceC5024d;
import com.bumptech.glide.request.C5050h;
import com.bumptech.glide.request.InterfaceC5049g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p028c4.C2669l;
import p295o3.C6322h;
import p295o3.C6323i;
import p295o3.C6326l;
import p295o3.InterfaceC6315a;
import p295o3.InterfaceC6324j;
import p391x3.AbstractC7745a;
import p391x3.InterfaceC7747c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4878d {

    /* renamed from: c */
    public C4942i f13927c;

    /* renamed from: d */
    public InterfaceC4921e f13928d;

    /* renamed from: e */
    public InterfaceC4918b f13929e;

    /* renamed from: f */
    public InterfaceC6324j f13930f;

    /* renamed from: g */
    public ExecutorServiceC4937a f13931g;

    /* renamed from: h */
    public ExecutorServiceC4937a f13932h;

    /* renamed from: i */
    public InterfaceC6315a.a f13933i;

    /* renamed from: j */
    public C6326l f13934j;

    /* renamed from: k */
    public InterfaceC5024d f13935k;

    /* renamed from: n */
    @Nullable
    public C5038r.b f13938n;

    /* renamed from: o */
    public ExecutorServiceC4937a f13939o;

    /* renamed from: p */
    public boolean f13940p;

    /* renamed from: q */
    @Nullable
    public List<InterfaceC5049g<Object>> f13941q;

    /* renamed from: a */
    public final Map<Class<?>, AbstractC4890l<?, ?>> f13925a = new ArrayMap();

    /* renamed from: b */
    public final C4884f.a f13926b = new C4884f.a();

    /* renamed from: l */
    public int f13936l = 4;

    /* renamed from: m */
    public ComponentCallbacks2C4877c.a f13937m = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$a */
    public class a implements ComponentCallbacks2C4877c.a {
        public a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C4877c.a
        @NonNull
        public C5050h build() {
            return new C5050h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$b */
    public class b implements ComponentCallbacks2C4877c.a {

        /* renamed from: a */
        public final /* synthetic */ C5050h f13943a;

        public b(C5050h c5050h) {
            this.f13943a = c5050h;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C4877c.a
        @NonNull
        public C5050h build() {
            C5050h c5050h = this.f13943a;
            return c5050h != null ? c5050h : new C5050h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$c */
    public static final class c implements C4884f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$d */
    public static final class d implements C4884f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$e */
    public static final class e implements C4884f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$g */
    public static final class g implements C4884f.b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$h */
    public static final class h implements C4884f.b {
    }

    @NonNull
    /* renamed from: o */
    public C4878d m14130o(int i9) {
        if (i9 < 2 || i9 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f13936l = i9;
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.d$f */
    public static final class f implements C4884f.b {

        /* renamed from: a */
        public final int f13945a;

        public f(int i9) {
            this.f13945a = i9;
        }
    }

    @NonNull
    /* renamed from: a */
    public C4878d m14116a(@NonNull InterfaceC5049g<Object> interfaceC5049g) {
        if (this.f13941q == null) {
            this.f13941q = new ArrayList();
        }
        this.f13941q.add(interfaceC5049g);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public ComponentCallbacks2C4877c m14117b(@NonNull Context context, List<InterfaceC7747c> list, AbstractC7745a abstractC7745a) {
        if (this.f13931g == null) {
            this.f13931g = ExecutorServiceC4937a.m14522j();
        }
        if (this.f13932h == null) {
            this.f13932h = ExecutorServiceC4937a.m14518f();
        }
        if (this.f13939o == null) {
            this.f13939o = ExecutorServiceC4937a.m14515c();
        }
        if (this.f13934j == null) {
            this.f13934j = new C6326l.a(context).m21099a();
        }
        if (this.f13935k == null) {
            this.f13935k = new C5026f();
        }
        if (this.f13928d == null) {
            int iM21096b = this.f13934j.m21096b();
            if (iM21096b > 0) {
                this.f13928d = new C4928l(iM21096b);
            } else {
                this.f13928d = new C4922f();
            }
        }
        if (this.f13929e == null) {
            this.f13929e = new C4926j(this.f13934j.m21095a());
        }
        if (this.f13930f == null) {
            this.f13930f = new C6323i(this.f13934j.m21097d());
        }
        if (this.f13933i == null) {
            this.f13933i = new C6322h(context);
        }
        if (this.f13927c == null) {
            this.f13927c = new C4942i(this.f13930f, this.f13933i, this.f13932h, this.f13931g, ExecutorServiceC4937a.m14525m(), this.f13939o, this.f13940p);
        }
        List<InterfaceC5049g<Object>> list2 = this.f13941q;
        if (list2 == null) {
            this.f13941q = Collections.EMPTY_LIST;
        } else {
            this.f13941q = Collections.unmodifiableList(list2);
        }
        C4884f c4884fM14219c = this.f13926b.m14219c();
        return new ComponentCallbacks2C4877c(context, this.f13927c, this.f13930f, this.f13928d, this.f13929e, new C5038r(this.f13938n, c4884fM14219c), this.f13935k, this.f13936l, this.f13937m, this.f13925a, this.f13941q, list, abstractC7745a, c4884fM14219c);
    }

    @NonNull
    /* renamed from: c */
    public C4878d m14118c(@Nullable ExecutorServiceC4937a executorServiceC4937a) {
        this.f13939o = executorServiceC4937a;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public C4878d m14119d(@Nullable InterfaceC4918b interfaceC4918b) {
        this.f13929e = interfaceC4918b;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public C4878d m14120e(@Nullable InterfaceC4921e interfaceC4921e) {
        this.f13928d = interfaceC4921e;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public C4878d m14121f(@Nullable InterfaceC5024d interfaceC5024d) {
        this.f13935k = interfaceC5024d;
        return this;
    }

    @NonNull
    /* renamed from: h */
    public C4878d m14123h(@Nullable C5050h c5050h) {
        return m14122g(new b(c5050h));
    }

    @NonNull
    /* renamed from: i */
    public <T> C4878d m14124i(@NonNull Class<T> cls, @Nullable AbstractC4890l<?, T> abstractC4890l) {
        this.f13925a.put(cls, abstractC4890l);
        return this;
    }

    @NonNull
    /* renamed from: j */
    public C4878d m14125j(@Nullable InterfaceC6315a.a aVar) {
        this.f13933i = aVar;
        return this;
    }

    @NonNull
    /* renamed from: k */
    public C4878d m14126k(@Nullable ExecutorServiceC4937a executorServiceC4937a) {
        this.f13932h = executorServiceC4937a;
        return this;
    }

    /* renamed from: l */
    public C4878d m14127l(C4942i c4942i) {
        this.f13927c = c4942i;
        return this;
    }

    /* renamed from: m */
    public C4878d m14128m(boolean z9) {
        this.f13926b.m14220d(new c(), z9 && Build.VERSION.SDK_INT >= 29);
        return this;
    }

    @NonNull
    /* renamed from: n */
    public C4878d m14129n(boolean z9) {
        this.f13940p = z9;
        return this;
    }

    /* renamed from: p */
    public C4878d m14131p(boolean z9) {
        this.f13926b.m14220d(new e(), z9);
        return this;
    }

    @NonNull
    /* renamed from: q */
    public C4878d m14132q(@Nullable InterfaceC6324j interfaceC6324j) {
        this.f13930f = interfaceC6324j;
        return this;
    }

    @NonNull
    /* renamed from: s */
    public C4878d m14134s(@Nullable C6326l c6326l) {
        this.f13934j = c6326l;
        return this;
    }

    /* renamed from: t */
    public void m14135t(@Nullable C5038r.b bVar) {
        this.f13938n = bVar;
    }

    @NonNull
    /* renamed from: v */
    public C4878d m14137v(@Nullable ExecutorServiceC4937a executorServiceC4937a) {
        this.f13931g = executorServiceC4937a;
        return this;
    }

    /* renamed from: w */
    public C4878d m14138w(boolean z9) {
        this.f13926b.m14220d(new g(), z9);
        return this;
    }

    @NonNull
    /* renamed from: g */
    public C4878d m14122g(@NonNull ComponentCallbacks2C4877c.a aVar) {
        this.f13937m = (ComponentCallbacks2C4877c.a) C2669l.m2151d(aVar);
        return this;
    }

    @NonNull
    /* renamed from: r */
    public C4878d m14133r(@NonNull C6326l.a aVar) {
        return m14134s(aVar.m21099a());
    }

    @Deprecated
    /* renamed from: u */
    public C4878d m14136u(@Nullable ExecutorServiceC4937a executorServiceC4937a) {
        return m14137v(executorServiceC4937a);
    }
}
