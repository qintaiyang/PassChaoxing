package com.baidu.location.p102b;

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
import com.baidu.location.p101a.C4143a;
import com.baidu.location.p105e.C4183a;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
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
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6273f;

/* renamed from: com.baidu.location.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4156g {

    /* renamed from: s */
    private static char[] f9104s = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.".toCharArray();

    /* renamed from: a */
    String f9105a;

    /* renamed from: b */
    String f9106b;

    /* renamed from: d */
    private Context f9108d;

    /* renamed from: e */
    private TelephonyManager f9109e;

    /* renamed from: g */
    private WifiManager f9111g;

    /* renamed from: i */
    private String f9113i;

    /* renamed from: j */
    private String f9114j;

    /* renamed from: k */
    private LocationClientOption f9115k;

    /* renamed from: l */
    private a f9116l;

    /* renamed from: n */
    private String f9118n;

    /* renamed from: o */
    private String f9119o;

    /* renamed from: p */
    private boolean f9120p;

    /* renamed from: f */
    private C4191a f9110f = new C4191a();

    /* renamed from: h */
    private C4250k f9112h = null;

    /* renamed from: m */
    private String f9117m = null;

    /* renamed from: c */
    b f9107c = new b();

    /* renamed from: q */
    private String f9121q = null;

    /* renamed from: r */
    private long f9122r = 0;

    /* renamed from: t */
    private boolean f9123t = false;

    /* renamed from: u */
    private long f9124u = 0;

    /* renamed from: v */
    private boolean f9125v = false;

    /* renamed from: com.baidu.location.b.g$a */
    public interface a {
        void onReceiveLocation(BDLocation bDLocation);
    }

    /* renamed from: com.baidu.location.b.g$b */
    public class b extends AbstractC4278g {

        /* renamed from: b */
        LocationManager f9128b;

        /* renamed from: c */
        a f9129c;

        /* renamed from: a */
        String f9127a = null;

        /* renamed from: d */
        boolean f9130d = false;

        /* renamed from: com.baidu.location.b.g$b$a */
        public class a implements LocationListener {
            private a() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                b.this.m9684c();
                b.this.f9130d = true;
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i9, Bundle bundle) {
            }
        }

        /* renamed from: a */
        private void m9681a() {
            try {
                this.f9128b = (LocationManager) C4156g.this.f9108d.getSystemService(MapController.LOCATION_LAYER_TAG);
                a aVar = new a();
                this.f9129c = aVar;
                LocationManager locationManager = this.f9128b;
                if (locationManager != null) {
                    try {
                        locationManager.requestLocationUpdates("network", 1000L, 0.0f, aVar, Looper.getMainLooper());
                    } catch (SecurityException e10) {
                        e10.printStackTrace();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        public b() {
            this.f10042dR = new HashMap();
        }

        /* renamed from: a */
        private void m9682a(BDLocation bDLocation) {
            try {
                if (bDLocation.hasAddr()) {
                    Address address = bDLocation.getAddress();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(address.country);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.countryCode);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.province);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.city);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.cityCode);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.district);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.street);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.streetNumber);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.adcode);
                    stringBuffer.append(C6273f.f19308b);
                    stringBuffer.append(address.town);
                    String strEncodeToString = Base64.encodeToString((System.currentTimeMillis() + "_" + stringBuffer.toString()).getBytes("UTF-8"), 0);
                    SharedPreferences sharedPreferencesM9840a = C4167r.m9840a(C4156g.this.f9108d);
                    if (sharedPreferencesM9840a != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferencesM9840a.edit();
                        editorEdit.putString("FirstLocAddr", strEncodeToString);
                        editorEdit.apply();
                    }
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m9684c() {
            LocationManager locationManager;
            a aVar = this.f9129c;
            if (aVar == null || (locationManager = this.f9128b) == null) {
                return;
            }
            try {
                locationManager.removeUpdates(aVar);
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            if (C4156g.this.f9118n != null && C4156g.this.f9119o != null) {
                this.f9127a += String.format(Locale.CHINA, "&ki=%s&sn=%s", C4156g.this.f9118n, C4156g.this.f9119o);
            }
            String str = this.f9127a + "&enc=2";
            this.f9127a = str;
            String strEncodeTp4 = Jni.encodeTp4(str);
            this.f9127a = null;
            this.f10042dR.put("bloc", strEncodeTp4);
            this.f10042dR.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }

        /* renamed from: a */
        public void m9685a(String str) {
            this.f9127a = str;
            m10582e(C4275d.f10006c);
            if (C4156g.this.f9123t) {
                m9681a();
                final Timer timer = new Timer();
                timer.schedule(new TimerTask() { // from class: com.baidu.location.b.g.b.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        b bVar = b.this;
                        if (!bVar.f9130d) {
                            bVar.m9684c();
                        }
                        timer.cancel();
                        timer.purge();
                    }
                }, 10000L);
                SharedPreferences.Editor editorEdit = C4156g.this.f9108d.getSharedPreferences("cuidRelate", 0).edit();
                editorEdit.putLong("reqtime", System.currentTimeMillis());
                editorEdit.apply();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
        
            r6 = r5.f10040dP;
         */
        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9372a(boolean z9) {
            String strM9753b;
            BDLocation bDLocation;
            String str;
            if (!z9 || strM9753b == null) {
                C4156g.this.m9664b(63);
            } else {
                try {
                    if (strM9753b.contains("enc3")) {
                        strM9753b = C4280i.m10615e(strM9753b);
                    } else if (strM9753b.contains("\"enc\"")) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM9753b);
                            if (jSONObject.has("enc")) {
                                strM9753b = C4162m.m9751a().m9753b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strM9753b);
                        C4156g.this.m9660a(strM9753b);
                        if (!C4156g.this.f9115k.isOnceLocation()) {
                            m9682a(bDLocation);
                        }
                    } catch (Exception unused) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(63);
                    }
                    if (bDLocation.getLocType() == 161) {
                        if ("wgs84".equals(bDLocation.getCoorType())) {
                            if (C4156g.this.f9115k.coorType.equals("bd09")) {
                                str = "wgs84mc";
                            }
                            bDLocation.setLocationID(Jni.en1(C4156g.this.f9105a + C6273f.f19308b + C4156g.this.f9106b + C6273f.f19308b + bDLocation.getTime()));
                            bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                            C4156g.this.f9125v = true;
                            C4156g.this.f9116l.onReceiveLocation(bDLocation);
                        } else {
                            str = C4156g.this.f9115k.coorType;
                        }
                        bDLocation.setCoorType(str);
                        bDLocation.setLocationID(Jni.en1(C4156g.this.f9105a + C6273f.f19308b + C4156g.this.f9106b + C6273f.f19308b + bDLocation.getTime()));
                        bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                        C4156g.this.f9125v = true;
                        C4156g.this.f9116l.onReceiveLocation(bDLocation);
                    } else {
                        C4156g.this.m9664b(bDLocation.getLocType());
                    }
                } catch (Exception e11) {
                    C4156g.this.m9664b(63);
                    e11.printStackTrace();
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
        }
    }

    /* renamed from: com.baidu.location.b.g$c */
    public class c {

        /* renamed from: a */
        public String f9135a;

        /* renamed from: b */
        public int f9136b;

        public c(String str, int i9) {
            this.f9135a = str;
            this.f9136b = i9;
        }
    }

    /* renamed from: a */
    private Object m9654a(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    /* renamed from: k */
    private List<WifiConfiguration> m9671k() {
        try {
            WifiManager wifiManager = this.f9111g;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public String m9673b() {
        try {
            return m9655a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public void m9676e() {
        C4242f.m10413a().m10448c();
    }

    /* renamed from: h */
    public String m9679h() {
        String strReplace;
        try {
            String strM9678g = m9678g();
            strReplace = strM9678g != null ? strM9678g.replace(":", "") : null;
        } catch (Exception unused) {
        }
        if (strReplace == null || strReplace.length() == 12) {
            return new String(strReplace);
        }
        return null;
    }

    /* renamed from: a */
    private String m9655a(int i9) throws NoSuchAlgorithmException {
        String strM10443b;
        String strM10436a;
        C4191a c4191a;
        try {
            C4191a c4191aM10430a = C4242f.m10413a().m10430a(this.f9110f, this.f9109e);
            this.f9110f = c4191aM10430a;
            strM10443b = (c4191aM10430a == null || !c4191aM10430a.m10203b()) ? null : C4242f.m10413a().m10443b(this.f9110f);
            try {
                if (!TextUtils.isEmpty(strM10443b) && (c4191a = this.f9110f) != null && c4191a.f9679n != null) {
                    strM10443b = strM10443b + this.f9110f.f9679n;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strM10443b = null;
        }
        try {
            this.f9112h = null;
        } catch (Exception unused3) {
        }
        if (!m9661a(this.f9111g) || this.f9115k.priority == 4) {
            strM10436a = null;
        } else {
            this.f9112h = new C4250k(this.f9111g.getScanResults(), 0L);
            strM10436a = C4242f.m10413a().m10436a(this.f9112h, i9, m9679h(), this.f9123t, C4144a.m9564a().f8772b);
            try {
                LocationClientOption locationClientOption = this.f9115k;
                if (locationClientOption != null && locationClientOption.isOnceLocation()) {
                    this.f9111g.startScan();
                }
            } catch (Exception unused4) {
            }
        }
        if (strM10443b == null && strM10436a == null) {
            this.f9117m = null;
            return null;
        }
        if (strM10436a != null) {
            if (strM10443b == null) {
                strM10443b = strM10436a;
            } else {
                strM10443b = strM10443b + strM10436a;
            }
        }
        if (strM10443b == null) {
            return null;
        }
        this.f9117m = strM10443b;
        if (this.f9113i != null) {
            this.f9117m += this.f9113i;
        }
        m9670j();
        return strM10443b + this.f9113i;
    }

    /* renamed from: c */
    public void m9674c() {
        LocationClientOption locationClientOption;
        BDLocation bDLocationM10022a;
        if (this.f9117m == null) {
            int iM10620h = C4280i.m10620h(this.f9108d);
            m9664b(iM10620h == -1 ? 69 : iM10620h == -2 ? 70 : iM10620h == 0 ? 71 : 62);
            return;
        }
        if (this.f9120p) {
            if (this.f9108d != null) {
                C4153e.m9637a().m9645a(this.f9108d);
                this.f9117m += C4153e.m9637a().m9647b();
            }
            String strM9559b = C4143a.m9554a().m9559b();
            if (strM9559b != null) {
                this.f9117m += "&ak=" + strM9559b + "&aks=lbs_locsdk";
            }
            BDLocation bDLocation = null;
            if (this.f9111g != null && (locationClientOption = this.f9115k) != null && locationClientOption.scanSpan >= 1000 && !locationClientOption.getAddrType().equals("all")) {
                LocationClientOption locationClientOption2 = this.f9115k;
                if (!locationClientOption2.isNeedAptag && !locationClientOption2.isNeedAptagd && !locationClientOption2.isOnceLocation()) {
                    try {
                        String strM10450d = this.f9110f != null ? C4242f.m10413a().m10450d(this.f9110f) : null;
                        WifiManager wifiManager = this.f9111g;
                        if (wifiManager != null) {
                            bDLocationM10022a = C4183a.m10009a().m10022a(strM10450d, this.f9115k.priority != 4 ? wifiManager.getScanResults() : null, false);
                            if (bDLocationM10022a != null && bDLocationM10022a.getLocType() == 66 && Math.abs(bDLocationM10022a.getLatitude()) < 0.10000000149011612d && Math.abs(bDLocationM10022a.getLongitude()) < 0.10000000149011612d) {
                                bDLocationM10022a.setLocType(67);
                            }
                        } else {
                            bDLocationM10022a = null;
                        }
                        if (bDLocationM10022a != null) {
                            bDLocationM10022a.getLocType();
                        }
                        if (bDLocationM10022a != null) {
                            bDLocationM10022a.getLocType();
                        }
                        if (!this.f9115k.coorType.equals("gcj02") && bDLocationM10022a != null && bDLocationM10022a.getLocType() == 66) {
                            double longitude = bDLocationM10022a.getLongitude();
                            double latitude = bDLocationM10022a.getLatitude();
                            if (Math.abs(longitude) > 0.10000000149011612d && Math.abs(latitude) > 0.10000000149011612d) {
                                double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f9115k.coorType);
                                bDLocationM10022a.setLongitude(dArrCoorEncrypt[0]);
                                bDLocationM10022a.setLatitude(dArrCoorEncrypt[1]);
                                bDLocationM10022a.setCoorType(this.f9115k.coorType);
                            }
                        }
                        if (bDLocationM10022a != null && bDLocationM10022a.getLocType() == 66 && Math.abs(bDLocationM10022a.getLatitude()) > 0.10000000149011612d && Math.abs(bDLocationM10022a.getLongitude()) > 0.10000000149011612d) {
                            if (!this.f9125v) {
                                this.f9116l.onReceiveLocation(bDLocationM10022a);
                            }
                            bDLocation = bDLocationM10022a;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (bDLocation == null) {
                this.f9107c.m9685a(this.f9117m);
            }
        }
    }

    /* renamed from: d */
    public void m9675d() {
        if ((this.f9111g.isWifiEnabled() || this.f9111g.isScanAlwaysAvailable()) && this.f9115k.priority != 4) {
            C4242f.m10413a().m10431a(0);
        }
        if (C4280i.m10585a(this.f9108d, "android.permission.ACCESS_FINE_LOCATION") == 1) {
            C4242f.m10413a().m10453f();
        }
    }

    /* renamed from: f */
    public void m9677f() {
        C4242f.m10413a().m10451d();
    }

    /* renamed from: g */
    public String m9678g() {
        WifiInfo connectionInfo;
        if (this.f9111g == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f9122r > 1000 && (connectionInfo = this.f9111g.getConnectionInfo()) != null) {
            this.f9121q = connectionInfo.getBSSID();
            this.f9122r = jCurrentTimeMillis;
        }
        return this.f9121q;
    }

    public C4156g(Context context, LocationClientOption locationClientOption, a aVar, String str, boolean z9) {
        StringBuilder sb;
        String str2 = null;
        this.f9108d = null;
        this.f9109e = null;
        this.f9111g = null;
        this.f9113i = null;
        this.f9114j = null;
        this.f9118n = null;
        this.f9119o = null;
        this.f9105a = null;
        this.f9106b = null;
        this.f9120p = false;
        Context applicationContext = context.getApplicationContext();
        this.f9108d = applicationContext;
        try {
            C4280i.f10147aw = applicationContext.getPackageName();
        } catch (Exception unused) {
        }
        this.f9120p = true;
        this.f9115k = new LocationClientOption(locationClientOption);
        this.f9116l = aVar;
        this.f9105a = this.f9108d.getPackageName();
        this.f9106b = null;
        try {
            this.f9109e = (TelephonyManager) this.f9108d.getSystemService("phone");
            this.f9111g = (WifiManager) this.f9108d.getApplicationContext().getSystemService("wifi");
        } catch (Exception unused2) {
        }
        if (this.f9115k.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
            C4242f.m10413a().m10437a(this.f9108d);
        }
        this.f9114j = "&" + this.f9105a + "&" + ((String) null);
        try {
            this.f9106b = LBSAuthManager.getInstance(this.f9108d).getCUID();
        } catch (Throwable unused3) {
            this.f9106b = null;
            this.f9109e = null;
            this.f9111g = null;
        }
        if (this.f9106b != null) {
            C4280i.f10167n = "" + this.f9106b;
            sb = new StringBuilder();
            sb.append("&prod=");
            sb.append(this.f9115k.prodName);
            sb.append(":");
            sb.append(this.f9105a);
            sb.append("|&cu=");
            str2 = this.f9106b;
        } else {
            sb = new StringBuilder();
            sb.append("&prod=");
            sb.append(this.f9115k.prodName);
            sb.append(":");
            sb.append(this.f9105a);
            sb.append("|&im=");
        }
        sb.append(str2);
        sb.append("&coor=");
        sb.append(locationClientOption.getCoorType());
        this.f9113i = sb.toString();
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&fw=");
        stringBuffer.append("9.571");
        stringBuffer.append("&sdk=");
        stringBuffer.append("9.571");
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append(AiChannelData.channel_text_to_image);
        locationClientOption.getAddrType();
        if (locationClientOption.getAddrType() != null && locationClientOption.getAddrType().equals("all")) {
            this.f9113i += "&addr=allj2";
            if (locationClientOption.isNeedNewVersionRgc) {
                stringBuffer.append("&adtp=n2");
            }
        }
        if (locationClientOption.isNeedAptag || locationClientOption.isNeedAptagd) {
            this.f9113i += "&sema=";
            if (locationClientOption.isNeedAptag) {
                this.f9113i += "aptag|";
            }
            if (locationClientOption.isNeedAptagd) {
                this.f9113i += "aptagd2|";
            }
            this.f9118n = C4143a.m9555b(this.f9108d);
            this.f9119o = C4143a.m9556c(this.f9108d);
        }
        stringBuffer.append("&first=1");
        if (z9) {
            stringBuffer.append("&state=fore");
        }
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        this.f9113i += stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9664b(int i9) {
        LocationClientOption locationClientOption = this.f9115k;
        if (locationClientOption == null || !locationClientOption.isOnceLocation()) {
            return;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLocType(i9);
        bDLocation.setLocationID(Jni.en1(this.f9105a + C6273f.f19308b + this.f9106b + C6273f.f19308b + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()))));
        a aVar = this.f9116l;
        if (aVar != null) {
            aVar.onReceiveLocation(bDLocation);
        }
    }

    /* renamed from: i */
    private boolean m9669i() {
        if (C4144a.m9564a().f8774d == 0) {
            return false;
        }
        SharedPreferences sharedPreferences = this.f9108d.getApplicationContext().getSharedPreferences("cuidRelate", 0);
        if (!sharedPreferences.contains("isInstalled")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (C4280i.m10605b(this.f9108d, "com.baidu.map.location")) {
                editorEdit.putInt("isInstalled", 1);
                editorEdit.apply();
            } else {
                editorEdit.putInt("isInstalled", 0);
                return false;
            }
        } else if (sharedPreferences.getInt("isInstalled", -1) == 0) {
            return false;
        }
        if (sharedPreferences.getInt("cuidoc", 1) == 0 || (System.currentTimeMillis() - sharedPreferences.getLong("reqtime", 0L)) / 1000 < sharedPreferences.getLong("cuidfreq", 60L) || C4280i.m10607c(this.f9108d) < 2 || !m9661a(this.f9111g) || this.f9112h.m10502a() <= 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m9670j() throws NoSuchAlgorithmException {
        String strM10593a;
        if (m9669i()) {
            this.f9123t = true;
            C4250k c4250k = this.f9112h;
            String strM10593a2 = null;
            if (c4250k != null) {
                if (c4250k.m10502a() >= 10) {
                    String strM10436a = C4242f.m10413a().m10436a(this.f9112h, 9, m9679h(), this.f9123t, C4144a.m9564a().f8772b);
                    if (!TextUtils.isEmpty(strM10436a)) {
                        strM10593a = C4280i.m10593a(strM10436a.getBytes(), false);
                    }
                } else {
                    C4242f c4242fM10413a = C4242f.m10413a();
                    C4250k c4250k2 = this.f9112h;
                    String strM10436a2 = c4242fM10413a.m10436a(c4250k2, c4250k2.m10502a(), m9679h(), this.f9123t, C4144a.m9564a().f8772b);
                    if (!TextUtils.isEmpty(strM10436a2)) {
                        strM10593a = C4280i.m10593a(strM10436a2.getBytes(), false);
                    }
                }
            } else {
                strM10593a = null;
            }
            String strM9657a = m9657a(m9671k());
            if (!TextUtils.isEmpty(strM9657a)) {
                strM10593a2 = C4280i.m10593a(strM9657a.getBytes(), false);
            }
            if (!TextUtils.isEmpty(strM10593a)) {
                this.f9117m += "&swf5=" + strM10593a;
                this.f9123t = true;
            } else {
                this.f9123t = false;
            }
            if (!TextUtils.isEmpty(strM10593a2)) {
                this.f9117m += "&hwf5=" + strM10593a2;
                this.f9123t = true;
                return;
            }
            return;
        }
        this.f9123t = false;
    }

    /* renamed from: a */
    private String m9657a(List<WifiConfiguration> list) {
        ArrayList<c> arrayList;
        int iIntValue;
        int i9 = 0;
        if (list == null || list.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (WifiConfiguration wifiConfiguration : list) {
                String str = wifiConfiguration.SSID;
                try {
                    iIntValue = ((Integer) m9654a(wifiConfiguration, "numAssociation")).intValue();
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
                    int i10 = cVar.f9136b;
                    int i11 = cVar2.f9136b;
                    if (i10 > i11) {
                        return -1;
                    }
                    return i10 == i11 ? 0 : 1;
                }
            });
        }
        StringBuffer stringBuffer = new StringBuffer(200);
        for (c cVar : arrayList) {
            stringBuffer.append(cVar.f9135a);
            stringBuffer.append(",");
            stringBuffer.append(cVar.f9136b);
            stringBuffer.append("|");
            i9++;
            if (i9 == 4) {
                break;
            }
        }
        if (arrayList.size() >= 5) {
            stringBuffer.append(((c) arrayList.get(4)).f9135a);
            stringBuffer.append(",");
            stringBuffer.append(((c) arrayList.get(4)).f9136b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m9672a() {
        m9673b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9660a(String str) throws JSONException, NumberFormatException {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("content");
            String string = jSONObject.has("ideocfre") ? jSONObject.getString("ideocfre") : null;
            if (TextUtils.isEmpty(string) || !string.contains("|") || (strArrSplit = string.split("\\|")) == null || strArrSplit.length < 2) {
                return;
            }
            int i9 = Integer.parseInt(strArrSplit[0]);
            long j9 = Long.parseLong(strArrSplit[1]);
            SharedPreferences.Editor editorEdit = this.f9108d.getSharedPreferences("cuidRelate", 0).edit();
            editorEdit.putInt("cuidoc", i9);
            editorEdit.putLong("cuidfreq", j9);
            editorEdit.apply();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m9661a(WifiManager wifiManager) {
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
