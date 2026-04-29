package com.baidu.mapapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MyLocationData {
    public final float accuracy;
    public final float direction;
    public final double latitude;
    public final double longitude;
    public final int satellitesNum;
    public final float speed;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private double f12960a;

        /* renamed from: b */
        private double f12961b;

        /* renamed from: c */
        private float f12962c;

        /* renamed from: d */
        private float f12963d;

        /* renamed from: e */
        private float f12964e;

        /* renamed from: f */
        private int f12965f;

        public Builder accuracy(float f11) {
            this.f12964e = f11;
            return this;
        }

        public MyLocationData build() {
            return new MyLocationData(this.f12960a, this.f12961b, this.f12962c, this.f12963d, this.f12964e, this.f12965f);
        }

        public Builder direction(float f11) {
            this.f12963d = f11;
            return this;
        }

        public Builder latitude(double d11) {
            this.f12960a = d11;
            return this;
        }

        public Builder longitude(double d11) {
            this.f12961b = d11;
            return this;
        }

        public Builder satellitesNum(int i11) {
            this.f12965f = i11;
            return this;
        }

        public Builder speed(float f11) {
            this.f12962c = f11;
            return this;
        }
    }

    public MyLocationData(double d11, double d12, float f11, float f12, float f13, int i11) {
        this.latitude = d11;
        this.longitude = d12;
        this.speed = f11;
        this.direction = f12;
        this.accuracy = f13;
        this.satellitesNum = i11;
    }
}
