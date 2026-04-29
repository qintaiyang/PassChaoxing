package com.taobao.accs.p440ut.p441a;

import com.chaoxing.mobile.login.C16774n;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.ut.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30242d {

    /* renamed from: a */
    public String f115075a;

    /* renamed from: b */
    public String f115076b;

    /* renamed from: c */
    public String f115077c;

    /* renamed from: d */
    public String f115078d;

    /* renamed from: e */
    public String f115079e;

    /* renamed from: f */
    public String f115080f;

    /* renamed from: g */
    public String f115081g;

    /* renamed from: i */
    public String f115083i;

    /* renamed from: j */
    private final String f115084j = "receiveMessage";

    /* renamed from: h */
    public boolean f115082h = false;

    /* renamed from: k */
    private boolean f115085k = false;

    /* renamed from: a */
    public void m122458a() {
        String strValueOf;
        if (this.f115085k) {
            return;
        }
        this.f115085k = true;
        HashMap map = new HashMap();
        String str = null;
        try {
            String str2 = this.f115075a;
            try {
                strValueOf = String.valueOf(221);
            } catch (Throwable th2) {
                th = th2;
                strValueOf = null;
            }
            try {
                map.put("device_id", this.f115075a);
                map.put("data_id", this.f115076b);
                map.put("receive_date", this.f115077c);
                map.put("to_bz_date", this.f115078d);
                map.put("service_id", this.f115079e);
                map.put("data_length", this.f115080f);
                map.put("msg_type", this.f115081g);
                map.put(ConfigurationName.TCP_PING_REPEAT, this.f115082h ? "y" : C16774n.f59671j);
                map.put("user_id", this.f115083i);
                UTMini.getInstance().commitEvent(66001, "receiveMessage", str2, (Object) null, strValueOf, map);
            } catch (Throwable th3) {
                th = th3;
                str = str2;
                ALog.m122465d("ReceiveMessage", UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
            }
        } catch (Throwable th4) {
            th = th4;
            strValueOf = null;
        }
    }
}
