package com.baidu.mshield.p181x6.recv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p185e.C5119h;
import com.baidu.mshield.p181x6.p186f.C5120a;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a;
import com.baidu.mshield.p181x6.p186f.p187m.C5134c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MyReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static boolean f14541a = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.recv.MyReceiver$a */
    public class C5136a extends AbstractC5132a {

        /* renamed from: b */
        public final /* synthetic */ Context f14542b;

        /* renamed from: c */
        public final /* synthetic */ Intent f14543c;

        public C5136a(MyReceiver myReceiver, Context context, Intent intent) {
            this.f14542b = context;
            this.f14543c = intent;
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            MyReceiver.m16003d(this.f14542b, this.f14543c);
        }
    }

    /* renamed from: a */
    public static void m16000a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!EngineImpl.isUnload && intent.getPackage().equals(context.getPackageName())) {
                String action = intent.getAction();
                if (action.equals("com.baidu.mshield.x6.alarm.work.finger")) {
                    try {
                        C5119h.m15921a(context).m15925a(1, false);
                        C5036a.m15289a("report static alive for ALARM_WORK_DO_FINGER");
                        C5120a.m15929b(context);
                        return;
                    } catch (Throwable th2) {
                        C5125f.m15966b(th2);
                        return;
                    }
                }
                if (action.equals("com.baidu.mshield.x6.alarm.work.zid")) {
                    new C5106b(context).m15811g(false);
                    C5119h.m15921a(context).m15923a(1);
                    C5036a.m15289a("report static alive for ALARM_WORK_DO_ZID");
                    C5120a.m15930c(context);
                }
            }
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
        }
    }

    /* renamed from: b */
    public static synchronized void m16001b(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        try {
            if (C5031d.m15270b(context)) {
                if (!new C5106b(context).m15831n() && !C5119h.f14505b) {
                    C5119h.m15921a(context).m15923a(5);
                }
                C5119h.m15921a(context).m15925a(1, false);
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: c */
    public static void m16002c(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            C5119h.m15921a(context).m15926b();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: d */
    public static void m16003d(Context context, Intent intent) {
        if (EngineImpl.isUnload || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (f14541a) {
                f14541a = false;
                return;
            } else {
                m16001b(context, intent);
                return;
            }
        }
        if (action.equals("android.intent.action.SIM_STATE_CHANGED")) {
            m16002c(context, intent);
        } else {
            m16000a(context, intent);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C5134c.m15996b().m15998a(new C5136a(this, context, intent));
    }
}
