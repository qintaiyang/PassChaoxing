package com.toofifi.mobile.utils;

import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30701q {

    /* renamed from: a */
    public WifiManager f117376a;

    /* renamed from: a */
    public int m124501a() {
        return this.f117376a.getWifiState();
    }

    /* renamed from: b */
    public WifiConfiguration m124502b(String str) {
        for (WifiConfiguration wifiConfiguration : this.f117376a.getConfiguredNetworks()) {
            if (wifiConfiguration.SSID.equals("\"" + str + "\"")) {
                return wifiConfiguration;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m124503c() {
        if (this.f117376a == null || m124504d()) {
            return;
        }
        this.f117376a.setWifiEnabled(true);
    }

    /* renamed from: d */
    public final boolean m124504d() {
        WifiManager wifiManager = this.f117376a;
        return wifiManager != null && wifiManager.isWifiEnabled();
    }

    /* renamed from: e */
    public boolean m124505e(WifiConfiguration wifiConfiguration) {
        int networkId = this.f117376a.getConnectionInfo().getNetworkId();
        Log.i("WifiAdmin", "enableNetwork() config.networkId=" + wifiConfiguration.networkId + ", alreadyConnectedNetworkId=" + networkId);
        if (networkId != -1) {
            this.f117376a.disableNetwork(networkId);
        }
        Log.d("WifiAdmin", "enableNetwork() before call mWifiManager.enableNetwork()");
        boolean zEnableNetwork = this.f117376a.enableNetwork(wifiConfiguration.networkId, true);
        Log.d("WifiAdmin", "enableNetwork() after call mWifiManager.enableNetwork()");
        return zEnableNetwork;
    }

    /* renamed from: g */
    public void m124507g() {
        Log.i("WifiAdmin", "reconnect() ...");
        this.f117376a.disconnect();
        this.f117376a.reconnect();
    }

    public C30701q(Context context) {
        this.f117376a = (WifiManager) context.getSystemService("wifi");
    }

    /* renamed from: f */
    public boolean m124506f(String str, String str2) {
        String str3;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (zIsEmpty) {
            str3 = "";
        } else {
            str3 = str2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getWifiConfig() ssid=");
        sb2.append(str);
        sb2.append(", pws=");
        sb2.append(str3);
        sb2.append(", isHasPws=");
        sb2.append(!zIsEmpty);
        Log.i("WifiAdmin", sb2.toString());
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = "\"" + str + "\"";
        WifiConfiguration wifiConfigurationM124502b = m124502b(str);
        if (wifiConfigurationM124502b != null) {
            this.f117376a.removeNetwork(wifiConfigurationM124502b.networkId);
        }
        if (!zIsEmpty) {
            wifiConfiguration.preSharedKey = "\"" + str3 + "\"";
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedKeyManagement.set(1);
            wifiConfiguration.allowedPairwiseCiphers.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedPairwiseCiphers.set(2);
            wifiConfiguration.status = 2;
        } else {
            wifiConfiguration.allowedKeyManagement.set(0);
        }
        Log.i("WifiAdmin", "connectWifiPws() ssid=" + str + ", pws=" + str2 + ", priority=" + wifiConfiguration.priority);
        this.f117376a.addNetwork(wifiConfiguration);
        return m124505e(wifiConfiguration);
    }
}
