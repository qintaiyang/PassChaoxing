package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.InterfaceC5573e;
import java.util.List;
import java.util.Queue;
import p005a4.InterfaceC0070f;
import p058c4.C3116n;
import p1144z3.InterfaceC41862o;
import p1144z3.InterfaceC41863p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5411g<T> implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final int f15737a;

    /* renamed from: b */
    public final d f15738b;

    /* renamed from: c */
    public final ComponentCallbacks2C5415k f15739c;

    /* renamed from: d */
    public final a<T> f15740d;

    /* renamed from: e */
    public final b<T> f15741e;

    /* renamed from: f */
    public int f15742f;

    /* renamed from: g */
    public int f15743g;

    /* renamed from: i */
    public int f15745i;

    /* renamed from: h */
    public int f15744h = -1;

    /* renamed from: j */
    public boolean f15746j = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$a */
    public interface a<U> {
        @NonNull
        /* renamed from: a */
        List<U> m17496a(int i11);

        @Nullable
        /* renamed from: b */
        C5414j<?> m17497b(@NonNull U u11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$b */
    public interface b<T> {
        @Nullable
        /* renamed from: a */
        int[] mo5059a(@NonNull T t11, int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$c */
    public static final class c implements InterfaceC41863p<Object> {

        /* renamed from: a */
        public int f15747a;

        /* renamed from: b */
        public int f15748b;

        /* renamed from: c */
        @Nullable
        public InterfaceC5573e f15749c;

        @Override // p1144z3.InterfaceC41863p
        @Nullable
        /* renamed from: e */
        public InterfaceC5573e mo17498e() {
            return this.f15749c;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: g */
        public void mo17500g(@NonNull InterfaceC41862o interfaceC41862o) {
            interfaceC41862o.mo5111d(this.f15748b, this.f15747a);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: n */
        public void mo17503n(@Nullable InterfaceC5573e interfaceC5573e) {
            this.f15749c = interfaceC5573e;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5559m
        public void onDestroy() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5559m
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5559m
        public void onStop() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: f */
        public void mo17499f(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: h */
        public void mo17501h(@NonNull InterfaceC41862o interfaceC41862o) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: b */
        public void mo5112b(@NonNull Object obj, @Nullable InterfaceC0070f<? super Object> interfaceC0070f) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$d */
    public static final class d {

        /* renamed from: a */
        public final Queue<c> f15750a;

        /* renamed from: a */
        public c m17504a(int i11, int i12) {
            c cVarPoll = this.f15750a.poll();
            this.f15750a.offer(cVarPoll);
            cVarPoll.f15748b = i11;
            cVarPoll.f15747a = i12;
            return cVarPoll;
        }

        public d(int i11) {
            this.f15750a = C3116n.m5089f(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                this.f15750a.offer(new c());
            }
        }
    }

    /* renamed from: a */
    public final void m17491a() {
        for (int i11 = 0; i11 < this.f15738b.f15750a.size(); i11++) {
            this.f15739c.m17597y(this.f15738b.m17504a(0, 0));
        }
    }

    /* renamed from: b */
    public final void m17492b(int i11, int i12) {
        int iMin;
        int iMax;
        if (i11 < i12) {
            iMax = Math.max(this.f15742f, i11);
            iMin = i12;
        } else {
            iMin = Math.min(this.f15743g, i11);
            iMax = i12;
        }
        int iMin2 = Math.min(this.f15745i, iMin);
        int iMin3 = Math.min(this.f15745i, Math.max(0, iMax));
        if (i11 < i12) {
            for (int i13 = iMin3; i13 < iMin2; i13++) {
                m17494d(this.f15740d.m17496a(i13), i13, true);
            }
        } else {
            for (int i14 = iMin2 - 1; i14 >= iMin3; i14--) {
                m17494d(this.f15740d.m17496a(i14), i14, false);
            }
        }
        this.f15743g = iMin3;
        this.f15742f = iMin2;
    }

    /* renamed from: c */
    public final void m17493c(int i11, boolean z11) {
        if (this.f15746j != z11) {
            this.f15746j = z11;
            m17491a();
        }
        m17492b(i11, (z11 ? this.f15737a : -this.f15737a) + i11);
    }

    /* renamed from: e */
    public final void m17495e(@Nullable T t11, int i11, int i12) {
        int[] iArrMo5059a;
        C5414j<?> c5414jM17497b;
        if (t11 == null || (iArrMo5059a = this.f15741e.mo5059a(t11, i11, i12)) == null || (c5414jM17497b = this.f15740d.m17497b(t11)) == null) {
            return;
        }
        c5414jM17497b.m17544j1(this.f15738b.m17504a(iArrMo5059a[0], iArrMo5059a[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
        this.f15745i = i13;
        int i14 = this.f15744h;
        if (i11 > i14) {
            m17493c(i12 + i11, true);
        } else if (i11 < i14) {
            m17493c(i11, false);
        }
        this.f15744h = i11;
    }

    public C5411g(@NonNull ComponentCallbacks2C5415k componentCallbacks2C5415k, @NonNull a<T> aVar, @NonNull b<T> bVar, int i11) {
        this.f15739c = componentCallbacks2C5415k;
        this.f15740d = aVar;
        this.f15741e = bVar;
        this.f15737a = i11;
        this.f15738b = new d(i11 + 1);
    }

    /* renamed from: d */
    public final void m17494d(List<T> list, int i11, boolean z11) {
        int size = list.size();
        if (z11) {
            for (int i12 = 0; i12 < size; i12++) {
                m17495e(list.get(i12), i11, i12);
            }
            return;
        }
        for (int i13 = size - 1; i13 >= 0; i13--) {
            m17495e(list.get(i13), i11, i13);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i11) {
    }
}
