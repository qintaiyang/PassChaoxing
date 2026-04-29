package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.danikula.videocache.C25467i;
import com.fanzhou.p295ui.WebClient;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_IP")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22947l0 extends AbstractC22898a {
    /* renamed from: H */
    public static String m92165H(int ip2) {
        return (ip2 & 255) + C3734b.f7400h + ((ip2 >> 8) & 255) + C3734b.f7400h + ((ip2 >> 16) & 255) + C3734b.f7400h + ((ip2 >> 24) & 255);
    }

    /* renamed from: G */
    public final List<String> m92166G(Context context) throws SocketException {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (activeNetworkInfo.getType() == 0) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                            String hostAddress = inetAddressNextElement.getHostAddress();
                            if (!C25467i.f97028i.equals(hostAddress)) {
                                arrayList.add(hostAddress);
                            }
                        }
                    }
                }
            } catch (SocketException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        } else {
            if (activeNetworkInfo.getType() != 1 || (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0)) {
                return arrayList;
            }
            arrayList.add(m92165H(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress()));
        }
        return arrayList;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws SocketException {
        List<String> listM92166G = m92166G(this.f84530a);
        if (listM92166G == null || listM92166G.isEmpty()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            for (String str : listM92166G) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, str);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("ipConfig", jSONArray);
            m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22947l0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
