package com.taobao.accs.p440ut.p441a;

import com.chaoxing.mobile.login.C16774n;
import com.iflytek.cloud.SpeechUtility;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import p823op.C38269a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.ut.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30239a {

    /* renamed from: a */
    public String f115051a;

    /* renamed from: b */
    public String f115052b;

    /* renamed from: c */
    public boolean f115053c;

    /* renamed from: d */
    public String f115054d;

    /* renamed from: e */
    private final String f115055e = "BindApp";

    /* renamed from: f */
    private boolean f115056f = false;

    /* renamed from: a */
    public void m122452a(String str) {
        this.f115054d = str;
    }

    /* renamed from: b */
    private void m122449b(String str) {
        Throwable th2;
        String strValueOf;
        if (this.f115056f) {
            return;
        }
        this.f115056f = true;
        HashMap map = new HashMap();
        String str2 = null;
        try {
            String str3 = this.f115051a;
            try {
                strValueOf = String.valueOf(221);
                try {
                    map.put("device_id", this.f115051a);
                    map.put(C38269a.f141192b, this.f115052b);
                    map.put(SpeechUtility.TAG_RESOURCE_RET, this.f115053c ? "y" : C16774n.f59671j);
                    map.put("fail_reasons", this.f115054d);
                    map.put("push_token", "");
                    UTMini.getInstance().commitEvent(66001, str, str3, (Object) null, strValueOf, map);
                } catch (Throwable th3) {
                    th2 = th3;
                    str2 = str3;
                    ALog.m122465d("BindAppStatistic", UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map) + " " + th2.toString(), new Object[0]);
                }
            } catch (Throwable th4) {
                th2 = th4;
                strValueOf = null;
            }
        } catch (Throwable th5) {
            th2 = th5;
            strValueOf = null;
        }
    }

    /* renamed from: a */
    public void m122451a(int i11) {
        if (i11 == -4) {
            m122452a("msg too large");
            return;
        }
        if (i11 == -3) {
            m122452a("service not available");
            return;
        }
        if (i11 == -2) {
            m122452a("param error");
            return;
        }
        if (i11 == -1) {
            m122452a("network fail");
        } else if (i11 != 200) {
            if (i11 != 300) {
                m122452a(String.valueOf(i11));
            } else {
                m122452a("app not bind");
            }
        }
    }

    /* renamed from: a */
    public void m122450a() {
        m122449b("BindApp");
    }
}
