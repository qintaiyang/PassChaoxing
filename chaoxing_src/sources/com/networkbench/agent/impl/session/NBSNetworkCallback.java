package com.networkbench.agent.impl.session;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSNetworkCallback extends ConnectivityManager.NetworkCallback {
    ConnectivityManager connectivityManager;
    int type;

    @SuppressLint({"MissingPermission"})
    private int extracted(NetworkInfo networkInfo) {
        TelephonyManager telephonyManager;
        if (networkInfo == null) {
            return 0;
        }
        if (networkInfo.getType() == 1) {
            return 1;
        }
        if (!C29709t.m120052e(C29705p.m119822v().m119833K()) || (telephonyManager = (TelephonyManager) C29705p.m119822v().m119833K().getSystemService("phone")) == null) {
            return 0;
        }
        return C29709t.m120030a(C29705p.m119822v().m119833K(), telephonyManager.getNetworkType());
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        if (C29705p.f112228q != 0) {
            return;
        }
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager == null) {
            this.type = 0;
            return;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.type = extracted(activeNetworkInfo);
            }
            Event event = new Event("network change", 2, null);
            event.getAttributes().addProperty("networkStatusFrom", Integer.valueOf(this.type));
            event.getAttributes().addProperty("networkStatusTo", (Number) 0);
            HarvestData.getSpanDatas().addEvent(event);
            this.type = 0;
        } catch (Throwable unused) {
        }
    }

    public NBSNetworkCallback(ConnectivityManager connectivityManager) {
        this.type = 0;
        this.connectivityManager = connectivityManager;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            this.type = extracted(activeNetworkInfo);
        } else {
            this.type = 0;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        try {
            if (C29705p.f112228q == 0) {
                ConnectivityManager connectivityManager = this.connectivityManager;
                if (connectivityManager == null) {
                    this.type = 0;
                    return;
                }
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    this.type = 0;
                    return;
                }
                int iExtracted = extracted(activeNetworkInfo);
                if (this.type != iExtracted) {
                    Event event = new Event("network change", 2, null);
                    event.getAttributes().addProperty("networkStatusFrom", Integer.valueOf(this.type));
                    event.getAttributes().addProperty("networkStatusTo", Integer.valueOf(iExtracted));
                    HarvestData.getSpanDatas().addEvent(event);
                }
                this.type = iExtracted;
            }
        } catch (Throwable unused) {
        }
    }
}
