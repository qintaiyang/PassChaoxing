package com.networkbench.agent.impl.instrumentation;

import com.networkbench.agent.impl.asyncaction.C29116f;
import com.networkbench.agent.impl.asyncaction.C29126p;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.HarvestAdapter;
import com.networkbench.agent.impl.harvest.type.MetricCategory;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSTraceEngine extends HarvestAdapter {
    private static final String TAG = "NBSAgent.NBSTraceEngine";
    private static final InterfaceC29242e log = C29243f.m117462a();

    public static void enterMethod(String str, int i11) {
        try {
            enterMethod(str, i11, EnumC29308q.OTHER_UNIT);
        } catch (Throwable th2) {
            C29245h.m117475c(str + " has an error : ", th2);
        }
    }

    public static void exitCustomApiMethod(String str) {
        try {
            C29245h.m117471b("exitCustomApiMethod");
            C29126p.m116874a().m116882b().exitMethodCustom(str, C29126p.m116874a().m116884c());
        } catch (C29116f unused) {
        } catch (Throwable th2) {
            C29245h.m117475c("exitCustomApiMethod has an error : ", th2);
        }
    }

    public static SlowStartState.SegmentType getSegmentType(List<String> list) {
        if (list != null && list.size() == 3) {
            String str = list.get(2);
            if (str.equalsIgnoreCase(MetricCategory.IMAGE.getCategoryName())) {
                return SlowStartState.SegmentType.BITMAP;
            }
            if (str.equalsIgnoreCase(MetricCategory.JSON.getCategoryName())) {
                return SlowStartState.SegmentType.JSON;
            }
            if (str.equalsIgnoreCase(MetricCategory.NETWORK.getCategoryName())) {
                return SlowStartState.SegmentType.NETWORK;
            }
            if (str.equalsIgnoreCase("DATABASE")) {
                return SlowStartState.SegmentType.DATABASE;
            }
            if (str.equalsIgnoreCase(MetricCategory.CUSTOMEVENT.getCategoryName())) {
                return SlowStartState.SegmentType.CUSTOM;
            }
        }
        return SlowStartState.SegmentType.OTHER;
    }

    public static void enterMethod(String str, int i11, EnumC29308q enumC29308q) {
        try {
            enterMethodWithTime(str, i11, enumC29308q, System.currentTimeMillis());
        } catch (Throwable th2) {
            C29245h.m117475c(str + " has an error : ", th2);
        }
    }

    public static void enterMethodWithTime(String str, int i11, EnumC29308q enumC29308q, long j11) {
        try {
            NBSTraceUnit nBSTraceUnitM116878a = C29126p.m116874a().m116878a(str, i11, enumC29308q);
            nBSTraceUnitM116878a.entryTimestamp = j11;
            C29126p.m116874a().m116882b().enterMethod(nBSTraceUnitM116878a);
        } catch (C29116f unused) {
        } catch (Throwable th2) {
            Logger.warning(TAG, "error happend in enterMethod0 :" + th2);
        }
    }

    public static void exitMethod() {
        try {
            exitMethodWithTime(System.currentTimeMillis());
        } catch (Throwable th2) {
            C29245h.m117475c("exitMethod has an error : ", th2);
        }
    }

    public static void exitMethodWithTime(long j11) {
        try {
            NBSUnit nBSUnitM116884c = C29126p.m116874a().m116884c();
            C29126p.m116874a().m116882b().exitMethod(nBSUnitM116884c);
            if (nBSUnitM116884c != null) {
                nBSUnitM116884c.exitTimestamp = j11;
            }
        } catch (C29116f unused) {
        } catch (Throwable th2) {
            Logger.warning(TAG, "NBSTraceEngine exitMethod has an error :" + th2);
        }
    }

    public static void notifyObserverAddNetworkToSegment(NBSTransactionState nBSTransactionState) {
        try {
            C29126p.m116874a().m116882b().addNetworkToTraces(nBSTransactionState, C29126p.m116874a().m116884c());
        } catch (C29116f unused) {
        } catch (Throwable th2) {
            log.mo117461e("error happend in notifyObserverAddNetworkToSegment :" + th2.getMessage());
        }
    }

    public static void enterMethod(String str, ArrayList<String> arrayList) {
        try {
            C29126p.m116874a().m116882b().enterMethod(C29126p.m116874a().m116878a(str, getSegmentType(arrayList).getValue(), EnumC29308q.OTHER_UNIT));
        } catch (C29116f unused) {
        } catch (Throwable th2) {
            C29245h.m117475c(str + " has an error : ", th2);
        }
    }
}
