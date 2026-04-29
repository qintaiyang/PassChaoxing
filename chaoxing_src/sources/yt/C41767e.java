package yt;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.core.net.ConnectivityManagerCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41767e {

    /* renamed from: g */
    public static final String f151484g = "NONE";

    /* renamed from: h */
    public static final String f151485h = "UNKNOWN";

    /* renamed from: i */
    public static final String f151486i = "To use NetInfo on Android, add the following to your AndroidManifest.xml:\n<uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />";

    /* renamed from: j */
    public static final String f151487j = "E_MISSING_PERMISSION";

    /* renamed from: a */
    public final ConnectivityManager f151488a;

    /* renamed from: c */
    public c f151490c;

    /* renamed from: e */
    public Context f151492e;

    /* renamed from: d */
    public String f151491d = "";

    /* renamed from: f */
    public boolean f151493f = false;

    /* renamed from: b */
    public final b f151489b = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yt.e$b */
    public class b extends BroadcastReceiver {

        /* renamed from: a */
        public boolean f151494a;

        public b() {
            this.f151494a = false;
        }

        /* renamed from: a */
        public boolean m168932a() {
            return this.f151494a;
        }

        /* renamed from: b */
        public void m168933b(boolean registered) {
            this.f151494a = registered;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                C41767e.this.m168931k();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yt.e$c */
    public interface c {
        /* renamed from: a */
        void mo102333a(String state);
    }

    /* renamed from: b */
    public String m168922b() {
        String upperCase = "UNKNOWN";
        try {
            NetworkInfo activeNetworkInfo = this.f151488a.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (!ConnectivityManager.isNetworkTypeValid(activeNetworkInfo.getType())) {
                    return "UNKNOWN";
                }
                upperCase = activeNetworkInfo.getTypeName().toUpperCase();
                return upperCase;
            }
            return f151484g;
        } catch (SecurityException unused) {
            this.f151493f = true;
            return upperCase;
        }
    }

    /* renamed from: c */
    public String m168923c() {
        return this.f151493f ? f151487j : this.f151491d;
    }

    /* renamed from: d */
    public boolean m168924d() {
        if (this.f151493f) {
            return false;
        }
        return ConnectivityManagerCompat.isActiveNetworkMetered(this.f151488a);
    }

    /* renamed from: h */
    public final void m168928h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f151492e.registerReceiver(this.f151489b, intentFilter);
        this.f151489b.m168933b(true);
    }

    /* renamed from: i */
    public final void m168929i() {
        c cVar = this.f151490c;
        if (cVar != null) {
            cVar.mo102333a(this.f151491d);
        }
    }

    /* renamed from: j */
    public final void m168930j() {
        if (this.f151489b.m168932a()) {
            this.f151492e.unregisterReceiver(this.f151489b);
            this.f151489b.m168933b(false);
        }
    }

    public C41767e(Context context, c netChangeListener) {
        this.f151492e = context;
        this.f151488a = (ConnectivityManager) context.getSystemService("connectivity");
        this.f151490c = netChangeListener;
    }

    /* renamed from: f */
    public void m168926f() {
        m168930j();
    }

    /* renamed from: g */
    public void m168927g() {
        m168928h();
    }

    /* renamed from: k */
    public final void m168931k() {
        String strM168922b = m168922b();
        if (!strM168922b.equalsIgnoreCase(this.f151491d)) {
            this.f151491d = strM168922b;
            m168929i();
        }
    }

    /* renamed from: e */
    public void m168925e() {
    }
}
