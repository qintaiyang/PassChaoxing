package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.InterfaceC5047e;
import java.util.List;
import java.util.Queue;
import p028c4.C2671n;
import p411z3.InterfaceC7901o;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4885g<T> implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final int f14010a;

    /* renamed from: b */
    public final d f14011b;

    /* renamed from: c */
    public final ComponentCallbacks2C4889k f14012c;

    /* renamed from: d */
    public final a<T> f14013d;

    /* renamed from: e */
    public final b<T> f14014e;

    /* renamed from: f */
    public int f14015f;

    /* renamed from: g */
    public int f14016g;

    /* renamed from: i */
    public int f14018i;

    /* renamed from: h */
    public int f14017h = -1;

    /* renamed from: j */
    public boolean f14019j = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$a */
    public interface a<U> {
        @NonNull
        /* renamed from: a */
        List<U> m14226a(int i9);

        @Nullable
        /* renamed from: b */
        C4888j<?> m14227b(@NonNull U u9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$b */
    public interface b<T> {
        @Nullable
        /* renamed from: a */
        int[] mo2128a(@NonNull T t9, int i9, int i10);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$c */
    public static final class c implements InterfaceC7902p<Object> {

        /* renamed from: a */
        public int f14020a;

        /* renamed from: b */
        public int f14021b;

        /* renamed from: c */
        @Nullable
        public InterfaceC5047e f14022c;

        @Override // p411z3.InterfaceC7902p
        @Nullable
        /* renamed from: e */
        public InterfaceC5047e mo14228e() {
            return this.f14022c;
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: g */
        public void mo14230g(@NonNull InterfaceC7901o interfaceC7901o) {
            interfaceC7901o.mo2180d(this.f14021b, this.f14020a);
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: n */
        public void mo14233n(@Nullable InterfaceC5047e interfaceC5047e) {
            this.f14022c = interfaceC5047e;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5033m
        public void onDestroy() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5033m
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5033m
        public void onStop() {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: f */
        public void mo14229f(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: h */
        public void mo14231h(@NonNull InterfaceC7901o interfaceC7901o) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: i */
        public void mo14232i(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: o */
        public void mo2183o(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: b */
        public void mo2181b(@NonNull Object obj, @Nullable a4.f<? super Object> fVar) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.g$d */
    public static final class d {

        /* renamed from: a */
        public final Queue<c> f14023a;

        /* renamed from: a */
        public c m14234a(int i9, int i10) {
            c cVarPoll = this.f14023a.poll();
            this.f14023a.offer(cVarPoll);
            cVarPoll.f14021b = i9;
            cVarPoll.f14020a = i10;
            return cVarPoll;
        }

        public d(int i9) {
            this.f14023a = C2671n.m2158f(i9);
            for (int i10 = 0; i10 < i9; i10++) {
                this.f14023a.offer(new c());
            }
        }
    }

    /* renamed from: a */
    public final void m14221a() {
        for (int i9 = 0; i9 < this.f14011b.f14023a.size(); i9++) {
            this.f14012c.m14327y(this.f14011b.m14234a(0, 0));
        }
    }

    /* renamed from: b */
    public final void m14222b(int i9, int i10) {
        int iMin;
        int iMax;
        if (i9 < i10) {
            iMax = Math.max(this.f14015f, i9);
            iMin = i10;
        } else {
            iMin = Math.min(this.f14016g, i9);
            iMax = i10;
        }
        int iMin2 = Math.min(this.f14018i, iMin);
        int iMin3 = Math.min(this.f14018i, Math.max(0, iMax));
        if (i9 < i10) {
            for (int i11 = iMin3; i11 < iMin2; i11++) {
                m14224d(this.f14013d.m14226a(i11), i11, true);
            }
        } else {
            for (int i12 = iMin2 - 1; i12 >= iMin3; i12--) {
                m14224d(this.f14013d.m14226a(i12), i12, false);
            }
        }
        this.f14016g = iMin3;
        this.f14015f = iMin2;
    }

    /* renamed from: c */
    public final void m14223c(int i9, boolean z9) {
        if (this.f14019j != z9) {
            this.f14019j = z9;
            m14221a();
        }
        m14222b(i9, (z9 ? this.f14010a : -this.f14010a) + i9);
    }

    /* renamed from: e */
    public final void m14225e(@Nullable T t9, int i9, int i10) {
        int[] iArrMo2128a;
        C4888j<?> c4888jM14227b;
        if (t9 == null || (iArrMo2128a = this.f14014e.mo2128a(t9, i9, i10)) == null || (c4888jM14227b = this.f14013d.m14227b(t9)) == null) {
            return;
        }
        c4888jM14227b.m14274j1(this.f14011b.m14234a(iArrMo2128a[0], iArrMo2128a[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i9, int i10, int i11) {
        this.f14018i = i11;
        int i12 = this.f14017h;
        if (i9 > i12) {
            m14223c(i10 + i9, true);
        } else if (i9 < i12) {
            m14223c(i9, false);
        }
        this.f14017h = i9;
    }

    public C4885g(@NonNull ComponentCallbacks2C4889k componentCallbacks2C4889k, @NonNull a<T> aVar, @NonNull b<T> bVar, int i9) {
        this.f14012c = componentCallbacks2C4889k;
        this.f14013d = aVar;
        this.f14014e = bVar;
        this.f14010a = i9;
        this.f14011b = new d(i9 + 1);
    }

    /* renamed from: d */
    public final void m14224d(List<T> list, int i9, boolean z9) {
        int size = list.size();
        if (z9) {
            for (int i10 = 0; i10 < size; i10++) {
                m14225e(list.get(i10), i9, i10);
            }
            return;
        }
        for (int i11 = size - 1; i11 >= 0; i11--) {
            m14225e(list.get(i11), i9, i11);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i9) {
    }
}
