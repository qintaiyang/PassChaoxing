package com.chaoxing.mobile.office.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.office.C20155v1;
import com.chaoxing.mobile.office.WiFiPunchMainActivity;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.bean.WiFiBean;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35168h;
import l30.C37316a;
import mm.C37784b;
import org.joda.time.DateTime;
import org.joda.time.Hours;
import org.joda.time.format.DateTimeFormat;
import org.json.JSONObject;
import p774n2.C37846b;
import pk.C39002a2;
import pk.C39006b2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20077a2 {

    /* renamed from: a */
    public static final String f73714a = "<unknown ssid>";

    /* renamed from: b */
    public static final String f73715b = "com.chaoxing.office.statechange";

    /* renamed from: c */
    public static final String f73716c = "Ou3xsbXu8_yir2ekEP";

    /* renamed from: d */
    public static final String f73717d = "officeApp";

    /* renamed from: e */
    public static boolean f73718e = false;

    /* renamed from: f */
    public static boolean f73719f = false;

    /* renamed from: g */
    public static Map<Integer, Boolean> f73720g = new HashMap();

    /* renamed from: h */
    public static final String f73721h = "P$M$rjqrtBq&#bM!";

    /* renamed from: i */
    public static final String f73722i = "B16*srxR#@5x9MLi";

    /* renamed from: j */
    public static final /* synthetic */ boolean f73723j = false;

    /* renamed from: C */
    public static boolean m79215C(Context context) {
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager != null) {
                return locationManager.isProviderEnabled("gps");
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: H */
    public static boolean m79220H(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager != null) {
                return wifiManager.isWifiEnabled();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: A */
    public static boolean m79213A() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: B */
    public static boolean m79214B(final Context context) throws SecurityException {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            if (!activityManager.getRunningTasks(1).isEmpty()) {
                return !r0.get(0).topActivity.getPackageName().equals(context.getPackageName());
            }
        }
        return false;
    }

    /* renamed from: D */
    public static boolean m79216D(BDLocation bdLocation) {
        return (bdLocation == null || C26117w.m106865q(bdLocation.getAddrStr())) ? false : true;
    }

    /* renamed from: G */
    public static boolean m79219G(Context context) {
        return Build.VERSION.SDK_INT >= 28 && !m79215C(context);
    }

    /* renamed from: J */
    public static void m79222J(Context context, Account userInfo, String clockDate) {
        if (userInfo == null || C26117w.m106865q(clockDate)) {
            return;
        }
        AttWifiCard attWifiCard = new AttWifiCard();
        attWifiCard.setClockinDate(clockDate);
        attWifiCard.setDeptId(String.valueOf(C39002a2.m159036a()));
        attWifiCard.setUid(userInfo.getPuid());
        attWifiCard.setDatetime(C20143w1.m79499p(System.currentTimeMillis()));
        attWifiCard.setIconUrl(userInfo.getPic());
        attWifiCard.setUser(userInfo.getName());
        attWifiCard.setSign("officeApp");
        attWifiCard.setSubjectTitle(String.format(context.getResources().getString(C8207R.string.whose_punch_wifi_record), userInfo.getName()));
        attWifiCard.setMd5key("Ou3xsbXu8_yir2ekEP");
        attWifiCard.setTitle(String.format(context.getResources().getString(C8207R.string.whose_punch_wifi_record), userInfo.getName()));
        attWifiCard.setSubjectContent(clockDate);
        Attachment attachment = new Attachment();
        attachment.setAtt_ClockIn(attWifiCard);
        SourceData sourceData = new SourceData();
        sourceData.setChatAttachment(attachment);
        attachment.setAttachmentType(43);
        sourceData.setSourceType(43);
        C13449m.m51824N(context, sourceData, 43);
    }

    /* renamed from: N */
    public static String m79226N(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String string = jSONObject.getString("paramJson");
            String string2 = jSONObject.getString("time");
            return !C26117w.m106852d(m79235h(string, string2), jSONObject.getString("enc")) ? "enc验证失败" : m79252y(string2, C20143w1.m79496m(System.currentTimeMillis())) > 1 ? "enc已过期" : "";
        } catch (Exception unused) {
            return "数据校验异常";
        }
    }

    /* renamed from: a */
    public static String m79228a() {
        return "[Ou3xsbXu8_yir2ekEP]";
    }

    /* renamed from: d */
    public static String m79231d(BDLocation bdLocation) {
        if (bdLocation == null || C26117w.m106865q(bdLocation.getAddrStr())) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(bdLocation.getAddrStr());
        if (!C22766f.m91330a(bdLocation.getPoiList())) {
            sb2.append(bdLocation.getPoiList().get(0).getName());
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public static String m79232e(BDLocation bdLocation, Context context) {
        return (bdLocation == null || C26117w.m106865q(bdLocation.getAddrStr())) ? context.getApplicationContext().getResources().getString(C8207R.string.punch_location_failed) : C22766f.m91330a(bdLocation.getPoiList()) ? bdLocation.getAddrStr() : bdLocation.getPoiList().get(0).getName();
    }

    /* renamed from: g */
    public static String m79234g(Object object, String time) {
        return C26104j.m106656b("[" + object.toString() + "][" + f73721h + "][" + time + "]");
    }

    /* renamed from: h */
    public static String m79235h(String data, String time) {
        return C26104j.m106656b("[" + data + "][" + f73721h + "][" + time + "]");
    }

    /* renamed from: i */
    public static String m79236i(Context context) {
        String displayname = "";
        try {
            InviteCode inviteCodeM88234o = InviteCodeManager.m88225n().m88234o(context.getApplicationContext());
            if (C39006b2.m159040a().m159044e()) {
                return C39006b2.m159040a().m159041b().getWfwUnitName();
            }
            if (inviteCodeM88234o != null) {
                displayname = inviteCodeM88234o.getDisplayname();
                if (!C26117w.m106867s(displayname) && displayname.equalsIgnoreCase(context.getResources().getString(C8207R.string.wf_home))) {
                    return AccountManager.m97946E().m97969F().getSchoolname();
                }
            }
            return displayname;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22935D("getFidName" + e11.getLocalizedMessage());
            return "";
        }
    }

    /* renamed from: j */
    public static String m79237j(BDLocation bdLocation) {
        return bdLocation == null ? "" : String.valueOf(bdLocation.getLatitude());
    }

    /* renamed from: k */
    public static String m79238k(BDLocation bdLocation) {
        if (bdLocation == null || C26117w.m106865q(bdLocation.getAddrStr())) {
            return "";
        }
        return bdLocation.getLatitude() + "," + bdLocation.getLongitude();
    }

    /* renamed from: l */
    public static String m79239l(PoiInfo poiInfo) {
        if (poiInfo == null) {
            return "";
        }
        return poiInfo.location.latitude + "," + poiInfo.location.longitude;
    }

    /* renamed from: m */
    public static String m79240m(BDLocation bdLocation) {
        return bdLocation == null ? "" : String.valueOf(bdLocation.getLongitude());
    }

    /* renamed from: o */
    public static String m79242o(BDLocation bdLocation) {
        return (bdLocation == null || C26117w.m106865q(bdLocation.getAddrStr())) ? "" : C22766f.m91330a(bdLocation.getPoiList()) ? bdLocation.getAddrStr() : bdLocation.getPoiList().get(0).getName();
    }

    /* renamed from: r */
    public static String m79245r(WiFiBean wiFiBean) {
        return wiFiBean == null ? "" : wiFiBean.getWifiMacAddress();
    }

    /* renamed from: s */
    public static String m79246s(WiFiBean wiFiBean) {
        return wiFiBean == null ? "" : wiFiBean.getWifiName();
    }

    /* renamed from: t */
    public static String m79247t(PunchRecord record) {
        return "[address=" + record.getClockinAddress() + "][automatic=" + record.getAutomatic() + "][datetime=" + record.getDatetime() + "][deptId=" + record.getDeptId() + "][device=" + record.getDevice() + "][duty=" + record.getDuty() + "][lngLat=" + record.getClockinLngLat() + "][msign=" + record.getMsign() + "][punchValidType=" + record.getPunchValidType() + "][seq=" + record.getSeq() + "][sign=officeApp][uid=" + record.getUid() + "][wifiMac=" + record.getWifiMac() + "][wifiName=" + record.getWifiName() + "][Ou3xsbXu8_yir2ekEP]";
    }

    /* renamed from: x */
    public static String m79251x(Context context) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 26 || i11 >= 28) {
            return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getSSID().replace("\"", "");
        }
        if (i11 != 27) {
            return f73714a;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        return (!activeNetworkInfo.isConnected() || activeNetworkInfo.getExtraInfo() == null) ? f73714a : activeNetworkInfo.getExtraInfo().replace("\"", "");
    }

    /* renamed from: y */
    public static int m79252y(String serverTime, String clientTime) {
        return Math.abs(Hours.hoursBetween(DateTime.parse(clientTime, DateTimeFormat.forPattern(C37316a.f137891a)), DateTime.parse(serverTime, DateTimeFormat.forPattern(C37316a.f137891a))).getHours());
    }

    /* renamed from: z */
    public static boolean m79253z() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* renamed from: E */
    public static boolean m79217E(Context context) {
        return C33960f.m137135k(context.getApplicationContext());
    }

    /* renamed from: F */
    public static boolean m79218F(Context context) {
        return C33960f.m137136l(context);
    }

    /* renamed from: I */
    public static boolean m79221I(Context context) {
        if (C33960f.m137142r(context.getApplicationContext()) && !m79217E(context.getApplicationContext())) {
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public static void m79223K(Context context, WfwUnitConfig wfwUnitConfig) {
        C35168h.m139761a();
        C39006b2.m159040a().m159042c();
        C39006b2.m159040a().m159043d(wfwUnitConfig);
        Intent intent = new Intent(context, (Class<?>) WiFiPunchMainActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: L */
    public static void m79224L(Context context) {
        C35168h.m139761a();
        Intent intent = new Intent(context, (Class<?>) WiFiPunchMainActivity.class);
        intent.addFlags(4194304);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m79225M(Context context, WfwUnitConfig wfwUnitConfig, String referer, String name) {
        String strM79236i;
        String str;
        C35168h.m139761a();
        String strValueOf = String.valueOf(C39002a2.m159036a());
        String strM79236i2 = m79236i(context);
        if (wfwUnitConfig != null) {
            strValueOf = wfwUnitConfig.getWfwfid();
            strM79236i2 = wfwUnitConfig.getWfwUnitName();
        }
        if (strM79236i2.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            String[] strArrSplit = strM79236i2.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length > 1) {
                str = strArrSplit[0];
                strM79236i = strArrSplit[1];
            } else {
                strM79236i = strM79236i2;
                str = "";
            }
        }
        if (C26117w.m106852d(f73722i, str)) {
            if (C20086d1.m79259b(wfwUnitConfig)) {
                wfwUnitConfig.setWfwUnitName(strM79236i);
            }
            m79223K(context, wfwUnitConfig);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setReferer(referer);
        webViewerParams.setUseClientTool(2);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (wfwUnitConfig != null) {
            strValueOf = wfwUnitConfig.getWfwfid();
            strM79236i = wfwUnitConfig.getWfwUnitName();
        }
        if (C26117w.m106867s(strValueOf)) {
            strValueOf = String.valueOf(C39002a2.m159036a());
            strM79236i = m79236i(context);
        }
        webViewerParams.setUrl("https://supportoffice.chaoxing.com/front/page/index?" + ("fid=" + strValueOf + "&fName=" + strM79236i + "&uid=" + puid));
        webViewerParams.setTitle(name);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: O */
    public static void m79227O(Context context, AttWifiCard attWifiCard) {
        C35168h.m139761a();
        Intent intent = new Intent(context, (Class<?>) WiFiPunchMainActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(C20098h1.f73789a, 1);
        intent.putExtra(C20098h1.f73790b, attWifiCard);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static boolean m79229b() {
        if (Math.abs(System.currentTimeMillis() - C20155v1.m79548a().m79549b()) > 30000) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m79230c(Context context, List<WiFiBean> wiFiBeanList) throws SocketException {
        WiFiBean wiFiBeanM79244q = m79244q(context);
        Iterator<WiFiBean> it = wiFiBeanList.iterator();
        while (it.hasNext()) {
            if (it.next().getWifiMacAddressString().equalsIgnoreCase(wiFiBeanM79244q.getWifiMacAddressString())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static String[] m79233f() {
        String strM155438d = C37784b.m155438d();
        if (C20086d1.m79258a(strM155438d)) {
            strM155438d = "";
        }
        return new String[]{strM155438d, Build.MODEL, Build.VERSION.RELEASE};
    }

    /* renamed from: n */
    public static String m79241n() throws SocketException {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b11 : hardwareAddress) {
                        sb2.append(String.format("%02X:", Byte.valueOf(b11)));
                    }
                    if (sb2.length() > 0) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    return sb2.toString();
                }
            }
            return "02:00:00:00:00:00";
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("WiFiPunchHelper", (String) null, e11);
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: p */
    public static List<ScanResult> m79243p(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        ArrayList arrayList = new ArrayList();
        if (wifiManager != null) {
            try {
                return wifiManager.getScanResults();
            } catch (Exception unused) {
                return wifiManager.getScanResults();
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public static WiFiBean m79244q(Context context) throws SocketException {
        String extraInfo;
        String strM79241n;
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        NetworkInfo networkInfo = null;
        if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
            strM79241n = connectionInfo.getBSSID();
            extraInfo = m79250w(connectionInfo.getSSID());
        } else {
            extraInfo = null;
            strM79241n = null;
        }
        if (C26117w.m106867s(extraInfo) || extraInfo.equals(f73714a)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager != null) {
                networkInfo = connectivityManager.getNetworkInfo(1);
            }
            if (networkInfo != null) {
                extraInfo = networkInfo.getExtraInfo();
            }
        }
        if (C26117w.m106865q(strM79241n) || strM79241n.equals("02:00:00:00:00:00") || strM79241n.equals(C37846b.f139744b)) {
            strM79241n = m79241n();
        }
        WiFiBean wiFiBean = new WiFiBean();
        if (m79221I(context)) {
            wiFiBean.setWifiMacAddress(m79248u(strM79241n));
            if (!TextUtils.isEmpty(extraInfo)) {
                wiFiBean.setWifiName(m79250w(extraInfo));
            }
            return wiFiBean;
        }
        wiFiBean.setWifiMacAddress("");
        wiFiBean.setWifiName("");
        return wiFiBean;
    }

    /* renamed from: u */
    public static String m79248u(String mac) {
        if (!C26117w.m106865q(mac) && mac.contains(Constants.COLON_SEPARATOR)) {
            return mac.replaceAll(Constants.COLON_SEPARATOR, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        }
        return "";
    }

    /* renamed from: v */
    public static String m79249v(String mac) {
        if (!C26117w.m106865q(mac) && mac.contains(Constants.COLON_SEPARATOR)) {
            return mac.replaceAll(Constants.COLON_SEPARATOR, "").toLowerCase();
        }
        if (C26117w.m106865q(mac) || !mac.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            return "";
        }
        return mac.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase();
    }

    /* renamed from: w */
    public static String m79250w(String wifiName) {
        if (!C26117w.m106865q(wifiName) && wifiName.contains("\"")) {
            return wifiName.replaceAll("\"", "");
        }
        return wifiName;
    }
}
