package com.baidu.mapapi.map;

import android.graphics.Color;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.collection.LongSparseArray;
import com.baidu.mapapi.map.HeatMapAnimation;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HeatMap {
    public static final Gradient DEFAULT_GRADIENT;
    public static final int DEFAULT_MAX_HIGH = 0;
    public static final int DEFAULT_MAX_LEVEL = 22;
    public static final int DEFAULT_MIN_LEVEL = 4;
    public static final double DEFAULT_OPACITY = 0.6d;
    public static final int DEFAULT_RADIUS = 12;

    /* renamed from: a */
    private static final SparseIntArray f12654a;

    /* renamed from: b */
    private static final int[] f12655b;

    /* renamed from: c */
    private static final float[] f12656c;

    /* renamed from: d */
    private static int f12657d;

    /* renamed from: A */
    private ExecutorService f12658A;

    /* renamed from: B */
    private HashSet<String> f12659B;

    /* renamed from: C */
    BaiduMap f12660C;

    /* renamed from: D */
    private int f12661D;

    /* renamed from: e */
    private int f12662e;

    /* renamed from: f */
    private boolean f12663f;

    /* renamed from: g */
    private int f12664g;

    /* renamed from: h */
    private int f12665h;

    /* renamed from: i */
    private C4886c<WeightedLatLng> f12666i;

    /* renamed from: j */
    private Collection<WeightedLatLng> f12667j;

    /* renamed from: k */
    private List<List<WeightedLatLng>> f12668k;

    /* renamed from: l */
    private float f12669l;

    /* renamed from: m */
    private float f12670m;
    protected boolean mIsSetMaxIntensity;

    /* renamed from: n */
    private HeatMapAnimation f12671n;

    /* renamed from: o */
    private HeatMapAnimation f12672o;

    /* renamed from: p */
    private int f12673p;

    /* renamed from: q */
    private int f12674q;

    /* renamed from: r */
    private Gradient f12675r;

    /* renamed from: s */
    private double f12676s;

    /* renamed from: t */
    private C4884a f12677t;

    /* renamed from: u */
    private int[] f12678u;

    /* renamed from: v */
    private float[] f12679v;

    /* renamed from: w */
    private double[] f12680w;

    /* renamed from: x */
    private double[] f12681x;

    /* renamed from: y */
    private List<double[]> f12682y;

    /* renamed from: z */
    private HashMap<String, Tile> f12683z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private Collection<WeightedLatLng> f12684a;

        /* renamed from: b */
        private List<List<WeightedLatLng>> f12685b;

        /* renamed from: c */
        private int f12686c = 12;

        /* renamed from: d */
        private int f12687d = 12;

        /* renamed from: e */
        private Gradient f12688e = HeatMap.DEFAULT_GRADIENT;

        /* renamed from: f */
        private double f12689f = 0.6d;

        /* renamed from: g */
        private int f12690g = 0;

        /* renamed from: h */
        private boolean f12691h = false;

        /* renamed from: i */
        private int f12692i = 22;

        /* renamed from: j */
        private int f12693j = 4;

        /* renamed from: k */
        private float f12694k = 1.0f;

        /* renamed from: l */
        private float f12695l = 0.0f;

        /* renamed from: m */
        private boolean f12696m = false;

        /* renamed from: n */
        private HeatMapAnimation f12697n;

        /* renamed from: o */
        private HeatMapAnimation f12698o;

        public Builder maxIntensity(float f11) {
            if (f11 >= 0.0f && f11 > this.f12695l) {
                this.f12694k = f11;
                this.f12696m = true;
            }
            return this;
        }

        public Builder minIntensity(float f11) {
            if (f11 < 0.0f) {
                this.f12695l = 0.0f;
                return this;
            }
            if (f11 >= this.f12694k) {
                return this;
            }
            this.f12695l = f11;
            return this;
        }

        public Builder minShowLevel(int i11) {
            if (i11 < 4) {
                this.f12693j = 4;
                return this;
            }
            if (i11 > this.f12692i) {
                return this;
            }
            this.f12693j = i11;
            return this;
        }

        public HeatMap build() {
            if (this.f12684a == null && this.f12685b == null) {
                throw new IllegalStateException("BDMapSDKException: No input data: you must use either .data or .weightedData before building");
            }
            return new HeatMap(this, null);
        }

        public Builder data(Collection<LatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (collection.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            return weightedData(HeatMap.m14369d(collection));
        }

        public Builder datas(List<List<LatLng>> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input datas.");
            }
            if (list.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            return weightedDatas(HeatMap.m14366b(list));
        }

        public Builder frameAnimation(HeatMapAnimation heatMapAnimation) {
            this.f12698o = heatMapAnimation;
            return this;
        }

        public Builder gradient(Gradient gradient) {
            if (gradient == null) {
                throw new IllegalArgumentException("BDMapSDKException: gradient can not be null");
            }
            this.f12688e = gradient;
            return this;
        }

        public Builder initAnimation(HeatMapAnimation heatMapAnimation) {
            this.f12697n = heatMapAnimation;
            return this;
        }

        public Builder isRadiusMeter(boolean z11) {
            this.f12691h = z11;
            return this;
        }

        public Builder maxHigh(int i11) {
            if (i11 < 0) {
                return this;
            }
            if (i11 > 200) {
                this.f12690g = 200;
                return this;
            }
            this.f12690g = i11;
            return this;
        }

        public Builder maxShowLevel(int i11) {
            if (i11 < this.f12693j) {
                return this;
            }
            if (i11 > 22) {
                this.f12692i = 22;
            }
            this.f12692i = i11;
            return this;
        }

        public Builder opacity(double d11) {
            if (d11 < 0.0d) {
                this.f12689f = 0.0d;
                return this;
            }
            if (d11 > 1.0d) {
                this.f12689f = 1.0d;
                return this;
            }
            this.f12689f = d11;
            return this;
        }

        public Builder radius(int i11) {
            if (i11 < 10) {
                this.f12686c = 10;
                return this;
            }
            if (i11 > 50) {
                this.f12686c = 50;
                return this;
            }
            this.f12686c = i11;
            return this;
        }

        public Builder radiusMeter(int i11) {
            if (i11 < 10) {
                this.f12687d = 10;
                return this;
            }
            if (i11 > 50) {
                this.f12687d = 50;
                return this;
            }
            this.f12687d = i11;
            return this;
        }

        public Builder weightedData(Collection<WeightedLatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (collection.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            this.f12684a = collection;
            return this;
        }

        public Builder weightedDatas(List<List<WeightedLatLng>> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (list.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            this.f12685b = list;
            return this;
        }

        public Builder() {
            HeatMapAnimation.AnimationType animationType = HeatMapAnimation.AnimationType.Linear;
            this.f12697n = new HeatMapAnimation(false, 100, animationType);
            this.f12698o = new HeatMapAnimation(false, 100, animationType);
        }
    }

    public /* synthetic */ HeatMap(Builder builder, RunnableC4885b runnableC4885b) {
        this(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static List<List<WeightedLatLng>> m14366b(List<List<LatLng>> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<LatLng>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((List) m14369d(it.next()));
        }
        return arrayList;
    }

    /* renamed from: c */
    private void m14368c(Collection<WeightedLatLng> collection) {
        this.f12667j = collection;
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: No input points.");
        }
        C4884a c4884aM14365b = m14365b(this.f12667j);
        this.f12677t = c4884aM14365b;
        this.f12666i = new C4886c<>(c4884aM14365b);
        Iterator<WeightedLatLng> it = this.f12667j.iterator();
        while (it.hasNext()) {
            this.f12666i.m14562a(it.next());
        }
        this.f12681x = m14362a(this.f12673p);
    }

    public void updateMaxIntensity(float f11) {
        if (f11 < 0.0f || f11 <= this.f12670m) {
            return;
        }
        this.f12669l = f11;
    }

    public void updateMinIntensity(float f11) {
        if (f11 < 0.0f) {
            this.f12670m = 0.0f;
        } else {
            if (f11 >= this.f12669l) {
                return;
            }
            this.f12670m = f11;
        }
    }

    public void updateMinShowLevel(int i11) {
        if (i11 < 4) {
            this.f12665h = 4;
        } else {
            if (i11 > this.f12664g) {
                return;
            }
            this.f12665h = i11;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12654a = sparseIntArray;
        sparseIntArray.put(3, 8388608);
        sparseIntArray.put(4, 4194304);
        sparseIntArray.put(5, 2097152);
        sparseIntArray.put(6, 1048576);
        sparseIntArray.put(7, 524288);
        sparseIntArray.put(8, 262144);
        sparseIntArray.put(9, 131072);
        sparseIntArray.put(10, 65536);
        sparseIntArray.put(11, 32768);
        sparseIntArray.put(12, 16384);
        sparseIntArray.put(13, 8192);
        sparseIntArray.put(14, 4096);
        sparseIntArray.put(15, 2048);
        sparseIntArray.put(16, 1024);
        sparseIntArray.put(17, 512);
        sparseIntArray.put(18, 256);
        sparseIntArray.put(19, 128);
        sparseIntArray.put(20, 64);
        int[] iArr = {Color.rgb(0, 0, 200), Color.rgb(0, 225, 0), Color.rgb(255, 0, 0)};
        f12655b = iArr;
        float[] fArr = {0.08f, 0.4f, 1.0f};
        f12656c = fArr;
        DEFAULT_GRADIENT = new Gradient(iArr, fArr);
        f12657d = 0;
    }

    private HeatMap(Builder builder) {
        this.f12662e = 200;
        this.f12663f = false;
        this.f12664g = 22;
        this.f12665h = 4;
        this.f12661D = SysOSUtil.getInstance().getScreenWidth() / 2;
        this.f12683z = new HashMap<>();
        this.f12658A = Executors.newFixedThreadPool(1);
        this.f12659B = new HashSet<>();
        this.f12668k = builder.f12685b;
        this.f12673p = builder.f12686c;
        this.f12674q = builder.f12687d;
        this.f12663f = builder.f12691h;
        this.f12664g = builder.f12692i;
        this.f12665h = builder.f12693j;
        boolean z11 = builder.f12696m;
        this.mIsSetMaxIntensity = z11;
        if (!z11 && this.f12668k != null) {
            this.f12682y = new ArrayList();
            for (int i11 = 0; i11 < this.f12668k.size(); i11++) {
                List<WeightedLatLng> list = this.f12668k.get(i11);
                this.f12667j = list;
                this.f12677t = m14365b(list);
                this.f12682y.add(m14362a(this.f12673p));
            }
        }
        Collection<WeightedLatLng> collection = builder.f12684a;
        this.f12667j = collection;
        if (!this.mIsSetMaxIntensity && collection != null) {
            m14368c(collection);
        }
        this.f12672o = builder.f12697n;
        this.f12671n = builder.f12698o;
        this.f12662e = builder.f12690g;
        this.f12669l = builder.f12694k;
        this.f12670m = builder.f12695l;
        this.f12675r = builder.f12688e;
        this.f12676s = builder.f12689f;
        int i12 = this.f12673p;
        this.f12680w = m14363a(i12, i12 / 3.0d);
        m14361a(this.f12675r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static Collection<WeightedLatLng> m14369d(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new WeightedLatLng(it.next()));
        }
        return arrayList;
    }

    public HeatMapData getData(int i11, int i12) {
        List<List<WeightedLatLng>> list;
        if (i12 > 23 || i12 < 4 || ((list = this.f12668k) == null && this.f12667j == null)) {
            return null;
        }
        if (list != null) {
            return m14358a(i11, i12);
        }
        if (this.f12667j != null) {
            return m14364b(i11, i12);
        }
        return null;
    }

    public int getMaxHigh() {
        return this.f12662e;
    }

    public boolean isFrameAnimation() {
        HeatMapAnimation heatMapAnimation = this.f12671n;
        if (heatMapAnimation == null) {
            return false;
        }
        return heatMapAnimation.getIsAnimation();
    }

    public boolean isInitAnimation() {
        HeatMapAnimation heatMapAnimation = this.f12672o;
        if (heatMapAnimation == null) {
            return false;
        }
        return heatMapAnimation.getIsAnimation();
    }

    public void removeHeatMap() {
        BaiduMap baiduMap = this.f12660C;
        if (baiduMap != null) {
            baiduMap.m14291a(this);
        }
        List<List<WeightedLatLng>> list = this.f12668k;
        if (list != null) {
            list.clear();
        }
        Collection<WeightedLatLng> collection = this.f12667j;
        if (collection != null) {
            collection.clear();
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("grid_size", this.f12661D);
        bundle.putFloat("point_size_meter", this.f12674q * 2);
        bundle.putFloat("point_size", this.f12673p * 2);
        bundle.putFloat("max_hight", this.f12662e);
        bundle.putFloat("alpha", (float) this.f12676s);
        List<List<WeightedLatLng>> list = this.f12668k;
        if (list != null) {
            bundle.putInt("frame_count", list.size());
        } else if (this.f12667j != null) {
            bundle.putInt("frame_count", 1);
        }
        bundle.putIntArray("color_array", this.f12678u);
        bundle.putFloatArray("color_start_points", this.f12679v);
        bundle.putBoolean("is_need_init_animation", this.f12672o.getIsAnimation());
        bundle.putBoolean("is_need_frame_animation", this.f12671n.getIsAnimation());
        bundle.putBoolean("point_size_is_meter", this.f12663f);
        bundle.putInt("init_animation_duration", this.f12672o.getDuration());
        bundle.putInt("init_animation_type", this.f12672o.getAnimationType());
        bundle.putInt("frame_animation_duration", this.f12671n.getDuration());
        bundle.putInt("frame_animation_type", this.f12671n.getAnimationType());
        bundle.putFloat("max_intentity", this.f12669l);
        bundle.putFloat("min_intentity", this.f12670m);
        bundle.putFloat("max_show_level", this.f12664g);
        bundle.putFloat("min_show_level", this.f12665h);
        return bundle;
    }

    public void updateData(Collection<LatLng> collection) {
        if (collection == null || collection.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: No input points.");
        }
        if (collection.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
        }
        updateWeightedData(m14369d(collection));
    }

    public void updateDatas(List<List<LatLng>> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: No input datas.");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
        }
        updateWeightedDatas(m14366b(list));
    }

    public void updateFrameAnimation(HeatMapAnimation heatMapAnimation) {
        this.f12671n = heatMapAnimation;
    }

    public void updateGradient(Gradient gradient) {
        if (gradient == null) {
            throw new IllegalArgumentException("BDMapSDKException: gradient can not be null");
        }
        this.f12675r = gradient;
        m14361a(gradient);
    }

    public void updateIsRadiusMeter(boolean z11) {
        this.f12663f = z11;
    }

    public void updateMaxHigh(int i11) {
        if (i11 < 0) {
            return;
        }
        if (i11 > 200) {
            this.f12662e = 200;
        } else {
            this.f12662e = i11;
        }
    }

    public void updateMaxShowLevel(int i11) {
        if (i11 < this.f12665h) {
            return;
        }
        if (i11 > 22) {
            this.f12664g = 22;
        } else {
            this.f12664g = i11;
        }
    }

    public void updateOpacity(double d11) {
        if (d11 < 0.0d) {
            this.f12676s = 0.0d;
        } else if (d11 > 1.0d) {
            this.f12676s = 1.0d;
        } else {
            this.f12676s = d11;
        }
    }

    public void updateRadius(int i11) {
        if (i11 < 10) {
            this.f12673p = 10;
        } else if (i11 > 50) {
            this.f12673p = 50;
        } else {
            this.f12673p = i11;
        }
    }

    public void updateRadiusMeter(int i11) {
        if (i11 < 10) {
            this.f12674q = 10;
        } else if (i11 > 50) {
            this.f12674q = 50;
        } else {
            this.f12674q = i11;
        }
    }

    public void updateWeightedData(Collection<WeightedLatLng> collection) {
        if (collection == null || collection.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: No input points.");
        }
        if (collection.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
        }
        this.f12667j = collection;
    }

    public void updateWeightedDatas(List<List<WeightedLatLng>> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("BDMapSDKException: No input points.");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
        }
        this.f12668k = list;
    }

    /* renamed from: a */
    private HeatMapData m14358a(int i11, int i12) {
        List<List<WeightedLatLng>> list = this.f12668k;
        if (list == null || i11 >= list.size()) {
            return null;
        }
        List<WeightedLatLng> list2 = this.f12668k.get(i11);
        List<double[]> list3 = this.f12682y;
        return new HeatMapData(list2, (list3 == null || list3.size() <= i11) ? 0.0f : (float) this.f12682y.get(i11)[i12]);
    }

    /* renamed from: b */
    private HeatMapData m14364b(int i11, int i12) {
        Collection<WeightedLatLng> collection = this.f12667j;
        if (collection == null) {
            return null;
        }
        double[] dArr = this.f12681x;
        return new HeatMapData(collection, dArr != null ? (float) dArr[i12] : 0.0f);
    }

    /* renamed from: b */
    private synchronized void m14367b() {
        this.f12683z.clear();
    }

    /* renamed from: c */
    public void m14371c() {
        this.f12658A.shutdownNow();
    }

    /* renamed from: b */
    private static C4884a m14365b(Collection<WeightedLatLng> collection) {
        Iterator<WeightedLatLng> it = collection.iterator();
        WeightedLatLng next = it.next();
        double d11 = next.getPoint().x;
        double d12 = d11;
        double d13 = next.getPoint().x;
        double d14 = next.getPoint().y;
        double d15 = next.getPoint().y;
        while (it.hasNext()) {
            WeightedLatLng next2 = it.next();
            double d16 = next2.getPoint().x;
            double d17 = next2.getPoint().y;
            if (d16 < d12) {
                d12 = d16;
            }
            if (d16 > d13) {
                d13 = d16;
            }
            if (d17 < d14) {
                d14 = d17;
            }
            if (d17 > d15) {
                d15 = d17;
            }
        }
        return new C4884a(d12, d13, d14, d15);
    }

    /* renamed from: a */
    public void m14370a() {
        m14367b();
    }

    /* renamed from: a */
    private void m14361a(Gradient gradient) {
        this.f12675r = gradient;
        this.f12678u = gradient.m14349a(this.f12676s);
        this.f12679v = gradient.m14350b();
    }

    /* renamed from: a */
    private double[] m14362a(int i11) {
        int i12;
        double[] dArr = new double[23];
        int i13 = 4;
        while (true) {
            if (i13 >= 11) {
                break;
            }
            dArr[i13] = m14357a(this.f12667j, this.f12677t, i11, (int) (Math.pow(2.0d, i13 - 3) * 1280.0d));
            if (i13 == 4) {
                for (int i14 = 0; i14 < i13; i14++) {
                    dArr[i14] = dArr[i13];
                }
            }
            i13++;
        }
        for (i12 = 11; i12 < 23; i12++) {
            dArr[i12] = dArr[10];
        }
        return dArr;
    }

    /* renamed from: a */
    private static double[] m14363a(int i11, double d11) {
        double[] dArr = new double[(i11 * 2) + 1];
        for (int i12 = -i11; i12 <= i11; i12++) {
            dArr[i12 + i11] = Math.exp(((-i12) * i12) / ((2.0d * d11) * d11));
        }
        return dArr;
    }

    /* renamed from: a */
    private static double m14357a(Collection<WeightedLatLng> collection, C4884a c4884a, int i11, int i12) {
        double d11 = c4884a.f13300a;
        double d12 = c4884a.f13302c;
        double d13 = c4884a.f13301b;
        double d14 = d12 - d11;
        double d15 = c4884a.f13303d - d13;
        if (d14 <= d15) {
            d14 = d15;
        }
        double d16 = ((int) ((i12 / (i11 * 2)) + 0.5d)) / d14;
        LongSparseArray longSparseArray = new LongSparseArray();
        double d17 = 0.0d;
        for (WeightedLatLng weightedLatLng : collection) {
            int i13 = (int) ((weightedLatLng.getPoint().y - d13) * d16);
            long j11 = (int) ((weightedLatLng.getPoint().x - d11) * d16);
            LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j11);
            if (longSparseArray2 == null) {
                longSparseArray2 = new LongSparseArray();
                longSparseArray.put(j11, longSparseArray2);
            }
            long j12 = i13;
            Double dValueOf = (Double) longSparseArray2.get(j12);
            if (dValueOf == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            LongSparseArray longSparseArray3 = longSparseArray;
            double d18 = d11;
            double dDoubleValue = dValueOf.doubleValue() + weightedLatLng.intensity;
            longSparseArray2.put(j12, Double.valueOf(dDoubleValue));
            if (dDoubleValue > d17) {
                longSparseArray = longSparseArray3;
                d17 = dDoubleValue;
            } else {
                longSparseArray = longSparseArray3;
            }
            d11 = d18;
        }
        return d17;
    }
}
