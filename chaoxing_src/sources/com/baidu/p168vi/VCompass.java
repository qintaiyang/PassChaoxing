package com.baidu.p168vi;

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
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VCompass {

    /* renamed from: a */
    @SuppressLint({"HandlerLeak"})
    private static final Handler f13706a = new HandlerC4838a();

    /* renamed from: c */
    private float f13708c;

    /* renamed from: b */
    private SensorManager f13707b = null;

    /* renamed from: d */
    private float f13709d = 2.0f;

    /* renamed from: e */
    private int f13710e = 0;

    /* renamed from: f */
    private SensorEventListener f13711f = new C4839b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.VCompass$b */
    public class C4839b implements SensorEventListener {
        public C4839b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() != 3) {
                return;
            }
            VCompass.this.updateCompass((int) VCompass.this.m13661a(sensorEvent.values[0]));
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i9) {
        }
    }

    /* renamed from: a */
    private float m13662a(float f10, float f11, float f12) {
        float f13 = f10 - f11;
        return (f13 > 180.0f || f13 < -180.0f) ? f11 : (f13 < (-f12) || f12 < f13) ? (f10 + f11) / 2.0f : f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void updateCompass(int i9);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.vi.VCompass$a */
    public static class HandlerC4838a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            VCompass vCompass = (VCompass) message.obj;
            if (vCompass == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i9 = message.what;
            if (i9 != 1) {
                if (i9 == 2) {
                    vCompass.f13707b.unregisterListener(vCompass.f13711f);
                }
            } else {
                Context context = VIContext.getContext();
                if (vCompass.f13707b == null) {
                    vCompass.f13707b = (SensorManager) context.getSystemService("sensor");
                }
                List<Sensor> sensorList = vCompass.f13707b.getSensorList(3);
                if (sensorList.size() > 0) {
                    vCompass.f13707b.registerListener(vCompass.f13711f, sensorList.get(0), 1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m13661a(float f10) {
        float fM13662a = m13662a(this.f13708c, f10, this.f13709d);
        this.f13708c = fM13662a;
        return fM13662a;
    }
}
