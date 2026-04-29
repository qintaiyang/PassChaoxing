package com.iflytek.cloud.util;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Accelerometer {

    /* renamed from: d */
    private static CLOCKWISE_ANGLE f106079d;

    /* renamed from: a */
    private SensorManager f106080a;

    /* renamed from: b */
    private boolean f106081b = false;

    /* renamed from: c */
    private SensorEventListener f106082c = new z895z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CLOCKWISE_ANGLE {
        Deg0(0),
        Deg90(1),
        Deg180(2),
        Deg270(3);

        private int value;

        public int getValue() {
            return this.value;
        }

        CLOCKWISE_ANGLE(int i11) {
            this.value = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements SensorEventListener {
        public z895z() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                if (Math.abs(f11) > 3.0f || Math.abs(f12) > 3.0f) {
                    if (Math.abs(f11) > Math.abs(f12)) {
                        if (f11 > 0.0f) {
                            CLOCKWISE_ANGLE unused = Accelerometer.f106079d = CLOCKWISE_ANGLE.Deg0;
                            return;
                        } else {
                            CLOCKWISE_ANGLE unused2 = Accelerometer.f106079d = CLOCKWISE_ANGLE.Deg180;
                            return;
                        }
                    }
                    if (f12 > 0.0f) {
                        CLOCKWISE_ANGLE unused3 = Accelerometer.f106079d = CLOCKWISE_ANGLE.Deg90;
                    } else {
                        CLOCKWISE_ANGLE unused4 = Accelerometer.f106079d = CLOCKWISE_ANGLE.Deg270;
                    }
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }
    }

    public static int getDirection() {
        return f106079d.getValue();
    }

    public void start() {
        if (this.f106081b) {
            return;
        }
        this.f106081b = true;
        f106079d = CLOCKWISE_ANGLE.Deg0;
        SensorManager sensorManager = this.f106080a;
        sensorManager.registerListener(this.f106082c, sensorManager.getDefaultSensor(1), 3);
    }

    public void stop() {
        if (this.f106081b) {
            this.f106081b = false;
            this.f106080a.unregisterListener(this.f106082c);
        }
    }

    public Accelerometer(Context context) {
        this.f106080a = null;
        this.f106080a = (SensorManager) context.getSystemService(C30777bt.f117979ac);
        f106079d = CLOCKWISE_ANGLE.Deg0;
    }
}
