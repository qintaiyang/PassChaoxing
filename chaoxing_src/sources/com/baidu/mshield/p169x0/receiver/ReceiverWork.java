package com.baidu.mshield.p169x0.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p171d.C5078a;
import com.baidu.mshield.p169x0.p171d.C5079b;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b;
import com.baidu.mshield.p169x0.p171d.p172h.C5088d;
import com.baidu.mshield.p169x0.p174f.C5091a;
import com.baidu.mshield.p169x0.p179k.C5099a;
import com.baidu.mshield.p169x0.p180l.C5100a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ReceiverWork extends BroadcastReceiver {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.receiver.ReceiverWork$a */
    public class C5103a extends AbstractC5086b {

        /* renamed from: b */
        public final /* synthetic */ Context f14457b;

        /* renamed from: c */
        public final /* synthetic */ Intent f14458c;

        public C5103a(ReceiverWork receiverWork, Context context, Intent intent) {
            this.f14457b = context;
            this.f14458c = intent;
        }

        @Override // com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b
        /* renamed from: a */
        public void mo15562a() {
            ReceiverWork.m15757b(this.f14457b, this.f14458c);
            ReceiverWork.m15756a(this.f14457b, this.f14458c);
        }
    }

    /* renamed from: a */
    public static void m15756a(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload || intent == null || !"com.baidu.mshield.x0.alarm.action".equals(intent.getAction())) {
                return;
            }
            long jM15576b = C5079b.m15576b(context) * 60000;
            new C5100a(context).m15725e(System.currentTimeMillis() + jM15576b);
            C5079b.m15572a(context, jM15576b);
            List<C5078a> listM15654a = C5091a.m15649a(context).m15654a();
            long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
            for (C5078a c5078a : listM15654a) {
                C5036a.m15291b("rec t:" + C5081d.m15580a(c5078a.f14385c, "yyyy-MM-dd HH:mm:ss") + " ac:" + c5078a.f14383a);
                if (jCurrentTimeMillis >= c5078a.f14385c) {
                    C5099a.m15702a(context, c5078a.f14383a);
                }
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: b */
    public static void m15757b(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        C5099a.m15701a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C5088d.m15641b().m15643a(new C5103a(this, context, intent));
    }
}
