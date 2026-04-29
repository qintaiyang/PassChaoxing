package x20;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41285a {

    /* renamed from: a */
    public static Context f150017a;

    /* renamed from: b */
    public static b f150018b;

    /* renamed from: c */
    public static c f150019c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x20.a$c */
    public interface c {
        /* renamed from: a */
        void mo124016a();

        /* renamed from: b */
        void mo124017b();

        /* renamed from: c */
        void mo124018c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x20.a$b */
    public static class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (C41285a.f150019c != null) {
                if ("android.intent.action.SCREEN_ON".equals(action)) {
                    C41285a.f150019c.mo124016a();
                } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    C41285a.f150019c.mo124017b();
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    C41285a.f150019c.mo124018c();
                }
            }
        }
    }

    /* renamed from: a */
    public static int m167082a() {
        Context context = f150017a;
        if (context == null) {
            return -1;
        }
        return ((PowerManager) context.getSystemService("power")).isScreenOn() ? 1 : 0;
    }

    /* renamed from: c */
    public static void m167084c() {
        b bVar;
        Context context = f150017a;
        if (context != null && (bVar = f150018b) != null) {
            context.unregisterReceiver(bVar);
            f150018b = null;
            f150017a = null;
        }
        f150019c = null;
    }

    /* renamed from: d */
    public static void m167085d(Context context) {
        if (f150018b == null) {
            f150018b = new b();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (context != null) {
            f150017a = context.getApplicationContext();
            context.getApplicationContext().registerReceiver(f150018b, intentFilter);
        }
    }

    /* renamed from: e */
    public static void m167086e(c cVar) {
        f150019c = cVar;
        if (m167082a() == 1) {
            f150019c.mo124016a();
        } else if (m167082a() == 0) {
            f150019c.mo124017b();
        }
    }
}
