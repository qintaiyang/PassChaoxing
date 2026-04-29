package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5458p implements InterfaceC5455m {

    /* renamed from: d */
    public static final int f15921d = 8;

    /* renamed from: e */
    public static final Bitmap.Config[] f15922e;

    /* renamed from: f */
    public static final Bitmap.Config[] f15923f;

    /* renamed from: g */
    public static final Bitmap.Config[] f15924g;

    /* renamed from: h */
    public static final Bitmap.Config[] f15925h;

    /* renamed from: i */
    public static final Bitmap.Config[] f15926i;

    /* renamed from: a */
    public final c f15927a = new c();

    /* renamed from: b */
    public final C5450h<b, Bitmap> f15928b = new C5450h<>();

    /* renamed from: c */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f15929c = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p$b */
    public static final class b implements InterfaceC5456n {

        /* renamed from: a */
        public final c f15931a;

        /* renamed from: b */
        public int f15932b;

        /* renamed from: c */
        public Bitmap.Config f15933c;

        public b(c cVar) {
            this.f15931a = cVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5456n
        /* renamed from: a */
        public void mo17705a() {
            this.f15931a.m17711c(this);
        }

        /* renamed from: b */
        public void m17772b(int i11, Bitmap.Config config) {
            this.f15932b = i11;
            this.f15933c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f15932b == bVar.f15932b && C3116n.m5087d(this.f15933c, bVar.f15933c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = this.f15932b * 31;
            Bitmap.Config config = this.f15933c;
            return i11 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C5458p.m17767h(this.f15932b, this.f15933c);
        }

        @VisibleForTesting
        public b(c cVar, int i11, Bitmap.Config config) {
            this(cVar);
            m17772b(i11, config);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p$c */
    public static class c extends AbstractC5446d<b> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC5446d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo17707a() {
            return new b(this);
        }

        /* renamed from: e */
        public b m17774e(int i11, Bitmap.Config config) {
            b bVarM17710b = m17710b();
            bVarM17710b.m17772b(i11, config);
            return bVarM17710b;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f15922e = configArr;
        f15923f = configArr;
        f15924g = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f15925h = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f15926i = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15930a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f15930a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15930a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15930a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15930a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: h */
    public static String m17767h(int i11, Bitmap.Config config) {
        return "[" + i11 + "](" + config + ")";
    }

    /* renamed from: i */
    public static Bitmap.Config[] m17768i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f15923f;
        }
        int i11 = a.f15930a[config.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new Bitmap.Config[]{config} : f15926i : f15925h : f15924g : f15922e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b m17770g(int i11, Bitmap.Config config) {
        b bVarM17774e = this.f15927a.m17774e(i11, config);
        Bitmap.Config[] configArrM17768i = m17768i(config);
        int length = configArrM17768i.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                break;
            }
            Bitmap.Config config2 = configArrM17768i[i12];
            Integer numCeilingKey = m17771j(config2).ceilingKey(Integer.valueOf(i11));
            if (numCeilingKey == null || numCeilingKey.intValue() > i11 * 8) {
                i12++;
            } else if (numCeilingKey.intValue() != i11 || (config2 != null ? !config2.equals(config) : config != null)) {
                this.f15927a.m17711c(bVarM17774e);
                return this.f15927a.m17774e(numCeilingKey.intValue(), config2);
            }
        }
    }

    /* renamed from: j */
    public final NavigableMap<Integer, Integer> m17771j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f15929c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f15929c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmapM17727f = this.f15928b.m17727f();
        if (bitmapM17727f != null) {
            m17769e(Integer.valueOf(C3116n.m5091h(bitmapM17727f)), bitmapM17727f);
        }
        return bitmapM17727f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f15928b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f15929c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f15929c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: a */
    public String mo17700a(int i11, int i12, Bitmap.Config config) {
        return m17767h(C3116n.m5090g(i11, i12, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: b */
    public int mo17701b(Bitmap bitmap) {
        return C3116n.m5091h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: c */
    public String mo17702c(Bitmap bitmap) {
        return m17767h(C3116n.m5091h(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: d */
    public void mo17703d(Bitmap bitmap) {
        b bVarM17774e = this.f15927a.m17774e(C3116n.m5091h(bitmap), bitmap.getConfig());
        this.f15928b.m17726d(bVarM17774e, bitmap);
        NavigableMap<Integer, Integer> navigableMapM17771j = m17771j(bitmap.getConfig());
        Integer num = navigableMapM17771j.get(Integer.valueOf(bVarM17774e.f15932b));
        Integer numValueOf = Integer.valueOf(bVarM17774e.f15932b);
        int iIntValue = 1;
        if (num != null) {
            iIntValue = 1 + num.intValue();
        }
        navigableMapM17771j.put(numValueOf, Integer.valueOf(iIntValue));
    }

    /* renamed from: e */
    public final void m17769e(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapM17771j = m17771j(bitmap.getConfig());
        Integer num2 = navigableMapM17771j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM17771j.remove(num);
                return;
            } else {
                navigableMapM17771j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo17702c(bitmap) + ", this: " + this);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    @Nullable
    /* renamed from: f */
    public Bitmap mo17704f(int i11, int i12, Bitmap.Config config) {
        b bVarM17770g = m17770g(C3116n.m5090g(i11, i12, config), config);
        Bitmap bitmapM17723a = this.f15928b.m17723a(bVarM17770g);
        if (bitmapM17723a != null) {
            m17769e(Integer.valueOf(bVarM17770g.f15932b), bitmapM17723a);
            bitmapM17723a.reconfigure(i11, i12, config);
        }
        return bitmapM17723a;
    }
}
