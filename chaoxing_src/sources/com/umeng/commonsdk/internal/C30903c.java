package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C30751au;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30763bf;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30779bv;
import com.umeng.analytics.pro.C30780bw;
import com.umeng.analytics.pro.C30781bx;
import com.umeng.analytics.pro.C30844n;
import com.umeng.analytics.pro.C30847q;
import com.umeng.ccg.C30871c;
import com.umeng.ccg.C30872d;
import com.umeng.ccg.CcgAgent;
import com.umeng.ccg.ConfigListener;
import com.umeng.common.C30874b;
import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.UMInnerManager;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.SelfChecker;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.C30900a;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C30909b;
import com.umeng.commonsdk.internal.utils.InfoPreferenceAgent;
import com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.stateless.C30923b;
import com.umeng.commonsdk.stateless.C30925d;
import com.umeng.commonsdk.statistics.C30927b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C30936c;
import com.umeng.commonsdk.statistics.idtracking.C30942i;
import com.umeng.commonsdk.utils.C30964c;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.C30967b;
import com.umeng.commonsdk.vchannel.Sender;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umzid.ZIDManager;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30903c implements UMLogDataProtocol {

    /* renamed from: b */
    public static final String f119062b = "preInitInvokedFlag";

    /* renamed from: c */
    public static final String f119063c = "policyGrantInvokedFlag";

    /* renamed from: d */
    public static final String f119064d = "policyGrantResult";

    /* renamed from: f */
    private static int f119065f = 1;

    /* renamed from: e */
    private Context f119073e;

    /* renamed from: a */
    public static final String f119061a = C30761bd.m125244b().m125247b(C30761bd.f117878q);

    /* renamed from: g */
    private static Class<?> f119066g = null;

    /* renamed from: h */
    private static Method f119067h = null;

    /* renamed from: i */
    private static Method f119068i = null;

    /* renamed from: j */
    private static Method f119069j = null;

    /* renamed from: k */
    private static volatile String f119070k = "";

    /* renamed from: l */
    private static volatile String f119071l = "";

    /* renamed from: m */
    private static boolean f119072m = false;

    /* renamed from: b */
    public static String m125993b() {
        Method method;
        if (!TextUtils.isEmpty(f119071l)) {
            return f119071l;
        }
        Class<?> cls = f119066g;
        if (cls == null || (method = f119067h) == null || f119069j == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, null);
            if (objInvoke == null) {
                return "";
            }
            String str = (String) f119069j.invoke(objInvoke, null);
            try {
                f119071l = str;
                return str;
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: c */
    private static void m125995c() {
        try {
            f119066g = ZIDManager.class;
            Method declaredMethod = ZIDManager.class.getDeclaredMethod("getInstance", null);
            if (declaredMethod != null) {
                f119067h = declaredMethod;
            }
            Method declaredMethod2 = f119066g.getDeclaredMethod("getZID", Context.class);
            if (declaredMethod2 != null) {
                f119068i = declaredMethod2;
            }
            Method declaredMethod3 = f119066g.getDeclaredMethod("getSDKVersion", null);
            if (declaredMethod3 != null) {
                f119069j = declaredMethod3;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private void m125997d() {
        C30779bv c30779bvM125369a = C30779bv.m125369a(this.f119073e);
        C30780bw c30780bwM125374a = c30779bvM125369a.m125374a(C30781bx.f118111c);
        if (c30780bwM125374a != null) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = c30780bwM125374a.f118103a;
                String str2 = c30780bwM125374a.f118104b;
                JSONObject jSONObjectM126130a = new C30927b().m126130a(this.f119073e.getApplicationContext(), new JSONObject(c30780bwM125374a.f118105c), new JSONObject(c30780bwM125374a.f118106d), c30780bwM125374a.f118107e, str2, c30780bwM125374a.f118108f);
                if (jSONObjectM126130a == null || !jSONObjectM126130a.has("exception")) {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。");
                } else {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                }
                c30779bvM125369a.m125376a(C30781bx.f118111c, str);
                c30779bvM125369a.m125378b();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    private void m125999e() {
        if (f119072m) {
            if (FieldManager.allow(C30965d.f119407G)) {
                return;
            }
            f119072m = false;
        } else if (FieldManager.allow(C30965d.f119407G)) {
            f119072m = true;
            m125991a(this.f119073e, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.4
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                    if (TextUtils.isEmpty(str)) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = C30903c.this.f119073e.getSharedPreferences(C30942i.f119248a, 0);
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString(C30942i.f119249b, str);
                            editorEdit.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    UMWorkDispatch.sendEvent(C30903c.this.f119073e, C30901a.f119054w, C30902b.m125986a(C30903c.this.f119073e).m125987a(), null);
                }
            });
        }
    }

    /* renamed from: f */
    private void m126001f() {
        if (FieldManager.allow(C30965d.f119407G)) {
            f119072m = true;
            UMConfigureImpl.registerInterruptFlag();
            UMConfigureImpl.init(this.f119073e);
            f119065f++;
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
            UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.umeng.commonsdk.internal.c.5
                @Override // com.umeng.commonsdk.utils.onMessageSendListener
                public void onMessageSend() {
                    if (C30903c.this.f119073e != null) {
                        UMWorkDispatch.sendEvent(C30903c.this.f119073e, C30901a.f119055x, C30902b.m125986a(C30903c.this.f119073e).m125987a(), null);
                    }
                    UMConfigureImpl.removeMessageSendListener(this);
                }
            });
            m125992a(this.f119073e, true);
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j11) {
        return null;
    }

    /* renamed from: g */
    private void m126003g() {
        if (f119065f <= 0) {
            m126004h();
            m126000e(this.f119073e);
        }
    }

    /* renamed from: h */
    private void m126004h() {
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.f119073e)) {
            m126002f(this.f119073e);
            UMInnerManager.sendInnerPackage(this.f119073e);
            if (!FieldManager.allow(C30965d.f119447at) && SdkVersion.SDK_TYPE == 0 && UMUtils.isMainProgress(this.f119073e)) {
                Context context = this.f119073e;
                UMWorkDispatch.sendEvent(context, 32805, C30902b.m125986a(context).m125987a(), null, 5000L);
            }
            Context context2 = this.f119073e;
            UMWorkDispatch.sendEvent(context2, C30847q.a.f118650z, CoreProtocol.getInstance(context2), null);
            Context context3 = this.f119073e;
            UMWorkDispatch.sendEvent(context3, 32785, C30902b.m125986a(context3).m125987a(), null);
        }
    }

    /* renamed from: a */
    public String m126005a() {
        Method method;
        if (!TextUtils.isEmpty(f119070k)) {
            return f119070k;
        }
        Class<?> cls = f119066g;
        if (cls == null || (method = f119067h) == null || f119068i == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, null);
            if (objInvoke == null) {
                return "";
            }
            String str = (String) f119068i.invoke(objInvoke, this.f119073e);
            try {
                f119070k = str;
                return str;
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02d3  */
    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void workEvent(Object obj, int i11) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SharedPreferences.Editor editorEdit;
        boolean z11 = true;
        boolean z12 = false;
        ULog.m126181i("walle", "[internal] workEvent");
        if (C30964c.m126499a()) {
            if (32802 == i11) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 静默模式：进入心跳处理逻辑!");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jM126501b = C30964c.m126501b(this.f119073e);
                boolean zM126504e = C30964c.m126504e(this.f119073e);
                if (C30964c.m126500a(jM126501b, jCurrentTimeMillis, C30964c.m126497a(this.f119073e))) {
                    if (UMFrUtils.hasEnvelopeFile(this.f119073e, UMLogDataProtocol.UMBusinessType.U_Silent)) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 静默心跳信封文件已存在，尝试发送之!");
                    } else {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建静默心跳信封.");
                        m125994b(this.f119073e);
                    }
                    UMEnvelopeBuild.registerNetReceiver(this.f119073e);
                }
                if (zM126504e) {
                    return;
                }
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> send REBUILD_DB msg in silent mode.");
                Context context = this.f119073e;
                UMWorkDispatch.sendEvent(context, C30847q.a.f118640p, CoreProtocol.getInstance(context), null, C23470c.f86893b);
            }
            return;
        }
        try {
            switch (i11) {
                case 32769:
                    ULog.m126181i("walle", "[internal] workEvent send envelope");
                    UMInternalManagerAgent.class.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(UMInternalManagerAgent.class, this.f119073e);
                    break;
                case C30901a.f119039h /* 32771 */:
                    if (obj != null && (obj instanceof C30909b)) {
                        JSONObject jSONObject = new JSONObject();
                        C30909b c30909b = (C30909b) obj;
                        try {
                            jSONObject.put("le", c30909b.f119084a);
                            jSONObject.put("vol", c30909b.f119085b);
                            jSONObject.put(C39258a.f142641e, c30909b.f119086c);
                            jSONObject.put("st", c30909b.f119087d);
                            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, c30909b.f119088e);
                            jSONObject.put("ts", c30909b.f119089f);
                        } catch (Throwable unused) {
                        }
                        String string = jSONObject.toString();
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "battery info: " + string);
                        UMInternalUtilsAgent.class.getMethod("saveBattery", Context.class, String.class).invoke(UMInternalUtilsAgent.class, this.f119073e, string);
                        break;
                    }
                    break;
                case C30901a.f119043l /* 32775 */:
                    InfoPreferenceAgent.class.getMethod("saveUA", Context.class, String.class).invoke(InfoPreferenceAgent.class, this.f119073e, (String) obj);
                    break;
                case C30901a.f119045n /* 32777 */:
                    ULog.m126181i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(C30777bt.f117970aT, C30901a.f119036e);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(C30777bt.f117951aA, new JSONObject());
                    JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.f119073e, jSONObject2, jSONObject3);
                    if (jSONObjectBuildEnvelopeWithExtHeader != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                        ULog.m126181i("walle", "[internal] workEvent send envelope back, result is ok");
                        break;
                    }
                    break;
                case C30901a.f119046o /* 32779 */:
                    Sender.handleEvent(this.f119073e, (C30967b) obj);
                    break;
                case C30901a.f119047p /* 32781 */:
                    if (!UMFrUtils.hasEnvelopeFile(this.f119073e, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                        m125990a(this.f119073e);
                        break;
                    } else {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                        break;
                    }
                case C30901a.f119050s /* 32784 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    m126001f();
                    f119065f--;
                    m126003g();
                    UMUtils.saveSDKComponent();
                    break;
                case 32785:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (!C30779bv.m125369a(this.f119073e).m125380c()) {
                        m125997d();
                        if (!UMWorkDispatch.eventHasExist(32785)) {
                            Context context2 = this.f119073e;
                            UMWorkDispatch.sendEvent(context2, 32785, C30902b.m125986a(context2).m125987a(), null);
                            break;
                        }
                    } else {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                        break;
                    }
                    break;
                case 32786:
                    UMCrashManager.buildEnvelope(this.f119073e, obj);
                    break;
                case 32787:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    String strM126099a = C30925d.m126099a(this.f119073e, false);
                    String strM126099a2 = C30925d.m126099a(this.f119073e, true);
                    if (!TextUtils.isEmpty(strM126099a)) {
                        File file = new File(strM126099a);
                        if (file.exists() && file.isDirectory()) {
                            z12 = true;
                        }
                    }
                    if (!TextUtils.isEmpty(strM126099a2)) {
                        File file2 = new File(strM126099a2);
                        if (!file2.exists() || !file2.isDirectory()) {
                            z11 = z12;
                        }
                    }
                    if (!z11) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
                        break;
                    } else if (!C30923b.m126075a()) {
                        new C30923b(this.f119073e);
                        C30923b.m126076b();
                        break;
                    } else {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。");
                        break;
                    }
                    break;
                case C30901a.f119054w /* 32788 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    C30927b.m126125a();
                    m125999e();
                    if (FieldManager.allow(C30965d.f119405E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context3 = this.f119073e;
                        UMWorkDispatch.sendEventEx(context3, C30847q.a.f118622E, CoreProtocol.getInstance(context3), null, 5000L);
                    }
                    if (FieldManager.allow(C30965d.f119406F)) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
                        C30844n.m125683a(this.f119073e).m125703b(this.f119073e);
                        break;
                    }
                    break;
                case C30901a.f119055x /* 32790 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    f119065f--;
                    m126003g();
                    break;
                case C30901a.f119056y /* 32791 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    UMInnerManager.sendInnerPackage(this.f119073e);
                    if (!FieldManager.allow(C30965d.f119447at) && SdkVersion.SDK_TYPE == 0 && UMUtils.isMainProgress(this.f119073e)) {
                        Context context4 = this.f119073e;
                        UMWorkDispatch.sendEvent(context4, 32805, C30902b.m125986a(context4).m125987a(), null, 5000L);
                    }
                    m126000e(this.f119073e);
                    UMUtils.saveSDKComponent();
                    break;
                case C30901a.f119057z /* 32792 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 保存隐私授权结果.");
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        SharedPreferences sharedPreferences = this.f119073e.getApplicationContext().getSharedPreferences(f119061a, 0);
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().putInt("policyGrantResult", iIntValue).commit();
                            break;
                        }
                    }
                    break;
                case C30901a.f119020A /* 32793 */:
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 保存preInit执行结果及授权API是否调用结果.");
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        if (jSONObject4.has(C30901a.f119029J)) {
                            int i12 = jSONObject4.getInt(C30901a.f119029J);
                            int i13 = jSONObject4.getInt(C30901a.f119030K);
                            int i14 = jSONObject4.getInt("policyGrantResult");
                            SharedPreferences sharedPreferences2 = this.f119073e.getApplicationContext().getSharedPreferences(f119061a, 0);
                            if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null) {
                                editorEdit.putInt(f119062b, i12);
                                editorEdit.putInt(f119063c, i13);
                                editorEdit.putInt("policyGrantResult", i14);
                                editorEdit.commit();
                            }
                            File file3 = new File(this.f119073e.getFilesDir().getAbsolutePath() + File.separator + C30781bx.f118121m);
                            if (!file3.exists()) {
                                file3.createNewFile();
                                break;
                            }
                        }
                    }
                    break;
                case 32800:
                    File file4 = new File(this.f119073e.getFilesDir().getAbsolutePath() + File.separator + C30781bx.f118121m);
                    if (file4.exists()) {
                        file4.delete();
                        break;
                    }
                    break;
                case 32801:
                    SelfChecker.doCheck(this.f119073e);
                    break;
                case 32803:
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.f119073e.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> ConnectivityManager is null!");
                        C30900a.m125968a(false);
                        C30923b.m126074a(false);
                        break;
                    } else {
                        try {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo == null) {
                                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> NetworkInfo is null!");
                                C30900a.m125968a(false);
                                C30923b.m126074a(false);
                            } else if (activeNetworkInfo.isAvailable()) {
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> network state changed: Available");
                                C30900a.m125968a(true);
                                C30923b.m126074a(true);
                            } else {
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> network state changed: unAvailable");
                                C30900a.m125968a(false);
                                C30923b.m126074a(false);
                            }
                            break;
                        } catch (Throwable unused2) {
                            C30900a.m125968a(false);
                            C30923b.m126074a(false);
                            return;
                        }
                    }
                case 32804:
                    m125998d(this.f119073e);
                    break;
                case 32805:
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "recv CLOUD_CONFIG_TRIGGER msg.");
                    CcgAgent.registerConfigListener(new ConfigListener() { // from class: com.umeng.commonsdk.internal.c.6
                        @Override // com.umeng.ccg.ConfigListener
                        public void onConfigReady(JSONObject jSONObject5) {
                            if (jSONObject5 == null) {
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "onConfigReady: empty config!");
                                return;
                            }
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "onConfigReady:" + jSONObject5.toString());
                            C30871c.m125854a(C30903c.this.f119073e, 201, C30872d.m125860a(), jSONObject5);
                        }
                    });
                    SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(this.f119073e);
                    if (sharedPreferencesM125189a != null) {
                        long j11 = sharedPreferencesM125189a.getLong(C30751au.f117796a, 0L);
                        if (j11 < Long.MAX_VALUE) {
                            j11++;
                        }
                        sharedPreferencesM125189a.edit().putLong(C30751au.f117796a, j11).commit();
                    }
                    CcgAgent.init(this.f119073e);
                    break;
            }
        } catch (Throwable unused3) {
        }
    }

    static {
        m125995c();
    }

    public C30903c(Context context) {
        if (context != null) {
            this.f119073e = context.getApplicationContext();
        }
    }

    /* renamed from: b */
    private void m125994b(Context context) {
        try {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "umid", "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C30927b.m126121a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(C30927b.m126121a("umid"), strImprintProperty);
            JSONObject jSONObjectBuildSilentEnvelopeWithExtHeader = UMEnvelopeBuild.buildSilentEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.SILENT_HEART_BEAT);
            if (jSONObjectBuildSilentEnvelopeWithExtHeader == null || !jSONObjectBuildSilentEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文 成功!!!");
            } else {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m125990a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C30927b.m126121a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(C30927b.m126121a("app_version"), UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(C30927b.m126121a("os"), "Android");
            JSONObject jSONObjectBuildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (jSONObjectBuildZeroEnvelopeWithExtHeader == null || !jSONObjectBuildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            } else {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private void m126000e(Context context) {
        Object objInvoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> clsM125989a = m125989a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = clsM125989a.getDeclaredMethod("getInstance", null);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(clsM125989a, null)) == null || (declaredMethod = clsM125989a.getDeclaredMethod("init", Context.class, String.class, m125989a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(objInvoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private static void m125996c(final Context context) {
        if (FieldManager.allow(C30965d.f119407G)) {
            m125991a(context, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.3
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences(C30942i.f119248a, 0);
                        if (sharedPreferences == null || sharedPreferences.getString(C30942i.f119249b, "").equalsIgnoreCase(str)) {
                            return;
                        }
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(C30942i.f119249b, str);
                        editorEdit.commit();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* renamed from: f */
    private static void m126002f(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + C30781bx.f118120l);
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m125992a(final Context context, final boolean z11) {
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(C30942i.f119248a, 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM125250a = C30763bf.m125250a(context);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(strM125250a) && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(C30942i.f119250c, (jCurrentTimeMillis2 - jCurrentTimeMillis) + "");
                        editorEdit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        editorEdit2.putString(C30942i.f119249b, strM125250a);
                        editorEdit2.commit();
                    }
                    if (DeviceConfig.isHonorDevice() && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                        editorEdit3.putString(C30936c.f119225b, strM125250a);
                        editorEdit3.commit();
                    }
                    if (z11) {
                        UMConfigureImpl.removeInterruptFlag();
                    }
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    /* renamed from: d */
    private void m125998d(Context context) {
        long jLongValue;
        long jLongValue2;
        if (context == null) {
            return;
        }
        String str = AnalyticsConfig.RTD_SP_FILE;
        String strM125901a = C30874b.m125901a(context, str, "debugkey");
        if (TextUtils.isEmpty(strM125901a)) {
            return;
        }
        String strM125901a2 = C30874b.m125901a(context, str, AnalyticsConfig.RTD_START_TIME);
        String strM125901a3 = C30874b.m125901a(context, str, "period");
        if (TextUtils.isEmpty(strM125901a2)) {
            jLongValue = 0;
        } else {
            try {
                jLongValue = Long.valueOf(strM125901a2).longValue();
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(strM125901a3)) {
            jLongValue2 = 0;
        } else {
            try {
                jLongValue2 = Long.valueOf(strM125901a3).longValue();
            } catch (Throwable unused2) {
            }
        }
        if (jLongValue == 0 || jLongValue2 == 0) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
            C30874b.m125902a(context, AnalyticsConfig.RTD_SP_FILE);
            return;
        }
        if (System.currentTimeMillis() - jLongValue > jLongValue2 * 60000) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值已经超时，清除缓存数据。");
            C30874b.m125902a(context, AnalyticsConfig.RTD_SP_FILE);
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                AnalyticsConfig.turnOffRealTimeDebug();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("debugkey", strM125901a);
        if (AnalyticsConfig.isRealTimeDebugMode()) {
            return;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值在有效期内，切换到埋点验证模式。");
        AnalyticsConfig.turnOnRealTimeDebug(map);
    }

    /* renamed from: a */
    private static void m125991a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                String strM125250a = C30763bf.m125250a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(strM125250a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    /* renamed from: a */
    private static Class<?> m125989a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }
}
