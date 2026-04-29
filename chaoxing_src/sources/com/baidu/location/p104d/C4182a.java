package com.baidu.location.p104d;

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
public class C4182a {

    /* renamed from: e */
    private LocationClient f9496e;

    /* renamed from: f */
    private Context f9497f;

    /* renamed from: k */
    private AlarmManager f9502k;

    /* renamed from: l */
    private a f9503l;

    /* renamed from: m */
    private b f9504m;

    /* renamed from: n */
    private boolean f9505n;

    /* renamed from: a */
    private ArrayList<BDNotifyListener> f9492a = null;

    /* renamed from: b */
    private float f9493b = Float.MAX_VALUE;

    /* renamed from: c */
    private BDLocation f9494c = null;

    /* renamed from: d */
    private long f9495d = 0;

    /* renamed from: g */
    private int f9498g = 0;

    /* renamed from: h */
    private long f9499h = 0;

    /* renamed from: i */
    private boolean f9500i = false;

    /* renamed from: j */
    private PendingIntent f9501j = null;

    /* renamed from: com.baidu.location.d.a$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C4182a.this.f9492a == null || C4182a.this.f9492a.isEmpty()) {
                return;
            }
            C4182a.this.f9496e.requestNotifyLocation();
        }
    }

    /* renamed from: com.baidu.location.d.a$b */
    public class b implements BDLocationListener {
        public b() {
        }

