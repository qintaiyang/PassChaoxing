package com.networkbench.agent.impl.crash.oom;

import com.networkbench.agent.impl.crash.C29223c;
import com.networkbench.agent.impl.crash.C29229i;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSCrashTransaction {
    private static final String TAG = "NBSAgent.NBSCrashTransaction";

    public static C29223c crashParseFromString(String str) throws NullPointerException {
        return new C29223c(str);
    }

    public static String formatCrashAsString(long j11) {
        try {
            if (C29705p.f112229r) {
                C29223c.f110219a = C29229i.m117383a();
            }
            return new C29223c(null, TimeUnit.SECONDS.convert(j11, TimeUnit.MILLISECONDS), C29709t.m120056g(C29705p.m119822v().m119833K()), C29709t.m120047c("1"), new HashMap(), C29705p.m119822v().m119912d(System.currentTimeMillis())).asJsonArray().toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
