package com.baidu.location.p135b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.p134a.C4669a;
import com.baidu.location.p138e.C4709a;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4806i;
import com.google.android.material.timepicker.TimeModel;
import com.googlecode.mp4parser.boxes.dece.BaseLocationBox;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4682g {

    /* renamed from: s */
    private static char[] f10831s = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.".toCharArray();

    /* renamed from: a */
    String f10832a;

    /* renamed from: b */
    String f10833b;

    /* renamed from: d */
    private Context f10835d;

    /* renamed from: e */
    private TelephonyManager f10836e;

    /* renamed from: g */
    private WifiManager f10838g;

    /* renamed from: i */
    private String f10840i;

    /* renamed from: j */
    private String f10841j;

    /* renamed from: k */
    private LocationClientOption f10842k;

    /* renamed from: l */
    private a f10843l;

    /* renamed from: n */
    private String f10845n;

    /* renamed from: o */
    private String f10846o;

    /* renamed from: p */
    private boolean f10847p;

    /* renamed from: f */
    private C4717a f10837f = new C4717a();

    /* renamed from: h */
    private C4776k f10839h = null;

    /* renamed from: m */
    private String f10844m = null;

    /* renamed from: c */
    b f10834c = new b();

    /* renamed from: q */
    private String f10848q = null;

    /* renamed from: r */
    private long f10849r = 0;

    /* renamed from: t */
    private boolean f10850t = false;

    /* renamed from: u */
    private long f10851u = 0;

    /* renamed from: v */
    private boolean f10852v = false;

    /* renamed from: com.baidu.location.b.g$a */
    public interface a {
        void onReceiveLocation(BDLocation bDLocation);
    }

    /* renamed from: com.baidu.location.b.g$b */
    public class b extends AbstractC4804g {

        /* renamed from: b */
        LocationManager f10855b;

        /* renamed from: c */
        a f10856c;

        /* renamed from: a */
        String f10854a = null;

        /* renamed from: d */
        boolean f10857d = false;

        /* renamed from: com.baidu.location.b.g$b$a */
        public class a implements LocationListener {
            private a() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                b.this.m12965c();
                b.this.f10857d = true;
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i11, Bundle bundle) {
            }
        }

        /* renamed from: a */
        private void m12962a() {
            try {
                this.f10855b = (LocationManager) C4682g.this.f10835d.getSystemService("location");
                a aVar = new a();
                this.f10856c = aVar;
                LocationManager locationManager = this.f10855b;
                if (locationManager != null) {
                    try {
                        locationManager.requestLocationUpdates(Constant.NETWORK_KEY, 1000L, 0.0f, aVar, Looper.getMainLooper());
                    } catch (SecurityException e11) {
                        e11.printStackTrace();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        public b() {
            this.f11769dR = new HashMap();
        }

        /* renamed from: a */
        private void m12963a(BDLocation bDLocation) {
            try {
                if (bDLocation.hasAddr()) {
                    Address address = bDLocation.getAddress();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(address.country);
                    stringBuffer.append(";");
                    stringBuffer.append(address.countryCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.province);
                    stringBuffer.append(";");
                    stringBuffer.append(address.city);
                    stringBuffer.append(";");
                    stringBuffer.append(address.cityCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.district);
                    stringBuffer.append(";");
                    stringBuffer.append(address.street);
                    stringBuffer.append(";");
                    stringBuffer.append(address.streetNumber);
                    stringBuffer.append(";");
                    stringBuffer.append(address.adcode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.town);
                    String strEncodeToString = Base64.encodeToString((System.currentTimeMillis() + "_" + stringBuffer.toString()).getBytes("UTF-8"), 0);
                    SharedPreferences sharedPreferencesM13121a = C4693r.m13121a(C4682g.this.f10835d);
                    if (sharedPreferencesM13121a != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferencesM13121a.edit();
                        editorEdit.putString("FirstLocAddr", strEncodeToString);
                        editorEdit.apply();
                    }
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m12965c() {
            LocationManager locationManager;
            a aVar = this.f10856c;
            if (aVar == null || (locationManager = this.f10855b) == null) {
                return;
            }
            try {
                locationManager.removeUpdates(aVar);
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            if (C4682g.this.f10845n != null && C4682g.this.f10846o != null) {
                this.f10854a += String.format(Locale.CHINA, "&ki=%s&sn=%s", C4682g.this.f10845n, C4682g.this.f10846o);
            }
            String str = this.f10854a + "&enc=2";
            this.f10854a = str;
            String strEncodeTp4 = Jni.encodeTp4(str);
            this.f10854a = null;
            this.f11769dR.put(BaseLocationBox.TYPE, strEncodeTp4);
            this.f11769dR.put("trtm", String.format(Locale.CHINA, TimeModel.NUMBER_FORMAT, Long.valueOf(System.currentTimeMillis())));
        }

        /* renamed from: a */
        public void m12966a(String str) {
            this.f10854a = str;
            m13863e(C4801d.f11733c);
            if (C4682g.this.f10850t) {
                m12962a();
                final Timer timer = new Timer();
                timer.schedule(new TimerTask() { // from class: com.baidu.location.b.g.b.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        b bVar = b.this;
                        if (!bVar.f10857d) {
                            bVar.m12965c();
                        }
                        timer.cancel();
                        timer.purge();
                    }
                }, 10000L);
                SharedPreferences.Editor editorEdit = C4682g.this.f10835d.getSharedPreferences("cuidRelate", 0).edit();
                editorEdit.putLong("reqtime", System.currentTimeMillis());
                editorEdit.apply();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
        
            r6 = r5.f11767dP;
         */
        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo12653a(boolean z11) {
            String strM13034b;
            BDLocation bDLocation;
            String str;
            if (!z11 || strM13034b == null) {
                C4682g.this.m12945b(63);
            } else {
                try {
                    if (strM13034b.contains("enc3")) {
                        strM13034b = C4806i.m13896e(strM13034b);
                    } else if (strM13034b.contains("\"enc\"")) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM13034b);
                            if (jSONObject.has("enc")) {
                                strM13034b = C4688m.m13032a().m13034b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strM13034b);
                        C4682g.this.m12941a(strM13034b);
                        if (!C4682g.this.f10842k.isOnceLocation()) {
                            m12963a(bDLocation);
                        }
                    } catch (Exception unused) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(63);
                    }
                    if (bDLocation.getLocType() == 161) {
                        if ("wgs84".equals(bDLocation.getCoorType())) {
                            if (C4682g.this.f10842k.coorType.equals("bd09")) {
                                str = "wgs84mc";
                            }
                            bDLocation.setLocationID(Jni.en1(C4682g.this.f10832a + ";" + C4682g.this.f10833b + ";" + bDLocation.getTime()));
                            bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                            C4682g.this.f10852v = true;
                            C4682g.this.f10843l.onReceiveLocation(bDLocation);
                        } else {
                            str = C4682g.this.f10842k.coorType;
                        }
                        bDLocation.setCoorType(str);
                        bDLocation.setLocationID(Jni.en1(C4682g.this.f10832a + ";" + C4682g.this.f10833b + ";" + bDLocation.getTime()));
                        bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                        C4682g.this.f10852v = true;
                        C4682g.this.f10843l.onReceiveLocation(bDLocation);
                    } else {
                        C4682g.this.m12945b(bDLocation.getLocType());
                    }
                } catch (Exception e12) {
                    C4682g.this.m12945b(63);
                    e12.printStackTrace();
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
        }
    }

    /* renamed from: com.baidu.location.b.g$c */
    public class c {

        /* renamed from: a */
        public String f10862a;

        /* renamed from: b */
        public int f10863b;

        public c(String str, int i11) {
            this.f10862a = str;
            this.f10863b = i11;
        }
    }

    /* renamed from: a */
    private Object m12935a(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    /* renamed from: k */
    private List<WifiConfiguration> m12952k() {
        try {
            WifiManager wifiManager = this.f10838g;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public String m12954b() {
        try {
            return m12936a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public void m12957e() {
        C4768f.m13694a().m13729c();
    }

    /* renamed from: h */
    public String m12960h() {
        String strReplace;
        try {
            String strM12959g = m12959g();
            strReplace = strM12959g != null ? strM12959g.replace(Constants.COLON_SEPARATOR, "") : null;
        } catch (Exception unused) {
        }
        if (strReplace == null || strReplace.length() == 12) {
            return new String(strReplace);
        }
        return null;
    }

    /* renamed from: a */
    private String m12936a(int i11) throws NoSuchAlgorithmException {
        String strM13724b;
        String strM13717a;
        C4717a c4717a;
        try {
            C4717a c4717aM13711a = C4768f.m13694a().m13711a(this.f10837f, this.f10836e);
            this.f10837f = c4717aM13711a;
            strM13724b = (c4717aM13711a == null || !c4717aM13711a.m13484b()) ? null : C4768f.m13694a().m13724b(this.f10837f);
            try {
                if (!TextUtils.isEmpty(strM13724b) && (c4717a = this.f10837f) != null && c4717a.f11406n != null) {
                    strM13724b = strM13724b + this.f10837f.f11406n;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strM13724b = null;
        }
        try {
            this.f10839h = null;
        } catch (Exception unused3) {
        }
        if (!m12942a(this.f10838g) || this.f10842k.priority == 4) {
            strM13717a = null;
        } else {
            this.f10839h = new C4776k(this.f10838g.getScanResults(), 0L);
            strM13717a = C4768f.m13694a().m13717a(this.f10839h, i11, m12960h(), this.f10850t, C4670a.m12845a().f10499b);
            try {
                LocationClientOption locationClientOption = this.f10842k;
                if (locationClientOption != null && locationClientOption.isOnceLocation()) {
                    this.f10838g.startScan();
                }
            } catch (Exception unused4) {
            }
        }
        if (strM13724b == null && strM13717a == null) {
            this.f10844m = null;
            return null;
        }
        if (strM13717a != null) {
            if (strM13724b == null) {
                strM13724b = strM13717a;
            } else {
                strM13724b = strM13724b + strM13717a;
            }
        }
        if (strM13724b == null) {
            return null;
        }
        this.f10844m = strM13724b;
        if (this.f10840i != null) {
            this.f10844m += this.f10840i;
        }
        m12951j();
        return strM13724b + this.f10840i;
    }

    /* renamed from: c */
    public void m12955c() {
        LocationClientOption locationClientOption;
        BDLocation bDLocationM13303a;
        if (this.f10844m == null) {
            int iM13901h = C4806i.m13901h(this.f10835d);
            m12945b(iM13901h == -1 ? 69 : iM13901h == -2 ? 70 : iM13901h == 0 ? 71 : 62);
            return;
        }
        if (this.f10847p) {
            if (this.f10835d != null) {
                C4679e.m12918a().m12926a(this.f10835d);
                this.f10844m += C4679e.m12918a().m12928b();
            }
            String strM12840b = C4669a.m12835a().m12840b();
            if (strM12840b != null) {
                this.f10844m += "&ak=" + strM12840b + "&aks=lbs_locsdk";
            }
            BDLocation bDLocation = null;
            if (this.f10838g != null && (locationClientOption = this.f10842k) != null && locationClientOption.scanSpan >= 1000 && !locationClientOption.getAddrType().equals("all")) {
                LocationClientOption locationClientOption2 = this.f10842k;
                if (!locationClientOption2.isNeedAptag && !locationClientOption2.isNeedAptagd && !locationClientOption2.isOnceLocation()) {
                    try {
                        String strM13731d = this.f10837f != null ? C4768f.m13694a().m13731d(this.f10837f) : null;
                        WifiManager wifiManager = this.f10838g;
                        if (wifiManager != null) {
                            bDLocationM13303a = C4709a.m13290a().m13303a(strM13731d, this.f10842k.priority != 4 ? wifiManager.getScanResults() : null, false);
                            if (bDLocationM13303a != null && bDLocationM13303a.getLocType() == 66 && Math.abs(bDLocationM13303a.getLatitude()) < 0.10000000149011612d && Math.abs(bDLocationM13303a.getLongitude()) < 0.10000000149011612d) {
                                bDLocationM13303a.setLocType(67);
                            }
                        } else {
                            bDLocationM13303a = null;
                        }
                        if (bDLocationM13303a != null) {
                            bDLocationM13303a.getLocType();
                        }
                        if (bDLocationM13303a != null) {
                            bDLocationM13303a.getLocType();
                        }
                        if (!this.f10842k.coorType.equals("gcj02") && bDLocationM13303a != null && bDLocationM13303a.getLocType() == 66) {
                            double longitude = bDLocationM13303a.getLongitude();
                            double latitude = bDLocationM13303a.getLatitude();
                            if (Math.abs(longitude) > 0.10000000149011612d && Math.abs(latitude) > 0.10000000149011612d) {
                                double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f10842k.coorType);
                                bDLocationM13303a.setLongitude(dArrCoorEncrypt[0]);
                                bDLocationM13303a.setLatitude(dArrCoorEncrypt[1]);
                                bDLocationM13303a.setCoorType(this.f10842k.coorType);
                            }
                        }
                        if (bDLocationM13303a != null && bDLocationM13303a.getLocType() == 66 && Math.abs(bDLocationM13303a.getLatitude()) > 0.10000000149011612d && Math.abs(bDLocationM13303a.getLongitude()) > 0.10000000149011612d) {
                            if (!this.f10852v) {
                                this.f10843l.onReceiveLocation(bDLocationM13303a);
                            }
                            bDLocation = bDLocationM13303a;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (bDLocation == null) {
                this.f10834c.m12966a(this.f10844m);
            }
        }
    }

    /* renamed from: d */
    public void m12956d() {
        if ((this.f10838g.isWifiEnabled() || this.f10838g.isScanAlwaysAvailable()) && this.f10842k.priority != 4) {
            C4768f.m13694a().m13712a(0);
        }
        if (C4806i.m13866a(this.f10835d, "android.permission.ACCESS_FINE_LOCATION") == 1) {
            C4768f.m13694a().m13734f();
        }
    }

    /* renamed from: f */
    public void m12958f() {
        C4768f.m13694a().m13732d();
    }

    /* renamed from: g */
    public String m12959g() {
        WifiInfo connectionInfo;
        if (this.f10838g == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f10849r > 1000 && (connectionInfo = this.f10838g.getConnectionInfo()) != null) {
            this.f10848q = connectionInfo.getBSSID();
            this.f10849r = jCurrentTimeMillis;
        }
        return this.f10848q;
    }

    public C4682g(Context context, LocationClientOption locationClientOption, a aVar, String str, boolean z11) {
        StringBuilder sb2;
        String str2 = null;
        this.f10835d = null;
        this.f10836e = null;
        this.f10838g = null;
        this.f10840i = null;
        this.f10841j = null;
        this.f10845n = null;
        this.f10846o = null;
        this.f10832a = null;
        this.f10833b = null;
        this.f10847p = false;
        Context applicationContext = context.getApplicationContext();
        this.f10835d = applicationContext;
        try {
            C4806i.f11874aw = applicationContext.getPackageName();
        } catch (Exception unused) {
        }
        this.f10847p = true;
        this.f10842k = new LocationClientOption(locationClientOption);
        this.f10843l = aVar;
        this.f10832a = this.f10835d.getPackageName();
        this.f10833b = null;
        try {
            this.f10836e = (TelephonyManager) this.f10835d.getSystemService("phone");
            this.f10838g = (WifiManager) this.f10835d.getApplicationContext().getSystemService("wifi");
        } catch (Exception unused2) {
        }
        if (this.f10842k.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
            C4768f.m13694a().m13718a(this.f10835d);
        }
        this.f10841j = "&" + this.f10832a + "&" + ((String) null);
        try {
            this.f10833b = LBSAuthManager.getInstance(this.f10835d).getCUID();
        } catch (Throwable unused3) {
            this.f10833b = null;
            this.f10836e = null;
            this.f10838g = null;
        }
        if (this.f10833b != null) {
            C4806i.f11894n = "" + this.f10833b;
            sb2 = new StringBuilder();
            sb2.append("&prod=");
            sb2.append(this.f10842k.prodName);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f10832a);
            sb2.append("|&cu=");
            str2 = this.f10833b;
        } else {
            sb2 = new StringBuilder();
            sb2.append("&prod=");
            sb2.append(this.f10842k.prodName);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f10832a);
            sb2.append("|&im=");
        }
        sb2.append(str2);
        sb2.append("&coor=");
        sb2.append(locationClientOption.getCoorType());
        this.f10840i = sb2.toString();
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&fw=");
        stringBuffer.append("9.571");
        stringBuffer.append("&sdk=");
        stringBuffer.append("9.571");
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append("12");
        locationClientOption.getAddrType();
        if (locationClientOption.getAddrType() != null && locationClientOption.getAddrType().equals("all")) {
            this.f10840i += "&addr=allj2";
            if (locationClientOption.isNeedNewVersionRgc) {
                stringBuffer.append("&adtp=n2");
            }
        }
        if (locationClientOption.isNeedAptag || locationClientOption.isNeedAptagd) {
            this.f10840i += "&sema=";
            if (locationClientOption.isNeedAptag) {
                this.f10840i += "aptag|";
            }
            if (locationClientOption.isNeedAptagd) {
                this.f10840i += "aptagd2|";
            }
            this.f10845n = C4669a.m12836b(this.f10835d);
            this.f10846o = C4669a.m12837c(this.f10835d);
        }
        stringBuffer.append("&first=1");
        if (z11) {
            stringBuffer.append("&state=fore");
        }
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        this.f10840i += stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12945b(int i11) {
        LocationClientOption locationClientOption = this.f10842k;
        if (locationClientOption == null || !locationClientOption.isOnceLocation()) {
            return;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLocType(i11);
        bDLocation.setLocationID(Jni.en1(this.f10832a + ";" + this.f10833b + ";" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()))));
        a aVar = this.f10843l;
        if (aVar != null) {
            aVar.onReceiveLocation(bDLocation);
        }
    }

    /* renamed from: i */
    private boolean m12950i() {
        if (C4670a.m12845a().f10501d == 0) {
            return false;
        }
        SharedPreferences sharedPreferences = this.f10835d.getApplicationContext().getSharedPreferences("cuidRelate", 0);
        if (!sharedPreferences.contains("isInstalled")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (C4806i.m13886b(this.f10835d, "com.baidu.map.location")) {
                editorEdit.putInt("isInstalled", 1);
                editorEdit.apply();
            } else {
                editorEdit.putInt("isInstalled", 0);
                return false;
            }
        } else if (sharedPreferences.getInt("isInstalled", -1) == 0) {
            return false;
        }
        if (sharedPreferences.getInt("cuidoc", 1) == 0 || (System.currentTimeMillis() - sharedPreferences.getLong("reqtime", 0L)) / 1000 < sharedPreferences.getLong("cuidfreq", 60L) || C4806i.m13888c(this.f10835d) < 2 || !m12942a(this.f10838g) || this.f10839h.m13783a() <= 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12951j() throws NoSuchAlgorithmException {
        String strM13874a;
        if (m12950i()) {
            this.f10850t = true;
            C4776k c4776k = this.f10839h;
            String strM13874a2 = null;
            if (c4776k != null) {
                if (c4776k.m13783a() >= 10) {
                    String strM13717a = C4768f.m13694a().m13717a(this.f10839h, 9, m12960h(), this.f10850t, C4670a.m12845a().f10499b);
                    if (!TextUtils.isEmpty(strM13717a)) {
                        strM13874a = C4806i.m13874a(strM13717a.getBytes(), false);
                    }
                } else {
                    C4768f c4768fM13694a = C4768f.m13694a();
                    C4776k c4776k2 = this.f10839h;
                    String strM13717a2 = c4768fM13694a.m13717a(c4776k2, c4776k2.m13783a(), m12960h(), this.f10850t, C4670a.m12845a().f10499b);
                    if (!TextUtils.isEmpty(strM13717a2)) {
                        strM13874a = C4806i.m13874a(strM13717a2.getBytes(), false);
                    }
                }
            } else {
                strM13874a = null;
            }
            String strM12938a = m12938a(m12952k());
            if (!TextUtils.isEmpty(strM12938a)) {
                strM13874a2 = C4806i.m13874a(strM12938a.getBytes(), false);
            }
            if (!TextUtils.isEmpty(strM13874a)) {
                this.f10844m += "&swf5=" + strM13874a;
                this.f10850t = true;
            } else {
                this.f10850t = false;
            }
            if (!TextUtils.isEmpty(strM13874a2)) {
                this.f10844m += "&hwf5=" + strM13874a2;
                this.f10850t = true;
                return;
            }
            return;
        }
        this.f10850t = false;
    }

    /* renamed from: a */
    private String m12938a(List<WifiConfiguration> list) {
        ArrayList<c> arrayList;
        int iIntValue;
        int i11 = 0;
        if (list == null || list.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (WifiConfiguration wifiConfiguration : list) {
                String str = wifiConfiguration.SSID;
                try {
                    iIntValue = ((Integer) m12935a(wifiConfiguration, "numAssociation")).intValue();
                } catch (Throwable unused) {
                    iIntValue = 0;
                }
                if (iIntValue > 0 && !TextUtils.isEmpty(str)) {
                    arrayList.add(new c(str, iIntValue));
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, new Comparator<c>() { // from class: com.baidu.location.b.g.1
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(c cVar, c cVar2) {
                    int i12 = cVar.f10863b;
                    int i13 = cVar2.f10863b;
                    if (i12 > i13) {
                        return -1;
                    }
                    return i12 == i13 ? 0 : 1;
                }
            });
        }
        StringBuffer stringBuffer = new StringBuffer(200);
        for (c cVar : arrayList) {
            stringBuffer.append(cVar.f10862a);
            stringBuffer.append(",");
            stringBuffer.append(cVar.f10863b);
            stringBuffer.append("|");
            i11++;
            if (i11 == 4) {
                break;
            }
        }
        if (arrayList.size() >= 5) {
            stringBuffer.append(((c) arrayList.get(4)).f10862a);
            stringBuffer.append(",");
            stringBuffer.append(((c) arrayList.get(4)).f10863b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m12953a() {
        m12954b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12941a(String str) throws NumberFormatException {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("content");
            String string = jSONObject.has("ideocfre") ? jSONObject.getString("ideocfre") : null;
            if (TextUtils.isEmpty(string) || !string.contains("|") || (strArrSplit = string.split("\\|")) == null || strArrSplit.length < 2) {
                return;
            }
            int i11 = Integer.parseInt(strArrSplit[0]);
            long j11 = Long.parseLong(strArrSplit[1]);
            SharedPreferences.Editor editorEdit = this.f10835d.getSharedPreferences("cuidRelate", 0).edit();
            editorEdit.putInt("cuidoc", i11);
            editorEdit.putLong("cuidfreq", j11);
            editorEdit.apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m12942a(WifiManager wifiManager) {
        try {
            if (wifiManager.isWifiEnabled()) {
                return true;
            }
            return wifiManager.isScanAlwaysAvailable();
        } catch (Throwable unused) {
            return false;
        }
    }
}
