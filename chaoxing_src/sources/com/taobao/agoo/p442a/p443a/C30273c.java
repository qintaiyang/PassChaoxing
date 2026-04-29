package com.taobao.agoo.p442a.p443a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.C30260o;
import com.taobao.accs.utl.C30261p;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.message.MsgConstant;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.agoo.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30273c extends AbstractC30272b {
    public static final String JSON_CMD_REGISTER = "register";

    /* renamed from: a */
    public String f115201a;

    /* renamed from: b */
    public String f115202b;

    /* renamed from: c */
    public String f115203c;

    /* renamed from: d */
    public String f115204d = String.valueOf(221);

    /* renamed from: f */
    public String f115205f;

    /* renamed from: g */
    public String f115206g;

    /* renamed from: h */
    public String f115207h;

    /* renamed from: i */
    public String f115208i;

    /* renamed from: j */
    public String f115209j;

    /* renamed from: k */
    public String f115210k;

    /* renamed from: l */
    public String f115211l;

    /* renamed from: m */
    public String f115212m;

    /* renamed from: n */
    public String f115213n;

    /* renamed from: o */
    public String f115214o;

    /* renamed from: p */
    public String f115215p;

    /* renamed from: q */
    private String f115216q;

    /* renamed from: r */
    private String f115217r;

    /* renamed from: s */
    private boolean f115218s;

    /* renamed from: t */
    private String f115219t;

    /* renamed from: a */
    public byte[] m122590a() {
        try {
            String string = new C30261p.a().m122549a("cmd", this.f115200e).m122549a("appKey", this.f115201a).m122549a("utdid", this.f115202b).m122549a("appVersion", this.f115203c).m122549a("sdkVersion", this.f115204d).m122549a(Constants.KEY_TTID, this.f115205f).m122549a("packageName", this.f115206g).m122549a("notifyEnable", this.f115207h).m122549a("romInfo", this.f115208i).m122549a("c0", this.f115209j).m122549a("c1", this.f115210k).m122549a("c2", this.f115211l).m122549a("c3", this.f115212m).m122549a("c4", this.f115213n).m122549a("c5", this.f115214o).m122549a("c6", this.f115215p).m122549a("pSdkV", this.f115216q).m122549a("umid", this.f115217r).m122549a("ohos", String.valueOf(this.f115218s)).m122549a("ohosV", this.f115219t).m122550a().toString();
            ALog.m122468i("RegisterDO", "buildData", "data", string);
            return string.getBytes("utf-8");
        } catch (Throwable th2) {
            ALog.m122466e("RegisterDO", "buildData", th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m122589a(Context context, String str, String str2) {
        C30273c c30273c;
        String strM122513j;
        String packageName;
        String str3;
        try {
            strM122513j = UtilityImpl.m122513j(context);
            packageName = context.getPackageName();
            str3 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Throwable th2) {
            th = th2;
            c30273c = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM122513j) && !TextUtils.isEmpty(str3)) {
            c30273c = new C30273c();
            try {
                c30273c.f115200e = "register";
                c30273c.f115201a = str;
                c30273c.f115202b = strM122513j;
                c30273c.f115203c = str3;
                c30273c.f115205f = str2;
                c30273c.f115206g = packageName;
                c30273c.f115209j = Build.BRAND;
                c30273c.f115210k = Build.MODEL;
                String strM122535c = C30255j.m122535c(context);
                c30273c.f115207h = strM122535c;
                UtilityImpl.m122487a(context, Constants.SP_CHANNEL_FILE_NAME, strM122535c);
                c30273c.f115208i = new C30260o().mo122545a();
                try {
                    c30273c.f115216q = (String) MsgConstant.class.getField("SDK_VERSION").get(null);
                } catch (Throwable unused) {
                }
                try {
                    c30273c.f115217r = (String) Class.forName("com.umeng.commonsdk.utils.UMUtils").getMethod("getUMId", Context.class).invoke(null, context);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    boolean zM122514j = UtilityImpl.m122514j();
                    c30273c.f115218s = zM122514j;
                    if (zM122514j) {
                        c30273c.f115219t = UtilityImpl.m122516k();
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    ALog.m122471w("RegisterDO", "buildRegister", th.getMessage());
                    if (c30273c == null) {
                        return null;
                    }
                    return c30273c.m122590a();
                } finally {
                    if (c30273c != null) {
                        c30273c.m122590a();
                    }
                }
            }
            return c30273c.m122590a();
        }
        ALog.m122467e("RegisterDO", "buildRegister param null", "appKey", str, "utdid", strM122513j, "appVersion", str3);
        return null;
    }
}
