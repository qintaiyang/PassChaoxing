package com.baidu.location.p137d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import androidx.core.app.NotificationCompat;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.BDNotifyListener;
import com.baidu.location.Jni;
import com.baidu.location.LocationClient;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.baidu.location.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4708a {

    /* renamed from: e */
    private LocationClient f11223e;

    /* renamed from: f */
    private Context f11224f;

    /* renamed from: k */
    private AlarmManager f11229k;

    /* renamed from: l */
    private a f11230l;

    /* renamed from: m */
    private b f11231m;

    /* renamed from: n */
    private boolean f11232n;

    /* renamed from: a */
    private ArrayList<BDNotifyListener> f11219a = null;

    /* renamed from: b */
    private float f11220b = Float.MAX_VALUE;

    /* renamed from: c */
    private BDLocation f11221c = null;

    /* renamed from: d */
    private long f11222d = 0;

    /* renamed from: g */
    private int f11225g = 0;

    /* renamed from: h */
    private long f11226h = 0;

    /* renamed from: i */
    private boolean f11227i = false;

    /* renamed from: j */
    private PendingIntent f11228j = null;

    /* renamed from: com.baidu.location.d.a$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C4708a.this.f11219a == null || C4708a.this.f11219a.isEmpty()) {
                return;
            }
            C4708a.this.f11223e.requestNotifyLocation();
        }
    }

    /* renamed from: com.baidu.location.d.a$b */
    public class b implements BDLocationListener {
        public b() {
        }

        @Override // com.baidu.location.BDLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (C4708a.this.f11219a == null || C4708a.this.f11219a.size() <= 0) {
                return;
            }
            C4708a.this.m13281a(bDLocation);
        }
    }

    /* renamed from: a */
    public int m13286a(BDNotifyListener bDNotifyListener) {
        if (this.f11219a == null) {
            this.f11219a = new ArrayList<>();
        }
        this.f11219a.add(bDNotifyListener);
        bDNotifyListener.isAdded = true;
        bDNotifyListener.mNotifyCache = this;
        if (!this.f11232n) {
            this.f11224f.registerReceiver(this.f11230l, new IntentFilter("android.com.baidu.location.TIMER.NOTIFY"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f11232n = true;
        }
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return 1;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.f11221c == null || System.currentTimeMillis() - this.f11222d > 30000) {
            this.f11223e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.f11221c.getLatitude(), this.f11221c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.f11221c.getRadius();
            if (radius <= 0.0f) {
                int i11 = bDNotifyListener.mNotified;
                if (i11 < 3) {
                    bDNotifyListener.mNotified = i11 + 1;
                    bDNotifyListener.onNotify(this.f11221c, fArr[0]);
                    if (bDNotifyListener.mNotified < 3) {
                        this.f11227i = true;
                    }
                }
            } else if (radius < this.f11220b) {
                this.f11220b = radius;
            }
        }
        m13285c();
        return 1;
    }

    /* renamed from: c */
    public int m13289c(BDNotifyListener bDNotifyListener) {
        PendingIntent pendingIntent;
        ArrayList<BDNotifyListener> arrayList = this.f11219a;
        if (arrayList == null) {
            return 0;
        }
        if (arrayList.contains(bDNotifyListener)) {
            this.f11219a.remove(bDNotifyListener);
        }
        if (this.f11219a.size() != 0 || (pendingIntent = this.f11228j) == null) {
            return 1;
        }
        this.f11229k.cancel(pendingIntent);
        return 1;
    }

    /* renamed from: c */
    private void m13285c() {
        if (m13284b()) {
            float f11 = this.f11220b;
            int i11 = 10000;
            int i12 = f11 > 5000.0f ? 600000 : f11 > 1000.0f ? 120000 : f11 > 500.0f ? 60000 : 10000;
            if (this.f11227i) {
                this.f11227i = false;
            } else {
                i11 = i12;
            }
            int i13 = this.f11225g;
            if (i13 != 0) {
                if (i11 > (this.f11226h + i13) - System.currentTimeMillis()) {
                    return;
                }
            }
            this.f11225g = i11;
            this.f11226h = System.currentTimeMillis();
            m13280a(this.f11225g);
        }
    }

    /* renamed from: b */
    public void m13288b(BDNotifyListener bDNotifyListener) {
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.f11221c == null || System.currentTimeMillis() - this.f11222d > 300000) {
            this.f11223e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.f11221c.getLatitude(), this.f11221c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.f11221c.getRadius();
            if (radius <= 0.0f) {
                int i11 = bDNotifyListener.mNotified;
                if (i11 < 3) {
                    bDNotifyListener.mNotified = i11 + 1;
                    bDNotifyListener.onNotify(this.f11221c, fArr[0]);
                    if (bDNotifyListener.mNotified < 3) {
                        this.f11227i = true;
                    }
                }
            } else if (radius < this.f11220b) {
                this.f11220b = radius;
            }
        }
        m13285c();
    }

    public C4708a(Context context, LocationClient locationClient) {
        this.f11223e = null;
        this.f11224f = null;
        this.f11229k = null;
        this.f11230l = null;
        b bVar = new b();
        this.f11231m = bVar;
        this.f11232n = false;
        this.f11224f = context;
        this.f11223e = locationClient;
        locationClient.registerNotifyLocationListener(bVar);
        this.f11229k = (AlarmManager) this.f11224f.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f11230l = new a();
        this.f11232n = false;
    }

    /* renamed from: b */
    private boolean m13284b() {
        ArrayList<BDNotifyListener> arrayList = this.f11219a;
        boolean z11 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<BDNotifyListener> it = this.f11219a.iterator();
            while (it.hasNext()) {
                if (it.next().mNotified < 3) {
                    z11 = true;
                }
            }
        }
        return z11;
    }

    /* renamed from: a */
    public void m13287a() {
        PendingIntent pendingIntent = this.f11228j;
        if (pendingIntent != null) {
            this.f11229k.cancel(pendingIntent);
        }
        this.f11221c = null;
        this.f11222d = 0L;
        if (this.f11232n) {
            this.f11224f.unregisterReceiver(this.f11230l);
        }
        this.f11232n = false;
    }

    /* renamed from: a */
    private void m13280a(long j11) {
        try {
            PendingIntent pendingIntent = this.f11228j;
            if (pendingIntent != null) {
                this.f11229k.cancel(pendingIntent);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.f11224f, 0, new Intent("android.com.baidu.location.TIMER.NOTIFY"), 201326592);
            this.f11228j = broadcast;
            if (broadcast == null) {
                return;
            }
            this.f11229k.set(0, System.currentTimeMillis() + j11, this.f11228j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13281a(BDLocation bDLocation) {
        if (bDLocation.getLocType() != 61 && bDLocation.getLocType() != 161 && bDLocation.getLocType() != 65) {
            m13280a(120000L);
            return;
        }
        if (System.currentTimeMillis() - this.f11222d < 5000 || this.f11219a == null) {
            return;
        }
        this.f11221c = bDLocation;
        this.f11222d = System.currentTimeMillis();
        float[] fArr = new float[1];
        Iterator<BDNotifyListener> it = this.f11219a.iterator();
        float f11 = Float.MAX_VALUE;
        while (it.hasNext()) {
            BDNotifyListener next = it.next();
            Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), next.mLatitudeC, next.mLongitudeC, fArr);
            float radius = (fArr[0] - next.mRadius) - bDLocation.getRadius();
            if (radius <= 0.0f) {
                int i11 = next.mNotified;
                if (i11 < 3) {
                    next.mNotified = i11 + 1;
                    next.onNotify(bDLocation, fArr[0]);
                    if (next.mNotified < 3) {
                        this.f11227i = true;
                    }
                }
            } else if (radius < f11) {
                f11 = radius;
            }
        }
        if (f11 < this.f11220b) {
            this.f11220b = f11;
        }
        this.f11225g = 0;
        m13285c();
    }
}
