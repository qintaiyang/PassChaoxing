package com.alibaba.sdk.android.httpdns.p068j;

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
public class RunnableC3823c implements Runnable {

    /* renamed from: a */
    private final InterfaceC3821a f7495a;

    /* renamed from: a */
    private final a f7496a;

    /* renamed from: a */
    private final IPRankingBean f7497a;

    /* renamed from: a */
    private final String f7498a;

    /* renamed from: a */
    private final String[] f7499a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.j.c$a */
    public interface a {
        /* renamed from: a */
        Socket mo8257a();
    }

    public RunnableC3823c(a aVar, String str, String[] strArr, IPRankingBean iPRankingBean, InterfaceC3821a interfaceC3821a) {
        this.f7496a = aVar;
        this.f7498a = str;
        this.f7499a = strArr;
        this.f7497a = iPRankingBean;
        this.f7495a = interfaceC3821a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m8258a(String str, int i9) throws IOException {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            Socket socketMo8257a = this.f7496a.mo8257a();
            try {
                socketMo8257a.connect(new InetSocketAddress(str, i9), 5000);
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    socketMo8257a.close();
                } catch (IOException e10) {
                    e = e10;
                    e.printStackTrace();
                    if (jCurrentTimeMillis != Long.MAX_VALUE) {
                    }
                }
            } finally {
            }
        } catch (IOException e11) {
            e = e11;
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
        int[] iArr = new int[this.f7499a.length];
        int i9 = 0;
        while (true) {
            strArr = this.f7499a;
            if (i9 >= strArr.length) {
                break;
            }
            iArr[i9] = m8258a(strArr[i9], this.f7497a.getPort());
            i9++;
        }
        String[] strArrSortIpsWithSpeeds = CommonUtil.sortIpsWithSpeeds(strArr, iArr);
        InterfaceC3821a interfaceC3821a = this.f7495a;
        if (interfaceC3821a != null) {
            interfaceC3821a.mo8252a(this.f7498a, strArrSortIpsWithSpeeds);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
