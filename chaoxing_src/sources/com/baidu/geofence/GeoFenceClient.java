package com.baidu.geofence;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.geofence.model.C4637a;
import com.baidu.geofence.model.DPoint;
import com.baidu.geofence.p133a.C4632b;
import com.baidu.geofence.p133a.C4633c;
import com.baidu.geofence.p133a.C4634d;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.location.indoor.C4816j;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GeoFenceClient extends BDAbstractLocationListener implements C4634d.a {
    public static final String BD09LL = "bd09ll";
    public static final String BD09MC = "bd09mc";
    public static final String GCJ02 = "gcj02";
    public static final int GEOFENCE_IN = 1;
    public static final int GEOFENCE_IN_OUT = 4;
    public static final int GEOFENCE_IN_OUT_STAYED = 7;
    public static final int GEOFENCE_IN_STAYED = 5;
    public static final int GEOFENCE_OUT = 2;
    public static final int GEOFENCE_OUT_STAYED = 6;
    public static final int GEOFENCE_STAYED = 3;
    public static final String WGS84 = "wgs84";

    /* renamed from: y */
    private static Handler f10209y;

    /* renamed from: a */
    private String f10210a;

    /* renamed from: c */
    private GeoFenceListener f10212c;

    /* renamed from: e */
    private LocationClient f10214e;

    /* renamed from: f */
    private Intent f10215f;

    /* renamed from: g */
    private PendingIntent f10216g;

    /* renamed from: h */
    private Context f10217h;

    /* renamed from: l */
    private LocationClientOption f10221l;

    /* renamed from: o */
    private long f10224o;

    /* renamed from: b */
    private int f10211b = 600;

    /* renamed from: i */
    private int f10218i = 1;

    /* renamed from: j */
    private int f10219j = 1;

    /* renamed from: k */
    private boolean f10220k = true;

    /* renamed from: m */
    private boolean f10222m = false;

    /* renamed from: n */
    private boolean f10223n = false;

    /* renamed from: u */
    private int f10230u = Integer.MAX_VALUE;

    /* renamed from: v */
    private int f10231v = Integer.MAX_VALUE;

    /* renamed from: w */
    private int f10232w = Integer.MAX_VALUE;

    /* renamed from: d */
    private ArrayList<GeoFence> f10213d = new ArrayList<>();

    /* renamed from: x */
    private Map<String, Integer> f10233x = new HashMap();

    /* renamed from: p */
    private StringBuilder f10225p = new StringBuilder();

    /* renamed from: q */
    private StringBuilder f10226q = new StringBuilder();

    /* renamed from: r */
    private StringBuilder f10227r = new StringBuilder();

    /* renamed from: s */
    private StringBuilder f10228s = new StringBuilder();

    /* renamed from: t */
    private StringBuilder f10229t = new StringBuilder();

    /* renamed from: a */
    private long m12611a(long j11, long j12) {
        return (j12 - j11) / 1000;
    }

    /* renamed from: b */
    private int m12623b(String str) {
        return this.f10217h.getApplicationContext().getSharedPreferences("geofence", 0).getInt(str, 0);
    }

    /* renamed from: e */
    public static /* synthetic */ int m12635e(GeoFenceClient geoFenceClient) {
        int i11 = geoFenceClient.f10219j;
        geoFenceClient.f10219j = i11 + 1;
        return i11;
    }

    public void addGeoFence(DPoint dPoint, String str, float f11, String str2) {
        if (dPoint == null) {
            return;
        }
        StringBuilder sb2 = this.f10225p;
        sb2.append("[");
        sb2.append(dPoint.getLatitude());
        sb2.append(",");
        sb2.append(dPoint.getLongitude());
        sb2.append(",");
        sb2.append(str);
        sb2.append(",");
        sb2.append(f11);
        sb2.append(",");
        sb2.append(str2);
        sb2.append("]");
        m12619a("1", m12623b("1") + 1);
        if (TextUtils.isEmpty(str) || !m12622a(str) || f11 <= 0.0f || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.f10212c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        BDLocation bDLocationM12613a = m12613a(dPoint, str);
        if (Math.abs(bDLocationM12613a.getLatitude()) > 90.0d || Math.abs(bDLocationM12613a.getLongitude()) > 180.0d) {
            GeoFenceListener geoFenceListener2 = this.f10212c;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        DPoint dPoint2 = new DPoint(bDLocationM12613a.getLatitude(), bDLocationM12613a.getLongitude());
        Iterator<GeoFence> it = this.f10213d.iterator();
        while (it.hasNext()) {
            GeoFence next = it.next();
            if (next.getType() == 20 && next.getCenter().getLatitude() == dPoint2.getLatitude() && next.getCenter().getLongitude() == dPoint2.getLongitude() && next.getRadius() == f11) {
                this.f10212c.onGeoFenceCreateFinished(this.f10213d, 14, str2);
                return;
            }
        }
        GeoFence geoFence = new GeoFence();
        geoFence.setFenceType(20);
        geoFence.setActivatesAction(this.f10210a);
        if (!TextUtils.isEmpty(this.f10210a) && this.f10210a.contains("3")) {
            geoFence.setStayTime(this.f10211b);
        }
        geoFence.setCustomId(str2);
        int i11 = this.f10219j;
        this.f10219j = i11 + 1;
        geoFence.setFenceId(String.valueOf(i11));
        geoFence.setCenter(dPoint2);
        geoFence.setRadius(f11);
        m12616a(geoFence);
        this.f10213d.add(geoFence);
        this.f10233x.put(geoFence.getFenceId(), 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(geoFence);
        GeoFenceListener geoFenceListener3 = this.f10212c;
        if (geoFenceListener3 != null) {
            geoFenceListener3.onGeoFenceCreateFinished(arrayList, 7, str2);
        }
        this.f10223n = false;
        m12614a();
    }

    public void pauseGeoFence() {
        this.f10223n = true;
        this.f10220k = false;
        LocationClient locationClient = this.f10214e;
        if (locationClient == null || !locationClient.isStarted()) {
            return;
        }
        this.f10214e.stop();
    }

    public void removeGeoFence() {
        ArrayList<GeoFence> arrayList = this.f10213d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f10213d.clear();
        this.f10220k = false;
        this.f10219j = 1;
        this.f10233x.clear();
        LocationClient locationClient = this.f10214e;
        if (locationClient == null || !locationClient.isStarted()) {
            return;
        }
        this.f10214e.stop();
    }

    public void setActivateAction(int i11) {
        String str;
        if (i11 == 1) {
            str = "1";
        } else if (i11 == 2) {
            str = "2";
        } else if (i11 == 3) {
            str = "3";
        } else if (i11 == 4) {
            str = "12";
        } else if (i11 == 5) {
            str = "13";
        } else {
            if (i11 != 6) {
                if (i11 == 7) {
                    str = "123";
                }
                TextUtils.isEmpty(this.f10210a);
            }
            str = "23";
        }
        this.f10210a = str;
        TextUtils.isEmpty(this.f10210a);
    }

    /* renamed from: c */
    private void m12629c() {
        SharedPreferences.Editor editorEdit = this.f10217h.getApplicationContext().getSharedPreferences("geofence", 0).edit();
        editorEdit.putInt("1", 0);
        editorEdit.putInt("2", 0);
        editorEdit.putInt("3", 0);
        editorEdit.putInt("4", 0);
        editorEdit.putInt("5", 0);
        editorEdit.apply();
    }

    /* renamed from: d */
    private void m12633d() {
        if (!(m12623b("1") == 0 && m12623b("2") == 0 && m12623b("3") == 0 && m12623b("4") == 0 && m12623b("5") == 0) && m12611a(this.f10224o, System.currentTimeMillis()) > 60) {
            ArrayList<StringBuilder> arrayList = new ArrayList<>();
            arrayList.add(this.f10225p);
            arrayList.add(this.f10226q);
            arrayList.add(this.f10227r);
            arrayList.add(this.f10228s);
            arrayList.add(this.f10229t);
            C4634d c4634d = new C4634d();
            c4634d.m12668a(arrayList);
            c4634d.m12667a(this);
            c4634d.m12669a(new String[]{"circleFence:" + m12623b("1"), "polygonFence:" + m12623b("2"), "poiCircleFence:" + m12623b("3"), "poiRegionFence:" + m12623b("4"), "regionFence:" + m12623b("5")});
            this.f10224o = System.currentTimeMillis();
        }
    }

    /* renamed from: e */
    private void m12636e(GeoFence geoFence, BDLocation bDLocation) throws PendingIntent.CanceledException {
        if (geoFence.isIn() && !geoFence.isOut()) {
            geoFence.setEndTimeMillis(System.currentTimeMillis());
            geoFence.setOut(true);
        }
        if (!geoFence.isSend()) {
            m12620a(25, geoFence, bDLocation.getLocType());
            if (geoFence.getActivatesAction().contains("2")) {
                m12626b(geoFence, bDLocation);
            }
            geoFence.setStatus(25);
            geoFence.setSend(true);
            return;
        }
        if (this.f10233x.get(geoFence.getFenceId()).intValue() != 1 && geoFence.getActivatesAction().contains("2")) {
            m12626b(geoFence, bDLocation);
        }
        if (geoFence.getActivatesAction().contains("3") && geoFence.isIn() && m12611a(geoFence.getStartTimeMillis(), geoFence.getEndTimeMillis()) > geoFence.getStayTime()) {
            m12634d(geoFence, bDLocation);
        }
    }

    public static Handler getHandlerInstance() {
        if (f10209y == null) {
            f10209y = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(Looper.myLooper());
        }
        return f10209y;
    }

    public void addGeoFence(final String str, final String str2) {
        StringBuilder sb2 = this.f10229t;
        sb2.append("[");
        sb2.append(str);
        sb2.append(",");
        sb2.append(str2);
        sb2.append("]");
        m12619a("5", m12623b("5") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.f10212c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        Iterator<GeoFence> it = this.f10213d.iterator();
        while (it.hasNext()) {
            GeoFence next = it.next();
            if (next.getType() == 23 && TextUtils.equals(next.getRegion(), str)) {
                GeoFenceListener geoFenceListener2 = this.f10212c;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 14, str2);
                    return;
                }
                return;
            }
        }
        C4632b c4632b = new C4632b(str, this.f10217h);
        c4632b.m12651a(this.f10212c);
        c4632b.m12652a(new C4632b.a() { // from class: com.baidu.geofence.GeoFenceClient.3
            @Override // com.baidu.geofence.p133a.C4632b.a
            /* renamed from: a */
            public void mo12642a(int i11) {
                if (i11 != 0) {
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 13, str2);
                        return;
                    }
                    return;
                }
                GeoFence geoFence = new GeoFence();
                geoFence.setFenceType(23);
                geoFence.setRegion(str);
                geoFence.setKeyWord(str);
                geoFence.setCustomId(str2);
                geoFence.setActivatesAction(GeoFenceClient.this.f10210a);
                if (!TextUtils.isEmpty(GeoFenceClient.this.f10210a) && GeoFenceClient.this.f10210a.contains("3")) {
                    geoFence.setStayTime(GeoFenceClient.this.f10211b);
                }
                geoFence.setFenceId(String.valueOf(GeoFenceClient.m12635e(GeoFenceClient.this)));
                GeoFenceClient.this.m12616a(geoFence);
                GeoFenceClient.this.f10213d.add(geoFence);
                GeoFenceClient.this.f10233x.put(geoFence.getFenceId(), 2);
                ArrayList arrayList = new ArrayList();
                arrayList.add(geoFence);
                if (GeoFenceClient.this.f10212c != null) {
                    GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(arrayList, 7, str2);
                }
                if (!TextUtils.equals(GeoFenceClient.this.f10221l.getAddrType(), "all") && GeoFenceClient.this.f10214e != null) {
                    GeoFenceClient.this.f10221l.setIsNeedAddress(true);
                    GeoFenceClient.this.f10214e.setLocOption(GeoFenceClient.this.f10221l);
                }
                GeoFenceClient.this.f10223n = false;
                GeoFenceClient.this.m12614a();
            }
        });
    }

    public void createPendingIntent(String str) {
        this.f10215f = new Intent(str);
    }

    public List<GeoFence> getAllGeoFence() {
        return this.f10213d;
    }

    public void isHighAccuracyLoc(boolean z11) {
        this.f10222m = z11;
    }

    public boolean isPause() {
        LocationClient locationClient = this.f10214e;
        return (locationClient == null || this.f10220k || locationClient.isStarted()) ? false : true;
    }

    public boolean removeGeoFence(GeoFence geoFence) {
        ArrayList<GeoFence> arrayList;
        if (geoFence != null && (arrayList = this.f10213d) != null && !arrayList.isEmpty()) {
            Iterator<GeoFence> it = this.f10213d.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getFenceId(), geoFence.getFenceId())) {
                    this.f10213d.remove(geoFence);
                    return true;
                }
            }
        }
        return false;
    }

    public void resumeGeoFence() {
        ArrayList<GeoFence> arrayList = this.f10213d;
        if (arrayList == null || arrayList.size() == 0 || m12627b() || !isPause()) {
            return;
        }
        this.f10220k = true;
        this.f10223n = false;
        m12614a();
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        this.f10212c = geoFenceListener;
    }

    public void setStayTime(int i11) {
        this.f10211b = i11;
    }

    public void setTriggerCount(int i11, int i12, int i13) {
        if (TextUtils.isEmpty(this.f10210a)) {
            return;
        }
        if (this.f10210a.contains("1")) {
            if (i11 < 1) {
                this.f10230u = 1;
            } else {
                this.f10230u = i11;
            }
        }
        if (this.f10210a.contains("2")) {
            if (i12 < 1) {
                this.f10231v = 1;
            } else {
                this.f10231v = i12;
            }
        }
        if (this.f10210a.contains("3")) {
            if (i13 < 1) {
                this.f10232w = 1;
            } else {
                this.f10232w = i13;
            }
        }
    }

    public GeoFenceClient(Context context) {
        Handler handler;
        this.f10217h = context;
        if (Looper.myLooper() == null) {
            handler = new Handler(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.myLooper());
        }
        f10209y = handler;
        try {
            this.f10214e = new LocationClient(this.f10217h);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        LocationClientOption locationClientOption = new LocationClientOption();
        this.f10221l = locationClientOption;
        locationClientOption.setScanSpan(5000);
        this.f10221l.setIsNeedAddress(true);
        LocationClient locationClient = this.f10214e;
        if (locationClient != null) {
            locationClient.setLocOption(this.f10221l);
            this.f10214e.registerLocationListener(this);
        }
        this.f10224o = System.currentTimeMillis();
        C4797b.m13822a().m13828a(this.f10221l.prodName, this.f10217h.getPackageName());
    }

    /* renamed from: a */
    private BDLocation m12613a(DPoint dPoint, String str) {
        String str2;
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLatitude(dPoint.getLatitude());
        bDLocation.setLongitude(dPoint.getLongitude());
        if (TextUtils.equals("bd09mc", str)) {
            str2 = BDLocation.BDLOCATION_BD09_TO_GCJ02;
        } else if (TextUtils.equals("bd09ll", str)) {
            str2 = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
        } else {
            if (!TextUtils.equals("wgs84", str)) {
                if (!TextUtils.equals("gcj02", str)) {
                    return null;
                }
                BDLocation bDLocation2 = new BDLocation();
                bDLocation2.setLatitude(dPoint.getLatitude());
                bDLocation2.setLongitude(dPoint.getLongitude());
                return bDLocation2;
            }
            str2 = BDLocation.BDLOCATION_WGS84_TO_GCJ02;
        }
        return LocationClient.getBDLocationInCoorType(bDLocation, str2);
    }

    /* renamed from: b */
    private void m12625b(GeoFence geoFence) {
        if (this.f10221l.getScanSpan() != 1000) {
            this.f10221l.setScanSpan(1000);
            if (this.f10222m) {
                LocationClientOption.LocationMode locationMode = this.f10221l.getLocationMode();
                LocationClientOption.LocationMode locationMode2 = LocationClientOption.LocationMode.Hight_Accuracy;
                if (locationMode != locationMode2) {
                    this.f10221l.setLocationMode(locationMode2);
                }
            }
            LocationClient locationClient = this.f10214e;
            if (locationClient != null) {
                locationClient.setLocOption(this.f10221l);
            }
            geoFence.setOneSecond(true);
        }
    }

    /* renamed from: c */
    private void m12630c(GeoFence geoFence) {
        geoFence.setIn(false);
        geoFence.setOut(false);
        geoFence.setStartTimeMillis(0L);
        geoFence.setEndTimeMillis(0L);
    }

    /* renamed from: d */
    private void m12634d(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(17);
        if (m12620a(17, geoFence, bDLocation.getLocType())) {
            geoFence.setStayTriggerCount(geoFence.getStayTriggerCount() - 1);
            m12630c(geoFence);
        }
        if (geoFence.getStayTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("3", ""));
    }

    public void addGeoFence(final String str, String str2, DPoint dPoint, String str3, float f11, int i11, final String str4) {
        if (dPoint == null) {
            return;
        }
        StringBuilder sb2 = this.f10227r;
        sb2.append("[");
        sb2.append(str);
        sb2.append(",");
        sb2.append(str2);
        sb2.append(",");
        sb2.append("(");
        sb2.append(dPoint.getLatitude());
        sb2.append(",");
        sb2.append(dPoint.getLongitude());
        sb2.append(")");
        sb2.append(",");
        sb2.append(str3);
        sb2.append(",");
        sb2.append(f11);
        sb2.append(",");
        sb2.append(i11);
        sb2.append(",");
        sb2.append(str4);
        sb2.append("]");
        m12619a("3", m12623b("3") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || f11 < 1.0f || f11 > 5000.0f || i11 <= 0 || i11 > 25 || TextUtils.isEmpty(str4) || !m12622a(str3)) {
            GeoFenceListener geoFenceListener = this.f10212c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        BDLocation bDLocationM12613a = m12613a(dPoint, str3);
        if (Math.abs(bDLocationM12613a.getLatitude()) > 90.0d || Math.abs(bDLocationM12613a.getLongitude()) > 180.0d) {
            GeoFenceListener geoFenceListener2 = this.f10212c;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        if (!C4806i.m13877a(this.f10217h)) {
            GeoFenceListener geoFenceListener3 = this.f10212c;
            if (geoFenceListener3 != null) {
                geoFenceListener3.onGeoFenceCreateFinished(null, 9, str4);
                return;
            }
            return;
        }
        DPoint dPoint2 = new DPoint(bDLocationM12613a.getLatitude(), bDLocationM12613a.getLongitude());
        C4633c c4633c = new C4633c(this.f10217h, true, this.f10212c, this.f10213d);
        c4633c.m12660a(i11);
        c4633c.m12664b(str);
        c4633c.m12665c(str2);
        c4633c.m12662a(dPoint2);
        c4633c.m12659a(f11);
        c4633c.m12663a(str4);
        c4633c.m12661a(new C4633c.a() { // from class: com.baidu.geofence.GeoFenceClient.1
            @Override // com.baidu.geofence.p133a.C4633c.a
            /* renamed from: a */
            public void mo12641a(int i12, ArrayList<PoiItem> arrayList) {
                GeoFence geoFence;
                if (i12 != 0) {
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 13, str4);
                        return;
                    }
                    return;
                }
                if (arrayList == null || arrayList.size() == 0) {
                    return;
                }
                Iterator<PoiItem> it = arrayList.iterator();
                ArrayList arrayList2 = null;
                while (true) {
                    boolean z11 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    PoiItem next = it.next();
                    if (GeoFenceClient.this.f10213d == null || GeoFenceClient.this.f10213d.size() == 0) {
                        geoFence = new GeoFence();
                        geoFence.setFenceType(22);
                        geoFence.setPoiItem(next);
                        geoFence.setRadius(200.0f);
                        geoFence.setKeyWord(str);
                        geoFence.setActivatesAction(GeoFenceClient.this.f10210a);
                        if (!TextUtils.isEmpty(GeoFenceClient.this.f10210a) && GeoFenceClient.this.f10210a.contains("3")) {
                            geoFence.setStayTime(GeoFenceClient.this.f10211b);
                        }
                        geoFence.setCustomId(str4);
                        geoFence.setFenceId(String.valueOf(GeoFenceClient.m12635e(GeoFenceClient.this)));
                        GeoFenceClient.this.f10233x.put(geoFence.getFenceId(), 2);
                        geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        GeoFenceClient.this.m12616a(geoFence);
                        arrayList2.add(geoFence);
                    } else {
                        Iterator it2 = GeoFenceClient.this.f10213d.iterator();
                        while (it2.hasNext()) {
                            GeoFence geoFence2 = (GeoFence) it2.next();
                            if (geoFence2.getType() == 22 && next.getLatitude() == geoFence2.getPoiItem().getLatitude() && next.getLongitude() == geoFence2.getPoiItem().getLongitude()) {
                                if (GeoFenceClient.this.f10212c != null) {
                                    GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 14, str4);
                                }
                                z11 = true;
                            }
                        }
                        if (!z11) {
                            geoFence = new GeoFence();
                            geoFence.setFenceType(22);
                            geoFence.setPoiItem(next);
                            geoFence.setRadius(200.0f);
                            geoFence.setKeyWord(str);
                            geoFence.setActivatesAction(GeoFenceClient.this.f10210a);
                            if (!TextUtils.isEmpty(GeoFenceClient.this.f10210a) && GeoFenceClient.this.f10210a.contains("3")) {
                                geoFence.setStayTime(GeoFenceClient.this.f10211b);
                            }
                            geoFence.setCustomId(str4);
                            geoFence.setFenceId(String.valueOf(GeoFenceClient.m12635e(GeoFenceClient.this)));
                            GeoFenceClient.this.f10233x.put(geoFence.getFenceId(), 2);
                            geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            GeoFenceClient.this.m12616a(geoFence);
                            arrayList2.add(geoFence);
                        }
                    }
                }
                if (arrayList2 == null) {
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 13, str4);
                    }
                } else {
                    if (arrayList2.isEmpty() || GeoFenceClient.this.f10213d == null) {
                        return;
                    }
                    GeoFenceClient.this.f10213d.addAll(arrayList2);
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(arrayList2, 7, str4);
                    }
                    GeoFenceClient.this.f10223n = false;
                    GeoFenceClient.this.m12614a();
                }
            }
        });
    }

    @Override // com.baidu.geofence.p133a.C4634d.a
    public void clear() {
        m12629c();
    }

    @Override // com.baidu.location.BDAbstractLocationListener
    public void onReceiveLocation(BDLocation bDLocation) throws PendingIntent.CanceledException {
        LocationClientOption locationClientOption;
        LocationClientOption.LocationMode locationMode;
        int i11;
        m12633d();
        if (this.f10220k) {
            if (bDLocation.getLocType() != 161 && bDLocation.getLocType() != 66 && bDLocation.getLocType() != 61) {
                Iterator<GeoFence> it = this.f10213d.iterator();
                while (it.hasNext()) {
                    GeoFence next = it.next();
                    if (!next.isSend() || !TextUtils.isEmpty(next.getActivatesAction())) {
                        m12620a(18, next, bDLocation.getLocType());
                    }
                }
            } else {
                Iterator<GeoFence> it2 = this.f10213d.iterator();
                while (it2.hasNext()) {
                    GeoFence next2 = it2.next();
                    if (next2.isAble() && !TextUtils.isEmpty(next2.getActivatesAction())) {
                        if (next2.getType() == 20 || next2.getType() == 22) {
                            m12615a(1, bDLocation, next2);
                        } else {
                            if (next2.getType() == 21) {
                                i11 = 2;
                            } else if (next2.getType() == 23) {
                                i11 = 3;
                            }
                            m12615a(i11, bDLocation, next2);
                        }
                    }
                }
            }
        }
        if (this.f10223n) {
            return;
        }
        Iterator<GeoFence> it3 = this.f10213d.iterator();
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = false;
        while (it3.hasNext()) {
            GeoFence next3 = it3.next();
            if (!TextUtils.isEmpty(next3.getActivatesAction())) {
                z11 = false;
            }
            if (next3.getType() == 23 && !TextUtils.isEmpty(next3.getActivatesAction())) {
                z12 = true;
            }
            if (next3.isOneSecond()) {
                z13 = true;
            }
        }
        if (z11) {
            pauseGeoFence();
            return;
        }
        this.f10220k = true;
        this.f10223n = false;
        LocationClientOption locationClientOption2 = this.f10221l;
        if (z12) {
            if (!TextUtils.equals(locationClientOption2.getAddrType(), "all")) {
                this.f10221l.setIsNeedAddress(true);
            }
        } else {
            locationClientOption2.setIsNeedAddress(false);
        }
        LocationClientOption locationClientOption3 = this.f10221l;
        if (z13) {
            locationClientOption3.setScanSpan(1000);
            if (this.f10222m) {
                LocationClientOption.LocationMode locationMode2 = this.f10221l.getLocationMode();
                locationMode = LocationClientOption.LocationMode.Hight_Accuracy;
                if (locationMode2 != locationMode) {
                    locationClientOption = this.f10221l;
                    locationClientOption.setLocationMode(locationMode);
                }
            }
        } else {
            locationClientOption3.setScanSpan(5000);
            if (this.f10221l.getLocationMode() == LocationClientOption.LocationMode.Hight_Accuracy) {
                locationClientOption = this.f10221l;
                locationMode = LocationClientOption.LocationMode.Battery_Saving;
                locationClientOption.setLocationMode(locationMode);
            }
        }
        LocationClient locationClient = this.f10214e;
        if (locationClient != null) {
            locationClient.setLocOption(this.f10221l);
        }
        m12614a();
    }

    public void setGeoFenceAble(String str, boolean z11) {
        ArrayList<GeoFence> arrayList;
        if (!TextUtils.isEmpty(str) && (arrayList = this.f10213d) != null && arrayList.size() != 0) {
            Iterator<GeoFence> it = this.f10213d.iterator();
            while (it.hasNext()) {
                GeoFence next = it.next();
                if (TextUtils.equals(next.getFenceId(), str)) {
                    next.setAble(z11);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12614a() {
        this.f10220k = true;
        LocationClient locationClient = this.f10214e;
        if (locationClient == null || locationClient.isStarted()) {
            return;
        }
        this.f10214e.start();
    }

    /* renamed from: b */
    private void m12626b(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(16);
        if (m12620a(16, geoFence, bDLocation.getLocType())) {
            geoFence.setOutTriggerCount(geoFence.getOutTriggerCount() - 1);
        }
        if (geoFence.getOutTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("2", ""));
    }

    /* renamed from: c */
    private void m12631c(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(15);
        if (m12620a(15, geoFence, bDLocation.getLocType())) {
            geoFence.setInTriggerCount(geoFence.getInTriggerCount() - 1);
        }
        if (geoFence.getInTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("1", ""));
    }

    public void addGeoFence(final String str, String str2, String str3, int i11, final String str4) {
        StringBuilder sb2 = this.f10228s;
        sb2.append("[");
        sb2.append(str);
        sb2.append(",");
        sb2.append(str2);
        sb2.append(",");
        sb2.append(str3);
        sb2.append(",");
        sb2.append(i11);
        sb2.append(",");
        sb2.append(str4);
        sb2.append("]");
        m12619a("4", m12623b("4") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || i11 == 0 || TextUtils.isEmpty(str4)) {
            GeoFenceListener geoFenceListener = this.f10212c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        if (!C4806i.m13877a(this.f10217h)) {
            GeoFenceListener geoFenceListener2 = this.f10212c;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 9, str4);
                return;
            }
            return;
        }
        C4633c c4633c = new C4633c(this.f10217h, false, this.f10212c, this.f10213d);
        c4633c.m12664b(str);
        c4633c.m12666d(str3);
        c4633c.m12665c(str2);
        c4633c.m12660a(i11);
        c4633c.m12663a(str4);
        c4633c.m12661a(new C4633c.a() { // from class: com.baidu.geofence.GeoFenceClient.2
            @Override // com.baidu.geofence.p133a.C4633c.a
            /* renamed from: a */
            public void mo12641a(int i12, ArrayList<PoiItem> arrayList) {
                GeoFence geoFence;
                if (i12 != 0) {
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 13, str4);
                        return;
                    }
                    return;
                }
                if (arrayList == null || arrayList.size() == 0) {
                    return;
                }
                Iterator<PoiItem> it = arrayList.iterator();
                ArrayList arrayList2 = null;
                while (true) {
                    boolean z11 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    PoiItem next = it.next();
                    if (GeoFenceClient.this.f10213d == null || GeoFenceClient.this.f10213d.size() == 0) {
                        geoFence = new GeoFence();
                        geoFence.setFenceType(22);
                        geoFence.setRadius(1000.0f);
                        geoFence.setKeyWord(str);
                        geoFence.setActivatesAction(GeoFenceClient.this.f10210a);
                        if (!TextUtils.isEmpty(GeoFenceClient.this.f10210a) && GeoFenceClient.this.f10210a.contains("3")) {
                            geoFence.setStayTime(GeoFenceClient.this.f10211b);
                        }
                        geoFence.setPoiItem(next);
                        geoFence.setCustomId(str4);
                        geoFence.setFenceId(String.valueOf(GeoFenceClient.m12635e(GeoFenceClient.this)));
                        GeoFenceClient.this.f10233x.put(geoFence.getFenceId(), 2);
                        geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        GeoFenceClient.this.m12616a(geoFence);
                        arrayList2.add(geoFence);
                    } else {
                        Iterator it2 = GeoFenceClient.this.f10213d.iterator();
                        while (it2.hasNext()) {
                            GeoFence geoFence2 = (GeoFence) it2.next();
                            if (geoFence2.getType() == 22 && next.getLatitude() == geoFence2.getPoiItem().getLatitude() && next.getLongitude() == geoFence2.getPoiItem().getLongitude()) {
                                if (GeoFenceClient.this.f10212c != null) {
                                    GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 14, str4);
                                }
                                z11 = true;
                            }
                        }
                        if (!z11) {
                            geoFence = new GeoFence();
                            geoFence.setFenceType(22);
                            geoFence.setRadius(1000.0f);
                            geoFence.setKeyWord(str);
                            geoFence.setActivatesAction(GeoFenceClient.this.f10210a);
                            geoFence.setPoiItem(next);
                            geoFence.setCustomId(str4);
                            geoFence.setFenceId(String.valueOf(GeoFenceClient.m12635e(GeoFenceClient.this)));
                            GeoFenceClient.this.f10233x.put(geoFence.getFenceId(), 2);
                            geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            GeoFenceClient.this.m12616a(geoFence);
                            arrayList2.add(geoFence);
                        }
                    }
                }
                if (arrayList2 == null) {
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(null, 13, str4);
                    }
                } else {
                    if (arrayList2.isEmpty() || GeoFenceClient.this.f10213d == null) {
                        return;
                    }
                    GeoFenceClient.this.f10213d.addAll(arrayList2);
                    if (GeoFenceClient.this.f10212c != null) {
                        GeoFenceClient.this.f10212c.onGeoFenceCreateFinished(arrayList2, 7, str4);
                    }
                    GeoFenceClient.this.f10223n = false;
                    GeoFenceClient.this.m12614a();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12615a(int i11, BDLocation bDLocation, GeoFence geoFence) throws PendingIntent.CanceledException {
        if (geoFence.getActivatesAction().contains("1")) {
            if (i11 == 1) {
            }
        } else if (geoFence.getActivatesAction().contains("2")) {
            if (i11 == 1) {
            }
        } else if (geoFence.getActivatesAction().contains("3") && geoFence.isIn() && !geoFence.isOut()) {
            if (geoFence.getStayTime() - 20 >= 0) {
                long jM12611a = m12611a(geoFence.getStartTimeMillis(), System.currentTimeMillis());
                if (jM12611a >= geoFence.getStayTime() - 20 && jM12611a <= geoFence.getStayTime()) {
                    m12625b(geoFence);
                }
            }
        }
        if (i11 == 1) {
            if (C4816j.m14118a(bDLocation.getLatitude(), bDLocation.getLongitude(), geoFence.getCenter().getLatitude(), geoFence.getCenter().getLongitude()) <= geoFence.getRadius()) {
                m12617a(geoFence, bDLocation);
                this.f10233x.put(geoFence.getFenceId(), 0);
            } else {
                m12636e(geoFence, bDLocation);
                this.f10233x.put(geoFence.getFenceId(), 1);
            }
        } else if (i11 == 2) {
            if (C4637a.m12674a(new DPoint(bDLocation.getLatitude(), bDLocation.getLongitude()), geoFence.getPoints())) {
            }
        } else if (i11 == 3) {
            if (TextUtils.isEmpty(bDLocation.getAddrStr())) {
                if (geoFence.isSend() && TextUtils.isEmpty(geoFence.getActivatesAction())) {
                    return;
                } else {
                    m12620a(18, geoFence, bDLocation.getLocType());
                }
            } else if (bDLocation.getAddrStr().contains(geoFence.getRegion())) {
            }
        }
        if (TextUtils.isEmpty(geoFence.getActivatesAction()) && geoFence.isOneSecond()) {
            geoFence.setOneSecond(false);
        }
    }

    /* renamed from: b */
    private boolean m12627b() {
        ArrayList<GeoFence> arrayList = this.f10213d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<GeoFence> it = this.f10213d.iterator();
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(it.next().getActivatesAction())) {
                    return false;
                }
            }
        }
        return true;
    }

    public void addGeoFence(ArrayList<DPoint> arrayList, String str, String str2) {
        StringBuilder sb2 = this.f10226q;
        sb2.append("[");
        sb2.append(str);
        sb2.append(",");
        sb2.append(str2);
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<DPoint> it = arrayList.iterator();
            while (it.hasNext()) {
                DPoint next = it.next();
                StringBuilder sb3 = this.f10226q;
                sb3.append(",");
                sb3.append("(");
                sb3.append(next.getLatitude());
                sb3.append(",");
                sb3.append(next.getLongitude());
                sb3.append(")");
            }
        }
        this.f10226q.append("]");
        m12619a("2", m12623b("2") + 1);
        if (arrayList == null || arrayList.size() < 3 || TextUtils.isEmpty(str) || !m12622a(str) || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.f10212c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        ArrayList<DPoint> arrayList2 = new ArrayList<>();
        Iterator<DPoint> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BDLocation bDLocationM12613a = m12613a(it2.next(), str);
            if (Math.abs(bDLocationM12613a.getLatitude()) > 90.0d || Math.abs(bDLocationM12613a.getLongitude()) > 180.0d) {
                GeoFenceListener geoFenceListener2 = this.f10212c;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 8, str2);
                    return;
                }
                return;
            }
            arrayList2.add(new DPoint(bDLocationM12613a.getLatitude(), bDLocationM12613a.getLongitude()));
        }
        Iterator<GeoFence> it3 = this.f10213d.iterator();
        while (true) {
            if (!it3.hasNext()) {
                GeoFence geoFence = new GeoFence();
                geoFence.setPoints(arrayList2);
                geoFence.setFenceType(21);
                geoFence.setActivatesAction(this.f10210a);
                if (!TextUtils.isEmpty(this.f10210a) && this.f10210a.contains("3")) {
                    geoFence.setStayTime(this.f10211b);
                }
                geoFence.setCustomId(str2);
                int i11 = this.f10219j;
                this.f10219j = i11 + 1;
                geoFence.setFenceId(String.valueOf(i11));
                m12616a(geoFence);
                this.f10213d.add(geoFence);
                this.f10233x.put(geoFence.getFenceId(), 2);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(geoFence);
                GeoFenceListener geoFenceListener3 = this.f10212c;
                if (geoFenceListener3 != null) {
                    geoFenceListener3.onGeoFenceCreateFinished(arrayList3, 7, str2);
                }
                this.f10223n = false;
                m12614a();
                return;
            }
            GeoFence next2 = it3.next();
            if (next2.getType() == 21 && next2.getPoints().size() == arrayList2.size()) {
                int i12 = 0;
                for (int i13 = 0; i13 < arrayList2.size() && arrayList2.get(i13).getLatitude() == next2.getPoints().get(i13).getLatitude() && arrayList2.get(i13).getLongitude() == next2.getPoints().get(i13).getLongitude(); i13++) {
                    i12++;
                }
                if (i12 == arrayList2.size()) {
                    GeoFenceListener geoFenceListener4 = this.f10212c;
                    if (geoFenceListener4 != null) {
                        geoFenceListener4.onGeoFenceCreateFinished(null, 14, str2);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12616a(GeoFence geoFence) {
        String activatesAction = geoFence.getActivatesAction();
        if (TextUtils.isEmpty(activatesAction)) {
            return;
        }
        if (activatesAction.contains("1")) {
            int i11 = this.f10230u;
            if (i11 < 1) {
                geoFence.setInTriggerCount(1);
            } else {
                geoFence.setInTriggerCount(i11);
            }
        }
        if (activatesAction.contains("2")) {
            int i12 = this.f10231v;
            if (i12 < 1) {
                geoFence.setOutTriggerCount(1);
            } else {
                geoFence.setOutTriggerCount(i12);
            }
        }
        if (activatesAction.contains("3")) {
            int i13 = this.f10232w;
            if (i13 < 1) {
                geoFence.setStayTriggerCount(1);
            } else {
                geoFence.setStayTriggerCount(i13);
            }
        }
    }

    /* renamed from: a */
    private void m12617a(GeoFence geoFence, BDLocation bDLocation) throws PendingIntent.CanceledException {
        if (geoFence.getActivatesAction().contains("3") && !geoFence.isIn()) {
            geoFence.setStartTimeMillis(System.currentTimeMillis());
            geoFence.setIn(true);
        }
        if (!geoFence.isSend()) {
            m12620a(24, geoFence, bDLocation.getLocType());
            if (geoFence.getActivatesAction().contains("1")) {
                m12631c(geoFence, bDLocation);
            }
            geoFence.setStatus(24);
            geoFence.setSend(true);
            return;
        }
        if (this.f10233x.get(geoFence.getFenceId()).intValue() != 0 && geoFence.getActivatesAction().contains("1")) {
            m12631c(geoFence, bDLocation);
        }
        if (!geoFence.getActivatesAction().contains("3") || !geoFence.isIn() || geoFence.isOut() || m12611a(geoFence.getStartTimeMillis(), System.currentTimeMillis()) <= geoFence.getStayTime()) {
            return;
        }
        m12634d(geoFence, bDLocation);
    }

    /* renamed from: a */
    private void m12619a(String str, int i11) {
        SharedPreferences.Editor editorEdit = this.f10217h.getApplicationContext().getSharedPreferences("geofence", 0).edit();
        editorEdit.putInt(str, i11);
        editorEdit.apply();
    }

    /* renamed from: a */
    private boolean m12620a(int i11, GeoFence geoFence, int i12) throws PendingIntent.CanceledException {
        Bundle bundle = new Bundle();
        bundle.putInt("3", i11);
        bundle.putString("2", geoFence.getCustomId());
        bundle.putParcelable("5", geoFence);
        bundle.putInt("4", i12);
        bundle.putString("1", geoFence.getFenceId());
        this.f10215f.setExtrasClassLoader(GeoFence.class.getClassLoader());
        this.f10215f.putExtras(bundle);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f10217h, this.f10218i, this.f10215f, 201326592);
        this.f10216g = broadcast;
        this.f10218i++;
        try {
            broadcast.send();
            return true;
        } catch (PendingIntent.CanceledException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m12622a(String str) {
        return "gcj02".equalsIgnoreCase(str) || "bd09ll".equalsIgnoreCase(str) || "bd09mc".equalsIgnoreCase(str) || "wgs84".equalsIgnoreCase(str);
    }
}
