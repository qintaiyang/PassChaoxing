package us;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.chaoxing.library.app.C8104e;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: us.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40562a {

    /* renamed from: a */
    public SensorManager f147962a;

    /* renamed from: b */
    public b f147963b;

    /* renamed from: c */
    public SensorEventListener f147964c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: us.a$a */
    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            try {
                if (sensorEvent.sensor.getType() != 4 || C40562a.this.f147963b == null) {
                    return;
                }
                float[] fArr = (float[]) sensorEvent.values.clone();
                C40562a.this.f147963b.mo92164a(-fArr[0], -fArr[1], -fArr[2]);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: us.a$b */
    public interface b {
        /* renamed from: a */
        void mo92164a(double d11, double d12, double d13);
    }

    /* renamed from: b */
    public void m165039b(b bVar) {
        this.f147963b = bVar;
        if (this.f147962a == null) {
            this.f147962a = (SensorManager) C8104e.m30969l().m30979m().getSystemService(C30777bt.f117979ac);
        }
        this.f147962a.registerListener(this.f147964c, this.f147962a.getDefaultSensor(4), 1);
    }

    /* renamed from: c */
    public void m165040c() {
        SensorManager sensorManager = this.f147962a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f147964c);
        }
        this.f147962a = null;
        this.f147963b = null;
    }
}
