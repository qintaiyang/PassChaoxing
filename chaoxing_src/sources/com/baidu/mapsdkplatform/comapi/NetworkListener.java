package com.baidu.mapsdkplatform.comapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.C5021f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NetworkListener extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f13859a = "NetworkListener";

    /* renamed from: a */
    public void m14810a(Context context) {
        String currentNetMode = NetworkUtil.getCurrentNetMode(context);
        String strM15217f = C5021f.m15217f();
        if (strM15217f != null && !strM15217f.equals(currentNetMode)) {
            C5021f.m15203a(currentNetMode);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m14810a(context);
        NetworkUtil.updateNetworkProxy(context);
    }
}
