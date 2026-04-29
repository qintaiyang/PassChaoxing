package com.alibaba.sdk.android.httpdns.p101j;

import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.j.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4349c implements Runnable {

    /* renamed from: a */
    private final InterfaceC4347a f9222a;

    /* renamed from: a */
    private final a f9223a;

    /* renamed from: a */
    private final IPRankingBean f9224a;

    /* renamed from: a */
    private final String f9225a;

    /* renamed from: a */
    private final String[] f9226a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.j.c$a */
    public interface a {
        /* renamed from: a */
        Socket mo11539a();
    }

    public RunnableC4349c(a aVar, String str, String[] strArr, IPRankingBean iPRankingBean, InterfaceC4347a interfaceC4347a) {
        this.f9223a = aVar;
        this.f9225a = str;
        this.f9226a = strArr;
        this.f9224a = iPRankingBean;
        this.f9222a = interfaceC4347a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m11540a(String str, int i11) throws IOException {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            Socket socketMo11539a = this.f9223a.mo11539a();
            try {
                socketMo11539a.connect(new InetSocketAddress(str, i11), 5000);
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    socketMo11539a.close();
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (jCurrentTimeMillis != Long.MAX_VALUE) {
                    }
                }
            } finally {
            }
        } catch (IOException e12) {
            e = e12;
            jCurrentTimeMillis = Long.MAX_VALUE;
        }
        if (jCurrentTimeMillis != Long.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) (jCurrentTimeMillis - jCurrentTimeMillis2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr;
        NBSRunnableInstrumentation.preRunMethod(this);
        int[] iArr = new int[this.f9226a.length];
        int i11 = 0;
        while (true) {
            strArr = this.f9226a;
            if (i11 >= strArr.length) {
                break;
            }
            iArr[i11] = m11540a(strArr[i11], this.f9224a.getPort());
            i11++;
        }
        String[] strArrSortIpsWithSpeeds = CommonUtil.sortIpsWithSpeeds(strArr, iArr);
        InterfaceC4347a interfaceC4347a = this.f9222a;
        if (interfaceC4347a != null) {
            interfaceC4347a.mo11534a(this.f9225a, strArrSortIpsWithSpeeds);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
