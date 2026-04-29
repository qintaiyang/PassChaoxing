package anet.channel.fulltrace;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.fulltrace.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2642a {

    /* renamed from: a */
    private static volatile IFullTraceAnalysis f2119a = new a(null);

    /* renamed from: b */
    private static boolean f2120b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.fulltrace.a$a */
    public static class a implements IFullTraceAnalysis {

        /* renamed from: a */
        private IFullTraceAnalysis f2121a;

        public a(IFullTraceAnalysis iFullTraceAnalysis) {
            this.f2121a = iFullTraceAnalysis;
            boolean unused = C2642a.f2120b = true;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public void commitRequest(String str, RequestStatistic requestStatistic) {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (C2642a.f2120b && (iFullTraceAnalysis = this.f2121a) != null) {
                try {
                    iFullTraceAnalysis.commitRequest(str, requestStatistic);
                } catch (Throwable th2) {
                    boolean unused = C2642a.f2120b = false;
                    ALog.m2653e("anet.AnalysisFactory", "fulltrace commit fail.", null, th2, new Object[0]);
                }
            }
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public String createRequest() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (C2642a.f2120b && (iFullTraceAnalysis = this.f2121a) != null) {
                try {
                    return iFullTraceAnalysis.createRequest();
                } catch (Throwable th2) {
                    boolean unused = C2642a.f2120b = false;
                    ALog.m2653e("anet.AnalysisFactory", "createRequest fail.", null, th2, new Object[0]);
                }
            }
            return null;
        }

        @Override // anet.channel.fulltrace.IFullTraceAnalysis
        public C2643b getSceneInfo() {
            IFullTraceAnalysis iFullTraceAnalysis;
            if (C2642a.f2120b && (iFullTraceAnalysis = this.f2121a) != null) {
                try {
                    return iFullTraceAnalysis.getSceneInfo();
                } catch (Throwable th2) {
                    boolean unused = C2642a.f2120b = false;
                    ALog.m2653e("anet.AnalysisFactory", "getSceneInfo fail", null, th2, new Object[0]);
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static IFullTraceAnalysis m2455a() {
        return f2119a;
    }

    /* renamed from: a */
    public static void m2456a(IFullTraceAnalysis iFullTraceAnalysis) {
        f2119a = new a(iFullTraceAnalysis);
    }
}
