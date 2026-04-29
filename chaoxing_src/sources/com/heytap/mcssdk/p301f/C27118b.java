package com.heytap.mcssdk.p301f;

import android.app.NotificationManager;
import android.content.Context;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.mcssdk.utils.C27126f;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.statis.StatisticUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.heytap.mcssdk.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27118b implements InterfaceC27119c {

    /* renamed from: a */
    private static final int f102148a = 1;

    @Override // com.heytap.mcssdk.p301f.InterfaceC27119c
    /* renamed from: a */
    public void mo109156a(final Context context, BaseMode baseMode, final IDataMessageCallBackService iDataMessageCallBackService) {
        if (baseMode != null && baseMode.getType() == 4103) {
            final DataMessage dataMessage = (DataMessage) baseMode;
            if (iDataMessageCallBackService != null) {
                C27126f.m109209b(new Runnable() { // from class: com.heytap.mcssdk.f.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (dataMessage.getMsgCommand() == 1) {
                            C27118b.this.m109157a(context, dataMessage);
                        } else {
                            iDataMessageCallBackService.processMessage(context, dataMessage);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109157a(Context context, DataMessage dataMessage) {
        if (context == null) {
            C27124d.m109179b("context is null");
            return;
        }
        C27124d.m109179b("Receive revokeMessage  extra : " + dataMessage.getStatisticsExtra() + "notifyId :" + dataMessage.getNotifyID() + "messageId : " + dataMessage.getTaskID());
        ((NotificationManager) context.getSystemService("notification")).cancel(dataMessage.getNotifyID());
        m109159b(context, dataMessage);
    }

    /* renamed from: b */
    private void m109159b(Context context, DataMessage dataMessage) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(dataMessage);
        map.put(dataMessage.getEventId(), arrayList);
        StatisticUtils.statisticEvent(context, map);
    }
}
