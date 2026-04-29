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
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4932p implements InterfaceC4929m {

    /* renamed from: d */
    public static final int f14194d = 8;

    /* renamed from: e */
    public static final Bitmap.Config[] f14195e;

    /* renamed from: f */
    public static final Bitmap.Config[] f14196f;

    /* renamed from: g */
    public static final Bitmap.Config[] f14197g;

    /* renamed from: h */
    public static final Bitmap.Config[] f14198h;

    /* renamed from: i */
    public static final Bitmap.Config[] f14199i;

    /* renamed from: a */
    public final c f14200a = new c();

    /* renamed from: b */
    public final C4924h<b, Bitmap> f14201b = new C4924h<>();

    /* renamed from: c */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f14202c = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p$b */
    public static final class b implements InterfaceC4930n {

        /* renamed from: a */
        public final c f14204a;

        /* renamed from: b */
        public int f14205b;

        /* renamed from: c */
        public Bitmap.Config f14206c;

        public b(c cVar) {
            this.f14204a = cVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4930n
        /* renamed from: a */
        public void mo14435a() {
            this.f14204a.m14441c(this);
        }

        /* renamed from: b */
        public void m14502b(int i9, Bitmap.Config config) {
            this.f14205b = i9;
            this.f14206c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f14205b == bVar.f14205b && C2671n.m2156d(this.f14206c, bVar.f14206c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i9 = this.f14205b * 31;
            Bitmap.Config config = this.f14206c;
            return i9 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C4932p.m14497h(this.f14205b, this.f14206c);
        }

        @VisibleForTesting
        public b(c cVar, int i9, Bitmap.Config config) {
            this(cVar);
            m14502b(i9, config);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p$c */
    public static class c extends AbstractC4920d<b> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC4920d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo14437a() {
            return new b(this);
        }

        /* renamed from: e */
        public b m14504e(int i9, Bitmap.Config config) {
            b bVarM14440b = m14440b();
            bVarM14440b.m14502b(i9, config);
            return bVarM14440b;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f14195e = configArr;
        f14196f = configArr;
        f14197g = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f14198h = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f14199i = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.p$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14203a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f14203a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14203a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14203a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14203a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: h */
    public static String m14497h(int i9, Bitmap.Config config) {
        return "[" + i9 + "](" + config + ")";
    }

    /* renamed from: i */
    public static Bitmap.Config[] m14498i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f14196f;
        }
        int i9 = a.f14203a[config.ordinal()];
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? new Bitmap.Config[]{config} : f14199i : f14198h : f14197g : f14195e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b m14500g(int i9, Bitmap.Config config) {
        b bVarM14504e = this.f14200a.m14504e(i9, config);
        Bitmap.Config[] configArrM14498i = m14498i(config);
        int length = configArrM14498i.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Bitmap.Config config2 = configArrM14498i[i10];
            Integer numCeilingKey = m14501j(config2).ceilingKey(Integer.valueOf(i9));
            if (numCeilingKey == null || numCeilingKey.intValue() > i9 * 8) {
                i10++;
            } else if (numCeilingKey.intValue() != i9 || (config2 != null ? !config2.equals(config) : config != null)) {
                this.f14200a.m14441c(bVarM14504e);
                return this.f14200a.m14504e(numCeilingKey.intValue(), config2);
            }
        }
    }

    /* renamed from: j */
    public final NavigableMap<Integer, Integer> m14501j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f14202c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f14202c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmapM14457f = this.f14201b.m14457f();
        if (bitmapM14457f != null) {
            m14499e(Integer.valueOf(C2671n.m2160h(bitmapM14457f)), bitmapM14457f);
        }
        return bitmapM14457f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f14201b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f14202c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f14202c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: a */
    public String mo14430a(int i9, int i10, Bitmap.Config config) {
        return m14497h(C2671n.m2159g(i9, i10, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: b */
    public int mo14431b(Bitmap bitmap) {
        return C2671n.m2160h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: c */
    public String mo14432c(Bitmap bitmap) {
        return m14497h(C2671n.m2160h(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: d */
    public void mo14433d(Bitmap bitmap) {
        b bVarM14504e = this.f14200a.m14504e(C2671n.m2160h(bitmap), bitmap.getConfig());
        this.f14201b.m14456d(bVarM14504e, bitmap);
        NavigableMap<Integer, Integer> navigableMapM14501j = m14501j(bitmap.getConfig());
        Integer num = navigableMapM14501j.get(Integer.valueOf(bVarM14504e.f14205b));
        Integer numValueOf = Integer.valueOf(bVarM14504e.f14205b);
        int iIntValue = 1;
        if (num != null) {
            iIntValue = 1 + num.intValue();
        }
        navigableMapM14501j.put(numValueOf, Integer.valueOf(iIntValue));
    }

    /* renamed from: e */
    public final void m14499e(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapM14501j = m14501j(bitmap.getConfig());
        Integer num2 = navigableMapM14501j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM14501j.remove(num);
                return;
            } else {
                navigableMapM14501j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo14432c(bitmap) + ", this: " + this);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    @Nullable
    /* renamed from: f */
    public Bitmap mo14434f(int i9, int i10, Bitmap.Config config) {
        b bVarM14500g = m14500g(C2671n.m2159g(i9, i10, config), config);
        Bitmap bitmapM14453a = this.f14201b.m14453a(bVarM14500g);
        if (bitmapM14453a != null) {
            m14499e(Integer.valueOf(bVarM14500g.f14205b), bitmapM14453a);
            bitmapM14453a.reconfigure(i9, i10, config);
        }
        return bitmapM14453a;
    }
}
