package com.networkbench.agent.impl.instrumentation.okhttp2;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.squareup.okhttp.Dns;
import com.squareup.okhttp.OkHttpClient;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOk2Dns implements Dns {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private Dns impl;
    private NBSTransactionState transactionState;

    public static void replaceDefaultDns(OkHttpClient okHttpClient, NBSTransactionState nBSTransactionState) {
        if (okHttpClient == null) {
            return;
        }
        try {
            if (C29705p.m119822v().m119846X()) {
                if (okHttpClient.getDns() == null) {
                    okHttpClient.setDns(Dns.SYSTEM);
                }
                if (okHttpClient.getDns() != null) {
                    if (okHttpClient.getDns() instanceof NBSOk2Dns) {
                        ((NBSOk2Dns) okHttpClient.getDns()).setTransactionState(nBSTransactionState);
                    } else {
                        okHttpClient.setDns(new NBSOk2Dns(okHttpClient.getDns(), nBSTransactionState));
                    }
                }
            }
        } catch (Throwable th2) {
            log.mo117455a("replaceDefaultDns failed:", th2);
        }
    }

    public List<InetAddress> lookup(String str) throws UnknownHostException {
        NBSTransactionState nBSTransactionState = this.transactionState;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<InetAddress> listLookup = this.impl.lookup(str);
        try {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            log.mo117454a("okhttp2 dns time:" + iCurrentTimeMillis + ", hostname:" + str + ", pre dns:" + nBSTransactionState.getDnsElapse());
            if (nBSTransactionState.getUrl().contains(str) && nBSTransactionState.getDnsElapse() <= 0) {
                if (!C29709t.m120043b(iCurrentTimeMillis)) {
                    iCurrentTimeMillis = -1;
                }
                nBSTransactionState.setDnsElapse(iCurrentTimeMillis);
            }
        } catch (Throwable unused) {
        }
        return listLookup;
    }

    public void setTransactionState(NBSTransactionState nBSTransactionState) {
        this.transactionState = nBSTransactionState;
    }

    private NBSOk2Dns(Dns dns, NBSTransactionState nBSTransactionState) {
        this.impl = dns;
        this.transactionState = nBSTransactionState;
    }
}
