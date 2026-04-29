package com.huawei.hms.hatool;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27439m0 {

    /* renamed from: a */
    private boolean f103296a = false;

    /* renamed from: b */
    private int f103297b = 4;

    /* renamed from: a */
    private static String m110319a() {
        return "FormalHASDK_2.2.0.314" + C27447p.m110365a();
    }

    /* renamed from: b */
    public void m110322b(int i11, String str, String str2) {
        m110321a(i11, "FormalHASDK", str + "=> " + str2);
    }

    /* renamed from: a */
    public void m110320a(int i11) {
        Log.i("FormalHASDK", System.lineSeparator() + "======================================= " + System.lineSeparator() + m110319a() + "" + System.lineSeparator() + "=======================================");
        this.f103297b = i11;
        this.f103296a = true;
    }

    /* renamed from: b */
    public boolean m110323b(int i11) {
        return this.f103296a && i11 >= this.f103297b;
    }

    /* renamed from: a */
    public void m110321a(int i11, String str, String str2) {
        if (i11 == 3) {
            Log.d(str, str2);
            return;
        }
        if (i11 == 5) {
            Log.w(str, str2);
        } else if (i11 != 6) {
            Log.i(str, str2);
        } else {
            Log.e(str, str2);
        }
    }
}
