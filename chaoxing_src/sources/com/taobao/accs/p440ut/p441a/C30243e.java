package com.taobao.accs.p440ut.p441a;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.ut.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30243e {

    /* renamed from: a */
    public String f115086a;

    /* renamed from: b */
    public String f115087b;

    /* renamed from: c */
    public String f115088c;

    /* renamed from: d */
    public String f115089d;

    /* renamed from: e */
    public String f115090e;

    /* renamed from: f */
    public String f115091f;

    /* renamed from: g */
    private final String f115092g = "sendAck";

    /* renamed from: h */
    private boolean f115093h = false;

    /* renamed from: a */
    public void m122459a() {
        String strValueOf;
        if (this.f115093h) {
            return;
        }
        this.f115093h = true;
        HashMap map = new HashMap();
        String str = null;
        try {
            String str2 = this.f115086a;
            try {
                strValueOf = String.valueOf(221);
                try {
                    map.put("device_id", this.f115086a);
                    map.put("session_id", this.f115087b);
                    map.put("data_id", this.f115088c);
                    map.put("ack_date", this.f115089d);
                    map.put("service_id", this.f115090e);
                    map.put("fail_reasons", this.f115091f);
                    UTMini.getInstance().commitEvent(66001, "sendAck", str2, (Object) null, strValueOf, map);
                } catch (Throwable th2) {
                    th = th2;
                    str = str2;
                    ALog.m122465d("accs.SendAckStatistic", UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
                }
            } catch (Throwable th3) {
                th = th3;
                strValueOf = null;
            }
        } catch (Throwable th4) {
            th = th4;
            strValueOf = null;
        }
    }
}
