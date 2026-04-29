package com.baidu.location.indoor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.alipay.sdk.app.PayTask;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.indoor.mapversion.C4294a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.baidu.location.indoor.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4291k {

    /* renamed from: c */
    private SensorManager f10476c;

    /* renamed from: d */
    private int f10477d;

    /* renamed from: e */
    private Sensor f10478e;

    /* renamed from: f */
    private Sensor f10479f;

    /* renamed from: b */
    private Set<b> f10475b = Collections.synchronizedSet(new HashSet());

    /* renamed from: g */
    private boolean f10480g = true;

    /* renamed from: h */
    private float[] f10481h = new float[3];

    /* renamed from: i */
    private float[] f10482i = new float[9];

    /* renamed from: j */
    private float f10483j = -1.0f;

    /* renamed from: k */
    private int f10484k = 0;

    /* renamed from: l */
    private String f10485l = null;

    /* renamed from: m */
    private long f10486m = 0;

    /* renamed from: n */
    private long f10487n = PayTask.f7964j;

    /* renamed from: o */
    private ArrayList<Long> f10488o = new ArrayList<>();

    /* renamed from: a */
    public SensorEventListener f10474a = new SensorEventListener() { // from class: com.baidu.location.indoor.k.1
        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            String strM10878a;
            int type = sensorEvent.sensor.getType();
            if (type != 1) {
                if (type != 11) {
                    return;
                }
                SensorManager.getRotationMatrixFromVector(C4291k.this.f10482i, (float[]) sensorEvent.values.clone());
                SensorManager.getOrientation(C4291k.this.f10482i, C4291k.this.f10481h);
                float[] fArr = new float[3];
                double degrees = Math.toDegrees(C4291k.this.f10481h[0]);
                if (degrees < 0.0d) {
                    fArr[2] = ((float) (degrees + 360.0d)) % 360.0f;
                } else {
                    fArr[2] = (float) degrees;
                }
                C4291k.this.f10483j = fArr[2];
                fArr[0] = (float) Math.toDegrees(C4291k.this.f10481h[1]);
                fArr[1] = (float) Math.toDegrees(C4291k.this.f10481h[2]);
                if (C4291k.this.f10480g && C4294a.m10881c()) {
                    C4294a.m10878a(5, fArr, System.currentTimeMillis());
                    return;
                }
                return;
            }
            float[] fArr2 = (float[]) sensorEvent.values.clone();
            C4291k.this.f10486m = System.currentTimeMillis();
            if (!C4291k.this.f10480g || !C4294a.m10881c() || (strM10878a = C4294a.m10878a(1, fArr2, System.currentTimeMillis())) == null || strM10878a.length() <= 1) {
                return;
            }
            float fM10882d = C4294a.m10882d();
            if (fM10882d > 0.01f) {
                C4291k.m10843b(C4291k.this);
            }
            try {
                synchronized (C4291k.this.f10475b) {
                    try {
                        Iterator it = C4291k.this.f10475b.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).mo10795a(fM10882d, C4291k.this.f10483j, C4291k.this.f10483j, System.currentTimeMillis(), strM10878a);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i9) {
        }
    };

    /* renamed from: com.baidu.location.indoor.k$a */
    public static class a {

        /* renamed from: a */
        private static C4291k f10490a = new C4291k();
    }

    /* renamed from: com.baidu.location.indoor.k$b */
    public interface b {
        /* renamed from: a */
        void mo10795a(double d10, double d11, double d12, long j9, String str);
    }

    /* renamed from: e */
    private void m10846e() {
        int iIntValue;
        try {
            List<Sensor> sensorList = this.f10476c.getSensorList(-1);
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
            for (int i9 = 0; i9 < size; i9++) {
                cArr[i9] = '0';
            }
            Iterator<Sensor> it = sensorList.iterator();
            while (it.hasNext()) {
                int type = it.next().getType();
                if (map.get(Integer.valueOf(type)) != null && (iIntValue = ((Integer) map.get(Integer.valueOf(type))).intValue()) < size) {
                    cArr[iIntValue] = '1';
                }
            }
            this.f10485l = new String(cArr);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: b */
    public synchronized int m10850b() {
        return this.f10484k;
    }

    /* renamed from: c */
    public double m10852c() {
        return this.f10483j;
    }

    /* renamed from: b */
    public static /* synthetic */ int m10843b(C4291k c4291k) {
        int i9 = c4291k.f10484k;
        c4291k.f10484k = i9 + 1;
        return i9;
    }

    /* renamed from: d */
    public String m10853d() {
        return this.f10485l;
    }

    public C4291k() {
        m10841a(ServiceC4190f.getServiceContext(), 1);
    }

    /* renamed from: a */
    public static C4291k m10840a() {
        return a.f10490a;
    }

    /* renamed from: b */
    public void m10851b(b bVar) {
        synchronized (this.f10475b) {
            try {
                if (this.f10475b.contains(bVar)) {
                    this.f10475b.remove(bVar);
                }
                if (this.f10475b.size() == 0) {
                    try {
                        this.f10476c.unregisterListener(this.f10474a);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (C4294a.m10881c()) {
                        C4294a.m10880b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m10841a(Context context, int i9) {
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.f10476c = sensorManager;
            this.f10477d = i9;
            this.f10478e = sensorManager.getDefaultSensor(1);
            this.f10479f = this.f10476c.getDefaultSensor(11);
            m10846e();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m10849a(b bVar) {
        synchronized (this.f10475b) {
            try {
                if (!this.f10475b.contains(bVar)) {
                    this.f10475b.add(bVar);
                }
                if (this.f10475b.size() == 1) {
                    Sensor sensor = this.f10478e;
                    if (sensor != null) {
                        try {
                            this.f10476c.registerListener(this.f10474a, sensor, this.f10477d);
                        } catch (Exception unused) {
                            this.f10480g = false;
                        }
                        if (C4294a.m10881c()) {
                            C4294a.m10879a();
                        }
                    }
                    Sensor sensor2 = this.f10479f;
                    if (sensor2 != null) {
                        try {
                            this.f10476c.registerListener(this.f10474a, sensor2, this.f10477d);
                        } catch (Exception unused2) {
                            this.f10480g = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
