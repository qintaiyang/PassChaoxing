package com.baidu.p201vi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VCompass {

    /* renamed from: a */
    @SuppressLint({"HandlerLeak"})
    private static final Handler f15433a = new HandlerC5364a();

    /* renamed from: c */
    private float f15435c;

    /* renamed from: b */
    private SensorManager f15434b = null;

    /* renamed from: d */
    private float f15436d = 2.0f;

    /* renamed from: e */
    private int f15437e = 0;

    /* renamed from: f */
    private SensorEventListener f15438f = new C5365b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.VCompass$b */
    public class C5365b implements SensorEventListener {
        public C5365b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() != 3) {
                return;
            }
            VCompass.this.updateCompass((int) VCompass.this.m16942a(sensorEvent.values[0]));
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }
    }

    /* renamed from: a */
    private float m16943a(float f11, float f12, float f13) {
        float f14 = f11 - f12;
        return (f14 > 180.0f || f14 < -180.0f) ? f12 : (f14 < (-f13) || f13 < f14) ? (f11 + f12) / 2.0f : f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void updateCompass(int i11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.vi.VCompass$a */
    public static class HandlerC5364a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            VCompass vCompass = (VCompass) message.obj;
            if (vCompass == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    vCompass.f15434b.unregisterListener(vCompass.f15438f);
                }
            } else {
                Context context = VIContext.getContext();
                if (vCompass.f15434b == null) {
                    vCompass.f15434b = (SensorManager) context.getSystemService(C30777bt.f117979ac);
                }
                List<Sensor> sensorList = vCompass.f15434b.getSensorList(3);
                if (sensorList.size() > 0) {
                    vCompass.f15434b.registerListener(vCompass.f15438f, sensorList.get(0), 1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m16942a(float f11) {
        float fM16943a = m16943a(this.f15435c, f11, this.f15436d);
        this.f15435c = fM16943a;
        return fM16943a;
    }
}
