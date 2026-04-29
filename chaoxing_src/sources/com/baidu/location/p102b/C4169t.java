package com.baidu.location.p102b;

import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.baidu.location.ServiceC4190f;

/* renamed from: com.baidu.location.b.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4169t implements SensorEventListener {

    /* renamed from: a */
    private float[] f9353a;

    /* renamed from: b */
    private SensorManager f9354b;

    /* renamed from: c */
    private float f9355c;

    /* renamed from: d */
    private boolean f9356d;

    /* renamed from: e */
    private boolean f9357e;

    /* renamed from: f */
    private boolean f9358f;

    /* renamed from: com.baidu.location.b.t$a */
    public static class a {

        /* renamed from: a */
        private static final C4169t f9359a = new C4169t();
    }

    private C4169t() {
        this.f9356d = false;
        this.f9357e = false;
        this.f9358f = false;
    }

    /* renamed from: a */
    public static C4169t m9869a() {
        return a.f9359a;
    }

    /* renamed from: b */
    public synchronized void m9871b() {
        Sensor defaultSensor;
        try {
            if (this.f9358f) {
                return;
            }
            if (this.f9356d) {
                if (this.f9354b == null) {
                    this.f9354b = (SensorManager) ServiceC4190f.getServiceContext().getSystemService("sensor");
                }
                SensorManager sensorManager = this.f9354b;
                if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(11)) != null && this.f9356d) {
                    this.f9354b.registerListener(this, defaultSensor, 3);
                }
                this.f9358f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public synchronized void m9873c() {
        try {
            if (this.f9358f) {
                SensorManager sensorManager = this.f9354b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                    this.f9354b = null;
                }
                this.f9358f = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public void m9870a(boolean z9) {
        this.f9356d = z9;
    }

    /* renamed from: b */
    public void m9872b(boolean z9) {
        this.f9357e = z9;
    }

    /* renamed from: d */
    public boolean m9874d() {
        return this.f9356d;
    }

    /* renamed from: e */
    public float m9875e() {
        return this.f9355c;
    }

    @Override // android.hardware.SensorEventListener
    @SuppressLint({"NewApi"})
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f9353a = fArr;
        float[] fArr2 = new float[9];
        try {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            SensorManager.getOrientation(fArr2, new float[3]);
            float degrees = (float) Math.toDegrees(r5[0]);
            this.f9355c = degrees;
            if (degrees < 0.0f) {
                degrees += 360.0f;
            }
            this.f9355c = (float) Math.floor(degrees);
        } catch (Exception unused) {
            this.f9355c = 0.0f;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i9) {
    }
}
