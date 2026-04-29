package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30795ck;
import com.umeng.analytics.pro.C30810cz;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C30901a;
import com.umeng.commonsdk.internal.C30902b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C30925d;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.C30939f;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.C30947a;
import com.umeng.commonsdk.statistics.internal.C30949c;
import com.umeng.commonsdk.statistics.internal.InterfaceC30950d;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import com.umeng.commonsdk.utils.C30964c;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30928c {

    /* renamed from: b */
    private static final int f119171b = 1;

    /* renamed from: c */
    private static final int f119172c = 2;

    /* renamed from: d */
    private static final int f119173d = 3;

    /* renamed from: o */
    private static final String f119174o = "thtstart";

    /* renamed from: p */
    private static final String f119175p = "gkvc";

    /* renamed from: q */
    private static final String f119176q = "ekvc";

    /* renamed from: a */
    String f119177a;

    /* renamed from: f */
    private C30949c f119179f;

    /* renamed from: g */
    private ImprintHandler f119180g;

    /* renamed from: h */
    private C30939f f119181h;

    /* renamed from: i */
    private ImprintHandler.C30933a f119182i;

    /* renamed from: k */
    private Defcon f119184k;

    /* renamed from: l */
    private long f119185l;

    /* renamed from: m */
    private int f119186m;

    /* renamed from: n */
    private int f119187n;

    /* renamed from: r */
    private Context f119188r;

    /* renamed from: e */
    private final int f119178e = 1;

    /* renamed from: j */
    private ABTest f119183j = null;

    /* renamed from: a */
    public boolean m126135a(File file) {
        if (file == null) {
            return false;
        }
        try {
            byte[] byteArray = UMFrUtils.toByteArray(file.getPath());
            if (byteArray == null) {
                return false;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name)) {
                return false;
            }
            C30947a c30947aM126275a = C30947a.m126275a(this.f119188r);
            c30947aM126275a.m126284e(name);
            boolean zM126279a = c30947aM126275a.m126279a(name);
            boolean zM126281b = c30947aM126275a.m126281b(name);
            boolean zM126282c = c30947aM126275a.m126282c(name);
            boolean zM126283d = c30947aM126275a.m126283d(name);
            String strM126112d = C30925d.m126112d(name);
            byte[] bArrM126295a = this.f119179f.m126295a(byteArray, zM126279a, zM126282c, !TextUtils.isEmpty(strM126112d) ? C30925d.m126110c(strM126112d) : zM126283d ? UMServerURL.SILENT_HEART_BEAT : zM126282c ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS);
            int iM126132a = bArrM126295a == null ? 1 : m126132a(bArrM126295a);
            if (UMConfigure.isDebugLog()) {
                if (zM126283d && iM126132a == 2) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "heart beat req: succeed.");
                } else if (zM126282c && iM126132a == 2) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Zero req: succeed.");
                } else if (zM126281b && iM126132a == 2) {
                    MLog.m126136d("本次启动数据: 发送成功!");
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Send instant data: succeed.");
                } else if (zM126279a && iM126132a == 2) {
                    MLog.m126136d("普通统计数据: 发送成功!");
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Send analytics data: succeed.");
                } else if (iM126132a == 2) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Inner req: succeed.");
                }
            }
            if (iM126132a == 2) {
                C30939f c30939f = this.f119181h;
                if (c30939f != null) {
                    c30939f.m126265e();
                }
                StatTracer.getInstance(this.f119188r).saveSate();
                if (zM126283d) {
                    String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f119188r, "iss", "");
                    if (!TextUtils.isEmpty(strImprintProperty)) {
                        if ("1".equalsIgnoreCase(strImprintProperty)) {
                            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 更新静默心跳最后一次成功请求时间.");
                            C30964c.m126498a(this.f119188r, System.currentTimeMillis());
                        } else if ("0".equalsIgnoreCase(strImprintProperty)) {
                            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 静默模式 -> 正常模式。重置 last req time");
                            C30964c.m126498a(this.f119188r, 0L);
                            C30964c.m126503d(this.f119188r);
                        }
                    }
                }
            } else if (iM126132a == 3) {
                StatTracer.getInstance(this.f119188r).saveSate();
                if (zM126282c) {
                    FieldManager.m125926a().m125928a(this.f119188r);
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f119188r;
                    UMWorkDispatch.sendEvent(context, C30901a.f119050s, C30902b.m125986a(context).m125987a(), null);
                    return true;
                }
            }
            return iM126132a == 2;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(this.f119188r, th2);
            return false;
        }
    }

    public C30928c(Context context) {
        this.f119181h = null;
        this.f119182i = null;
        this.f119184k = null;
        this.f119185l = 0L;
        this.f119186m = 0;
        this.f119187n = 0;
        this.f119177a = null;
        this.f119188r = context;
        this.f119182i = ImprintHandler.getImprintService(context).m126237c();
        this.f119184k = Defcon.getService(this.f119188r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f119188r);
        this.f119185l = sharedPreferences.getLong(f119174o, 0L);
        this.f119186m = sharedPreferences.getInt(f119175p, 0);
        this.f119187n = sharedPreferences.getInt(f119176q, 0);
        this.f119177a = UMEnvelopeBuild.imprintProperty(this.f119188r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f119188r);
        this.f119180g = imprintService;
        imprintService.m126231a(new InterfaceC30950d() { // from class: com.umeng.commonsdk.statistics.c.1
            @Override // com.umeng.commonsdk.statistics.internal.InterfaceC30950d
            public void onImprintChanged(ImprintHandler.C30933a c30933a) {
                C30928c.this.f119184k.onImprintChanged(c30933a);
                C30928c c30928c = C30928c.this;
                c30928c.f119177a = UMEnvelopeBuild.imprintProperty(c30928c.f119188r, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f119188r)) {
            this.f119181h = C30939f.m126254a(this.f119188r);
        }
        C30949c c30949c = new C30949c(this.f119188r);
        this.f119179f = c30949c;
        c30949c.m126293a(StatTracer.getInstance(this.f119188r));
    }

    /* renamed from: a */
    private int m126132a(byte[] bArr) {
        Response response = new Response();
        try {
            new C30795ck(new C30810cz.a()).m125468a(response, bArr);
            if (response.resp_code == 1) {
                this.f119180g.m126236b(response.getImprint());
                this.f119180g.m126238d();
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(this.f119188r, th2);
        }
        return response.resp_code == 1 ? 2 : 3;
    }
}
