package com.xiaomi.clientreport.manager;

import android.content.Context;
import android.os.Process;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.C31822a;
import com.xiaomi.clientreport.processor.C31823b;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.C32030g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ClientReportClient {
    public static void init(Context context) {
        init(context, Config.defaultConfig(context), new C31822a(context), new C31823b(context));
    }

    public static void init(Context context, Config config) {
        init(context, config, new C31822a(context), new C31823b(context));
    }

    public static void reportEvent(Context context, EventClientReport eventClientReport) {
        if (eventClientReport != null) {
            C31821a.m128246a(context).m128265a(eventClientReport);
        }
    }

    public static void reportPerf(Context context, PerfClientReport perfClientReport) {
        if (perfClientReport != null) {
            C31821a.m128246a(context).m128266a(perfClientReport);
        }
    }

    public static void updateConfig(Context context, Config config) {
        if (config == null) {
            return;
        }
        C31821a.m128246a(context).m128268a(config.isEventUploadSwitchOpen(), config.isPerfUploadSwitchOpen(), config.getEventUploadFrequency(), config.getPerfUploadFrequency());
    }

    public static void init(Context context, Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        AbstractC31818b.m128239c("init in  pid :" + Process.myPid() + " threadId: " + Thread.currentThread().getId());
        C31821a.m128246a(context).m128264a(config, iEventProcessor, iPerfProcessor);
        if (C32030g.m129815a(context)) {
            AbstractC31818b.m128239c("init in process\u3000start scheduleJob");
            C31821a.m128246a(context).m128263a();
        }
    }
}
