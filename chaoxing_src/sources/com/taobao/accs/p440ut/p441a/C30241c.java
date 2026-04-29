package com.taobao.accs.p440ut.p441a;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.ut.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30241c {

    /* renamed from: a */
    public int f115064a;

    /* renamed from: b */
    public int f115065b;

    /* renamed from: f */
    public String f115069f;

    /* renamed from: g */
    public String f115070g;

    /* renamed from: h */
    public long f115071h;

    /* renamed from: i */
    public boolean f115072i;

    /* renamed from: j */
    public boolean f115073j;

    /* renamed from: k */
    private long f115074k = 0;

    /* renamed from: c */
    public boolean f115066c = false;

    /* renamed from: d */
    public int f115067d = 0;

    /* renamed from: e */
    public int f115068e = 0;

    /* renamed from: a */
    public void m122457a() {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ALog.isPrintLog()) {
            ALog.m122465d("MonitorStatistic", "commitUT interval:" + (jCurrentTimeMillis - this.f115074k) + " interval1:" + (jCurrentTimeMillis - this.f115071h), new Object[0]);
        }
        if (jCurrentTimeMillis - this.f115074k > 1200000 && jCurrentTimeMillis - this.f115071h > 60000) {
            HashMap map = new HashMap();
            String str = null;
            try {
                strValueOf3 = String.valueOf(this.f115067d);
                try {
                    strValueOf = String.valueOf(this.f115068e);
                    try {
                        strValueOf2 = String.valueOf(221);
                    } catch (Throwable th2) {
                        th = th2;
                        strValueOf2 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    strValueOf = null;
                    strValueOf2 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                strValueOf = null;
                strValueOf2 = null;
            }
            try {
                map.put("connStatus", String.valueOf(this.f115064a));
                map.put("connType", String.valueOf(this.f115065b));
                map.put("tcpConnected", String.valueOf(this.f115066c));
                map.put("proxy", String.valueOf(this.f115069f));
                map.put("startServiceTime", String.valueOf(this.f115071h));
                map.put("commitTime", String.valueOf(jCurrentTimeMillis));
                map.put("networkAvailable", String.valueOf(this.f115072i));
                map.put("threadIsalive", String.valueOf(this.f115073j));
                map.put("url", this.f115070g);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m122465d("MonitorStatistic", UTMini.getCommitInfo(66001, strValueOf3, strValueOf, strValueOf2, map), new Object[0]);
                }
                UTMini.getInstance().commitEvent(66001, "MONITOR", strValueOf3, strValueOf, strValueOf2, map);
                this.f115074k = jCurrentTimeMillis;
            } catch (Throwable th5) {
                th = th5;
                str = strValueOf3;
                ALog.m122465d("MonitorStatistic", UTMini.getCommitInfo(66001, str, strValueOf, strValueOf2, map) + " " + th.toString(), new Object[0]);
            }
        }
    }
}
