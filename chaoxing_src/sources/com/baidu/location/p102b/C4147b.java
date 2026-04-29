package com.baidu.location.p102b;

import android.content.Intent;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.LruCache;
import com.arthenica.ffmpegkit.C4023g;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationConst;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.indoor.C4288h;
import com.baidu.location.p101a.C4143a;
import com.baidu.location.p103c.C4176a;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;

/* renamed from: com.baidu.location.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4147b {

    /* renamed from: c */
    public static long f8802c = 0;

    /* renamed from: d */
    public static int f8803d = -1;

    /* renamed from: a */
    public boolean f8804a;

    /* renamed from: b */
    boolean f8805b;

    /* renamed from: e */
    int f8806e;

    /* renamed from: f */
    private ArrayList<a> f8807f;

    /* renamed from: g */
    private boolean f8808g;

    /* renamed from: h */
    private boolean f8809h;

    /* renamed from: i */
    private BDLocation f8810i;

    /* renamed from: j */
    private BDLocation f8811j;

    /* renamed from: k */
    private Object f8812k;

    /* renamed from: l */
    private long f8813l;

    /* renamed from: m */
    private LruCache<String, JSONObject> f8814m;

    /* renamed from: n */
    private String f8815n;

    /* renamed from: o */
    private String f8816o;

    /* renamed from: p */
    private String f8817p;

    /* renamed from: q */
    private final String[] f8818q;

    /* renamed from: r */
    private BDLocation f8819r;

    /* renamed from: s */
    private boolean f8820s;

    /* renamed from: t */
    private boolean f8821t;

    /* renamed from: u */
    private c f8822u;

    /* renamed from: com.baidu.location.b.b$a */
    public class a {

        /* renamed from: a */
        public String f8823a;

        /* renamed from: b */
        public Messenger f8824b;

        /* renamed from: c */
        public LocationClientOption f8825c = new LocationClientOption();

        /* renamed from: d */
        public int f8826d = 0;

        /* renamed from: e */
        public int f8827e;

        /* renamed from: a */
        private double m9601a(boolean z9, BDLocation bDLocation, BDLocation bDLocation2) {
            double d10;
            double latitude;
            double longitude;
            double latitude2;
            double longitude2;
            double dM10583a;
            double[] dArrCoorEncrypt;
            if (z9) {
                if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                    if (TextUtils.equals("bd09", bDLocation2.getCoorType())) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocation2.getLongitude(), bDLocation2.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double[] dArrCoorEncrypt3 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        latitude = dArrCoorEncrypt2[1];
                        longitude = dArrCoorEncrypt2[0];
                        latitude2 = dArrCoorEncrypt3[1];
                        longitude2 = dArrCoorEncrypt3[0];
                        dM10583a = C4280i.m10583a(latitude, longitude, latitude2, longitude2);
                    }
                    dM10583a = C4280i.m10583a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                } else {
                    if (TextUtils.equals("wgs84", bDLocation.getCoorType())) {
                        dArrCoorEncrypt = new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                    } else {
                        double[] dArrCoorEncrypt4 = TextUtils.equals("bd09", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02) : TextUtils.equals("bd09ll", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02) : new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                        dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt4[0], dArrCoorEncrypt4[1], "gcj2wgs");
                    }
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                    d10 = dArrCoorEncrypt[0];
                    bDLocation.setLongitude(d10);
                    bDLocation.setTime(C4280i.m10588a());
                    bDLocation.setCoorType("wgs84");
                    dM10583a = C4280i.m10583a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                }
            } else if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                latitude = bDLocation2.getLatitude();
                longitude = bDLocation2.getLongitude();
                latitude2 = bDLocation.getLatitude();
                longitude2 = bDLocation.getLongitude();
                dM10583a = C4280i.m10583a(latitude, longitude, latitude2, longitude2);
            } else {
                double[] dArrCoorEncrypt5 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), "gcj2wgs");
                bDLocation.setLatitude(dArrCoorEncrypt5[1]);
                d10 = dArrCoorEncrypt5[0];
                bDLocation.setLongitude(d10);
                bDLocation.setTime(C4280i.m10588a());
                bDLocation.setCoorType("wgs84");
                dM10583a = C4280i.m10583a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            }
            bDLocation2.setDisToRealLocation(dM10583a);
            if (bDLocation != null) {
                bDLocation2.setReallLocation(bDLocation);
            }
            return dM10583a;
        }

        public a(Message message) {
            this.f8823a = null;
            this.f8824b = null;
            this.f8827e = 1;
            this.f8824b = message.replyTo;
            this.f8827e = message.arg1;
            this.f8823a = message.getData().getString("packName");
            this.f8825c.prodName = message.getData().getString("prodName");
            C4271b.m10541a().m10547a(this.f8825c.prodName, this.f8823a);
            this.f8825c.coorType = message.getData().getString("coorType");
            this.f8825c.addrType = message.getData().getString("addrType");
            this.f8825c.enableSimulateGps = message.getData().getBoolean("enableSimulateGps", false);
            C4280i.f10165l = C4280i.f10165l || this.f8825c.enableSimulateGps;
            if (!C4280i.f10158e.equals("all")) {
                C4280i.f10158e = this.f8825c.addrType;
            }
            this.f8825c.openGps = message.getData().getBoolean("openGPS");
            this.f8825c.scanSpan = message.getData().getInt("scanSpan");
            this.f8825c.timeOut = message.getData().getInt("timeOut");
            this.f8825c.priority = message.getData().getInt("priority");
            this.f8825c.location_change_notify = message.getData().getBoolean("location_change_notify");
            this.f8825c.mIsNeedDeviceDirect = message.getData().getBoolean("needDirect", false);
            this.f8825c.isNeedAltitude = message.getData().getBoolean("isneedaltitude", false);
            this.f8825c.isNeedNewVersionRgc = message.getData().getBoolean("isneednewrgc", false);
            C4280i.f10161h = C4280i.f10161h || this.f8825c.isNeedNewVersionRgc;
            C4280i.f10160g = C4280i.f10160g || message.getData().getBoolean("isneedaptag", false);
            C4280i.f10162i = C4280i.f10162i || message.getData().getBoolean("isneedaptagd", false);
            C4280i.f10089R = message.getData().getFloat("autoNotifyLocSensitivity", 0.5f);
            int i9 = message.getData().getInt("wfnum", C4280i.f10149ay);
            float f10 = message.getData().getFloat("wfsm", C4280i.f10099aA);
            int i10 = message.getData().getInt("gnmcon", C4280i.f10101aC);
            double d10 = message.getData().getDouble("gnmcrm", C4280i.f10100aB);
            int i11 = message.getData().getInt("iupl", 1);
            C4280i.f10116aR = message.getData().getInt("ct", 10);
            C4280i.f10117aS = message.getData().getInt("suci", 3);
            C4280i.f10119aU = message.getData().getDoubleArray("cgs");
            C4280i.f10120aV = message.getData().getInt("ums", 1);
            C4280i.f10118aT = message.getData().getInt("smn", 40);
            if (i11 <= 0) {
                C4280i.f10115aQ = 0;
            } else if (C4280i.f10115aQ == -1) {
                C4280i.f10115aQ = 1;
            }
            if (message.getData().getInt("opetco", 1) == 0) {
                C4280i.f10121aW = 0;
            }
            if (message.getData().getInt("lpcs", C4280i.f10122aX) == 0) {
                C4280i.f10122aX = 0;
            }
            if (i10 == 1) {
                C4280i.f10101aC = 1;
            }
            if (d10 > C4280i.f10100aB) {
                C4280i.f10100aB = d10;
            }
            C4280i.f10148ax = C4280i.f10148ax || message.getData().getBoolean("ischeckper", false);
            boolean z9 = message.getData().getBoolean("isEnableBeidouMode", false);
            if (Build.VERSION.SDK_INT >= 28) {
                C4280i.f10123aY = C4280i.f10123aY || z9;
            }
            if (i9 > C4280i.f10149ay) {
                C4280i.f10149ay = i9;
            }
            if (f10 > C4280i.f10099aA) {
                C4280i.f10099aA = f10;
            }
            int i12 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
            if (i12 < C4280i.f10130af) {
                C4280i.f10130af = i12;
            }
            int i13 = message.getData().getInt("autoNotifyMaxInterval", 0);
            if (i13 >= C4280i.f10094W) {
                C4280i.f10094W = i13;
            }
            int i14 = message.getData().getInt("autoNotifyMinDistance", 0);
            if (i14 >= C4280i.f10096Y) {
                C4280i.f10096Y = i14;
            }
            int i15 = message.getData().getInt("autoNotifyMinTimeInterval", 0);
            if (i15 >= C4280i.f10095X) {
                C4280i.f10095X = i15;
            }
            LocationClientOption locationClientOption = this.f8825c;
            if (locationClientOption.mIsNeedDeviceDirect || locationClientOption.isNeedAltitude) {
                C4169t.m9869a().m9870a(this.f8825c.mIsNeedDeviceDirect);
                C4169t.m9869a().m9871b();
            }
            C4147b.this.f8805b = C4147b.this.f8805b || this.f8825c.isNeedAltitude;
            if (message.getData().getInt("hpdts", C4280i.f10102aD) == 1) {
                C4280i.f10102aD = 1;
            } else {
                C4280i.f10102aD = 0;
            }
            if (message.getData().getInt("oldts", C4280i.f10103aE) == 1) {
                C4280i.f10103aE = 1;
            } else {
                C4280i.f10103aE = 0;
            }
            int i16 = message.getData().getInt("onic", C4280i.f10104aF);
            if (i16 == 0) {
                C4280i.f10104aF = i16;
            }
            int i17 = message.getData().getInt("nlcs", C4280i.f10105aG);
            if (i17 == 1) {
                C4280i.f10105aG = i17;
            }
            C4280i.f10106aH = message.getData().getFloat("ncsr", C4280i.f10106aH);
            C4280i.f10107aI = message.getData().getFloat("cscr", C4280i.f10107aI);
            C4280i.f10108aJ = message.getData().getInt("cls", C4280i.f10108aJ);
            int[] intArray = message.getData().getIntArray("ocs");
            C4280i.f10109aK = intArray;
            C4280i.f10110aL = C4280i.m10599a(intArray);
            C4280i.f10111aM = message.getData().getInt("topCellNumber");
            C4280i.f10112aN = message.getData().getInt("locStrLength");
            C4280i.f10113aO = message.getData().getInt("hils");
            C4242f.m10413a().m10434a((WifiInfo) null, message.getData().getString("connectBssid", null));
        }

        /* renamed from: a */
        private int m9602a(double d10) {
            if (d10 >= 0.0d && d10 <= 10.0d) {
                return 0;
            }
            if (d10 <= 10.0d || d10 > 100.0d) {
                return (d10 <= 100.0d || d10 > 200.0d) ? 3 : 2;
            }
            return 1;
        }

        /* renamed from: b */
        public void m9614b() throws RemoteException {
            if (this.f8825c.location_change_notify) {
                m9603a(C4280i.f10151b ? 54 : 55);
            }
        }

        /* renamed from: c */
        private BDLocation m9608c() {
            BDLocation bDLocationM10401i = C4238d.m10331a().m10401i();
            if (bDLocationM10401i != null) {
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM10401i.getLongitude(), bDLocationM10401i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(dArrCoorEncrypt[0], dArrCoorEncrypt[1], this.f8825c.coorType);
                BDLocation bDLocation = new BDLocation();
                bDLocation.setLongitude(dArrCoorEncrypt2[0]);
                bDLocation.setLatitude(dArrCoorEncrypt2[1]);
                bDLocation.setTime(C4280i.m10588a());
                bDLocation.setLocType(61);
                bDLocation.setCoorType(this.f8825c.coorType);
                return bDLocation;
            }
            return null;
        }

        /* renamed from: d */
        private BDLocation m9609d() {
            BDLocation bDLocationM10401i = C4238d.m10331a().m10401i();
            if (bDLocationM10401i != null) {
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM10401i.getLongitude(), bDLocationM10401i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                BDLocation bDLocation = new BDLocation();
                bDLocation.setLongitude(dArrCoorEncrypt[0]);
                bDLocation.setLatitude(dArrCoorEncrypt[1]);
                bDLocation.setTime(C4280i.m10588a());
                bDLocation.setLocType(61);
                bDLocation.setCoorType("gcj02");
                return bDLocation;
            }
            return null;
        }

        /* renamed from: a */
        public int m9610a(int i9, boolean z9, BDLocation bDLocation) {
            double dM9601a;
            if (i9 == 100) {
                if (z9) {
                    BDLocation bDLocationM9608c = m9608c();
                    if (bDLocationM9608c == null) {
                        return 3;
                    }
                    m9601a(true, bDLocationM9608c, bDLocation);
                    return 3;
                }
                BDLocation bDLocationM9609d = m9609d();
                if (bDLocationM9609d == null) {
                    return 3;
                }
                m9601a(false, bDLocationM9609d, bDLocation);
                return 3;
            }
            if (i9 == 200 || i9 == 300) {
                return 1;
            }
            if (i9 != 400) {
                return i9 == 500 ? 1 : 0;
            }
            if (z9) {
                BDLocation bDLocationM9608c2 = m9608c();
                if (bDLocationM9608c2 == null) {
                    return -1;
                }
                dM9601a = m9601a(true, bDLocationM9608c2, bDLocation);
            } else {
                BDLocation bDLocationM9609d2 = m9609d();
                if (bDLocationM9609d2 == null) {
                    return -1;
                }
                dM9601a = m9601a(false, bDLocationM9609d2, bDLocation);
            }
            return m9602a(dM9601a);
        }

        /* renamed from: a */
        public void m9611a() throws RemoteException {
            m9603a(111);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m9603a(int i9) throws RemoteException {
            Message messageObtain = Message.obtain((Handler) null, i9);
            try {
                Messenger messenger = this.f8824b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f8826d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f8826d++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m9604a(int i9, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain((Handler) null, i9);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f8824b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f8826d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f8826d++;
                }
                e10.printStackTrace();
            }
        }

        /* renamed from: a */
        private void m9605a(int i9, String str, BDLocation bDLocation) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, bDLocation);
            bundle.setClassLoader(BDLocation.class.getClassLoader());
            Message messageObtain = Message.obtain((Handler) null, i9);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f8824b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f8826d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f8826d++;
                }
            }
        }

        /* renamed from: a */
        public void m9612a(BDLocation bDLocation) throws RemoteException {
            m9613a(bDLocation, 21);
        }

        /* renamed from: a */
        public void m9613a(BDLocation bDLocation, int i9) throws RemoteException {
            int iM9610a;
            String str;
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (C4288h.m10729a().m10789e()) {
                bDLocation2.setIndoorLocMode(true);
            }
            if (i9 == 21) {
                m9605a(27, "locStr", bDLocation2);
            }
            String str2 = this.f8825c.coorType;
            if (str2 != null && !str2.equals("gcj02")) {
                double longitude = bDLocation2.getLongitude();
                double latitude = bDLocation2.getLatitude();
                if (longitude != Double.MIN_VALUE && latitude != Double.MIN_VALUE) {
                    if ((bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("gcj02")) || bDLocation2.getCoorType() == null) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f8825c.coorType);
                        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
                        str = this.f8825c.coorType;
                    } else if (bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("wgs84") && !this.f8825c.coorType.equals("bd09ll")) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, "wgs842mc");
                        bDLocation2.setLongitude(dArrCoorEncrypt2[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt2[1]);
                        str = "wgs84mc";
                    }
                    bDLocation2.setCoorType(str);
                }
                if (!C4280i.f10165l && bDLocation2.getMockGpsStrategy() > 0) {
                    iM9610a = m9610a(bDLocation2.getMockGpsStrategy(), true, bDLocation2);
                    bDLocation2.setMockGpsProbability(iM9610a);
                }
            } else if (!C4280i.f10165l && bDLocation2.getMockGpsStrategy() > 0) {
                iM9610a = m9610a(bDLocation2.getMockGpsStrategy(), false, bDLocation2);
                bDLocation2.setMockGpsProbability(iM9610a);
            }
            m9605a(i9, "locStr", bDLocation2);
        }
    }

    /* renamed from: com.baidu.location.b.b$b */
    public static class b {

        /* renamed from: a */
        private static C4147b f8829a = new C4147b();
    }

    private C4147b() throws JSONException {
        this.f8807f = null;
        this.f8808g = false;
        this.f8809h = true;
        this.f8804a = false;
        this.f8805b = false;
        this.f8810i = null;
        this.f8811j = null;
        this.f8812k = new Object();
        this.f8813l = -1L;
        this.f8815n = null;
        this.f8816o = null;
        this.f8817p = null;
        this.f8818q = new String[]{"name", "mac", "onLng", "onLat", "onLocType", "onTime", "offLng", "offLat", "offLocType", "offTime"};
        this.f8806e = 0;
        this.f8819r = null;
        this.f8820s = false;
        this.f8821t = false;
        this.f8822u = null;
        this.f8807f = new ArrayList<>();
        this.f8814m = new LruCache<>(3);
        this.f8816o = C4167r.m9841a().m9843a("sp_loc_map_end_str", "");
        this.f8815n = C4167r.m9841a().m9843a("sp_loc_navi_end_str", "");
        this.f8817p = C4167r.m9841a().m9843a("sp_loc_last_navi_end_str", "");
        String strM9843a = C4167r.m9841a().m9843a("sp_bluetooth_info", "");
        if (strM9843a == null || "".equals(strM9843a)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM9843a);
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i9);
                this.f8814m.put(jSONObject.getString("mac"), jSONObject);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    private a m9578a(Messenger messenger) {
        if (this.f8807f == null) {
            return null;
        }
        try {
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        synchronized (this.f8812k) {
            try {
                Iterator<a> it = this.f8807f.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.f8824b.equals(messenger)) {
                        return next;
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: g */
    private void m9584g() throws Throwable {
        boolean z9;
        boolean z10 = false;
        try {
            try {
                synchronized (this.f8812k) {
                    try {
                        Iterator<a> it = this.f8807f.iterator();
                        z9 = false;
                        while (it.hasNext()) {
                            LocationClientOption locationClientOption = it.next().f8825c;
                            if (locationClientOption.openGps) {
                                z10 = true;
                            }
                            if (locationClientOption.location_change_notify) {
                                z9 = true;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        z9 = false;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
            z9 = false;
        }
        try {
            throw th;
        } catch (Exception e11) {
            e = e11;
            e.printStackTrace();
            C4280i.f10098a = z9;
            if (this.f8808g != z10 || (!C4238d.m10331a().m10404l() && this.f8808g)) {
                this.f8808g = z10;
                C4238d.m10331a().m10393a(this.f8808g);
            }
        }
    }

    /* renamed from: b */
    public void m9590b() {
        synchronized (this.f8812k) {
            try {
                ArrayList<a> arrayList = this.f8807f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            } catch (Throwable unused) {
            }
        }
        this.f8810i = null;
        m9583f();
    }

    /* renamed from: c */
    public void m9593c() {
        synchronized (this.f8812k) {
            try {
                Iterator<a> it = this.f8807f.iterator();
                while (it.hasNext()) {
                    it.next().m9611a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public int m9596d(Message message) {
        Messenger messenger;
        a aVarM9578a;
        if (message == null || (messenger = message.replyTo) == null || (aVarM9578a = m9578a(messenger)) == null || aVarM9578a.f8825c == null) {
            return 1;
        }
        return C4280i.f10159f;
    }

    /* renamed from: e */
    public int m9599e(Message message) {
        Messenger messenger;
        a aVarM9578a;
        LocationClientOption locationClientOption;
        if (message == null || (messenger = message.replyTo) == null || (aVarM9578a = m9578a(messenger)) == null || (locationClientOption = aVarM9578a.f8825c) == null) {
            return 1000;
        }
        return locationClientOption.scanSpan;
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.b$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4147b f8830a;

        /* renamed from: b */
        private int f8831b;

        /* renamed from: c */
        private boolean f8832c;
        public transient NBSRunnableInspect nbsHandler;

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f8832c) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            this.f8831b++;
            this.f8830a.f8821t = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C4147b m9579a() {
        return b.f8829a;
    }

    /* renamed from: h */
    private void m9585h() {
        try {
            Iterator<a> it = this.f8807f.iterator();
            while (it.hasNext()) {
                C4280i.f10159f = Math.min(C4280i.f10159f, it.next().f8825c.priority);
            }
            if (ServiceC4190f.isServing) {
                return;
            }
            C4280i.f10159f = 4;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m9591b(Message message) {
        synchronized (this.f8812k) {
            try {
                a aVarM9578a = m9578a(message.replyTo);
                if (aVarM9578a != null) {
                    this.f8807f.remove(aVarM9578a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C4169t.m9869a().m9873c();
        m9583f();
        if (this.f8820s) {
            m9581a("stop");
            this.f8806e = 0;
        }
    }

    /* renamed from: c */
    public void m9594c(BDLocation bDLocation) {
        Address addressM9810a = C4164o.m9793c().m9810a(bDLocation);
        String strM9817f = C4164o.m9793c().m9817f();
        List<Poi> listM9818g = C4164o.m9793c().m9818g();
        PoiRegion poiRegionM9819h = C4164o.m9793c().m9819h();
        if (addressM9810a != null) {
            bDLocation.setAddr(addressM9810a);
        }
        if (strM9817f != null) {
            bDLocation.setLocationDescribe(strM9817f);
        }
        if (listM9818g != null) {
            bDLocation.setPoiList(listM9818g);
        }
        if (poiRegionM9819h != null) {
            bDLocation.setPoiRegion(poiRegionM9819h);
        }
        if (C4288h.m10729a().m10790f() && C4288h.m10729a().m10791g() != null) {
            bDLocation.setFloor(C4288h.m10729a().m10791g());
            bDLocation.setIndoorLocMode(true);
            if (C4288h.m10729a().m10792h() != null) {
                bDLocation.setBuildingID(C4288h.m10729a().m10792h());
            }
        }
        m9588a(bDLocation);
        C4164o.m9793c().m9814c(bDLocation);
    }

    /* renamed from: d */
    public String m9597d() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuffer stringBuffer = new StringBuffer(256);
        if (this.f8807f.isEmpty()) {
            sb = new StringBuilder();
        } else {
            String string = stringBuffer.toString();
            try {
                a aVar = this.f8807f.get(0);
                String str = aVar.f8825c.prodName;
                if (str != null) {
                    stringBuffer.append(str);
                }
                if (aVar.f8823a != null) {
                    stringBuffer.append(":");
                    stringBuffer.append(aVar.f8823a);
                    stringBuffer.append("|");
                }
                if (string == null || string.equals("")) {
                    sb2 = new StringBuilder();
                    sb2.append("&prod=");
                    sb2.append(C4271b.f9964f);
                    sb2.append(":");
                    string = C4271b.f9963e;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("&prod=");
                }
                sb2.append(string);
                return sb2.toString();
            } catch (Exception unused) {
                sb = new StringBuilder();
            }
        }
        sb.append("&prod=");
        sb.append(C4271b.f9964f);
        sb.append(":");
        sb.append(C4271b.f9963e);
        return sb.toString();
    }

    /* renamed from: e */
    public void m9600e() {
        try {
            synchronized (this.f8812k) {
                try {
                    Iterator<a> it = this.f8807f.iterator();
                    while (it.hasNext()) {
                        it.next().m9614b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m9583f() throws Throwable {
        m9584g();
        m9600e();
        m9585h();
    }

    /* renamed from: a */
    public void m9586a(Bundle bundle, int i9) {
        synchronized (this.f8812k) {
            Iterator<a> it = this.f8807f.iterator();
            while (it.hasNext()) {
                try {
                    a next = it.next();
                    next.m9604a(i9, bundle);
                    if (next.f8826d > 4) {
                        it.remove();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: b */
    public void m9592b(BDLocation bDLocation) {
        BDLocation bDLocation2;
        if (bDLocation == null || bDLocation.getLocType() != 161 || C4143a.m9554a().m9560c()) {
            if (!bDLocation.hasAltitude() && this.f8805b && (bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
                double d10 = C4176a.m9930a().m9936a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
                C4176a.m9930a();
                if (d10 < 9999.0d) {
                    bDLocation.setAltitude(d10);
                }
            }
            if (bDLocation.getLocType() == 61) {
                bDLocation.setGpsAccuracyStatus(C4176a.m9930a().m9935a(bDLocation));
            }
            synchronized (this.f8812k) {
                Iterator<a> it = this.f8807f.iterator();
                while (it.hasNext()) {
                    try {
                        a next = it.next();
                        next.m9612a(bDLocation);
                        if (next.f8826d > 4) {
                            it.remove();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            if (this.f8811j == null) {
                BDLocation bDLocation3 = new BDLocation();
                this.f8811j = bDLocation3;
                bDLocation3.setLocType(505);
            }
            synchronized (this.f8812k) {
                Iterator<a> it2 = this.f8807f.iterator();
                while (it2.hasNext()) {
                    try {
                        a next2 = it2.next();
                        next2.m9612a(this.f8811j);
                        if (next2.f8826d > 4) {
                            it2.remove();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (bDLocation != null && (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
            C4149c.m9617a().m9626a(bDLocation.getLatitude(), bDLocation.getLongitude());
            C4149c.m9617a().m9627a(bDLocation.getCityCode());
        }
        boolean z9 = C4164o.f9267j;
        if (z9) {
            C4164o.f9267j = false;
        }
        if (C4280i.f10094W >= 10000) {
            if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
                BDLocation bDLocation4 = this.f8810i;
                if (bDLocation4 != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f8810i.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                    if (fArr[0] <= C4280i.f10096Y && !z9) {
                        return;
                    }
                    this.f8810i = null;
                    bDLocation2 = new BDLocation(bDLocation);
                } else {
                    bDLocation2 = new BDLocation(bDLocation);
                }
                this.f8810i = bDLocation2;
            }
        }
    }

    /* renamed from: c */
    public boolean m9595c(Message message) {
        a aVarM9578a = m9578a(message.replyTo);
        if (aVarM9578a == null) {
            return false;
        }
        LocationClientOption locationClientOption = aVarM9578a.f8825c;
        int i9 = locationClientOption.scanSpan;
        locationClientOption.scanSpan = message.getData().getInt("scanSpan", aVarM9578a.f8825c.scanSpan);
        if (aVarM9578a.f8825c.scanSpan < 1000) {
            C4169t.m9869a().m9873c();
            this.f8804a = false;
        } else {
            this.f8804a = true;
        }
        LocationClientOption locationClientOption2 = aVarM9578a.f8825c;
        if (locationClientOption2.scanSpan > 999 && i9 < 1000) {
            if (locationClientOption2.mIsNeedDeviceDirect || locationClientOption2.isNeedAltitude) {
                C4169t.m9869a().m9870a(aVarM9578a.f8825c.mIsNeedDeviceDirect);
                C4169t.m9869a().m9871b();
            }
            this.f8805b = this.f8805b || aVarM9578a.f8825c.isNeedAltitude;
            z = true;
        }
        aVarM9578a.f8825c.openGps = message.getData().getBoolean("openGPS", aVarM9578a.f8825c.openGps);
        String string = message.getData().getString("coorType");
        LocationClientOption locationClientOption3 = aVarM9578a.f8825c;
        if (string == null || string.equals("")) {
            string = aVarM9578a.f8825c.coorType;
        }
        locationClientOption3.coorType = string;
        String string2 = message.getData().getString("addrType");
        LocationClientOption locationClientOption4 = aVarM9578a.f8825c;
        if (string2 == null || string2.equals("")) {
            string2 = aVarM9578a.f8825c.addrType;
        }
        locationClientOption4.addrType = string2;
        if (!C4280i.f10158e.equals(aVarM9578a.f8825c.addrType)) {
            C4164o.m9793c().m9823l();
        }
        aVarM9578a.f8825c.timeOut = message.getData().getInt("timeOut", aVarM9578a.f8825c.timeOut);
        aVarM9578a.f8825c.location_change_notify = message.getData().getBoolean("location_change_notify", aVarM9578a.f8825c.location_change_notify);
        aVarM9578a.f8825c.priority = message.getData().getInt("priority", aVarM9578a.f8825c.priority);
        C4280i.f10159f = aVarM9578a.f8825c.priority;
        int i10 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
        if (i10 < C4280i.f10130af) {
            C4280i.f10130af = i10;
        }
        m9583f();
        return z;
    }

    /* renamed from: d */
    public void m9598d(BDLocation bDLocation) {
        m9594c(bDLocation);
    }

    /* renamed from: a */
    public void m9587a(Message message) {
        if (message == null || message.replyTo == null) {
            return;
        }
        f8802c = System.currentTimeMillis();
        this.f8804a = true;
        C4242f.m10413a().m10456i();
        m9580a(new a(message));
        m9583f();
        if (this.f8820s) {
            m9581a(C4023g.f8162d);
            this.f8806e = 0;
        }
    }

    /* renamed from: a */
    public void m9588a(BDLocation bDLocation) {
        m9592b(bDLocation);
    }

    /* renamed from: a */
    private void m9580a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.f8812k) {
            try {
                if (m9578a(aVar.f8824b) != null) {
                    aVar.m9603a(14);
                } else {
                    this.f8807f.add(aVar);
                    aVar.m9603a(13);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m9581a(String str) {
        Intent intent = new Intent("com.baidu.location.flp.log");
        intent.setPackage("com.baidu.baidulocationdemo");
        intent.putExtra(AbstractC6021e.f18737m, str);
        intent.putExtra("pack", C4271b.f9963e);
        intent.putExtra("tag", LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        ServiceC4190f.getServiceContext().sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m9589a(boolean z9) {
        this.f8804a = z9;
        f8803d = z9 ? 1 : 0;
    }
}
