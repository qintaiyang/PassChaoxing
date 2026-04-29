package com.baidu.location.indoor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.indoor.mapversion.C4820a;
import com.umeng.analytics.pro.C30777bt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.baidu.location.indoor.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4817k {

    /* renamed from: c */
    private SensorManager f12203c;

    /* renamed from: d */
    private int f12204d;

    /* renamed from: e */
    private Sensor f12205e;

    /* renamed from: f */
    private Sensor f12206f;

    /* renamed from: b */
    private Set<b> f12202b = Collections.synchronizedSet(new HashSet());

    /* renamed from: g */
    private boolean f12207g = true;

    /* renamed from: h */
    private float[] f12208h = new float[3];

    /* renamed from: i */
    private float[] f12209i = new float[9];

    /* renamed from: j */
    private float f12210j = -1.0f;

    /* renamed from: k */
    private int f12211k = 0;

    /* renamed from: l */
    private String f12212l = null;

    /* renamed from: m */
    private long f12213m = 0;

    /* renamed from: n */
    private long f12214n = 3000;

    /* renamed from: o */
    private ArrayList<Long> f12215o = new ArrayList<>();

    /* renamed from: a */
    public SensorEventListener f12201a = new SensorEventListener() { // from class: com.baidu.location.indoor.k.1
        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            String strM14159a;
            int type = sensorEvent.sensor.getType();
            if (type != 1) {
                if (type != 11) {
                    return;
                }
                SensorManager.getRotationMatrixFromVector(C4817k.this.f12209i, (float[]) sensorEvent.values.clone());
                SensorManager.getOrientation(C4817k.this.f12209i, C4817k.this.f12208h);
                float[] fArr = new float[3];
                double degrees = Math.toDegrees(C4817k.this.f12208h[0]);
                if (degrees < 0.0d) {
                    fArr[2] = ((float) (degrees + 360.0d)) % 360.0f;
                } else {
                    fArr[2] = (float) degrees;
                }
                C4817k.this.f12210j = fArr[2];
                fArr[0] = (float) Math.toDegrees(C4817k.this.f12208h[1]);
                fArr[1] = (float) Math.toDegrees(C4817k.this.f12208h[2]);
                if (C4817k.this.f12207g && C4820a.m14162c()) {
                    C4820a.m14159a(5, fArr, System.currentTimeMillis());
                    return;
                }
                return;
            }
            float[] fArr2 = (float[]) sensorEvent.values.clone();
            C4817k.this.f12213m = System.currentTimeMillis();
            if (!C4817k.this.f12207g || !C4820a.m14162c() || (strM14159a = C4820a.m14159a(1, fArr2, System.currentTimeMillis())) == null || strM14159a.length() <= 1) {
                return;
            }
            float fM14163d = C4820a.m14163d();
            if (fM14163d > 0.01f) {
                C4817k.m14124b(C4817k.this);
            }
            try {
                synchronized (C4817k.this.f12202b) {
                    try {
                        Iterator it = C4817k.this.f12202b.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).mo14076a(fM14163d, C4817k.this.f12210j, C4817k.this.f12210j, System.currentTimeMillis(), strM14159a);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }
    };

    /* renamed from: com.baidu.location.indoor.k$a */
    public static class a {

        /* renamed from: a */
        private static C4817k f12217a = new C4817k();
    }

    /* renamed from: com.baidu.location.indoor.k$b */
    public interface b {
        /* renamed from: a */
        void mo14076a(double d11, double d12, double d13, long j11, String str);
    }

    /* renamed from: e */
    private void m14127e() {
        int iIntValue;
        try {
            List<Sensor> sensorList = this.f12203c.getSensorList(-1);
            HashMap map = new HashMap();
            map.put(1, 0);
            map.put(10, 1);
            map.put(9, 2);
            map.put(4, 3);
            map.put(2, 4);
            map.put(11, 5);
            map.put(6, 6);
            map.put(14, 7);
            map.put(16, 8);
            int size = map.size();
            char[] cArr = new char[size];
            for (int i11 = 0; i11 < size; i11++) {
                cArr[i11] = '0';
            }
            Iterator<Sensor> it = sensorList.iterator();
            while (it.hasNext()) {
                int type = it.next().getType();
                if (map.get(Integer.valueOf(type)) != null && (iIntValue = ((Integer) map.get(Integer.valueOf(type))).intValue()) < size) {
                    cArr[iIntValue] = '1';
                }
            }
            this.f12212l = new String(cArr);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public synchronized int m14131b() {
        return this.f12211k;
    }

    /* renamed from: c */
    public double m14133c() {
        return this.f12210j;
    }

    /* renamed from: b */
    public static /* synthetic */ int m14124b(C4817k c4817k) {
        int i11 = c4817k.f12211k;
        c4817k.f12211k = i11 + 1;
        return i11;
    }

    /* renamed from: d */
    public String m14134d() {
        return this.f12212l;
    }

    public C4817k() {
        m14122a(ServiceC4716f.getServiceContext(), 1);
    }

    /* renamed from: a */
    public static C4817k m14121a() {
        return a.f12217a;
    }

    /* renamed from: b */
    public void m14132b(b bVar) {
        synchronized (this.f12202b) {
            try {
                if (this.f12202b.contains(bVar)) {
                    this.f12202b.remove(bVar);
                }
                if (this.f12202b.size() == 0) {
                    try {
                        this.f12203c.unregisterListener(this.f12201a);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (C4820a.m14162c()) {
                        C4820a.m14161b();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private void m14122a(Context context, int i11) {
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService(C30777bt.f117979ac);
            this.f12203c = sensorManager;
            this.f12204d = i11;
            this.f12205e = sensorManager.getDefaultSensor(1);
            this.f12206f = this.f12203c.getDefaultSensor(11);
            m14127e();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m14130a(b bVar) {
        synchronized (this.f12202b) {
            try {
                if (!this.f12202b.contains(bVar)) {
                    this.f12202b.add(bVar);
                }
                if (this.f12202b.size() == 1) {
                    Sensor sensor = this.f12205e;
                    if (sensor != null) {
                        try {
                            this.f12203c.registerListener(this.f12201a, sensor, this.f12204d);
                        } catch (Exception unused) {
                            this.f12207g = false;
                        }
                        if (C4820a.m14162c()) {
                            C4820a.m14160a();
                        }
                    }
                    Sensor sensor2 = this.f12206f;
                    if (sensor2 != null) {
                        try {
                            this.f12203c.registerListener(this.f12201a, sensor2, this.f12204d);
                        } catch (Exception unused2) {
                            this.f12207g = false;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
