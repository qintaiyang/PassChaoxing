package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.manager.C31821a;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.mipush.sdk.MiTinyDataClient;
import com.xiaomi.push.AbstractC32099l;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31882an;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C31946cx;
import com.xiaomi.push.C31956dg;
import com.xiaomi.push.C31957dh;
import com.xiaomi.push.C31966dq;
import com.xiaomi.push.C31967dr;
import com.xiaomi.push.C31968ds;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32056gz;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32063hf;
import com.xiaomi.push.C32067hj;
import com.xiaomi.push.C32069hl;
import com.xiaomi.push.C32071hn;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32100m;
import com.xiaomi.push.C32103p;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.EnumC31980ed;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.EnumC32050gt;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32156aj;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class MiPushClient {
    public static final String COMMAND_REGISTER = "register";
    public static final String COMMAND_SET_ACCEPT_TIME = "accept-time";
    public static final String COMMAND_SET_ACCOUNT = "set-account";
    public static final String COMMAND_SET_ALIAS = "set-alias";
    public static final String COMMAND_SUBSCRIBE_TOPIC = "subscribe-topic";
    public static final String COMMAND_UNREGISTER = "unregister";
    public static final String COMMAND_UNSET_ACCOUNT = "unset-account";
    public static final String COMMAND_UNSET_ALIAS = "unset-alias";
    public static final String COMMAND_UNSUBSCRIBE_TOPIC = "unsubscibe-topic";
    public static final String PREF_EXTRA = "mipush_extra";
    private static Context sContext;
    private static long sCurMsgId = System.currentTimeMillis();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CodeResult {
        private long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        public void setResultCode(long j11) {
            this.resultCode = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ICallbackResult<R> {
        void onResult(R r11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public static abstract class MiPushClientCallback {
        private String category;

        public void onReceiveMessage(MiPushMessage miPushMessage) {
        }

        public String getCategory() {
            return this.category;
        }

        public void onReceiveMessage(String str, String str2, String str3, boolean z11) {
        }

        public void setCategory(String str) {
            this.category = str;
        }

        public void onInitializeResult(long j11, String str, String str2) {
        }

        public void onSubscribeResult(long j11, String str, String str2) {
        }

        public void onUnsubscribeResult(long j11, String str, String str2) {
        }

        public void onCommandResult(String str, long j11, String str2, List<String> list) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TokenResult {
        private String token = null;
        private long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        public String getToken() {
            return this.token;
        }

        public void setResultCode(long j11) {
            this.resultCode = j11;
        }

        public void setToken(String str) {
            this.token = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface UPSRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface UPSTurnCallBack extends ICallbackResult<CodeResult> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface UPSUnRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    public static void clearNotification(Context context, int i11) {
        C31863u.m128507a(context).m128531a(i11);
    }

    @Deprecated
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback) {
        initialize(context, str, str2, miPushClientCallback, null, null);
    }

    public static void pausePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 0, 0, str);
    }

    public static void registerPush(Context context, String str, String str2) {
        registerPush(context, str, str2, new PushConfiguration());
    }

    @Deprecated
    public static void reportMessageClicked(Context context, String str) {
        reportMessageClicked(context, str, null, null);
    }

    public static void setCommand(Context context, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        EnumC31980ed enumC31980ed = EnumC31980ed.COMMAND_SET_ALIAS;
        if (enumC31980ed.f122505a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - aliasSetTime(context, str2)) < 86400000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.m128343a(context, str3, str, 0L, null, arrayList);
                return;
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(enumC31980ed.f122505a, arrayList, 0L, null, str3, null));
                return;
            }
        }
        if (EnumC31980ed.COMMAND_UNSET_ALIAS.f122505a.equalsIgnoreCase(str) && aliasSetTime(context, str2) < 0) {
            AbstractC31818b.m128227a("Don't cancel alias for " + C31897bb.m128761a(arrayList.toString(), 3) + " is unseted");
            return;
        }
        EnumC31980ed enumC31980ed2 = EnumC31980ed.COMMAND_SET_ACCOUNT;
        if (enumC31980ed2.f122505a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - accountSetTime(context, str2)) < 3600000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.m128343a(context, str3, str, 0L, null, arrayList);
                return;
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(enumC31980ed2.f122505a, arrayList, 0L, null, str3, null));
                return;
            }
        }
        if (!EnumC31980ed.COMMAND_UNSET_ACCOUNT.f122505a.equalsIgnoreCase(str) || accountSetTime(context, str2) >= 0) {
            setCommand(context, str, (ArrayList<String>) arrayList, str3);
            return;
        }
        AbstractC31818b.m128227a("Don't cancel account for " + C31897bb.m128761a(arrayList.toString(), 3) + " is unseted");
    }

    public static long accountSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("account_" + str, -1L);
    }

    public static synchronized void addAcceptTime(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString(Constants.EXTRA_KEY_ACCEPT_TIME, str + "," + str2);
        C32103p.m130592a(editorEdit);
    }

    public static synchronized void addAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("account_" + str, System.currentTimeMillis()).commit();
    }

    public static synchronized void addAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("alias_" + str, System.currentTimeMillis()).commit();
    }

    private static void addPullNotificationTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_pull_notification", System.currentTimeMillis());
        C32103p.m130592a(editorEdit);
    }

    private static void addRegRequestTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_reg_request", System.currentTimeMillis());
        C32103p.m130592a(editorEdit);
    }

    public static synchronized void addTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("topic_" + str, System.currentTimeMillis()).commit();
    }

    public static long aliasSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("alias_" + str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void awakePushServiceByPackageInfo(Context context, PackageInfo packageInfo) {
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.exported && serviceInfo.enabled && "com.xiaomi.mipush.sdk.PushMessageHandler".equals(serviceInfo.name) && !context.getPackageName().equals(serviceInfo.packageName)) {
                    try {
                        Thread.sleep(((long) ((Math.random() * 2.0d) + 1.0d)) * 1000);
                        Intent intent = new Intent();
                        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                        intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                        intent.putExtra("waker_pkgname", context.getPackageName());
                        PushMessageHandler.m128337a(context, intent);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        }
    }

    private static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException("param " + str + " is not nullable");
    }

    public static void clearExtras(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    private static void clearExtrasForInitialize(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            editorEdit.remove("alias_" + it.next());
        }
        Iterator<String> it2 = getAllUserAccount(context).iterator();
        while (it2.hasNext()) {
            editorEdit.remove("account_" + it2.next());
        }
        Iterator<String> it3 = getAllTopic(context).iterator();
        while (it3.hasNext()) {
            editorEdit.remove("topic_" + it3.next());
        }
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        editorEdit.commit();
    }

    public static void clearNotification(Context context, String str, String str2) {
        C31863u.m128507a(context).m128548a(str, str2);
    }

    public static String getAcceptTime(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString(Constants.EXTRA_KEY_ACCEPT_TIME, "00:00-23:59");
    }

    public static List<String> getAllAlias(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllTopic(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllUserAccount(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    public static boolean getOpenFCMPush(Context context) {
        checkNotNull(context, C30836f.f118331X);
        return C31847e.m128398a(context).m128407b(EnumC31846d.ASSEMBLE_PUSH_FCM);
    }

    public static boolean getOpenHmsPush(Context context) {
        checkNotNull(context, C30836f.f118331X);
        return C31847e.m128398a(context).m128407b(EnumC31846d.ASSEMBLE_PUSH_HUAWEI);
    }

    public static boolean getOpenOPPOPush(Context context) {
        checkNotNull(context, C30836f.f118331X);
        return C31847e.m128398a(context).m128407b(EnumC31846d.ASSEMBLE_PUSH_COS);
    }

    private static void initEventPerfLogic(final Context context) {
        C31968ds.m129408a(new C31968ds.a() { // from class: com.xiaomi.mipush.sdk.MiPushClient.5
            @Override // com.xiaomi.push.C31968ds.a
            public void uploader(Context context2, C32040gj c32040gj) {
                MiTinyDataClient.upload(context2, c32040gj);
            }
        });
        Config configM129396a = C31968ds.m129396a(context);
        C31821a.m128246a(context).m128267a(BuildConfig.VERSION_NAME);
        ClientReportClient.init(context, configM129396a, new C31966dq(context), new C31967dr(context));
        C31843a.m128354a(context);
        C31853k.m128454a(context, configM129396a);
        C32154ah.m130805a(context).m130814a(new C32154ah.a(100, "perf event job update") { // from class: com.xiaomi.mipush.sdk.MiPushClient.6
            @Override // com.xiaomi.push.service.C32154ah.a
            public void onCallback() {
                C31968ds.m129404a(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback, String str3, ICallbackResult iCallbackResult) {
        try {
            AbstractC31818b.m128224a(context.getApplicationContext());
            AbstractC31818b.m128243e("sdk_version = 5_9_9-C");
            C31882an.m128636a(context).m128638a();
            C31946cx.m129124a(context);
            if (miPushClientCallback != null) {
                PushMessageHandler.m128345a(miPushClientCallback);
            }
            if (iCallbackResult != null) {
                PushMessageHandler.m128344a(iCallbackResult);
            }
            if (C32106r.m130601a(sContext)) {
                C31855m.m128456a(sContext);
            }
            boolean z11 = C31844b.m128356a(sContext).m128358a() != Constants.m128301a();
            if (!z11 && !shouldSendRegRequest(sContext)) {
                C31863u.m128507a(sContext).m128530a();
                AbstractC31818b.m128227a("Could not send  register message within 5s repeatly .");
                return;
            }
            if (z11 || !C31844b.m128356a(sContext).m128368a(str, str2) || C31844b.m128356a(sContext).m128382f()) {
                String strM128759a = C31897bb.m128759a(6);
                C31844b.m128356a(sContext).m128361a();
                C31844b.m128356a(sContext).m128362a(Constants.m128301a());
                C31844b.m128356a(sContext).m128365a(str, str2, strM128759a);
                MiTinyDataClient.C31837a.m128316a().m128325b(MiTinyDataClient.PENDING_REASON_APPID);
                clearExtras(sContext);
                clearNotification(context);
                C32063hf c32063hf = new C32063hf();
                c32063hf.m130223a(C32156aj.m130825b());
                c32063hf.m130230b(str);
                c32063hf.m130242e(str2);
                c32063hf.m130239d(sContext.getPackageName());
                c32063hf.m130245f(strM128759a);
                Context context2 = sContext;
                c32063hf.m130235c(C32030g.m129812a(context2, context2.getPackageName()));
                Context context3 = sContext;
                c32063hf.m130229b(C32030g.m129806a(context3, context3.getPackageName()));
                c32063hf.m130251h(BuildConfig.VERSION_NAME);
                c32063hf.m130221a(BuildConfig.VERSION_CODE);
                c32063hf.m130222a(EnumC32050gt.Init);
                if (!TextUtils.isEmpty(str3)) {
                    c32063hf.m130248g(str3);
                }
                if (!C32097j.m130572d()) {
                    String strM130531d = C32084i.m130531d(sContext);
                    if (!TextUtils.isEmpty(strM130531d)) {
                        c32063hf.m130254i(C31897bb.m128760a(strM130531d) + "," + C32084i.m130533f(sContext));
                    }
                }
                int iM130511a = C32084i.m130511a();
                if (iM130511a >= 0) {
                    c32063hf.m130234c(iM130511a);
                }
                C31863u.m128507a(sContext).m128537a(c32063hf, z11);
                sContext.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
            } else {
                if (1 == PushMessageHelper.getPushMode(sContext)) {
                    checkNotNull(miPushClientCallback, "callback");
                    miPushClientCallback.onInitializeResult(0L, null, C31844b.m128356a(sContext).m128375c());
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(C31844b.m128356a(sContext).m128375c());
                    PushMessageHelper.sendCommandMessageBroadcast(sContext, PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_REGISTER.f122505a, arrayList, 0L, null, null, null));
                }
                C31863u.m128507a(sContext).m128530a();
                if (C31844b.m128356a(sContext).m128367a()) {
                    C32062he c32062he = new C32062he();
                    c32062he.m130195b(C31844b.m128356a(sContext).m128360a());
                    c32062he.m130199c(EnumC32046gp.ClientInfoUpdate.f123192a);
                    c32062he.m130182a(C32156aj.m130823a());
                    HashMap map = new HashMap();
                    c32062he.f123457a = map;
                    Context context4 = sContext;
                    map.put("app_version", C32030g.m129812a(context4, context4.getPackageName()));
                    Map<String, String> map2 = c32062he.f123457a;
                    Context context5 = sContext;
                    map2.put("app_version_code", Integer.toString(C32030g.m129806a(context5, context5.getPackageName())));
                    c32062he.f123457a.put("push_sdk_vn", BuildConfig.VERSION_NAME);
                    c32062he.f123457a.put("push_sdk_vc", Integer.toString(BuildConfig.VERSION_CODE));
                    String strM128379e = C31844b.m128356a(sContext).m128379e();
                    if (!TextUtils.isEmpty(strM128379e)) {
                        c32062he.f123457a.put("deviceid", strM128379e);
                    }
                    C31863u.m128507a(sContext).m128541a((C31863u) c32062he, EnumC32036gf.Notification, false, (C32049gs) null);
                    C31863u.m128507a(sContext).m128534a(sContext);
                }
                if (!AbstractC32099l.m130579a(sContext, "update_devId", false)) {
                    updateImeiOrOaid();
                    AbstractC32099l.m130577a(sContext, "update_devId", true);
                }
                if (shouldUseMIUIPush(sContext) && shouldPullNotification(sContext)) {
                    C32062he c32062he2 = new C32062he();
                    c32062he2.m130195b(C31844b.m128356a(sContext).m128360a());
                    c32062he2.m130199c(EnumC32046gp.PullOfflineMessage.f123192a);
                    c32062he2.m130182a(C32156aj.m130823a());
                    c32062he2.m130185a(false);
                    C31863u.m128507a(sContext).m128542a((C31863u) c32062he2, EnumC32036gf.Notification, false, (C32049gs) null, false);
                    addPullNotificationTime(sContext);
                }
            }
            addRegRequestTime(sContext);
            scheduleOcVersionCheckJob();
            scheduleDataCollectionJobs(sContext);
            initEventPerfLogic(sContext);
            C31865w.m128561a(sContext);
            if (!sContext.getPackageName().equals("com.xiaomi.xmsf")) {
                if (Logger.getUserLogger() != null) {
                    Logger.setLogger(sContext, Logger.getUserLogger());
                }
                AbstractC31818b.m128220a(2);
            }
            operateSyncAction(context);
        } catch (Throwable th2) {
            AbstractC31818b.m128231a(th2);
        }
    }

    private static void operateSyncAction(Context context) {
        if ("syncing".equals(C31858p.m128467a(sContext).m128469a(EnumC31864v.DISABLE_PUSH))) {
            disablePush(sContext);
        }
        if ("syncing".equals(C31858p.m128467a(sContext).m128469a(EnumC31864v.ENABLE_PUSH))) {
            enablePush(sContext);
        }
        C31858p c31858pM128467a = C31858p.m128467a(sContext);
        EnumC31864v enumC31864v = EnumC31864v.UPLOAD_HUAWEI_TOKEN;
        if ("syncing".equals(c31858pM128467a.m128469a(enumC31864v))) {
            C31863u.m128507a(sContext).m128547a((String) null, enumC31864v, EnumC31846d.ASSEMBLE_PUSH_HUAWEI, "init");
        }
        if ("syncing".equals(C31858p.m128467a(sContext).m128469a(EnumC31864v.UPLOAD_FCM_TOKEN))) {
            syncAssembleFCMPushToken(sContext);
        }
        C31858p c31858pM128467a2 = C31858p.m128467a(sContext);
        EnumC31864v enumC31864v2 = EnumC31864v.UPLOAD_COS_TOKEN;
        if ("syncing".equals(c31858pM128467a2.m128469a(enumC31864v2))) {
            C31863u.m128507a(sContext).m128547a((String) null, enumC31864v2, EnumC31846d.ASSEMBLE_PUSH_COS, "init");
        }
        C31858p c31858pM128467a3 = C31858p.m128467a(sContext);
        EnumC31864v enumC31864v3 = EnumC31864v.UPLOAD_FTOS_TOKEN;
        if ("syncing".equals(c31858pM128467a3.m128469a(enumC31864v3))) {
            C31863u.m128507a(context).m128547a((String) null, enumC31864v3, EnumC31846d.ASSEMBLE_PUSH_FTOS, "init");
        }
    }

    public static void reInitialize(Context context, EnumC32050gt enumC32050gt) {
        AbstractC31818b.m128243e("re-register reason: " + enumC32050gt);
        String strM128759a = C31897bb.m128759a(6);
        String strM128360a = C31844b.m128356a(context).m128360a();
        String strM128370b = C31844b.m128356a(context).m128370b();
        C31844b.m128356a(context).m128361a();
        clearExtrasForInitialize(context);
        clearNotification(context);
        C31844b.m128356a(context).m128362a(Constants.m128301a());
        C31844b.m128356a(context).m128365a(strM128360a, strM128370b, strM128759a);
        C32063hf c32063hf = new C32063hf();
        c32063hf.m130223a(C32156aj.m130825b());
        c32063hf.m130230b(strM128360a);
        c32063hf.m130242e(strM128370b);
        c32063hf.m130245f(strM128759a);
        c32063hf.m130239d(context.getPackageName());
        c32063hf.m130235c(C32030g.m129812a(context, context.getPackageName()));
        c32063hf.m130229b(C32030g.m129806a(context, context.getPackageName()));
        c32063hf.m130251h(BuildConfig.VERSION_NAME);
        c32063hf.m130221a(BuildConfig.VERSION_CODE);
        c32063hf.m130222a(enumC32050gt);
        int iM130511a = C32084i.m130511a();
        if (iM130511a >= 0) {
            c32063hf.m130234c(iM130511a);
        }
        C31863u.m128507a(context).m128537a(c32063hf, false);
    }

    private static void registerNetworkReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            C32100m.m130580a(context.getApplicationContext(), new NetworkStatusReceiver(null), intentFilter, 2);
        } catch (Throwable th2) {
            AbstractC31818b.m128227a("dynamic register network status receiver failed:" + th2);
        }
        C31889au.m128669a(sContext);
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        registerPush(context, str, str2, new PushConfiguration(), str3, null);
    }

    public static void registerToken(Context context, String str, String str2, String str3, UPSRegisterCallBack uPSRegisterCallBack) {
        registerPush(context, str, str2, new PushConfiguration(), null, uPSRegisterCallBack);
    }

    public static synchronized void removeAcceptTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        C32103p.m130592a(editorEdit);
    }

    public static synchronized void removeAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("account_" + str).commit();
    }

    public static synchronized void removeAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("alias_" + str).commit();
    }

    public static synchronized void removeAllAccounts(Context context) {
        Iterator<String> it = getAllUserAccount(context).iterator();
        while (it.hasNext()) {
            removeAccount(context, it.next());
        }
    }

    public static synchronized void removeAllAliases(Context context) {
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            removeAlias(context, it.next());
        }
    }

    public static synchronized void removeAllTopics(Context context) {
        Iterator<String> it = getAllTopic(context).iterator();
        while (it.hasNext()) {
            removeTopic(context, it.next());
        }
    }

    public static synchronized void removeTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("topic_" + str).commit();
    }

    public static void reportIgnoreRegMessageClicked(Context context, String str, C32049gs c32049gs, String str2, String str3) {
        C32062he c32062he = new C32062he();
        if (TextUtils.isEmpty(str3)) {
            AbstractC31818b.m128241d("do not report clicked message");
            return;
        }
        c32062he.m130195b(str3);
        c32062he.m130199c("bar:click");
        c32062he.m130182a(str);
        c32062he.m130185a(false);
        C31863u.m128507a(context).m128544a(c32062he, EnumC32036gf.Notification, false, true, c32049gs, true, str2, str3);
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        C32049gs c32049gs = new C32049gs();
        c32049gs.m129975a(miPushMessage.getMessageId());
        c32049gs.m129986b(miPushMessage.getTopic());
        c32049gs.m129998d(miPushMessage.getDescription());
        c32049gs.m129994c(miPushMessage.getTitle());
        c32049gs.m129993c(miPushMessage.getNotifyId());
        c32049gs.m129974a(miPushMessage.getNotifyType());
        c32049gs.m129985b(miPushMessage.getPassThrough());
        c32049gs.m129976a(miPushMessage.getExtra());
        reportMessageClicked(context, miPushMessage.getMessageId(), c32049gs, null);
    }

    public static void resumePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 23, 59, str);
    }

    private static void scheduleDataCollectionJobs(Context context) {
        if (C32154ah.m130805a(sContext).m130817a(EnumC32041gk.DataCollectionSwitch.m129895a(), getDefaultSwitch())) {
            C31956dg.m129162a().m129164a(new C31851i(context));
            C31873ae.m128579a(sContext).m128585a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C31957dh.m129165a(MiPushClient.sContext);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 10);
        }
    }

    private static void scheduleOcVersionCheckJob() {
        C31873ae.m128579a(sContext).m128588a(new C31857o(sContext), C32154ah.m130805a(sContext).m130809a(EnumC32041gk.OcVersionCheckFrequency.m129895a(), 86400), 5);
    }

    public static void setAcceptTime(Context context, int i11, int i12, int i13, int i14, String str) {
        if (i11 < 0 || i11 >= 24 || i13 < 0 || i13 >= 24 || i12 < 0 || i12 >= 60 || i14 < 0 || i14 >= 60) {
            throw new IllegalArgumentException("the input parameter is not valid.");
        }
        long rawOffset = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / 1000) / 60;
        long j11 = ((((i11 * 60) + i12) + rawOffset) + 1440) % 1440;
        long j12 = ((((i13 * 60) + i14) + rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j11 / 60), Long.valueOf(j11 % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j12 / 60), Long.valueOf(j12 % 60)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i11), Integer.valueOf(i12)));
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i13), Integer.valueOf(i14)));
        if (!acceptTimeSet(context, (String) arrayList.get(0), (String) arrayList.get(1))) {
            setCommand(context, EnumC31980ed.COMMAND_SET_ACCEPT_TIME.f122505a, (ArrayList<String>) arrayList, str);
        } else if (1 == PushMessageHelper.getPushMode(context)) {
            PushMessageHandler.m128343a(context, str, EnumC31980ed.COMMAND_SET_ACCEPT_TIME.f122505a, 0L, null, arrayList2);
        } else {
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_SET_ACCEPT_TIME.f122505a, arrayList2, 0L, null, null, null));
        }
    }

    private static boolean shouldPullNotification(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > 300000;
    }

    private static boolean shouldSendRegRequest(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > 5000;
    }

    public static long topicSubscribedTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("topic_" + str, -1L);
    }

    public static void unsetAlias(Context context, String str, String str2) {
        setCommand(context, EnumC31980ed.COMMAND_UNSET_ALIAS.f122505a, str, str2);
    }

    public static void unsetUserAccount(Context context, String str, String str2) {
        setCommand(context, EnumC31980ed.COMMAND_UNSET_ACCOUNT.f122505a, str, str2);
    }

    private static void updateImeiOrOaid() {
        new Thread(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C32097j.m130572d() && (C32084i.m130528c(MiPushClient.sContext) != null || C31882an.m128636a(MiPushClient.sContext).mo128618a())) {
                    C32062he c32062he = new C32062he();
                    c32062he.m130195b(C31844b.m128356a(MiPushClient.sContext).m128360a());
                    c32062he.m130199c(EnumC32046gp.ClientInfoUpdate.f123192a);
                    c32062he.m130182a(C32156aj.m130823a());
                    c32062he.m130184a(new HashMap());
                    String strM130528c = C32084i.m130528c(MiPushClient.sContext);
                    String str = "";
                    if (!TextUtils.isEmpty(strM130528c)) {
                        str = "" + C31897bb.m128760a(strM130528c);
                    }
                    String strM130532e = C32084i.m130532e(MiPushClient.sContext);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM130532e)) {
                        str = str + "," + strM130532e;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        c32062he.m130188a().put(Constants.EXTRA_KEY_IMEI_MD5, str);
                    }
                    C31882an.m128636a(MiPushClient.sContext).m128639a(c32062he.m130188a());
                    int iM130511a = C32084i.m130511a();
                    if (iM130511a >= 0) {
                        c32062he.m130188a().put("space_id", Integer.toString(iM130511a));
                    }
                    C31863u.m128507a(MiPushClient.sContext).m128541a((C31863u) c32062he, EnumC32036gf.Notification, false, (C32049gs) null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    private static boolean acceptTimeSet(Context context, String str, String str2) {
        return TextUtils.equals(getAcceptTime(context), str + "," + str2);
    }

    public static void awakeApps(final Context context, final String[] strArr) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                PackageInfo packageInfo;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str) && (packageInfo = context.getPackageManager().getPackageInfo(str, 4)) != null) {
                            MiPushClient.awakePushServiceByPackageInfo(context, packageInfo);
                        }
                    }
                } catch (Throwable th2) {
                    AbstractC31818b.m128231a(th2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void clearLocalNotificationType(Context context) {
        C31863u.m128507a(context).m128559f();
    }

    public static void clearNotification(Context context) {
        C31863u.m128507a(context).m128531a(-1);
    }

    public static void disablePush(Context context) {
        C31863u.m128507a(context).m128549a(true);
    }

    public static void enablePush(Context context) {
        C31863u.m128507a(context).m128549a(false);
    }

    public static String getAppRegion(Context context) {
        if (C31844b.m128356a(context).m128376c()) {
            return C31844b.m128356a(context).m128381f();
        }
        return null;
    }

    private static boolean getDefaultSwitch() {
        return C32097j.m130568b();
    }

    public static boolean getOpenVIVOPush(Context context) {
        return C31847e.m128398a(context).m128407b(EnumC31846d.ASSEMBLE_PUSH_FTOS);
    }

    public static String getRegId(Context context) {
        if (C31844b.m128356a(context).m128376c()) {
            return C31844b.m128356a(context).m128375c();
        }
        return null;
    }

    @Deprecated
    public static void registerCrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    public static void registerPush(Context context, String str, String str2, PushConfiguration pushConfiguration) {
        registerPush(context, str, str2, pushConfiguration, null, null);
    }

    public static void removeWindow(Context context) {
        C31863u.m128507a(context).m128558e();
    }

    public static void reportAppRunInBackground(Context context, boolean z11) {
        EnumC32046gp enumC32046gp;
        if (!C31844b.m128356a(context).m128374b()) {
            return;
        }
        if (z11) {
            enumC32046gp = EnumC32046gp.APP_SLEEP;
        } else {
            enumC32046gp = EnumC32046gp.APP_WAKEUP;
        }
        C32062he c32062he = new C32062he();
        c32062he.m130195b(C31844b.m128356a(context).m128360a());
        c32062he.m130199c(enumC32046gp.f123192a);
        c32062he.m130203d(context.getPackageName());
        c32062he.m130182a(C32156aj.m130823a());
        c32062he.m130185a(false);
        C31863u.m128507a(context).m128542a((C31863u) c32062he, EnumC32036gf.Notification, false, (C32049gs) null, false);
    }

    public static void setAlias(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            setCommand(context, EnumC31980ed.COMMAND_SET_ALIAS.f122505a, str, str2);
        }
    }

    public static void setLocalNotificationType(Context context, int i11) {
        C31863u.m128507a(context).m128554b(i11);
    }

    public static void setUserAccount(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            setCommand(context, EnumC31980ed.COMMAND_SET_ACCOUNT.f122505a, str, str2);
        }
    }

    public static boolean shouldUseMIUIPush(Context context) {
        return C31863u.m128507a(context).m128551a();
    }

    public static void subscribe(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(C31844b.m128356a(context).m128360a()) && !TextUtils.isEmpty(str)) {
            if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(context, str)) > 86400000) {
                C32067hj c32067hj = new C32067hj();
                String strM130823a = C32156aj.m130823a();
                c32067hj.m130342a(strM130823a);
                c32067hj.m130346b(C31844b.m128356a(context).m128360a());
                c32067hj.m130348c(str);
                c32067hj.m130350d(context.getPackageName());
                c32067hj.m130352e(str2);
                AbstractC31818b.m128243e("cmd:" + EnumC31980ed.COMMAND_SUBSCRIBE_TOPIC + ", " + strM130823a);
                C31863u.m128507a(context).m128539a((C31863u) c32067hj, EnumC32036gf.Subscription, (C32049gs) null);
                return;
            }
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.m128342a(context, str2, 0L, null, str);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_SUBSCRIBE_TOPIC.f122505a, arrayList, 0L, null, null, null));
        }
    }

    public static void syncAssembleFCMPushToken(Context context) {
        C31863u.m128507a(context).m128547a((String) null, EnumC31864v.UPLOAD_FCM_TOKEN, EnumC31846d.ASSEMBLE_PUSH_FCM, "");
    }

    public static void turnOffPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        disablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void turnOnPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        enablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void unRegisterToken(Context context, UPSUnRegisterCallBack uPSUnRegisterCallBack) {
        unregisterPush(context);
        if (uPSUnRegisterCallBack != null) {
            TokenResult tokenResult = new TokenResult();
            tokenResult.setToken(null);
            tokenResult.getToken();
            tokenResult.setResultCode(0L);
            tokenResult.getResultCode();
            uPSUnRegisterCallBack.onResult(tokenResult);
        }
    }

    public static void unregisterPush(Context context) {
        C31848f.m128431c(context);
        C32154ah.m130805a(context).m130813a();
        if (!C31844b.m128356a(context).m128374b()) {
            return;
        }
        C32069hl c32069hl = new C32069hl();
        c32069hl.m130374a(C32156aj.m130823a());
        c32069hl.m130379b(C31844b.m128356a(context).m128360a());
        c32069hl.m130382c(C31844b.m128356a(context).m128375c());
        c32069hl.m130386e(C31844b.m128356a(context).m128370b());
        c32069hl.m130384d(context.getPackageName());
        C31863u.m128507a(context).m128538a(c32069hl);
        PushMessageHandler.m128334a();
        PushMessageHandler.m128347b();
        C31844b.m128356a(context).m128371b();
        clearLocalNotificationType(context);
        clearNotification(context);
        clearExtras(context);
    }

    public static void unsubscribe(Context context, String str, String str2) {
        if (!C31844b.m128356a(context).m128374b()) {
            return;
        }
        if (topicSubscribedTime(context, str) < 0) {
            AbstractC31818b.m128227a("Don't cancel subscribe for " + C31897bb.m128761a(str, 3) + " is unsubscribed");
            return;
        }
        C32071hn c32071hn = new C32071hn();
        String strM130823a = C32156aj.m130823a();
        c32071hn.m130412a(strM130823a);
        c32071hn.m130416b(C31844b.m128356a(context).m128360a());
        c32071hn.m130418c(str);
        c32071hn.m130420d(context.getPackageName());
        c32071hn.m130422e(str2);
        AbstractC31818b.m128243e("cmd:" + EnumC31980ed.COMMAND_UNSUBSCRIBE_TOPIC + ", " + strM130823a);
        C31863u.m128507a(context).m128539a((C31863u) c32071hn, EnumC32036gf.UnSubscription, (C32049gs) null);
    }

    private static void registerPush(Context context, final String str, final String str2, PushConfiguration pushConfiguration, final String str3, final ICallbackResult iCallbackResult) {
        checkNotNull(context, C30836f.f118331X);
        checkNotNull(str, C27108b.f102114u);
        checkNotNull(str2, "appToken");
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        if (applicationContext == null) {
            sContext = context;
        }
        Context context2 = sContext;
        C32106r.m130599a(context2);
        if (!NetworkStatusReceiver.m131119a()) {
            registerNetworkReceiver(sContext);
        }
        C31847e.m128398a(sContext).m128403a(pushConfiguration);
        C31873ae.m128579a(context2).m128584a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MiPushClient.initialize(MiPushClient.sContext, str, str2, null, str3, iCallbackResult);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void reportMessageClicked(Context context, String str, C32049gs c32049gs, String str2) {
        C32062he c32062he = new C32062he();
        if (TextUtils.isEmpty(str2)) {
            if (C31844b.m128356a(context).m128374b()) {
                c32062he.m130195b(C31844b.m128356a(context).m128360a());
            } else {
                AbstractC31818b.m128241d("do not report clicked message");
                return;
            }
        } else {
            c32062he.m130195b(str2);
        }
        c32062he.m130199c("bar:click");
        c32062he.m130182a(str);
        c32062he.m130185a(false);
        C31863u.m128507a(context).m128541a((C31863u) c32062he, EnumC32036gf.Notification, false, c32049gs);
    }

    public static void setCommand(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(C31844b.m128356a(context).m128360a())) {
            return;
        }
        C32056gz c32056gz = new C32056gz();
        String strM130823a = C32156aj.m130823a();
        c32056gz.m130099a(strM130823a);
        c32056gz.m130106b(C31844b.m128356a(context).m128360a());
        c32056gz.m130109c(str);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            c32056gz.m130102a(it.next());
        }
        c32056gz.m130114e(str2);
        c32056gz.m130112d(context.getPackageName());
        AbstractC31818b.m128243e("cmd:" + str + ", " + strM130823a);
        C31863u.m128507a(context).m128539a((C31863u) c32056gz, EnumC32036gf.Command, (C32049gs) null);
    }

    @Deprecated
    public static void syncAssembleCOSPushToken(Context context) {
    }

    @Deprecated
    public static void syncAssembleFTOSPushToken(Context context) {
    }

    @Deprecated
    public static void syncAssemblePushToken(Context context) {
    }
}
