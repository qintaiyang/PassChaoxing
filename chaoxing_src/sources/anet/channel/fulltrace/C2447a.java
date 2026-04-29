package anet.channel.fulltrace;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.fulltrace.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2447a {

    /* renamed from: a */
    private static volatile IFullTraceAnalysis f1389a = new a(null);

    /* renamed from: b */
    private static boolean f1390b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.fulltrace.a$a */
    public static class a implements IFullTraceAnalysis {

        /* renamed from: a */
        private IFullTraceAnalysis f1391a;

        public a(IFullTraceAnalysis iFullTraceAnalysis) {
            this.f1391a = iFullTraceAnalysis;
            boolean unused = C2447a.f1390b = true;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public void commitRequest(String str, RequestStatistic requestStatistic) {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (C2447a.f1390b && (iFullTraceAnalysis = this.f1391a) != null) {
                try {
                    iFullTraceAnalysis.commitRequest(str, requestStatistic);
                } catch (Throwable th) {
                    boolean unused = C2447a.f1390b = false;
                    ALog.m1717e("anet.AnalysisFactory", "fulltrace commit fail.", null, th, new Object[0]);
                }
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public String createRequest() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (C2447a.f1390b && (iFullTraceAnalysis = this.f1391a) != null) {
                try {
                    return iFullTraceAnalysis.createRequest();
                } catch (Throwable th) {
                    boolean unused = C2447a.f1390b = false;
                    ALog.m1717e("anet.AnalysisFactory", "createRequest fail.", null, th, new Object[0]);
                }
            }
            return null;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public C2448b getSceneInfo() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (C2447a.f1390b && (iFullTraceAnalysis = this.f1391a) != null) {
                try {
                    return iFullTraceAnalysis.getSceneInfo();
                } catch (Throwable th) {
                    boolean unused = C2447a.f1390b = false;
                    ALog.m1717e("anet.AnalysisFactory", "getSceneInfo fail", null, th, new Object[0]);
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static IFullTraceAnalysis m1519a() {
        return f1389a;
    }

    /* renamed from: a */
    public static void m1520a(IFullTraceAnalysis iFullTraceAnalysis) {
        f1389a = new a(iFullTraceAnalysis);
    }
}
