package com.baidu.location.p135b;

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
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.indoor.C4814h;
import com.baidu.location.p134a.C4669a;
import com.baidu.location.p136c.C4702a;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4673b {

    /* renamed from: c */
    public static long f10529c = 0;

    /* renamed from: d */
    public static int f10530d = -1;

    /* renamed from: a */
    public boolean f10531a;

    /* renamed from: b */
    boolean f10532b;

    /* renamed from: e */
    int f10533e;

    /* renamed from: f */
    private ArrayList<a> f10534f;

    /* renamed from: g */
    private boolean f10535g;

    /* renamed from: h */
    private boolean f10536h;

    /* renamed from: i */
    private BDLocation f10537i;

    /* renamed from: j */
    private BDLocation f10538j;

    /* renamed from: k */
    private Object f10539k;

    /* renamed from: l */
    private long f10540l;

    /* renamed from: m */
    private LruCache<String, JSONObject> f10541m;

    /* renamed from: n */
    private String f10542n;

    /* renamed from: o */
    private String f10543o;

    /* renamed from: p */
    private String f10544p;

    /* renamed from: q */
    private final String[] f10545q;

    /* renamed from: r */
    private BDLocation f10546r;

    /* renamed from: s */
    private boolean f10547s;

    /* renamed from: t */
    private boolean f10548t;

    /* renamed from: u */
    private c f10549u;

    /* renamed from: com.baidu.location.b.b$a */
    public class a {

        /* renamed from: a */
        public String f10550a;

        /* renamed from: b */
        public Messenger f10551b;

        /* renamed from: c */
        public LocationClientOption f10552c = new LocationClientOption();

        /* renamed from: d */
        public int f10553d = 0;

        /* renamed from: e */
        public int f10554e;

        /* renamed from: a */
        private double m12882a(boolean z11, BDLocation bDLocation, BDLocation bDLocation2) {
            double d11;
            double latitude;
            double longitude;
            double latitude2;
            double longitude2;
            double dM13864a;
            double[] dArrCoorEncrypt;
            if (z11) {
                if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                    if (TextUtils.equals("bd09", bDLocation2.getCoorType())) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocation2.getLongitude(), bDLocation2.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double[] dArrCoorEncrypt3 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        latitude = dArrCoorEncrypt2[1];
                        longitude = dArrCoorEncrypt2[0];
                        latitude2 = dArrCoorEncrypt3[1];
                        longitude2 = dArrCoorEncrypt3[0];
                        dM13864a = C4806i.m13864a(latitude, longitude, latitude2, longitude2);
                    }
                    dM13864a = C4806i.m13864a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                } else {
                    if (TextUtils.equals("wgs84", bDLocation.getCoorType())) {
                        dArrCoorEncrypt = new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                    } else {
                        double[] dArrCoorEncrypt4 = TextUtils.equals("bd09", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02) : TextUtils.equals("bd09ll", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02) : new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                        dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt4[0], dArrCoorEncrypt4[1], "gcj2wgs");
                    }
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                    d11 = dArrCoorEncrypt[0];
                    bDLocation.setLongitude(d11);
                    bDLocation.setTime(C4806i.m13869a());
                    bDLocation.setCoorType("wgs84");
                    dM13864a = C4806i.m13864a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                }
            } else if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                latitude = bDLocation2.getLatitude();
                longitude = bDLocation2.getLongitude();
                latitude2 = bDLocation.getLatitude();
                longitude2 = bDLocation.getLongitude();
                dM13864a = C4806i.m13864a(latitude, longitude, latitude2, longitude2);
            } else {
                double[] dArrCoorEncrypt5 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), "gcj2wgs");
                bDLocation.setLatitude(dArrCoorEncrypt5[1]);
                d11 = dArrCoorEncrypt5[0];
                bDLocation.setLongitude(d11);
                bDLocation.setTime(C4806i.m13869a());
                bDLocation.setCoorType("wgs84");
                dM13864a = C4806i.m13864a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            }
            bDLocation2.setDisToRealLocation(dM13864a);
            if (bDLocation != null) {
                bDLocation2.setReallLocation(bDLocation);
            }
            return dM13864a;
        }

        public a(Message message) {
            this.f10550a = null;
            this.f10551b = null;
            this.f10554e = 1;
            this.f10551b = message.replyTo;
            this.f10554e = message.arg1;
            this.f10550a = message.getData().getString("packName");
            this.f10552c.prodName = message.getData().getString("prodName");
            C4797b.m13822a().m13828a(this.f10552c.prodName, this.f10550a);
            this.f10552c.coorType = message.getData().getString("coorType");
            this.f10552c.addrType = message.getData().getString("addrType");
            this.f10552c.enableSimulateGps = message.getData().getBoolean("enableSimulateGps", false);
            C4806i.f11892l = C4806i.f11892l || this.f10552c.enableSimulateGps;
            if (!C4806i.f11885e.equals("all")) {
                C4806i.f11885e = this.f10552c.addrType;
            }
            this.f10552c.openGps = message.getData().getBoolean("openGPS");
            this.f10552c.scanSpan = message.getData().getInt("scanSpan");
            this.f10552c.timeOut = message.getData().getInt("timeOut");
            this.f10552c.priority = message.getData().getInt("priority");
            this.f10552c.location_change_notify = message.getData().getBoolean("location_change_notify");
            this.f10552c.mIsNeedDeviceDirect = message.getData().getBoolean("needDirect", false);
            this.f10552c.isNeedAltitude = message.getData().getBoolean("isneedaltitude", false);
            this.f10552c.isNeedNewVersionRgc = message.getData().getBoolean("isneednewrgc", false);
            C4806i.f11888h = C4806i.f11888h || this.f10552c.isNeedNewVersionRgc;
            C4806i.f11887g = C4806i.f11887g || message.getData().getBoolean("isneedaptag", false);
            C4806i.f11889i = C4806i.f11889i || message.getData().getBoolean("isneedaptagd", false);
            C4806i.f11816R = message.getData().getFloat("autoNotifyLocSensitivity", 0.5f);
            int i11 = message.getData().getInt("wfnum", C4806i.f11876ay);
            float f11 = message.getData().getFloat("wfsm", C4806i.f11826aA);
            int i12 = message.getData().getInt("gnmcon", C4806i.f11828aC);
            double d11 = message.getData().getDouble("gnmcrm", C4806i.f11827aB);
            int i13 = message.getData().getInt("iupl", 1);
            C4806i.f11843aR = message.getData().getInt(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, 10);
            C4806i.f11844aS = message.getData().getInt("suci", 3);
            C4806i.f11846aU = message.getData().getDoubleArray("cgs");
            C4806i.f11847aV = message.getData().getInt("ums", 1);
            C4806i.f11845aT = message.getData().getInt("smn", 40);
            if (i13 <= 0) {
                C4806i.f11842aQ = 0;
            } else if (C4806i.f11842aQ == -1) {
                C4806i.f11842aQ = 1;
            }
            if (message.getData().getInt("opetco", 1) == 0) {
                C4806i.f11848aW = 0;
            }
            if (message.getData().getInt("lpcs", C4806i.f11849aX) == 0) {
                C4806i.f11849aX = 0;
            }
            if (i12 == 1) {
                C4806i.f11828aC = 1;
            }
            if (d11 > C4806i.f11827aB) {
                C4806i.f11827aB = d11;
            }
            C4806i.f11875ax = C4806i.f11875ax || message.getData().getBoolean("ischeckper", false);
            boolean z11 = message.getData().getBoolean("isEnableBeidouMode", false);
            if (Build.VERSION.SDK_INT >= 28) {
                C4806i.f11850aY = C4806i.f11850aY || z11;
            }
            if (i11 > C4806i.f11876ay) {
                C4806i.f11876ay = i11;
            }
            if (f11 > C4806i.f11826aA) {
                C4806i.f11826aA = f11;
            }
            int i14 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
            if (i14 < C4806i.f11857af) {
                C4806i.f11857af = i14;
            }
            int i15 = message.getData().getInt("autoNotifyMaxInterval", 0);
            if (i15 >= C4806i.f11821W) {
                C4806i.f11821W = i15;
            }
            int i16 = message.getData().getInt("autoNotifyMinDistance", 0);
            if (i16 >= C4806i.f11823Y) {
                C4806i.f11823Y = i16;
            }
            int i17 = message.getData().getInt("autoNotifyMinTimeInterval", 0);
            if (i17 >= C4806i.f11822X) {
                C4806i.f11822X = i17;
            }
            LocationClientOption locationClientOption = this.f10552c;
            if (locationClientOption.mIsNeedDeviceDirect || locationClientOption.isNeedAltitude) {
                C4695t.m13150a().m13151a(this.f10552c.mIsNeedDeviceDirect);
                C4695t.m13150a().m13152b();
            }
            C4673b.this.f10532b = C4673b.this.f10532b || this.f10552c.isNeedAltitude;
            if (message.getData().getInt("hpdts", C4806i.f11829aD) == 1) {
                C4806i.f11829aD = 1;
            } else {
                C4806i.f11829aD = 0;
            }
            if (message.getData().getInt("oldts", C4806i.f11830aE) == 1) {
                C4806i.f11830aE = 1;
            } else {
                C4806i.f11830aE = 0;
            }
            int i18 = message.getData().getInt("onic", C4806i.f11831aF);
            if (i18 == 0) {
                C4806i.f11831aF = i18;
            }
            int i19 = message.getData().getInt("nlcs", C4806i.f11832aG);
            if (i19 == 1) {
                C4806i.f11832aG = i19;
            }
            C4806i.f11833aH = message.getData().getFloat("ncsr", C4806i.f11833aH);
            C4806i.f11834aI = message.getData().getFloat("cscr", C4806i.f11834aI);
            C4806i.f11835aJ = message.getData().getInt("cls", C4806i.f11835aJ);
            int[] intArray = message.getData().getIntArray("ocs");
            C4806i.f11836aK = intArray;
            C4806i.f11837aL = C4806i.m13880a(intArray);
            C4806i.f11838aM = message.getData().getInt("topCellNumber");
            C4806i.f11839aN = message.getData().getInt("locStrLength");
            C4806i.f11840aO = message.getData().getInt("hils");
            C4768f.m13694a().m13715a((WifiInfo) null, message.getData().getString("connectBssid", null));
        }

        /* renamed from: a */
        private int m12883a(double d11) {
            if (d11 >= 0.0d && d11 <= 10.0d) {
                return 0;
            }
            if (d11 <= 10.0d || d11 > 100.0d) {
                return (d11 <= 100.0d || d11 > 200.0d) ? 3 : 2;
            }
            return 1;
        }

        /* renamed from: b */
        public void m12895b() throws RemoteException {
            if (this.f10552c.location_change_notify) {
                m12884a(C4806i.f11878b ? 54 : 55);
            }
        }

        /* renamed from: c */
        private BDLocation m12889c() {
            BDLocation bDLocationM13682i = C4764d.m13612a().m13682i();
            if (bDLocationM13682i != null) {
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM13682i.getLongitude(), bDLocationM13682i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(dArrCoorEncrypt[0], dArrCoorEncrypt[1], this.f10552c.coorType);
                BDLocation bDLocation = new BDLocation();
                bDLocation.setLongitude(dArrCoorEncrypt2[0]);
                bDLocation.setLatitude(dArrCoorEncrypt2[1]);
                bDLocation.setTime(C4806i.m13869a());
                bDLocation.setLocType(61);
                bDLocation.setCoorType(this.f10552c.coorType);
                return bDLocation;
            }
            return null;
        }

        /* renamed from: d */
        private BDLocation m12890d() {
            BDLocation bDLocationM13682i = C4764d.m13612a().m13682i();
            if (bDLocationM13682i != null) {
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM13682i.getLongitude(), bDLocationM13682i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                BDLocation bDLocation = new BDLocation();
                bDLocation.setLongitude(dArrCoorEncrypt[0]);
                bDLocation.setLatitude(dArrCoorEncrypt[1]);
                bDLocation.setTime(C4806i.m13869a());
                bDLocation.setLocType(61);
                bDLocation.setCoorType("gcj02");
                return bDLocation;
            }
            return null;
        }

        /* renamed from: a */
        public int m12891a(int i11, boolean z11, BDLocation bDLocation) {
            double dM12882a;
            if (i11 == 100) {
                if (z11) {
                    BDLocation bDLocationM12889c = m12889c();
                    if (bDLocationM12889c == null) {
                        return 3;
                    }
                    m12882a(true, bDLocationM12889c, bDLocation);
                    return 3;
                }
                BDLocation bDLocationM12890d = m12890d();
                if (bDLocationM12890d == null) {
                    return 3;
                }
                m12882a(false, bDLocationM12890d, bDLocation);
                return 3;
            }
            if (i11 == 200 || i11 == 300) {
                return 1;
            }
            if (i11 != 400) {
                return i11 == 500 ? 1 : 0;
            }
            if (z11) {
                BDLocation bDLocationM12889c2 = m12889c();
                if (bDLocationM12889c2 == null) {
                    return -1;
                }
                dM12882a = m12882a(true, bDLocationM12889c2, bDLocation);
            } else {
                BDLocation bDLocationM12890d2 = m12890d();
                if (bDLocationM12890d2 == null) {
                    return -1;
                }
                dM12882a = m12882a(false, bDLocationM12890d2, bDLocation);
            }
            return m12883a(dM12882a);
        }

        /* renamed from: a */
        public void m12892a() throws RemoteException {
            m12884a(111);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m12884a(int i11) throws RemoteException {
            Message messageObtain = Message.obtain((Handler) null, i11);
            try {
                Messenger messenger = this.f10551b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f10553d = 0;
            } catch (Exception e11) {
                if (e11 instanceof DeadObjectException) {
                    this.f10553d++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m12885a(int i11, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain((Handler) null, i11);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f10551b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f10553d = 0;
            } catch (Exception e11) {
                if (e11 instanceof DeadObjectException) {
                    this.f10553d++;
                }
                e11.printStackTrace();
            }
        }

        /* renamed from: a */
        private void m12886a(int i11, String str, BDLocation bDLocation) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, bDLocation);
            bundle.setClassLoader(BDLocation.class.getClassLoader());
            Message messageObtain = Message.obtain((Handler) null, i11);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f10551b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f10553d = 0;
            } catch (Exception e11) {
                if (e11 instanceof DeadObjectException) {
                    this.f10553d++;
                }
            }
        }

        /* renamed from: a */
        public void m12893a(BDLocation bDLocation) throws RemoteException {
            m12894a(bDLocation, 21);
        }

        /* renamed from: a */
        public void m12894a(BDLocation bDLocation, int i11) throws RemoteException {
            int iM12891a;
            String str;
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (C4814h.m14010a().m14070e()) {
                bDLocation2.setIndoorLocMode(true);
            }
            if (i11 == 21) {
                m12886a(27, "locStr", bDLocation2);
            }
            String str2 = this.f10552c.coorType;
            if (str2 != null && !str2.equals("gcj02")) {
                double longitude = bDLocation2.getLongitude();
                double latitude = bDLocation2.getLatitude();
                if (longitude != Double.MIN_VALUE && latitude != Double.MIN_VALUE) {
                    if ((bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("gcj02")) || bDLocation2.getCoorType() == null) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f10552c.coorType);
                        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
                        str = this.f10552c.coorType;
                    } else if (bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("wgs84") && !this.f10552c.coorType.equals("bd09ll")) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, "wgs842mc");
                        bDLocation2.setLongitude(dArrCoorEncrypt2[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt2[1]);
                        str = "wgs84mc";
                    }
                    bDLocation2.setCoorType(str);
                }
                if (!C4806i.f11892l && bDLocation2.getMockGpsStrategy() > 0) {
                    iM12891a = m12891a(bDLocation2.getMockGpsStrategy(), true, bDLocation2);
                    bDLocation2.setMockGpsProbability(iM12891a);
                }
            } else if (!C4806i.f11892l && bDLocation2.getMockGpsStrategy() > 0) {
                iM12891a = m12891a(bDLocation2.getMockGpsStrategy(), false, bDLocation2);
                bDLocation2.setMockGpsProbability(iM12891a);
            }
            m12886a(i11, "locStr", bDLocation2);
        }
    }

    /* renamed from: com.baidu.location.b.b$b */
    public static class b {

        /* renamed from: a */
        private static C4673b f10556a = new C4673b();
    }

    private C4673b() {
        this.f10534f = null;
        this.f10535g = false;
        this.f10536h = true;
        this.f10531a = false;
        this.f10532b = false;
        this.f10537i = null;
        this.f10538j = null;
        this.f10539k = new Object();
        this.f10540l = -1L;
        this.f10542n = null;
        this.f10543o = null;
        this.f10544p = null;
        this.f10545q = new String[]{"name", "mac", "onLng", "onLat", "onLocType", "onTime", "offLng", "offLat", "offLocType", "offTime"};
        this.f10533e = 0;
        this.f10546r = null;
        this.f10547s = false;
        this.f10548t = false;
        this.f10549u = null;
        this.f10534f = new ArrayList<>();
        this.f10541m = new LruCache<>(3);
        this.f10543o = C4693r.m13122a().m13124a("sp_loc_map_end_str", "");
        this.f10542n = C4693r.m13122a().m13124a("sp_loc_navi_end_str", "");
        this.f10544p = C4693r.m13122a().m13124a("sp_loc_last_navi_end_str", "");
        String strM13124a = C4693r.m13122a().m13124a("sp_bluetooth_info", "");
        if (strM13124a == null || "".equals(strM13124a)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM13124a);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                this.f10541m.put(jSONObject.getString("mac"), jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    private a m12859a(Messenger messenger) {
        if (this.f10534f == null) {
            return null;
        }
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        synchronized (this.f10539k) {
            try {
                Iterator<a> it = this.f10534f.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.f10551b.equals(messenger)) {
                        return next;
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: g */
    private void m12865g() throws Throwable {
        boolean z11;
        boolean z12 = false;
        try {
            try {
                synchronized (this.f10539k) {
                    try {
                        Iterator<a> it = this.f10534f.iterator();
                        z11 = false;
                        while (it.hasNext()) {
                            LocationClientOption locationClientOption = it.next().f10552c;
                            if (locationClientOption.openGps) {
                                z12 = true;
                            }
                            if (locationClientOption.location_change_notify) {
                                z11 = true;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = false;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
            z11 = false;
        }
        try {
            throw th;
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
            C4806i.f11825a = z11;
            if (this.f10535g != z12 || (!C4764d.m13612a().m13685l() && this.f10535g)) {
                this.f10535g = z12;
                C4764d.m13612a().m13674a(this.f10535g);
            }
        }
    }

    /* renamed from: b */
    public void m12871b() {
        synchronized (this.f10539k) {
            try {
                ArrayList<a> arrayList = this.f10534f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            } catch (Throwable unused) {
            }
        }
        this.f10537i = null;
        m12864f();
    }

    /* renamed from: c */
    public void m12874c() {
        synchronized (this.f10539k) {
            try {
                Iterator<a> it = this.f10534f.iterator();
                while (it.hasNext()) {
                    it.next().m12892a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public int m12877d(Message message) {
        Messenger messenger;
        a aVarM12859a;
        if (message == null || (messenger = message.replyTo) == null || (aVarM12859a = m12859a(messenger)) == null || aVarM12859a.f10552c == null) {
            return 1;
        }
        return C4806i.f11886f;
    }

    /* renamed from: e */
    public int m12880e(Message message) {
        Messenger messenger;
        a aVarM12859a;
        LocationClientOption locationClientOption;
        if (message == null || (messenger = message.replyTo) == null || (aVarM12859a = m12859a(messenger)) == null || (locationClientOption = aVarM12859a.f10552c) == null) {
            return 1000;
        }
        return locationClientOption.scanSpan;
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.b$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4673b f10557a;

        /* renamed from: b */
        private int f10558b;

        /* renamed from: c */
        private boolean f10559c;
        public transient NBSRunnableInspect nbsHandler;

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f10559c) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            this.f10558b++;
            this.f10557a.f10548t = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C4673b m12860a() {
        return b.f10556a;
    }

    /* renamed from: h */
    private void m12866h() {
        try {
            Iterator<a> it = this.f10534f.iterator();
            while (it.hasNext()) {
                C4806i.f11886f = Math.min(C4806i.f11886f, it.next().f10552c.priority);
            }
            if (ServiceC4716f.isServing) {
                return;
            }
            C4806i.f11886f = 4;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m12872b(Message message) {
        synchronized (this.f10539k) {
            try {
                a aVarM12859a = m12859a(message.replyTo);
                if (aVarM12859a != null) {
                    this.f10534f.remove(aVarM12859a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C4695t.m13150a().m13154c();
        m12864f();
        if (this.f10547s) {
            m12862a("stop");
            this.f10533e = 0;
        }
    }

    /* renamed from: c */
    public void m12875c(BDLocation bDLocation) {
        Address addressM13091a = C4690o.m13074c().m13091a(bDLocation);
        String strM13098f = C4690o.m13074c().m13098f();
        List<Poi> listM13099g = C4690o.m13074c().m13099g();
        PoiRegion poiRegionM13100h = C4690o.m13074c().m13100h();
        if (addressM13091a != null) {
            bDLocation.setAddr(addressM13091a);
        }
        if (strM13098f != null) {
            bDLocation.setLocationDescribe(strM13098f);
        }
        if (listM13099g != null) {
            bDLocation.setPoiList(listM13099g);
        }
        if (poiRegionM13100h != null) {
            bDLocation.setPoiRegion(poiRegionM13100h);
        }
        if (C4814h.m14010a().m14071f() && C4814h.m14010a().m14072g() != null) {
            bDLocation.setFloor(C4814h.m14010a().m14072g());
            bDLocation.setIndoorLocMode(true);
            if (C4814h.m14010a().m14073h() != null) {
                bDLocation.setBuildingID(C4814h.m14010a().m14073h());
            }
        }
        m12869a(bDLocation);
        C4690o.m13074c().m13095c(bDLocation);
    }

    /* renamed from: d */
    public String m12878d() {
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuffer stringBuffer = new StringBuffer(256);
        if (this.f10534f.isEmpty()) {
            sb2 = new StringBuilder();
        } else {
            String string = stringBuffer.toString();
            try {
                a aVar = this.f10534f.get(0);
                String str = aVar.f10552c.prodName;
                if (str != null) {
                    stringBuffer.append(str);
                }
                if (aVar.f10550a != null) {
                    stringBuffer.append(Constants.COLON_SEPARATOR);
                    stringBuffer.append(aVar.f10550a);
                    stringBuffer.append("|");
                }
                if (string == null || string.equals("")) {
                    sb3 = new StringBuilder();
                    sb3.append("&prod=");
                    sb3.append(C4797b.f11691f);
                    sb3.append(Constants.COLON_SEPARATOR);
                    string = C4797b.f11690e;
                } else {
                    sb3 = new StringBuilder();
                    sb3.append("&prod=");
                }
                sb3.append(string);
                return sb3.toString();
            } catch (Exception unused) {
                sb2 = new StringBuilder();
            }
        }
        sb2.append("&prod=");
        sb2.append(C4797b.f11691f);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(C4797b.f11690e);
        return sb2.toString();
    }

    /* renamed from: e */
    public void m12881e() {
        try {
            synchronized (this.f10539k) {
                try {
                    Iterator<a> it = this.f10534f.iterator();
                    while (it.hasNext()) {
                        it.next().m12895b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m12864f() throws Throwable {
        m12865g();
        m12881e();
        m12866h();
    }

    /* renamed from: a */
    public void m12867a(Bundle bundle, int i11) {
        synchronized (this.f10539k) {
            Iterator<a> it = this.f10534f.iterator();
            while (it.hasNext()) {
                try {
                    a next = it.next();
                    next.m12885a(i11, bundle);
                    if (next.f10553d > 4) {
                        it.remove();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: b */
    public void m12873b(BDLocation bDLocation) {
        BDLocation bDLocation2;
        if (bDLocation == null || bDLocation.getLocType() != 161 || C4669a.m12835a().m12841c()) {
            if (!bDLocation.hasAltitude() && this.f10532b && (bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
                double d11 = C4702a.m13211a().m13217a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
                C4702a.m13211a();
                if (d11 < 9999.0d) {
                    bDLocation.setAltitude(d11);
                }
            }
            if (bDLocation.getLocType() == 61) {
                bDLocation.setGpsAccuracyStatus(C4702a.m13211a().m13216a(bDLocation));
            }
            synchronized (this.f10539k) {
                Iterator<a> it = this.f10534f.iterator();
                while (it.hasNext()) {
                    try {
                        a next = it.next();
                        next.m12893a(bDLocation);
                        if (next.f10553d > 4) {
                            it.remove();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            if (this.f10538j == null) {
                BDLocation bDLocation3 = new BDLocation();
                this.f10538j = bDLocation3;
                bDLocation3.setLocType(505);
            }
            synchronized (this.f10539k) {
                Iterator<a> it2 = this.f10534f.iterator();
                while (it2.hasNext()) {
                    try {
                        a next2 = it2.next();
                        next2.m12893a(this.f10538j);
                        if (next2.f10553d > 4) {
                            it2.remove();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (bDLocation != null && (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
            C4675c.m12898a().m12907a(bDLocation.getLatitude(), bDLocation.getLongitude());
            C4675c.m12898a().m12908a(bDLocation.getCityCode());
        }
        boolean z11 = C4690o.f10994j;
        if (z11) {
            C4690o.f10994j = false;
        }
        if (C4806i.f11821W >= 10000) {
            if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
                BDLocation bDLocation4 = this.f10537i;
                if (bDLocation4 != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f10537i.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                    if (fArr[0] <= C4806i.f11823Y && !z11) {
                        return;
                    }
                    this.f10537i = null;
                    bDLocation2 = new BDLocation(bDLocation);
                } else {
                    bDLocation2 = new BDLocation(bDLocation);
                }
                this.f10537i = bDLocation2;
            }
        }
    }

    /* renamed from: c */
    public boolean m12876c(Message message) {
        a aVarM12859a = m12859a(message.replyTo);
        if (aVarM12859a == null) {
            return false;
        }
        LocationClientOption locationClientOption = aVarM12859a.f10552c;
        int i11 = locationClientOption.scanSpan;
        locationClientOption.scanSpan = message.getData().getInt("scanSpan", aVarM12859a.f10552c.scanSpan);
        if (aVarM12859a.f10552c.scanSpan < 1000) {
            C4695t.m13150a().m13154c();
            this.f10531a = false;
        } else {
            this.f10531a = true;
        }
        LocationClientOption locationClientOption2 = aVarM12859a.f10552c;
        if (locationClientOption2.scanSpan > 999 && i11 < 1000) {
            if (locationClientOption2.mIsNeedDeviceDirect || locationClientOption2.isNeedAltitude) {
                C4695t.m13150a().m13151a(aVarM12859a.f10552c.mIsNeedDeviceDirect);
                C4695t.m13150a().m13152b();
            }
            this.f10532b = this.f10532b || aVarM12859a.f10552c.isNeedAltitude;
            z = true;
        }
        aVarM12859a.f10552c.openGps = message.getData().getBoolean("openGPS", aVarM12859a.f10552c.openGps);
        String string = message.getData().getString("coorType");
        LocationClientOption locationClientOption3 = aVarM12859a.f10552c;
        if (string == null || string.equals("")) {
            string = aVarM12859a.f10552c.coorType;
        }
        locationClientOption3.coorType = string;
        String string2 = message.getData().getString("addrType");
        LocationClientOption locationClientOption4 = aVarM12859a.f10552c;
        if (string2 == null || string2.equals("")) {
            string2 = aVarM12859a.f10552c.addrType;
        }
        locationClientOption4.addrType = string2;
        if (!C4806i.f11885e.equals(aVarM12859a.f10552c.addrType)) {
            C4690o.m13074c().m13104l();
        }
        aVarM12859a.f10552c.timeOut = message.getData().getInt("timeOut", aVarM12859a.f10552c.timeOut);
        aVarM12859a.f10552c.location_change_notify = message.getData().getBoolean("location_change_notify", aVarM12859a.f10552c.location_change_notify);
        aVarM12859a.f10552c.priority = message.getData().getInt("priority", aVarM12859a.f10552c.priority);
        C4806i.f11886f = aVarM12859a.f10552c.priority;
        int i12 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
        if (i12 < C4806i.f11857af) {
            C4806i.f11857af = i12;
        }
        m12864f();
        return z;
    }

    /* renamed from: d */
    public void m12879d(BDLocation bDLocation) {
        m12875c(bDLocation);
    }

    /* renamed from: a */
    public void m12868a(Message message) {
        if (message == null || message.replyTo == null) {
            return;
        }
        f10529c = System.currentTimeMillis();
        this.f10531a = true;
        C4768f.m13694a().m13737i();
        m12861a(new a(message));
        m12864f();
        if (this.f10547s) {
            m12862a("start");
            this.f10533e = 0;
        }
    }

    /* renamed from: a */
    public void m12869a(BDLocation bDLocation) {
        m12873b(bDLocation);
    }

    /* renamed from: a */
    private void m12861a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.f10539k) {
            try {
                if (m12859a(aVar.f10551b) != null) {
                    aVar.m12884a(14);
                } else {
                    this.f10534f.add(aVar);
                    aVar.m12884a(13);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private void m12862a(String str) {
        Intent intent = new Intent("com.baidu.location.flp.log");
        intent.setPackage("com.baidu.baidulocationdemo");
        intent.putExtra("data", str);
        intent.putExtra("pack", C4797b.f11690e);
        intent.putExtra("tag", "state");
        ServiceC4716f.getServiceContext().sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m12870a(boolean z11) {
        this.f10531a = z11;
        f10530d = z11 ? 1 : 0;
    }
}
