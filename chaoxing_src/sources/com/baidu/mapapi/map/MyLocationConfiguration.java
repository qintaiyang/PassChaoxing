package com.baidu.mapapi.map;

import android.graphics.Color;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MyLocationConfiguration {

    /* renamed from: a */
    private boolean f12944a;
    public int accuracyCircleFillColor;
    public int accuracyCircleStrokeColor;

    /* renamed from: b */
    private boolean f12945b;

    /* renamed from: c */
    private BitmapDescriptor f12946c;

    /* renamed from: d */
    private float f12947d;

    /* renamed from: e */
    private BitmapDescriptor f12948e;
    public boolean enableArrow;
    public boolean enableDirection;

    /* renamed from: f */
    private String f12949f;

    /* renamed from: g */
    private float f12950g;

    /* renamed from: h */
    private boolean f12951h;
    public final LocationMode locationMode;
    public int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: d */
        private String f12955d;
        public boolean enableArrow;
        public LocationMode locationMode;
        public boolean enableDirection = true;

        /* renamed from: a */
        private boolean f12952a = false;

        /* renamed from: b */
        private BitmapDescriptor f12953b = null;

        /* renamed from: c */
        private BitmapDescriptor f12954c = null;

        /* renamed from: e */
        private float f12956e = 1.0f;

        /* renamed from: f */
        private float f12957f = 1.0f;

        /* renamed from: g */
        private boolean f12958g = true;
        public int accuracyCircleStrokeColor = 4653056;
        public int accuracyCircleFillColor = 4521984;

        /* renamed from: a */
        private int m14444a(int i11) {
            return Color.argb(((-16777216) & i11) >> 24, i11 & 255, (65280 & i11) >> 8, (16711680 & i11) >> 16);
        }

        public MyLocationConfiguration build() {
            return new MyLocationConfiguration(this);
        }

        public Builder setAnimation(boolean z11) {
            this.f12958g = z11;
            return this;
        }

        public Builder setArrow(BitmapDescriptor bitmapDescriptor) {
            this.f12953b = bitmapDescriptor;
            return this;
        }

        public Builder setArrowSize(float f11) {
            this.f12957f = f11;
            return this;
        }

        public Builder setCustomMarker(BitmapDescriptor bitmapDescriptor) {
            this.f12954c = bitmapDescriptor;
            return this;
        }

        public Builder setGifMarker(String str) {
            this.f12955d = str;
            return this;
        }

        public Builder setMarkerRotation(boolean z11) {
            this.f12952a = z11;
            return this;
        }

        public Builder setMarkerSize(float f11) {
            this.f12956e = f11;
            return this;
        }

        public Builder(LocationMode locationMode, boolean z11) {
            this.locationMode = locationMode;
            this.enableArrow = z11;
        }

        public Builder setAccuracyCircleFillColor(int i11) {
            this.accuracyCircleFillColor = m14444a(i11);
            return this;
        }

        public Builder setAccuracyCircleStrokeColor(int i11) {
            this.accuracyCircleStrokeColor = m14444a(i11);
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LocationMode {
        NORMAL,
        FOLLOWING,
        COMPASS
    }

    private MyLocationConfiguration(Builder builder) {
        this.enableDirection = true;
        this.f12944a = false;
        this.f12945b = true;
        this.f12947d = 1.0f;
        this.f12950g = 1.0f;
        this.f12951h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = builder.locationMode;
        boolean z11 = builder.enableArrow;
        this.enableArrow = z11;
        this.f12945b = true;
        if (z11) {
            this.f12944a = builder.f12952a;
            if (builder.f12953b == null) {
                builder.setArrow(BitmapDescriptorFactory.fromAsset("icon_arrow.png"));
            }
            this.f12946c = builder.f12953b;
            this.f12948e = builder.f12954c;
            String str = builder.f12955d;
            this.f12949f = str;
            if (this.f12948e == null && str == null) {
                this.f12948e = BitmapDescriptorFactory.fromAsset("icon_blue.png");
            }
            this.f12950g = builder.f12956e;
            this.f12947d = builder.f12957f;
            this.f12951h = builder.f12958g;
        } else {
            this.f12944a = builder.f12952a;
            this.f12949f = builder.f12955d;
            this.f12948e = builder.f12954c;
            this.f12950g = builder.f12956e;
            if (this.f12949f == null && this.f12948e == null) {
                this.f12948e = BitmapDescriptorFactory.fromAsset("icon_blue.png");
            }
            this.f12951h = builder.f12958g;
        }
        this.accuracyCircleFillColor = builder.accuracyCircleFillColor;
        this.accuracyCircleStrokeColor = builder.accuracyCircleStrokeColor;
    }

    /* renamed from: a */
    private int m14443a(int i11) {
        return Color.argb(((-16777216) & i11) >> 24, i11 & 255, (65280 & i11) >> 8, (16711680 & i11) >> 16);
    }

    public BitmapDescriptor getArrow() {
        return this.f12946c;
    }

    public float getArrowSize() {
        return this.f12947d;
    }

    public BitmapDescriptor getCustomMarker() {
        return this.f12948e;
    }

    public String getGifMarker() {
        return this.f12949f;
    }

    public float getMarkerSize() {
        return this.f12950g;
    }

    public boolean isEnableCustom() {
        return this.f12945b;
    }

    public boolean isEnableRotation() {
        return this.f12944a;
    }

    public boolean isNeedAnimation() {
        return this.f12951h;
    }

    public void setAnimation(boolean z11) {
        this.f12951h = z11;
    }

    public void setArrow(BitmapDescriptor bitmapDescriptor) {
        this.f12946c = bitmapDescriptor;
    }

    public void setArrowSize(float f11) {
        this.f12947d = f11;
    }

    public void setCustomMarker(BitmapDescriptor bitmapDescriptor) {
        this.f12948e = bitmapDescriptor;
    }

    public void setGifMarker(String str) {
        this.f12949f = str;
    }

    public void setMarkerRotation(boolean z11) {
        this.f12944a = z11;
    }

    public void setMarkerSize(float f11) {
        this.f12950g = f11;
    }

    public MyLocationConfiguration(LocationMode locationMode, boolean z11, BitmapDescriptor bitmapDescriptor, int i11, int i12) {
        this.enableDirection = true;
        this.f12944a = false;
        this.f12945b = true;
        this.f12947d = 1.0f;
        this.f12950g = 1.0f;
        this.f12951h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = locationMode == null ? LocationMode.NORMAL : locationMode;
        this.f12945b = false;
        this.enableDirection = z11;
        this.f12948e = bitmapDescriptor;
        this.accuracyCircleFillColor = m14443a(i11);
        this.accuracyCircleStrokeColor = m14443a(i12);
    }

    public MyLocationConfiguration(LocationMode locationMode, boolean z11, BitmapDescriptor bitmapDescriptor, int i11, int i12, int i13) {
        this.enableDirection = true;
        this.f12944a = false;
        this.f12945b = true;
        this.f12947d = 1.0f;
        this.f12950g = 1.0f;
        this.f12951h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = locationMode == null ? LocationMode.NORMAL : locationMode;
        this.enableDirection = z11;
        this.f12948e = bitmapDescriptor;
        this.accuracyCircleFillColor = m14443a(i11);
        this.accuracyCircleStrokeColor = m14443a(i12);
        this.width = i13;
    }

    public MyLocationConfiguration(LocationMode locationMode, boolean z11, BitmapDescriptor bitmapDescriptor) {
        this.enableDirection = true;
        this.f12944a = false;
        this.f12945b = true;
        this.f12947d = 1.0f;
        this.f12950g = 1.0f;
        this.f12951h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = locationMode == null ? LocationMode.NORMAL : locationMode;
        this.f12945b = false;
        this.enableDirection = z11;
        this.f12948e = bitmapDescriptor;
        this.accuracyCircleFillColor = m14443a(4521984);
        this.accuracyCircleStrokeColor = m14443a(this.accuracyCircleStrokeColor);
    }
}