        @Override // com.baidu.location.BDLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (C4182a.this.f9492a == null || C4182a.this.f9492a.size() <= 0) {
                return;
            }
            C4182a.this.m10000a(bDLocation);
        }
    }

    /* renamed from: a */
    public int m10005a(BDNotifyListener bDNotifyListener) {
        if (this.f9492a == null) {
            this.f9492a = new ArrayList<>();
        }
        this.f9492a.add(bDNotifyListener);
        bDNotifyListener.isAdded = true;
        bDNotifyListener.mNotifyCache = this;
        if (!this.f9505n) {
            this.f9497f.registerReceiver(this.f9503l, new IntentFilter("android.com.baidu.location.TIMER.NOTIFY"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f9505n = true;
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
        if (this.f9494c == null || System.currentTimeMillis() - this.f9495d > 30000) {
            this.f9496e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.f9494c.getLatitude(), this.f9494c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.f9494c.getRadius();
            if (radius <= 0.0f) {
                int i9 = bDNotifyListener.mNotified;
                if (i9 < 3) {
                    bDNotifyListener.mNotified = i9 + 1;
                    bDNotifyListener.onNotify(this.f9494c, fArr[0]);
                    if (bDNotifyListener.mNotified < 3) {
                        this.f9500i = true;
                    }
                }
            } else if (radius < this.f9493b) {
                this.f9493b = radius;
            }
        }
        m10004c();
        return 1;
    }

    /* renamed from: c */
    public int m10008c(BDNotifyListener bDNotifyListener) {
        PendingIntent pendingIntent;
        ArrayList<BDNotifyListener> arrayList = this.f9492a;
        if (arrayList == null) {
            return 0;
        }
        if (arrayList.contains(bDNotifyListener)) {
            this.f9492a.remove(bDNotifyListener);
        }
        if (this.f9492a.size() != 0 || (pendingIntent = this.f9501j) == null) {
            return 1;
        }
        this.f9502k.cancel(pendingIntent);
        return 1;
    }

    /* renamed from: c */
    private void m10004c() {
        if (m10003b()) {
            float f10 = this.f9493b;
            int i9 = 10000;
            int i10 = f10 > 5000.0f ? 600000 : f10 > 1000.0f ? 120000 : f10 > 500.0f ? 60000 : 10000;
            if (this.f9500i) {
                this.f9500i = false;
            } else {
                i9 = i10;
            }
            int i11 = this.f9498g;
            if (i11 != 0) {
                if (i9 > (this.f9499h + i11) - System.currentTimeMillis()) {
                    return;
                }
            }
            this.f9498g = i9;
            this.f9499h = System.currentTimeMillis();
            m9999a(this.f9498g);
        }
    }

    /* renamed from: b */
    public void m10007b(BDNotifyListener bDNotifyListener) {
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.f9494c == null || System.currentTimeMillis() - this.f9495d > 300000) {
            this.f9496e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.f9494c.getLatitude(), this.f9494c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.f9494c.getRadius();
            if (radius <= 0.0f) {
                int i9 = bDNotifyListener.mNotified;
                if (i9 < 3) {
                    bDNotifyListener.mNotified = i9 + 1;
                    bDNotifyListener.onNotify(this.f9494c, fArr[0]);
                    if (bDNotifyListener.mNotified < 3) {
                        this.f9500i = true;
                    }
                }
            } else if (radius < this.f9493b) {
                this.f9493b = radius;
            }
        }
        m10004c();
    }

    public C4182a(Context context, LocationClient locationClient) {
        this.f9496e = null;
        this.f9497f = null;
        this.f9502k = null;
        this.f9503l = null;
        b bVar = new b();
        this.f9504m = bVar;
        this.f9505n = false;
        this.f9497f = context;
        this.f9496e = locationClient;
        locationClient.registerNotifyLocationListener(bVar);
        this.f9502k = (AlarmManager) this.f9497f.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f9503l = new a();
        this.f9505n = false;
    }

    /* renamed from: b */
    private boolean m10003b() {
        ArrayList<BDNotifyListener> arrayList = this.f9492a;
        boolean z9 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<BDNotifyListener> it = this.f9492a.iterator();
            while (it.hasNext()) {
                if (it.next().mNotified < 3) {
                    z9 = true;
                }
            }
        }
        return z9;
    }

    /* renamed from: a */
    public void m10006a() {
        PendingIntent pendingIntent = this.f9501j;
        if (pendingIntent != null) {
            this.f9502k.cancel(pendingIntent);
        }
        this.f9494c = null;
        this.f9495d = 0L;
        if (this.f9505n) {
            this.f9497f.unregisterReceiver(this.f9503l);
        }
        this.f9505n = false;
    }

    /* renamed from: a */
    private void m9999a(long j9) {
        try {
            PendingIntent pendingIntent = this.f9501j;
            if (pendingIntent != null) {
                this.f9502k.cancel(pendingIntent);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.f9497f, 0, new Intent("android.com.baidu.location.TIMER.NOTIFY"), 201326592);
            this.f9501j = broadcast;
            if (broadcast == null) {
                return;
            }
            this.f9502k.set(0, System.currentTimeMillis() + j9, this.f9501j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10000a(BDLocation bDLocation) {
        if (bDLocation.getLocType() != 61 && bDLocation.getLocType() != 161 && bDLocation.getLocType() != 65) {
            m9999a(120000L);
            return;
        }
        if (System.currentTimeMillis() - this.f9495d < 5000 || this.f9492a == null) {
            return;
        }
        this.f9494c = bDLocation;
        this.f9495d = System.currentTimeMillis();
        float[] fArr = new float[1];
        Iterator<BDNotifyListener> it = this.f9492a.iterator();
        float f10 = Float.MAX_VALUE;
        while (it.hasNext()) {
            BDNotifyListener next = it.next();
            Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), next.mLatitudeC, next.mLongitudeC, fArr);
            float radius = (fArr[0] - next.mRadius) - bDLocation.getRadius();
            if (radius <= 0.0f) {
                int i9 = next.mNotified;
                if (i9 < 3) {
                    next.mNotified = i9 + 1;
                    next.onNotify(bDLocation, fArr[0]);
                    if (next.mNotified < 3) {
                        this.f9500i = true;
                    }
                }
            } else if (radius < f10) {
                f10 = radius;
            }
        }
        if (f10 < this.f9493b) {
            this.f9493b = f10;
        }
        this.f9498g = 0;
        m10004c();
    }
}
