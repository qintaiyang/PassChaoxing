package com.meizu.p364q0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.q0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29009a {
    /* renamed from: a */
    public static NetworkInfo m116105a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            return connectivityManager.getActiveNetworkInfo();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m116106b(Context context) {
        NetworkInfo networkInfoM116105a = m116105a(context);
        if (networkInfoM116105a != null && networkInfoM116105a.isConnected() && networkInfoM116105a.getType() == 1) {
            return true;
        }
        return false;
    }
}
