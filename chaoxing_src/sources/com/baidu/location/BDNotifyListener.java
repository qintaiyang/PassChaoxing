package com.baidu.location;

import android.util.Log;
import com.baidu.location.p137d.C4708a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BDNotifyListener {
    public double mLatitude = Double.MIN_VALUE;
    public double mLongitude = Double.MIN_VALUE;
    public float mRadius = 0.0f;
    public float differDistance = 0.0f;
    public String mCoorType = null;
    public double mLatitudeC = Double.MIN_VALUE;
    public double mLongitudeC = Double.MIN_VALUE;
    public int mNotified = 0;
    public boolean isAdded = false;
    public C4708a mNotifyCache = null;

    public void SetNotifyLocation(double d11, double d12, float f11, String str) {
        this.mLatitude = d11;
        this.mLongitude = d12;
        if (f11 < 0.0f) {
            this.mRadius = 200.0f;
        } else {
            this.mRadius = f11;
        }
        if ("gcj02".equals(str) || "bd09".equals(str) || "bd09ll".equals(str) || "gps".equals(str)) {
            this.mCoorType = str;
        } else {
            this.mCoorType = "gcj02";
        }
        if ("gcj02".equals(this.mCoorType)) {
            this.mLatitudeC = this.mLatitude;
            this.mLongitudeC = this.mLongitude;
        }
        if (this.isAdded) {
            this.mNotified = 0;
            this.mNotifyCache.m13288b(this);
        }
    }

    public void onNotify(BDLocation bDLocation, float f11) {
        Log.d("baidu_location_service", "new location, not far from the destination..." + f11);
    }
}
