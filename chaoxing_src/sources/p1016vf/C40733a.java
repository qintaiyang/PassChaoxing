package p1016vf;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40733a {

    /* renamed from: d */
    public static final String f148373d = "PhoneStateManager";

    /* renamed from: e */
    public static C40733a f148374e;

    /* renamed from: a */
    public TelephonyManager f148375a;

    /* renamed from: b */
    public List<b> f148376b;

    /* renamed from: c */
    public PhoneStateListener f148377c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vf.a$a */
    public class a extends PhoneStateListener {
        public a() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            super.onCallStateChanged(state, incomingNumber);
            Iterator it = C40733a.this.f148376b.iterator();
            while (it.hasNext()) {
                ((b) it.next()).m165584a(state, incomingNumber);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vf.a$b */
    public interface b {
        /* renamed from: a */
        void m165584a(int state, String incomingNumber);
    }

    /* renamed from: c */
    public static C40733a m165581c(Context context) {
        if (f148374e == null) {
            synchronized (C40733a.class) {
                try {
                    if (f148374e == null) {
                        f148374e = new C40733a(context);
                    }
                } finally {
                }
            }
        }
        return f148374e;
    }

    /* renamed from: b */
    public void m165582b(b callback) {
        if (this.f148376b.contains(callback)) {
            return;
        }
        this.f148376b.add(callback);
    }

    /* renamed from: d */
    public void m165583d(b callback) {
        if (this.f148376b.contains(callback)) {
            this.f148376b.remove(callback);
        }
    }

    public void finalize() throws Throwable {
        TelephonyManager telephonyManager = this.f148375a;
        if (telephonyManager != null) {
            telephonyManager.listen(this.f148377c, 0);
        }
        super.finalize();
    }

    public C40733a(Context context) {
        this.f148376b = null;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
            this.f148375a = telephonyManager;
            if (telephonyManager != null) {
                telephonyManager.listen(this.f148377c, 32);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f148376b = new CopyOnWriteArrayList();
    }
}
