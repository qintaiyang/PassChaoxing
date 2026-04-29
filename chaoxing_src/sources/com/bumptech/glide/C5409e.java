package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.C5468i;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import java.util.List;
import java.util.Map;
import p058c4.C3109g;
import p1144z3.AbstractC41865r;
import p1144z3.C41858k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5409e extends ContextWrapper {

    /* renamed from: k */
    @VisibleForTesting
    public static final AbstractC5416l<?, ?> f15724k = new C5402b();

    /* renamed from: a */
    public final InterfaceC5444b f15725a;

    /* renamed from: b */
    public final C3109g.b<Registry> f15726b;

    /* renamed from: c */
    public final C41858k f15727c;

    /* renamed from: d */
    public final ComponentCallbacks2C5403c.a f15728d;

    /* renamed from: e */
    public final List<InterfaceC5575g<Object>> f15729e;

    /* renamed from: f */
    public final Map<Class<?>, AbstractC5416l<?, ?>> f15730f;

    /* renamed from: g */
    public final C5468i f15731g;

    /* renamed from: h */
    public final C5410f f15732h;

    /* renamed from: i */
    public final int f15733i;

    /* renamed from: j */
    @Nullable
    @GuardedBy("this")
    public C5576h f15734j;

    /* renamed from: d */
    public synchronized C5576h m17479d() {
        try {
            if (this.f15734j == null) {
                this.f15734j = this.f15728d.build().mo18315l0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f15734j;
    }

    @NonNull
    /* renamed from: a */
    public <X> AbstractC41865r<ImageView, X> m17476a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f15727c.m169271a(imageView, cls);
    }

    @NonNull
    /* renamed from: b */
    public InterfaceC5444b m17477b() {
        return this.f15725a;
    }

    /* renamed from: c */
    public List<InterfaceC5575g<Object>> m17478c() {
        return this.f15729e;
    }

    @NonNull
    /* renamed from: e */
    public <T> AbstractC5416l<?, T> m17480e(@NonNull Class<T> cls) {
        AbstractC5416l<?, T> abstractC5416l = (AbstractC5416l) this.f15730f.get(cls);
        if (abstractC5416l == null) {
            for (Map.Entry<Class<?>, AbstractC5416l<?, ?>> entry : this.f15730f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC5416l = (AbstractC5416l) entry.getValue();
                }
            }
        }
        return abstractC5416l == null ? (AbstractC5416l<?, T>) f15724k : abstractC5416l;
    }

    @NonNull
    /* renamed from: f */
    public C5468i m17481f() {
        return this.f15731g;
    }

    /* renamed from: g */
    public C5410f m17482g() {
        return this.f15732h;
    }

    /* renamed from: h */
    public int m17483h() {
        return this.f15733i;
    }

    @NonNull
    /* renamed from: i */
    public Registry m17484i() {
        return this.f15726b.get();
    }

    public C5409e(@NonNull Context context, @NonNull InterfaceC5444b interfaceC5444b, @NonNull C3109g.b<Registry> bVar, @NonNull C41858k c41858k, @NonNull ComponentCallbacks2C5403c.a aVar, @NonNull Map<Class<?>, AbstractC5416l<?, ?>> map, @NonNull List<InterfaceC5575g<Object>> list, @NonNull C5468i c5468i, @NonNull C5410f c5410f, int i11) {
        super(context.getApplicationContext());
        this.f15725a = interfaceC5444b;
        this.f15727c = c41858k;
        this.f15728d = aVar;
        this.f15729e = list;
        this.f15730f = map;
        this.f15731g = c5468i;
        this.f15732h = c5410f;
        this.f15733i = i11;
        this.f15726b = C3109g.m5060a(bVar);
    }
}
