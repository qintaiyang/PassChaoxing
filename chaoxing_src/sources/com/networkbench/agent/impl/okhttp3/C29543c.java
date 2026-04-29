package com.networkbench.agent.impl.okhttp3;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.socket.C29649r;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29715z;
import com.taobao.accs.utl.BaseMonitor;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import okhttp3.Dns;
import okhttp3.OkHttpClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29543c implements Dns {

    /* renamed from: c */
    private static final InterfaceC29242e f111523c = C29243f.m117462a();

    /* renamed from: a */
    private Dns f111524a;

    /* renamed from: b */
    private NBSTransactionState f111525b;

    /* renamed from: a */
    public void m118842a(NBSTransactionState nBSTransactionState) {
        this.f111525b = nBSTransactionState;
    }

    /* renamed from: a */
    public static void m118841a(OkHttpClient okHttpClient, NBSTransactionState nBSTransactionState) {
        if (okHttpClient == null) {
            return;
        }
        try {
            if (!C29705p.m119822v().m119846X() || okHttpClient.dns() == null) {
                return;
            }
            if (okHttpClient.dns() instanceof C29543c) {
                ((C29543c) okHttpClient.dns()).m118842a(nBSTransactionState);
            } else {
                C29715z.m120098a(OkHttpClient.class.getDeclaredField(BaseMonitor.COUNT_POINT_DNS), okHttpClient, new C29543c(okHttpClient.dns(), nBSTransactionState));
            }
        } catch (Throwable th2) {
            f111523c.mo117455a("replaceDefaultDns failed:", th2);
        }
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        NBSTransactionState nBSTransactionState = this.f111525b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<InetAddress> listLookup = this.f111524a.lookup(str);
        try {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            f111523c.mo117454a("okhttp3 dns time:" + iCurrentTimeMillis + ", hostname:" + str + ", pre dns:" + nBSTransactionState.getDnsElapse());
            if (nBSTransactionState.getUrl().contains(str) && nBSTransactionState.getDnsElapse() <= 0) {
                if (!C29709t.m120043b(iCurrentTimeMillis)) {
                    iCurrentTimeMillis = -1;
                }
                nBSTransactionState.setDnsElapse(iCurrentTimeMillis);
            }
            if (listLookup.size() > 0) {
                C29649r.f112018b.put(str, listLookup.get(0).getHostAddress());
                nBSTransactionState.setIpAddress(listLookup.get(0).getHostAddress());
            }
            return listLookup;
        } catch (Throwable unused) {
            f111523c.mo117461e("error happened in set dns time in ok3");
            return listLookup;
        }
    }

    public C29543c(Dns dns, NBSTransactionState nBSTransactionState) {
        this.f111524a = dns;
        this.f111525b = nBSTransactionState;
    }
}
