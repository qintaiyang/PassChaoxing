package com.taobao.agoo.p442a.p443a;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30261p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.agoo.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30271a extends AbstractC30272b {
    public static final String JSON_CMD_REMOVEALIAS = "removeAlias";
    public static final String JSON_CMD_REMOVEALLALIAS = "unbindAllAlias";
    public static final String JSON_CMD_SETALIAS = "setAlias";
    public static final String JSON_PUSH_USER_TOKEN = "pushAliasToken";

    /* renamed from: a */
    public String f115196a;

    /* renamed from: b */
    public String f115197b;

    /* renamed from: c */
    public String f115198c;

    /* renamed from: d */
    public String f115199d;

    /* renamed from: a */
    public byte[] m122588a() {
        try {
            String string = new C30261p.a().m122549a("cmd", this.f115200e).m122549a("appKey", this.f115196a).m122549a("deviceId", this.f115197b).m122549a("alias", this.f115198c).m122549a(JSON_PUSH_USER_TOKEN, this.f115199d).m122550a().toString();
            ALog.m122468i("AliasDO", "buildData", "data", string);
            return string.getBytes("utf-8");
        } catch (Throwable th2) {
            ALog.m122466e("AliasDO", "buildData", th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m122586b(String str, String str2, String str3) {
        C30271a c30271a = new C30271a();
        c30271a.f115196a = str;
        c30271a.f115197b = str2;
        c30271a.f115199d = str3;
        c30271a.f115200e = JSON_CMD_REMOVEALIAS;
        return c30271a.m122588a();
    }

    /* renamed from: c */
    public static byte[] m122587c(String str, String str2, String str3) {
        C30271a c30271a = new C30271a();
        c30271a.f115196a = str;
        c30271a.f115197b = str2;
        c30271a.f115198c = str3;
        c30271a.f115200e = JSON_CMD_REMOVEALIAS;
        return c30271a.m122588a();
    }

    /* renamed from: a */
    public static byte[] m122585a(String str, String str2, String str3) {
        C30271a c30271a = new C30271a();
        c30271a.f115196a = str;
        c30271a.f115197b = str2;
        c30271a.f115198c = str3;
        c30271a.f115200e = JSON_CMD_SETALIAS;
        return c30271a.m122588a();
    }

    /* renamed from: a */
    public static byte[] m122584a(String str, String str2) {
        C30271a c30271a = new C30271a();
        c30271a.f115196a = str;
        c30271a.f115197b = str2;
        c30271a.f115200e = JSON_CMD_REMOVEALLALIAS;
        return c30271a.m122588a();
    }
}
