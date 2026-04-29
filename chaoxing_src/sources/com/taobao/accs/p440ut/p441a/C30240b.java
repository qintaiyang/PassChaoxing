package com.taobao.accs.p440ut.p441a;

import com.chaoxing.mobile.login.C16774n;
import com.iflytek.cloud.SpeechUtility;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import p823op.C38269a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.ut.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30240b {

    /* renamed from: a */
    public String f115057a;

    /* renamed from: b */
    public String f115058b;

    /* renamed from: c */
    public boolean f115059c;

    /* renamed from: d */
    public String f115060d;

    /* renamed from: e */
    public String f115061e;

    /* renamed from: f */
    private final String f115062f = "BindUser";

    /* renamed from: g */
    private boolean f115063g = false;

    /* renamed from: a */
    public void m122456a(String str) {
        this.f115060d = str;
    }

    /* renamed from: b */
    private void m122453b(String str) {
        Throwable th2;
        String strValueOf;
        String str2;
        if (this.f115063g) {
            return;
        }
        this.f115063g = true;
        HashMap map = new HashMap();
        String str3 = null;
        try {
            str2 = this.f115057a;
            try {
                strValueOf = String.valueOf(221);
            } catch (Throwable th3) {
                th2 = th3;
                strValueOf = null;
            }
        } catch (Throwable th4) {
            th2 = th4;
            strValueOf = null;
        }
        try {
            map.put("device_id", this.f115057a);
            map.put(C38269a.f141192b, this.f115058b);
            map.put(SpeechUtility.TAG_RESOURCE_RET, this.f115059c ? "y" : C16774n.f59671j);
            map.put("fail_reasons", this.f115060d);
            map.put("user_id", this.f115061e);
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d("accs.BindUserStatistic", UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map), new Object[0]);
            }
            UTMini.getInstance().commitEvent(66001, str, str2, (Object) null, strValueOf, map);
        } catch (Throwable th5) {
            th2 = th5;
            str3 = str2;
            ALog.m122465d("accs.BindUserStatistic", UTMini.getCommitInfo(66001, str3, (String) null, strValueOf, map) + " " + th2.toString(), new Object[0]);
        }
    }

    /* renamed from: a */
    public void m122455a(int i11) {
        if (i11 == -4) {
            m122456a("msg too large");
            return;
        }
        if (i11 == -3) {
            m122456a("service not available");
            return;
        }
        if (i11 == -2) {
            m122456a("param error");
            return;
        }
        if (i11 == -1) {
            m122456a("network fail");
        } else if (i11 != 200) {
            if (i11 != 300) {
                m122456a(String.valueOf(i11));
            } else {
                m122456a("app not bind");
            }
        }
    }

    /* renamed from: a */
    public void m122454a() {
        m122453b("BindUser");
    }
}
