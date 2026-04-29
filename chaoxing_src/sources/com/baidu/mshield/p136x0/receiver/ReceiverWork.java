package com.baidu.mshield.p136x0.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p138d.C4552a;
import com.baidu.mshield.p136x0.p138d.C4553b;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b;
import com.baidu.mshield.p136x0.p138d.p139h.C4562d;
import com.baidu.mshield.p136x0.p141f.C4565a;
import com.baidu.mshield.p136x0.p146k.C4573a;
import com.baidu.mshield.p136x0.p147l.C4574a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ReceiverWork extends BroadcastReceiver {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.receiver.ReceiverWork$a */
    public class C4577a extends AbstractC4560b {

        /* renamed from: b */
        public final /* synthetic */ Context f12730b;

        /* renamed from: c */
        public final /* synthetic */ Intent f12731c;

        public C4577a(ReceiverWork receiverWork, Context context, Intent intent) {
            this.f12730b = context;
            this.f12731c = intent;
        }

        @Override // com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b
        /* renamed from: a */
        public void mo12281a() {
            ReceiverWork.m12476b(this.f12730b, this.f12731c);
            ReceiverWork.m12475a(this.f12730b, this.f12731c);
        }
    }

    /* renamed from: a */
    public static void m12475a(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload || intent == null || !"com.baidu.mshield.x0.alarm.action".equals(intent.getAction())) {
                return;
            }
            long jM12295b = C4553b.m12295b(context) * 60000;
            new C4574a(context).m12444e(System.currentTimeMillis() + jM12295b);
            C4553b.m12291a(context, jM12295b);
            List<C4552a> listM12373a = C4565a.m12368a(context).m12373a();
            long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
            for (C4552a c4552a : listM12373a) {
                C4510a.m12010b("rec t:" + C4555d.m12299a(c4552a.f12658c, "yyyy-MM-dd HH:mm:ss") + " ac:" + c4552a.f12656a);
                if (jCurrentTimeMillis >= c4552a.f12658c) {
                    C4573a.m12421a(context, c4552a.f12656a);
                }
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: b */
    public static void m12476b(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        C4573a.m12420a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C4562d.m12360b().m12362a(new C4577a(this, context, intent));
    }
}
