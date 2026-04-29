package com.taobao.agoo.p442a.p443a;

import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30261p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.agoo.a.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30274d extends AbstractC30272b {
    public static final String JSON_CMD_DISABLEPUSH = "disablePush";
    public static final String JSON_CMD_ENABLEPUSH = "enablePush";

    /* renamed from: a */
    public String f115220a;

    /* renamed from: b */
    public String f115221b;

    /* renamed from: c */
    public String f115222c;

    /* renamed from: a */
    public byte[] m122592a() {
        try {
            C30261p.a aVar = new C30261p.a();
            aVar.m122549a("cmd", this.f115200e).m122549a("appKey", this.f115220a);
            if (TextUtils.isEmpty(this.f115221b)) {
                aVar.m122549a("utdid", this.f115222c);
            } else {
                aVar.m122549a("deviceId", this.f115221b);
            }
            String string = aVar.m122550a().toString();
            ALog.m122468i("SwitchDO", "buildData", "data", string);
            return string.getBytes("utf-8");
        } catch (Throwable th2) {
            ALog.m122466e("SwitchDO", "buildData", th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m122591a(String str, String str2, String str3, boolean z11) {
        C30274d c30274d = new C30274d();
        c30274d.f115220a = str;
        c30274d.f115221b = str2;
        c30274d.f115222c = str3;
        if (z11) {
            c30274d.f115200e = JSON_CMD_ENABLEPUSH;
        } else {
            c30274d.f115200e = JSON_CMD_DISABLEPUSH;
        }
        return c30274d.m122592a();
    }
}
