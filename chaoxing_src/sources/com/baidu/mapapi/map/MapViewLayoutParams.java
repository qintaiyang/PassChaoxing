package com.baidu.mapapi.map;

import android.graphics.Point;
import android.view.ViewGroup;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MapViewLayoutParams extends ViewGroup.LayoutParams {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* renamed from: a */
    LatLng f12831a;

    /* renamed from: b */
    Point f12832b;

    /* renamed from: c */
    ELayoutMode f12833c;

    /* renamed from: d */
    float f12834d;

    /* renamed from: e */
    float f12835e;

    /* renamed from: f */
    int f12836f;

    /* renamed from: g */
    int f12837g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        /* renamed from: a */
        private int f12838a;

        /* renamed from: b */
        private int f12839b;

        /* renamed from: c */
        private LatLng f12840c;

        /* renamed from: d */
        private Point f12841d;

        /* renamed from: e */
        private ELayoutMode f12842e = ELayoutMode.absoluteMode;

        /* renamed from: f */
        private int f12843f = 4;

        /* renamed from: g */
        private int f12844g = 16;

        /* renamed from: h */
        private int f12845h;

        /* renamed from: i */
        private int f12846i;

        public Builder align(int i11, int i12) {
            if (i11 == 1 || i11 == 2 || i11 == 4) {
                this.f12843f = i11;
            }
            if (i12 != 8 && i12 != 16 && i12 != 32) {
                return this;
            }
            this.f12844g = i12;
            return this;
        }

        public MapViewLayoutParams build() {
            ELayoutMode eLayoutMode = this.f12842e;
            if (eLayoutMode != ELayoutMode.mapMode ? !(eLayoutMode == ELayoutMode.absoluteMode && this.f12841d == null) : this.f12840c != null) {
                return new MapViewLayoutParams(this.f12838a, this.f12839b, this.f12840c, this.f12841d, this.f12842e, this.f12843f, this.f12844g, this.f12845h, this.f12846i);
            }
            throw new IllegalStateException("BDMapSDKException: if it is map mode, you must supply position info; else if it is absolute mode, you must supply the point info");
        }

        public Builder height(int i11) {
            this.f12839b = i11;
            return this;
        }

        public Builder layoutMode(ELayoutMode eLayoutMode) {
            this.f12842e = eLayoutMode;
            return this;
        }

        public Builder point(Point point) {
            this.f12841d = point;
            return this;
        }

        public Builder position(LatLng latLng) {
            this.f12840c = latLng;
            return this;
        }

        public Builder width(int i11) {
            this.f12838a = i11;
            return this;
        }

        public Builder xOffset(int i11) {
            this.f12846i = i11;
            return this;
        }

        public Builder yOffset(int i11) {
            this.f12845h = i11;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ELayoutMode {
        mapMode,
        absoluteMode
    }

    public MapViewLayoutParams(int i11, int i12, LatLng latLng, Point point, ELayoutMode eLayoutMode, int i13, int i14, int i15, int i16) {
        super(i11, i12);
        this.f12831a = latLng;
        this.f12832b = point;
        this.f12833c = eLayoutMode;
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 4) {
                    this.f12834d = 0.5f;
                } else {
                    this.f12834d = 0.5f;
                }
            } else {
                this.f12834d = 1.0f;
            }
        } else {
            this.f12834d = 0.0f;
        }
        if (i14 != 8) {
            if (i14 == 16 || i14 != 32) {
                this.f12835e = 1.0f;
            } else {
                this.f12835e = 0.5f;
            }
        } else {
            this.f12835e = 0.0f;
        }
        this.f12836f = i15;
        this.f12837g = i16;
    }
}
