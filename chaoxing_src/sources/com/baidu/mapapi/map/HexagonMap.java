package com.baidu.mapapi.map;

import android.graphics.Color;
import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HexagonMap {
    public static final Gradient DEFAULT_GRADIENT;
    public static final int DEFAULT_MAX_HIGH = 0;
    public static final int DEFAULT_MAX_LEVEL = 22;
    public static final int DEFAULT_MIN_LEVEL = 4;

    /* renamed from: a */
    private static final int[] f12707a;

    /* renamed from: b */
    private static final float[] f12708b;

    /* renamed from: c */
    private Collection<WeightedLatLng> f12709c;

    /* renamed from: d */
    private float f12710d;

    /* renamed from: e */
    private float f12711e;

    /* renamed from: f */
    private HexagonType f12712f;

    /* renamed from: g */
    private float f12713g;

    /* renamed from: h */
    private float f12714h;
    protected InterfaceC4852b hexagonMapLayerListener;

    /* renamed from: i */
    private float f12715i;

    /* renamed from: j */
    private Gradient f12716j;

    /* renamed from: k */
    private int f12717k;

    /* renamed from: l */
    private int f12718l;

    /* renamed from: m */
    private int[] f12719m;

    /* renamed from: n */
    private float[] f12720n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private Collection<WeightedLatLng> f12721a;

        /* renamed from: b */
        private float f12722b = 200.0f;

        /* renamed from: c */
        private HexagonType f12723c = HexagonType.VERTEX_UP;

        /* renamed from: d */
        private float f12724d = 5.0f;

        /* renamed from: e */
        private Gradient f12725e = HexagonMap.DEFAULT_GRADIENT;

        /* renamed from: f */
        private float f12726f = 1.0f;

        /* renamed from: g */
        private int f12727g = 0;

        /* renamed from: h */
        private int f12728h = 22;

        /* renamed from: i */
        private int f12729i = 4;

        /* renamed from: j */
        private float f12730j = 1.0f;

        /* renamed from: k */
        private float f12731k = 0.0f;

        public Builder gap(float f11) {
            if (f11 < 0.0f) {
                this.f12724d = 0.0f;
                return this;
            }
            this.f12724d = f11;
            return this;
        }

        public Builder maxIntensity(float f11) {
            if (f11 >= 0.0f && f11 > this.f12731k) {
                this.f12730j = f11;
            }
            return this;
        }

        public Builder minIntensity(float f11) {
            if (f11 < 0.0f) {
                this.f12731k = 0.0f;
                return this;
            }
            if (f11 >= this.f12730j) {
                return this;
            }
            this.f12731k = f11;
            return this;
        }

        public Builder minShowLevel(int i11) {
            if (i11 < 4) {
                this.f12729i = 4;
                return this;
            }
            if (i11 > this.f12728h) {
                return this;
            }
            this.f12729i = i11;
            return this;
        }

        public Builder opacity(float f11) {
            if (f11 < 0.0f) {
                this.f12726f = 0.0f;
                return this;
            }
            if (f11 > 1.0f) {
                this.f12726f = 1.0f;
                return this;
            }
            this.f12726f = f11;
            return this;
        }

        public HexagonMap build() {
            if (this.f12721a != null) {
                return new HexagonMap(this);
            }
            throw new IllegalStateException("BDMapSDKException: No input data: you must use either .data or .weightedData before building");
        }

        public Builder data(Collection<LatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (collection.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            return weightedData(HexagonMap.m14389b(collection));
        }

        public Builder gradient(Gradient gradient) {
            if (gradient == null) {
                throw new IllegalArgumentException("BDMapSDKException: gradient can not be null");
            }
            this.f12725e = gradient;
            return this;
        }

        public Builder hexagonType(HexagonType hexagonType) {
            this.f12723c = hexagonType;
            return this;
        }

        public Builder maxShowLevel(int i11) {
            if (i11 < this.f12729i) {
                return this;
            }
            if (i11 > 22) {
                this.f12728h = 22;
            }
            this.f12728h = i11;
            return this;
        }

        public Builder radius(int i11) {
            if (i11 < 0) {
                return this;
            }
            this.f12722b = i11;
            return this;
        }

        public Builder weightedData(Collection<WeightedLatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                throw new IllegalArgumentException("BDMapSDKException: No input points.");
            }
            if (collection.contains(null)) {
                throw new IllegalArgumentException("BDMapSDKException: input points can not contain null.");
            }
            this.f12721a = collection;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum HexagonType {
        VERTEX_UP,
        EDGE_UP
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.HexagonMap$b */
    public interface InterfaceC4852b {
        /* renamed from: a */
        void mo14298a(HexagonMap hexagonMap);

        /* renamed from: a */
        void mo14299a(HexagonMap hexagonMap, boolean z11);
    }

    static {
        int[] iArr = {Color.rgb(0, 0, 250), Color.rgb(0, 225, 0), Color.rgb(255, 0, 0)};
        f12707a = iArr;
        float[] fArr = {0.0f, 0.5f, 1.0f};
        f12708b = fArr;
        DEFAULT_GRADIENT = new Gradient(iArr, fArr);
    }

    private HexagonMap(Builder builder) {
        this.f12709c = builder.f12721a;
        this.f12710d = builder.f12722b;
        this.f12711e = builder.f12724d;
        this.f12712f = builder.f12723c;
        this.f12716j = builder.f12725e;
        this.f12717k = builder.f12728h;
        this.f12718l = builder.f12729i;
        this.f12714h = builder.f12730j;
        this.f12715i = builder.f12731k;
        this.f12713g = builder.f12726f;
        m14388a(this.f12716j);
    }

    /* renamed from: a */
    private void m14388a(Gradient gradient) {
        this.f12716j = gradient;
        this.f12719m = gradient.m14349a(this.f12713g);
        this.f12720n = gradient.m14350b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Collection<WeightedLatLng> m14389b(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new WeightedLatLng(it.next()));
        }
        return arrayList;
    }

    public void remove() {
        Collection<WeightedLatLng> collection = this.f12709c;
        if (collection != null) {
            collection.clear();
        }
        this.hexagonMapLayerListener.mo14298a(this);
    }

    public void setShow(boolean z11) {
        this.hexagonMapLayerListener.mo14299a(this, z11);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat("radius", this.f12710d);
        bundle.putFloat("gap", this.f12711e);
        bundle.putFloat("alpha", this.f12713g);
        new HexagonMapData(this.f12709c, this.f12714h).toBundle(bundle);
        bundle.putIntArray("color_array", this.f12719m);
        bundle.putInt("hexagon_type", this.f12712f.ordinal());
        bundle.putFloatArray("color_start_points", this.f12720n);
        bundle.putFloat("max_intentity", this.f12714h);
        bundle.putFloat("min_intentity", this.f12715i);
        bundle.putFloat("max_show_level", this.f12717k);
        bundle.putFloat("min_show_level", this.f12718l);
        return bundle;
    }
}
