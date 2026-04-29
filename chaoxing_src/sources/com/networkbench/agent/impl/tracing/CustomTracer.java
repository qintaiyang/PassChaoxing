package com.networkbench.agent.impl.tracing;

import com.networkbench.agent.impl.harvest.type.MetricCategory;
import com.networkbench.agent.impl.instrumentation.NBSTraceEngine;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CustomTracer {
    private static final ArrayList<String> categoryParams = new ArrayList<>(Arrays.asList("category", MetricCategory.class.getName(), "CUSTOMEVENT"));
    private static InterfaceC29242e log = C29243f.m117462a();

    public static void beginTracer(String str, String str2) {
        if (!C29682ag.m119673l(str2)) {
            log.mo117460d("beginTracer param is invalid!" + str2);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b("beginTracer param is invalid!" + str2, new Object[0]);
                return;
            }
            return;
        }
        NBSTraceEngine.enterMethod(C29705p.f112237z + str + str2, categoryParams);
    }

    public static void endTracer(String str, String str2) {
        if (!C29682ag.m119673l(str2)) {
            log.mo117460d("endTracer param is invalid!" + str2);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b("endTracer param is invalid!" + str2, new Object[0]);
                return;
            }
            return;
        }
        NBSTraceEngine.exitCustomApiMethod(C29705p.f112237z + str + str2);
    }
}
