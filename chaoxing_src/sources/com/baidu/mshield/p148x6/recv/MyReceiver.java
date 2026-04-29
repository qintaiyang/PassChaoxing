package com.baidu.mshield.p148x6.recv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p152e.C4593h;
import com.baidu.mshield.p148x6.p153f.C4594a;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a;
import com.baidu.mshield.p148x6.p153f.p154m.C4608c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MyReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static boolean f12814a = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.recv.MyReceiver$a */
    public class C4610a extends AbstractC4606a {

        /* renamed from: b */
        public final /* synthetic */ Context f12815b;

        /* renamed from: c */
        public final /* synthetic */ Intent f12816c;

        public C4610a(MyReceiver myReceiver, Context context, Intent intent) {
            this.f12815b = context;
            this.f12816c = intent;
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            MyReceiver.m12722d(this.f12815b, this.f12816c);
        }
    }

    /* renamed from: a */
    public static void m12719a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!EngineImpl.isUnload && intent.getPackage().equals(context.getPackageName())) {
                String action = intent.getAction();
                if (action.equals("com.baidu.mshield.x6.alarm.work.finger")) {
                    try {
                        C4593h.m12640a(context).m12644a(1, false);
                        C4510a.m12008a("report static alive for ALARM_WORK_DO_FINGER");
                        C4594a.m12648b(context);
                        return;
                    } catch (Throwable th) {
                        C4599f.m12685b(th);
                        return;
                    }
                }
                if (action.equals("com.baidu.mshield.x6.alarm.work.zid")) {
                    new C4580b(context).m12530g(false);
                    C4593h.m12640a(context).m12642a(1);
                    C4510a.m12008a("report static alive for ALARM_WORK_DO_ZID");
                    C4594a.m12649c(context);
                }
            }
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
        }
    }

    /* renamed from: b */
    public static synchronized void m12720b(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        try {
            if (C4505d.m11989b(context)) {
                if (!new C4580b(context).m12550n() && !C4593h.f12778b) {
                    C4593h.m12640a(context).m12642a(5);
                }
                C4593h.m12640a(context).m12644a(1, false);
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: c */
    public static void m12721c(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            C4593h.m12640a(context).m12645b();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: d */
    public static void m12722d(Context context, Intent intent) {
        if (EngineImpl.isUnload || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (f12814a) {
                f12814a = false;
                return;
            } else {
                m12720b(context, intent);
                return;
            }
        }
        if (action.equals("android.intent.action.SIM_STATE_CHANGED")) {
            m12721c(context, intent);
        } else {
            m12719a(context, intent);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C4608c.m12715b().m12717a(new C4610a(this, context, intent));
    }
}
