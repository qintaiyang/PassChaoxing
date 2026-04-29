package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.C4942i;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.request.C5050h;
import com.bumptech.glide.request.InterfaceC5049g;
import java.util.List;
import java.util.Map;
import p028c4.C2664g;
import p411z3.AbstractC7904r;
import p411z3.C7897k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4883e extends ContextWrapper {

    /* renamed from: k */
    @VisibleForTesting
    public static final AbstractC4890l<?, ?> f13997k = new C4876b();

    /* renamed from: a */
    public final InterfaceC4918b f13998a;

    /* renamed from: b */
    public final C2664g.b<Registry> f13999b;

    /* renamed from: c */
    public final C7897k f14000c;

    /* renamed from: d */
    public final ComponentCallbacks2C4877c.a f14001d;

    /* renamed from: e */
    public final List<InterfaceC5049g<Object>> f14002e;

    /* renamed from: f */
    public final Map<Class<?>, AbstractC4890l<?, ?>> f14003f;

    /* renamed from: g */
    public final C4942i f14004g;

    /* renamed from: h */
    public final C4884f f14005h;

    /* renamed from: i */
    public final int f14006i;

    /* renamed from: j */
    @Nullable
    @GuardedBy("this")
    public C5050h f14007j;

    /* renamed from: d */
    public synchronized C5050h m14209d() {
        try {
            if (this.f14007j == null) {
                this.f14007j = this.f14001d.build().m15045l0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f14007j;
    }

    @NonNull
    /* renamed from: a */
    public <X> AbstractC7904r<ImageView, X> m14206a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f14000c.m26087a(imageView, cls);
    }

    @NonNull
    /* renamed from: b */
    public InterfaceC4918b m14207b() {
        return this.f13998a;
    }

    /* renamed from: c */
    public List<InterfaceC5049g<Object>> m14208c() {
        return this.f14002e;
    }

    @NonNull
    /* renamed from: e */
    public <T> AbstractC4890l<?, T> m14210e(@NonNull Class<T> cls) {
        AbstractC4890l<?, T> abstractC4890l = (AbstractC4890l) this.f14003f.get(cls);
        if (abstractC4890l == null) {
            for (Map.Entry<Class<?>, AbstractC4890l<?, ?>> entry : this.f14003f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC4890l = (AbstractC4890l) entry.getValue();
                }
            }
        }
        return abstractC4890l == null ? (AbstractC4890l<?, T>) f13997k : abstractC4890l;
    }

    @NonNull
    /* renamed from: f */
    public C4942i m14211f() {
        return this.f14004g;
    }

    /* renamed from: g */
    public C4884f m14212g() {
        return this.f14005h;
    }

    /* renamed from: h */
    public int m14213h() {
        return this.f14006i;
    }

    @NonNull
    /* renamed from: i */
    public Registry m14214i() {
        return this.f13999b.get();
    }

    public C4883e(@NonNull Context context, @NonNull InterfaceC4918b interfaceC4918b, @NonNull C2664g.b<Registry> bVar, @NonNull C7897k c7897k, @NonNull ComponentCallbacks2C4877c.a aVar, @NonNull Map<Class<?>, AbstractC4890l<?, ?>> map, @NonNull List<InterfaceC5049g<Object>> list, @NonNull C4942i c4942i, @NonNull C4884f c4884f, int i9) {
        super(context.getApplicationContext());
        this.f13998a = interfaceC4918b;
        this.f14000c = c7897k;
        this.f14001d = aVar;
        this.f14002e = list;
        this.f14003f = map;
        this.f14004g = c4942i;
        this.f14005h = c4884f;
        this.f14006i = i9;
        this.f13999b = C2664g.m2129a(bVar);
    }
}
