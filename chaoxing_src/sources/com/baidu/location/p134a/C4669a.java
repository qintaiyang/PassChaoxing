package com.baidu.location.p134a;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import org.json.JSONObject;

/* renamed from: com.baidu.location.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4669a implements LBSAuthManagerListener {

    /* renamed from: b */
    private static Object f10481b = new Object();

    /* renamed from: c */
    private static C4669a f10482c;

    /* renamed from: d */
    private int f10484d = 0;

    /* renamed from: e */
    private Context f10485e = null;

    /* renamed from: f */
    private long f10486f = 0;

    /* renamed from: g */
    private String f10487g = null;

    /* renamed from: a */
    public int f10483a = 0;

    /* renamed from: a */
    public static C4669a m12835a() {
        C4669a c4669a;
        synchronized (f10481b) {
            try {
                if (f10482c == null) {
                    f10482c = new C4669a();
                }
                c4669a = f10482c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4669a;
    }

    /* renamed from: c */
    public static String m12837c(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getMCode();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public String m12840b() {
        return this.f10487g;
    }

    /* renamed from: d */
    public synchronized void m12842d() {
        try {
            wait(150L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public synchronized void m12843e() {
        notifyAll();
    }

    /* renamed from: b */
    public static String m12836b(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getPublicKey(context);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m12838a(Context context) {
        this.f10485e = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
        this.f10486f = System.currentTimeMillis();
    }

    /* renamed from: c */
    public boolean m12841c() {
        int i11 = this.f10484d;
        boolean z11 = i11 == 0 || i11 == 602 || i11 == 601 || i11 == -10 || i11 == -11;
        if (this.f10485e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f10486f;
            if (!z11 ? jCurrentTimeMillis < 0 || jCurrentTimeMillis > 10000 : jCurrentTimeMillis > 86400000) {
                LBSAuthManager.getInstance(this.f10485e).authenticate(false, "lbs_locsdk", null, this);
                this.f10486f = System.currentTimeMillis();
                return z11;
            }
        }
        return z11;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i11, String str) {
        this.f10484d = i11;
        m12843e();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token") && jSONObject.getString("token") != null) {
                    this.f10487g = jSONObject.getString("token");
                }
                if (!jSONObject.has("ak_permission") || jSONObject.getInt("ak_permission") == 0) {
                    return;
                }
                this.f10483a = jSONObject.getInt("ak_permission");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m12839a(Context context, String str) {
        LBSAuthManager.getInstance(context).setKey(str);
    }
}
