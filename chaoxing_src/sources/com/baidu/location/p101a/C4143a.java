package com.baidu.location.p101a;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import org.json.JSONObject;

/* renamed from: com.baidu.location.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4143a implements LBSAuthManagerListener {

    /* renamed from: b */
    private static Object f8754b = new Object();

    /* renamed from: c */
    private static C4143a f8755c;

    /* renamed from: d */
    private int f8757d = 0;

    /* renamed from: e */
    private Context f8758e = null;

    /* renamed from: f */
    private long f8759f = 0;

    /* renamed from: g */
    private String f8760g = null;

    /* renamed from: a */
    public int f8756a = 0;

    /* renamed from: a */
    public static C4143a m9554a() {
        C4143a c4143a;
        synchronized (f8754b) {
            try {
                if (f8755c == null) {
                    f8755c = new C4143a();
                }
                c4143a = f8755c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4143a;
    }

    /* renamed from: c */
    public static String m9556c(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getMCode();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public String m9559b() {
        return this.f8760g;
    }

    /* renamed from: d */
    public synchronized void m9561d() {
        try {
            wait(150L);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: e */
    public synchronized void m9562e() {
        notifyAll();
    }

    /* renamed from: b */
    public static String m9555b(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getPublicKey(context);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m9557a(Context context) {
        this.f8758e = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
        this.f8759f = System.currentTimeMillis();
    }

    /* renamed from: c */
    public boolean m9560c() {
        int i9 = this.f8757d;
        boolean z9 = i9 == 0 || i9 == 602 || i9 == 601 || i9 == -10 || i9 == -11;
        if (this.f8758e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f8759f;
            if (!z9 ? jCurrentTimeMillis < 0 || jCurrentTimeMillis > 10000 : jCurrentTimeMillis > 86400000) {
                LBSAuthManager.getInstance(this.f8758e).authenticate(false, "lbs_locsdk", null, this);
                this.f8759f = System.currentTimeMillis();
                return z9;
            }
        }
        return z9;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i9, String str) {
        this.f8757d = i9;
        m9562e();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token") && jSONObject.getString("token") != null) {
                    this.f8760g = jSONObject.getString("token");
                }
                if (!jSONObject.has("ak_permission") || jSONObject.getInt("ak_permission") == 0) {
                    return;
                }
                this.f8756a = jSONObject.getInt("ak_permission");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m9558a(Context context, String str) {
        LBSAuthManager.getInstance(context).setKey(str);
    }
}
