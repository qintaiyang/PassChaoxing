package com.chaoxing.mobile.intelligentclassroomfeitu.feituutils;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import l70.AbstractC37394d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16269f {

    /* renamed from: a */
    public String f58211a = "WifiAdmin";

    /* renamed from: b */
    public WifiManager f58212b;

    /* renamed from: c */
    public WifiInfo f58213c;

    /* renamed from: d */
    public List<ScanResult> f58214d;

    /* renamed from: e */
    public List<WifiConfiguration> f58215e;

    /* renamed from: f */
    public WifiManager.WifiLock f58216f;

    /* renamed from: B */
    public void m62951B() {
        this.f58212b.startScan();
        this.f58214d = this.f58212b.getScanResults();
        this.f58215e = this.f58212b.getConfiguredNetworks();
    }

    /* renamed from: a */
    public WifiConfiguration m62952a(String SSID, String Password, int Type, boolean isNeedMark) {
        if (isNeedMark) {
            SSID = "\"" + SSID + "\"";
        }
        WifiConfiguration wifiConfigurationM62953b = m62953b(SSID);
        if (wifiConfigurationM62953b != null) {
            Log.e(this.f58211a, "wifi已保存，直接返回：tempConfig.networkId = " + wifiConfigurationM62953b.networkId + ", enableNetwork = " + SSID);
            return wifiConfigurationM62953b;
        }
        Log.e(this.f58211a, "未保存 , ssid = " + SSID);
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = SSID;
        if (Type == 1) {
            wifiConfiguration.wepKeys[0] = "";
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.wepTxKeyIndex = 0;
        }
        if (Type == 2) {
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.wepKeys[0] = "\"" + Password + "\"";
            wifiConfiguration.allowedAuthAlgorithms.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedGroupCiphers.set(0);
            wifiConfiguration.allowedGroupCiphers.set(1);
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.wepTxKeyIndex = 0;
        }
        if (Type == 3) {
            wifiConfiguration.preSharedKey = "\"" + Password + "\"";
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedKeyManagement.set(1);
            wifiConfiguration.allowedPairwiseCiphers.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedPairwiseCiphers.set(2);
            wifiConfiguration.status = 2;
        }
        return wifiConfiguration;
    }

    /* renamed from: b */
    public final WifiConfiguration m62953b(String SSID) {
        Log.e(this.f58211a, "start check IsExsits  param_ssid = " + SSID);
        List<WifiConfiguration> configuredNetworks = this.f58212b.getConfiguredNetworks();
        if (configuredNetworks == null) {
            return null;
        }
        for (WifiConfiguration wifiConfiguration : configuredNetworks) {
            if (!wifiConfiguration.SSID.equals(SSID)) {
                if (wifiConfiguration.SSID.equals("\"" + SSID + "\"")) {
                }
            }
            Log.e(this.f58211a, "IsExsits  ssid = " + wifiConfiguration.SSID);
            return wifiConfiguration;
        }
        return null;
    }

    /* renamed from: c */
    public void m62954c() {
        this.f58216f.acquire();
    }

    /* renamed from: d */
    public boolean m62955d(WifiConfiguration wcg) {
        boolean zEnableNetwork;
        int i11 = wcg.priority;
        int iM62968q = m62968q(this.f58212b, wcg) + 1;
        wcg.priority = iM62968q;
        Log.e(this.f58211a, "设置优先级为最高， wcg.priority = " + wcg.priority + ",  topPriority = " + iM62968q);
        this.f58212b.getWifiState();
        WifiConfiguration wifiConfigurationM62953b = m62953b(wcg.SSID);
        if (wifiConfigurationM62953b != null) {
            zEnableNetwork = this.f58212b.enableNetwork(wifiConfigurationM62953b.networkId, true);
            Log.e(this.f58211a, "wifi已保存：tempConfig.networkId = " + wifiConfigurationM62953b.networkId + ", enableNetwork = " + zEnableNetwork);
        } else {
            int iAddNetwork = this.f58212b.addNetwork(wcg);
            Log.e(this.f58211a, "WifiManager addNetwork = " + iAddNetwork);
            if (iAddNetwork == -1) {
                return false;
            }
            boolean zEnableNetwork2 = this.f58212b.enableNetwork(iAddNetwork, true);
            Log.e(this.f58211a, "wifi新加入：wcgID = " + iAddNetwork + ", enableNetwork = " + zEnableNetwork2);
            zEnableNetwork = zEnableNetwork2;
        }
        this.f58212b.saveConfiguration();
        int i12 = Build.VERSION.SDK_INT;
        boolean z11 = i12 < 26;
        Log.e(this.f58211a, "Build.VERSION.SDK_INT =  " + i12 + " , isBefore_O = " + z11);
        return z11 ? this.f58212b.reassociate() : zEnableNetwork;
    }

    /* renamed from: e */
    public int m62956e() {
        return this.f58212b.getWifiState();
    }

    /* renamed from: f */
    public void m62957f() {
        if (this.f58212b.isWifiEnabled()) {
            this.f58212b.setWifiEnabled(false);
        }
    }

    /* renamed from: g */
    public void m62958g(int index) {
        if (index > this.f58215e.size()) {
            return;
        }
        this.f58212b.enableNetwork(this.f58215e.get(index).networkId, true);
    }

    /* renamed from: h */
    public void m62959h() {
        this.f58216f = this.f58212b.createWifiLock("Test");
    }

    /* renamed from: i */
    public void m62960i(int netId) {
        this.f58212b.disableNetwork(netId);
        this.f58212b.disconnect();
    }

    /* renamed from: j */
    public boolean m62961j(WifiConfiguration config) {
        return this.f58212b.enableNetwork(config.networkId, true);
    }

    /* renamed from: k */
    public String m62962k() {
        WifiInfo connectionInfo = this.f58212b.getConnectionInfo();
        this.f58213c = connectionInfo;
        return connectionInfo == null ? "NULL" : connectionInfo.getBSSID();
    }

    /* renamed from: l */
    public List<WifiConfiguration> m62963l() {
        return this.f58215e;
    }

    /* renamed from: m */
    public WifiConfiguration m62964m(String SSID) {
        WifiConfiguration wifiConfigurationM62953b = m62953b("\"" + SSID + "\"");
        if (wifiConfigurationM62953b != null) {
            Log.e(this.f58211a, "wifi已保存，直接返回：tempConfig.networkId = " + wifiConfigurationM62953b.networkId + ", enableNetwork = " + SSID);
            return wifiConfigurationM62953b;
        }
        WifiConfiguration wifiConfigurationM62953b2 = m62953b(SSID);
        if (wifiConfigurationM62953b2 == null) {
            return null;
        }
        Log.e(this.f58211a, "wifi已保存，直接返回：tempConfig.networkId = " + wifiConfigurationM62953b2.networkId + ", enableNetwork = " + SSID);
        return wifiConfigurationM62953b2;
    }

    /* renamed from: n */
    public int m62965n() {
        WifiInfo wifiInfo = this.f58213c;
        if (wifiInfo == null) {
            return 0;
        }
        return wifiInfo.getIpAddress();
    }

    /* renamed from: o */
    public String m62966o() {
        WifiInfo wifiInfo = this.f58213c;
        return wifiInfo == null ? "NULL" : wifiInfo.getMacAddress();
    }

    /* renamed from: p */
    public int m62967p() {
        WifiInfo wifiInfo = this.f58213c;
        if (wifiInfo == null) {
            return 0;
        }
        return wifiInfo.getNetworkId();
    }

    /* renamed from: r */
    public String m62969r() {
        WifiInfo connectionInfo = this.f58212b.getConnectionInfo();
        this.f58213c = connectionInfo;
        return connectionInfo == null ? "NULL" : connectionInfo.getSSID();
    }

    /* renamed from: s */
    public final ScanResult m62970s(String SSID) {
        Log.e(this.f58211a, "start   getScanResult,   param_ssid = " + SSID);
        List<ScanResult> scanResults = this.f58212b.getScanResults();
        this.f58214d = scanResults;
        if (scanResults == null) {
            Log.e(this.f58211a, "WifiManager.getScanResults  is  NULL !! ");
            return null;
        }
        Log.e(this.f58211a, "WifiManager.getScanResults  is  not NULL, mWifiList.size = " + this.f58214d.size());
        for (ScanResult scanResult : this.f58214d) {
            Log.e(this.f58211a, "getScanResult  ssid = " + scanResult.SSID);
            if (scanResult.SSID.equals(SSID)) {
                return scanResult;
            }
        }
        return null;
    }

    /* renamed from: t */
    public String m62971t() {
        WifiInfo wifiInfo = this.f58213c;
        return wifiInfo == null ? "NULL" : wifiInfo.toString();
    }

    /* renamed from: u */
    public List<ScanResult> m62972u() {
        return this.f58214d;
    }

    /* renamed from: v */
    public final boolean m62973v(String SSID) {
        List<WifiConfiguration> configuredNetworks = this.f58212b.getConfiguredNetworks();
        if (configuredNetworks == null) {
            return false;
        }
        for (WifiConfiguration wifiConfiguration : configuredNetworks) {
            if (wifiConfiguration.SSID.equals(SSID)) {
                Log.e(this.f58211a, "ConfigExsits已存在  ssid = " + wifiConfiguration.SSID);
                return true;
            }
        }
        return false;
    }

    /* renamed from: w */
    public StringBuilder m62974w() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < this.f58214d.size()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Index_");
            int i12 = i11 + 1;
            sb3.append(new Integer(i12).toString());
            sb3.append(Constants.COLON_SEPARATOR);
            sb2.append(sb3.toString());
            sb2.append(this.f58214d.get(i11).toString());
            sb2.append(AbstractC37394d.f137973M);
            i11 = i12;
        }
        return sb2;
    }

    /* renamed from: x */
    public void m62975x() {
        if (this.f58212b.isWifiEnabled()) {
            return;
        }
        this.f58212b.setWifiEnabled(true);
    }

    /* renamed from: y */
    public void m62976y() {
        if (this.f58216f.isHeld()) {
            this.f58216f.acquire();
        }
    }

    /* renamed from: z */
    public final WifiConfiguration m62977z() {
        List<WifiConfiguration> configuredNetworks = this.f58212b.getConfiguredNetworks();
        if (configuredNetworks == null) {
            return null;
        }
        for (WifiConfiguration wifiConfiguration : configuredNetworks) {
            boolean zRemoveNetwork = this.f58212b.removeNetwork(wifiConfiguration.networkId);
            Log.e(this.f58211a, "remove exist network, ssid = " + wifiConfiguration.SSID + " , isRemoved = " + zRemoveNetwork);
        }
        return null;
    }

    public C16269f(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        this.f58212b = wifiManager;
        this.f58213c = wifiManager.getConnectionInfo();
    }

    /* renamed from: A */
    public boolean m62950A(String SSID) {
        WifiConfiguration wifiConfigurationM62964m = m62964m(SSID);
        if (wifiConfigurationM62964m != null) {
            return this.f58212b.removeNetwork(wifiConfigurationM62964m.networkId);
        }
        return false;
    }

    /* renamed from: q */
    public final int m62968q(WifiManager wifiManager, WifiConfiguration targetWcg) {
        int i11 = 0;
        if (wifiManager.getConfiguredNetworks() == null) {
            return 0;
        }
        for (WifiConfiguration wifiConfiguration : wifiManager.getConfiguredNetworks()) {
            Log.e(this.f58211a, "wifiConfiguration.ssid = " + wifiConfiguration.SSID + ",  priority = " + wifiConfiguration.priority);
            int i12 = wifiConfiguration.priority;
            if (i12 > i11) {
                i11 = i12;
            }
        }
        return i11;
    }
}
