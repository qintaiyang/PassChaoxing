package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.NavigableMap;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4933q implements InterfaceC4929m {

    /* renamed from: d */
    public static final int f14207d = 8;

    /* renamed from: a */
    public final b f14208a = new b();

    /* renamed from: b */
    public final C4924h<a, Bitmap> f14209b = new C4924h<>();

    /* renamed from: c */
    public final NavigableMap<Integer, Integer> f14210c = new PrettyPrintTreeMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.q$a */
    public static final class a implements InterfaceC4930n {

        /* renamed from: a */
        public final b f14211a;

        /* renamed from: b */
        public int f14212b;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4930n
        /* renamed from: a */
        public void mo14435a() {
            this.f14211a.m14441c(this);
        }

        /* renamed from: b */
        public void m14508b(int i9) {
            this.f14212b = i9;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f14212b == ((a) obj).f14212b;
        }

        public int hashCode() {
            return this.f14212b;
        }

        public String toString() {
            return C4933q.m14505g(this.f14212b);
        }

        public a(b bVar) {
            this.f14211a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.q$b */
    public static class b extends AbstractC4920d<a> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC4920d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo14437a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m14510e(int i9) {
            a aVar = (a) super.m14440b();
            aVar.m14508b(i9);
            return aVar;
        }
    }

    /* renamed from: g */
    public static String m14505g(int i9) {
        return "[" + i9 + "]";
    }

    /* renamed from: e */
    public final void m14507e(Integer num) {
        Integer num2 = this.f14210c.get(num);
        if (num2.intValue() == 1) {
            this.f14210c.remove(num);
        } else {
            this.f14210c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmapM14457f = this.f14209b.m14457f();
        if (bitmapM14457f != null) {
            m14507e(Integer.valueOf(C2671n.m2160h(bitmapM14457f)));
        }
        return bitmapM14457f;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f14209b + "\n  SortedSizes" + this.f14210c;
    }

    /* renamed from: h */
    private static String m14506h(Bitmap bitmap) {
        return m14505g(C2671n.m2160h(bitmap));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: a */
    public String mo14430a(int i9, int i10, Bitmap.Config config) {
        return m14505g(C2671n.m2159g(i9, i10, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: b */
    public int mo14431b(Bitmap bitmap) {
        return C2671n.m2160h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: c */
    public String mo14432c(Bitmap bitmap) {
        return m14506h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: d */
    public void mo14433d(Bitmap bitmap) {
        a aVarM14510e = this.f14208a.m14510e(C2671n.m2160h(bitmap));
        this.f14209b.m14456d(aVarM14510e, bitmap);
        Integer num = this.f14210c.get(Integer.valueOf(aVarM14510e.f14212b));
        NavigableMap<Integer, Integer> navigableMap = this.f14210c;
        Integer numValueOf = Integer.valueOf(aVarM14510e.f14212b);
        int iIntValue = 1;
        if (num != null) {
            iIntValue = 1 + num.intValue();
        }
        navigableMap.put(numValueOf, Integer.valueOf(iIntValue));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    @Nullable
    /* renamed from: f */
    public Bitmap mo14434f(int i9, int i10, Bitmap.Config config) {
        int iM2159g = C2671n.m2159g(i9, i10, config);
        a aVarM14510e = this.f14208a.m14510e(iM2159g);
        Integer numCeilingKey = this.f14210c.ceilingKey(Integer.valueOf(iM2159g));
        if (numCeilingKey != null && numCeilingKey.intValue() != iM2159g && numCeilingKey.intValue() <= iM2159g * 8) {
            this.f14208a.m14441c(aVarM14510e);
            aVarM14510e = this.f14208a.m14510e(numCeilingKey.intValue());
        }
        Bitmap bitmapM14453a = this.f14209b.m14453a(aVarM14510e);
        if (bitmapM14453a != null) {
            bitmapM14453a.reconfigure(i9, i10, config);
            m14507e(numCeilingKey);
        }
        return bitmapM14453a;
    }
}
