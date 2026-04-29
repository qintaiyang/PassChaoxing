package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.NavigableMap;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5459q implements InterfaceC5455m {

    /* renamed from: d */
    public static final int f15934d = 8;

    /* renamed from: a */
    public final b f15935a = new b();

    /* renamed from: b */
    public final C5450h<a, Bitmap> f15936b = new C5450h<>();

    /* renamed from: c */
    public final NavigableMap<Integer, Integer> f15937c = new PrettyPrintTreeMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.q$a */
    public static final class a implements InterfaceC5456n {

        /* renamed from: a */
        public final b f15938a;

        /* renamed from: b */
        public int f15939b;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5456n
        /* renamed from: a */
        public void mo17705a() {
            this.f15938a.m17711c(this);
        }

        /* renamed from: b */
        public void m17778b(int i11) {
            this.f15939b = i11;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f15939b == ((a) obj).f15939b;
        }

        public int hashCode() {
            return this.f15939b;
        }

        public String toString() {
            return C5459q.m17775g(this.f15939b);
        }

        public a(b bVar) {
            this.f15938a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.q$b */
    public static class b extends AbstractC5446d<a> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC5446d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo17707a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m17780e(int i11) {
            a aVar = (a) super.m17710b();
            aVar.m17778b(i11);
            return aVar;
        }
    }

    /* renamed from: g */
    public static String m17775g(int i11) {
        return "[" + i11 + "]";
    }

    /* renamed from: e */
    public final void m17777e(Integer num) {
        Integer num2 = this.f15937c.get(num);
        if (num2.intValue() == 1) {
            this.f15937c.remove(num);
        } else {
            this.f15937c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmapM17727f = this.f15936b.m17727f();
        if (bitmapM17727f != null) {
            m17777e(Integer.valueOf(C3116n.m5091h(bitmapM17727f)));
        }
        return bitmapM17727f;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f15936b + "\n  SortedSizes" + this.f15937c;
    }

    /* renamed from: h */
    private static String m17776h(Bitmap bitmap) {
        return m17775g(C3116n.m5091h(bitmap));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: a */
    public String mo17700a(int i11, int i12, Bitmap.Config config) {
        return m17775g(C3116n.m5090g(i11, i12, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: b */
    public int mo17701b(Bitmap bitmap) {
        return C3116n.m5091h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: c */
    public String mo17702c(Bitmap bitmap) {
        return m17776h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: d */
    public void mo17703d(Bitmap bitmap) {
        a aVarM17780e = this.f15935a.m17780e(C3116n.m5091h(bitmap));
        this.f15936b.m17726d(aVarM17780e, bitmap);
        Integer num = this.f15937c.get(Integer.valueOf(aVarM17780e.f15939b));
        NavigableMap<Integer, Integer> navigableMap = this.f15937c;
        Integer numValueOf = Integer.valueOf(aVarM17780e.f15939b);
        int iIntValue = 1;
        if (num != null) {
            iIntValue = 1 + num.intValue();
        }
        navigableMap.put(numValueOf, Integer.valueOf(iIntValue));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    @Nullable
    /* renamed from: f */
    public Bitmap mo17704f(int i11, int i12, Bitmap.Config config) {
        int iM5090g = C3116n.m5090g(i11, i12, config);
        a aVarM17780e = this.f15935a.m17780e(iM5090g);
        Integer numCeilingKey = this.f15937c.ceilingKey(Integer.valueOf(iM5090g));
        if (numCeilingKey != null && numCeilingKey.intValue() != iM5090g && numCeilingKey.intValue() <= iM5090g * 8) {
            this.f15935a.m17711c(aVarM17780e);
            aVarM17780e = this.f15935a.m17780e(numCeilingKey.intValue());
        }
        Bitmap bitmapM17723a = this.f15936b.m17723a(aVarM17780e);
        if (bitmapM17723a != null) {
            bitmapM17723a.reconfigure(i11, i12, config);
            m17777e(numCeilingKey);
        }
        return bitmapM17723a;
    }
}
