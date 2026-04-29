package com.baidu.location.p135b;

import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.baidu.location.ServiceC4716f;
import com.umeng.analytics.pro.C30777bt;

/* renamed from: com.baidu.location.b.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4695t implements SensorEventListener {

    /* renamed from: a */
    private float[] f11080a;

    /* renamed from: b */
    private SensorManager f11081b;

    /* renamed from: c */
    private float f11082c;

    /* renamed from: d */
    private boolean f11083d;

    /* renamed from: e */
    private boolean f11084e;

    /* renamed from: f */
    private boolean f11085f;

    /* renamed from: com.baidu.location.b.t$a */
    public static class a {

        /* renamed from: a */
        private static final C4695t f11086a = new C4695t();
    }

    private C4695t() {
        this.f11083d = false;
        this.f11084e = false;
        this.f11085f = false;
    }

    /* renamed from: a */
    public static C4695t m13150a() {
        return a.f11086a;
    }

    /* renamed from: b */
    public synchronized void m13152b() {
        Sensor defaultSensor;
        try {
            if (this.f11085f) {
                return;
            }
            if (this.f11083d) {
                if (this.f11081b == null) {
                    this.f11081b = (SensorManager) ServiceC4716f.getServiceContext().getSystemService(C30777bt.f117979ac);
                }
                SensorManager sensorManager = this.f11081b;
                if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(11)) != null && this.f11083d) {
                    this.f11081b.registerListener(this, defaultSensor, 3);
                }
                this.f11085f = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public synchronized void m13154c() {
        try {
            if (this.f11085f) {
                SensorManager sensorManager = this.f11081b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                    this.f11081b = null;
                }
                this.f11085f = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public void m13151a(boolean z11) {
        this.f11083d = z11;
    }

    /* renamed from: b */
    public void m13153b(boolean z11) {
        this.f11084e = z11;
    }

    /* renamed from: d */
    public boolean m13155d() {
        return this.f11083d;
    }

    /* renamed from: e */
    public float m13156e() {
        return this.f11082c;
    }

    @Override // android.hardware.SensorEventListener
    @SuppressLint({"NewApi"})
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f11080a = fArr;
        float[] fArr2 = new float[9];
        try {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            SensorManager.getOrientation(fArr2, new float[3]);
            float degrees = (float) Math.toDegrees(r5[0]);
            this.f11082c = degrees;
            if (degrees < 0.0f) {
                degrees += 360.0f;
            }
            this.f11082c = (float) Math.floor(degrees);
        } catch (Exception unused) {
            this.f11082c = 0.0f;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
