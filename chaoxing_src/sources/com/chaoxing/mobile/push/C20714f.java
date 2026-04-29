package com.chaoxing.mobile.push;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C13476g;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.push.HmsMessaging;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMPushConfigs;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.EMSilentModeParam;
import com.hyphenate.chat.EMSilentModeResult;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import p514df.C32561l0;
import p638hy.C33716a;
import p638hy.C33722g;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20714f extends C10880b {

    /* renamed from: d */
    public static final String f76054d = "CxPushManager";

    /* renamed from: e */
    public static C20714f f76055e = null;

    /* renamed from: f */
    public static final String f76056f = "SP_KEY_PUSH_DATA_OLD_TO_NEW_7_";

    /* renamed from: g */
    public static final String f76057g = "SP_KEY_IM_SHAKE_";

    /* renamed from: h */
    public static final String f76058h = "SP_KEY_IM_PUSH_NAME_";

    /* renamed from: b */
    public boolean f76059b;

    /* renamed from: c */
    public boolean f76060c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$a */
    public class a implements EMValueCallBack<EMSilentModeResult> {

        /* renamed from: a */
        public final /* synthetic */ boolean f76061a;

        /* renamed from: b */
        public final /* synthetic */ EMPushConfigs f76062b;

        public a(final boolean val$syncToOldService, final EMPushConfigs val$pushConfigs) {
            this.f76061a = val$syncToOldService;
            this.f76062b = val$pushConfigs;
        }

        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMSilentModeResult emSilentModeResult) {
            int i11;
            EMPushConfigs eMPushConfigs;
            EMPushManager.EMPushRemindType remindType = emSilentModeResult.getRemindType();
            EMPushManager.EMPushRemindType eMPushRemindType = EMPushManager.EMPushRemindType.ALL;
            boolean z11 = false;
            if (remindType == eMPushRemindType) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            C16961r.f60296a = i11;
            C16961r.m65663f(C6759c.m24570a(), C16961r.f60303h + AccountManager.m97946E().m97969F().getUid(), C16961r.f60296a);
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "getSilentModeForAll " + emSilentModeResult.getRemindType());
            if (this.f76061a && (eMPushConfigs = this.f76062b) != null) {
                boolean zIsNoDisturbOn = eMPushConfigs.isNoDisturbOn();
                if (emSilentModeResult.getRemindType() != eMPushRemindType) {
                    z11 = true;
                }
                C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "getSilentModeForAll " + zIsNoDisturbOn + " = " + z11);
                if (zIsNoDisturbOn != z11) {
                    C20714f.m81885m(!z11);
                }
            }
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int i11, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, i11 + " = updateOfflinePushStatus onError = " + s11);
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$list;
        final /* synthetic */ boolean val$noPush;

        public b(final List val$list, final boolean val$noPush) {
            this.val$list = val$list;
            this.val$noPush = val$noPush;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().pushManager().updatePushServiceForGroup(this.val$list, this.val$noPush);
                C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, this.val$noPush + " = updatePushServiceForGroup..." + this.val$list);
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22908e(C20714f.f76054d, "updatePushServiceForGroup...", e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$c */
    public class c implements HonorPushCallback<Void> {
        public c() {
        }

        @Override // com.hihonor.push.sdk.HonorPushCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void unused) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "unRegisterHonorPush = " + unused);
        }

        @Override // com.hihonor.push.sdk.HonorPushCallback
        public void onFailure(int i11, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "unRegisterHonorPush onFailure = " + i11 + " s");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$d */
    public class d implements ICallBackResultService {
        public d() {
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onError(int errorCode, String message, String packageName, String miniProgramPkg) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, errorCode + " = HeytapPushManager e = " + message);
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onRegister(int responseCode, String registerID, String packageName, String miniPackageName) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, responseCode + " HeytapPushManager onRegister = " + registerID);
            if (responseCode == 0) {
                C20714f.this.m81910k(C13476g.f46377s, registerID);
            } else {
                EMPushHelper.getInstance().onErrorResponse(EMPushType.OPPOPUSH, responseCode);
            }
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onUnRegister(int responseCode, String packageName, String miniProgramPkg) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "HeytapPushManager onUnRegister = " + responseCode);
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onGetNotificationStatus(int i11, int i12) {
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onGetPushStatus(int i11, int i12) {
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onSetPushTime(int i11, String s11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$e */
    public class e implements IPushActionListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.push.f$e$a */
        public class a implements IPushQueryActionListener {
            public a() {
            }

            @Override // com.vivo.push.listener.IPushRequestListener
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(String regId) throws PackageManager.NameNotFoundException {
                C20714f.this.m81911l(regId);
            }

            @Override // com.vivo.push.listener.IPushRequestListener
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onFail(Integer integer) {
            }
        }

        public e() {
        }

        @Override // com.vivo.push.IPushActionListener
        public void onStateChanged(int state) {
            if (state == 0) {
                PushClient.getInstance(C20714f.this.f36805a).getRegId(new a());
            } else {
                EMPushHelper.getInstance().onErrorResponse(EMPushType.VIVOPUSH, state);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$f */
    public class f implements HonorPushCallback<String> {
        public f() {
        }

        @Override // com.hihonor.push.sdk.HonorPushCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String s11) {
            C20714f.this.m81910k(C13476g.f46370l, s11);
        }

        @Override // com.hihonor.push.sdk.HonorPushCallback
        public void onFailure(int i11, String s11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$g */
    public class g implements EMCallBack {
        public g() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, code + " = bindDeviceToken e = " + error);
        }

        @Override // com.hyphenate.EMCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33716a.m136556a(this, i11, str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "bindDeviceToken onSuccess");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$h */
    public class h implements EMValueCallBack<EMSilentModeResult> {

        /* renamed from: a */
        public final /* synthetic */ String f76069a;

        public h(final String val$conversationId) {
            this.f76069a = val$conversationId;
        }

        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMSilentModeResult result) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, this.f76069a + " = setSilentModeForConversation = " + result.getRemindType());
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int i11, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, this.f76069a + " = setSilentModeForConversation err = " + i11 + " = " + s11);
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$i */
    public class i implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f76070a;

        /* renamed from: b */
        public final /* synthetic */ boolean f76071b;

        public i(final String val$currentUser, final boolean val$ifHasNewDataResetOld) {
            this.f76070a = val$currentUser;
            this.f76071b = val$ifHasNewDataResetOld;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, i11 + " = syncSilentMode error = " + s11);
        }

        @Override // com.hyphenate.EMCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33716a.m136556a(this, i11, str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "syncSilentModeFromServer...");
            C20714f c20714f = C20714f.this;
            c20714f.f76060c = true;
            C22775j0.m91370i(c20714f.f36805a, C20714f.f76056f + this.f76070a, Boolean.TRUE);
            if (this.f76071b) {
                C20714f.this.m81913q();
            } else {
                EventBus.getDefault().post(new C32561l0());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.f$k */
    public class k implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f76073a;

        public k(final boolean val$isReceiveMsg) {
            this.f76073a = val$isReceiveMsg;
        }

        /* renamed from: a */
        public Boolean m81926a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z11 = false;
            try {
                if (this.f76073a) {
                    EMClient.getInstance().pushManager().enableOfflinePush();
                } else {
                    EMClient.getInstance().pushManager().disableOfflinePush(0, 24);
                }
                C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "enableOrDisableOfflinePush..." + this.f76073a);
                z11 = true;
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22903b(C20714f.f76054d, "enableOrDisableOfflinePush...e=", e11);
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM81926a = m81926a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM81926a;
        }
    }

    /* renamed from: r */
    public static boolean m81888r(EMConversation conversation) {
        return (conversation == null || conversation.getType() != EMConversation.EMConversationType.GroupChat || conversation.pushRemindType() == EMPushManager.EMPushRemindType.ALL) ? false : true;
    }

    /* renamed from: C */
    public void m81894C() {
        this.f76060c = false;
        this.f76059b = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.f$j */
    public class j implements EMValueCallBack<EMSilentModeResult> {
        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMSilentModeResult value) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "setSilentModeForAll onSuccess = " + value.getRemindType());
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int error, String errorMsg) {
            C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "setSilentModeForAll onError = " + error + " = " + errorMsg);
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }
    }

    /* renamed from: G */
    public static void m81869G(EMPushConfigs pushConfigs) {
        if (pushConfigs != null) {
            try {
                boolean zIsNoDisturbOn = pushConfigs.isNoDisturbOn();
                EMPushManager.DisplayStyle displayStyle = pushConfigs.getDisplayStyle();
                C16961r.f60297b = displayStyle == EMPushManager.DisplayStyle.SimpleBanner ? 0 : 1;
                String currentUser = EMClient.getInstance().getCurrentUser();
                C16961r.m65663f(C6759c.m24570a(), C16961r.f60301f + currentUser, C16961r.f60297b);
                C6335d.m22919d().m23008u().mo22909i(f76054d, "savePushStatus = " + zIsNoDisturbOn + " = " + displayStyle);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f76054d, "savePushStatus e = ", e11);
            }
        }
    }

    /* renamed from: J */
    public static void m81871J(boolean all, boolean syncToOldService) {
        m81870I(all ? EMPushManager.EMPushRemindType.ALL : EMPushManager.EMPushRemindType.MENTION_ONLY, null, syncToOldService);
    }

    /* renamed from: K */
    public static void m81872K(String conversationId, boolean silent, boolean syncToOldService) {
        EMClient.getInstance().pushManager().setSilentModeForConversation(conversationId, EMConversation.EMConversationType.GroupChat, new EMSilentModeParam(EMSilentModeParam.EMSilentModeParamType.REMIND_TYPE).setRemindType(silent ? EMPushManager.EMPushRemindType.MENTION_ONLY : EMPushManager.EMPushRemindType.ALL), new h(conversationId));
        if (syncToOldService) {
            m81873V(conversationId, silent);
        }
    }

    /* renamed from: V */
    public static void m81873V(String id2, boolean noPush) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(id2);
        m81874W(arrayList, noPush);
    }

    /* renamed from: W */
    public static void m81874W(List<String> list, boolean noPush) {
        if (list == null || list.isEmpty()) {
            return;
        }
        new Thread(new b(list, noPush)).start();
    }

    /* renamed from: b */
    public static /* synthetic */ Void m81876b() {
        try {
            if (EMClient.getInstance().pushManager().getPushConfigsFromServer().isNoDisturbOn()) {
                EMClient.getInstance().pushManager().enableOfflinePush();
            }
            C6335d.m22919d().m23008u().mo22909i(f76054d, "openOldPush = ");
            return null;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f76054d, "openOldPush = " + e11);
            return null;
        }
    }

    /* renamed from: j */
    public static void m81884j(final List<String> ids, final boolean noPush) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.push.e
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C20714f.m81878d(ids, noPush);
            }
        }).execute();
    }

    /* renamed from: n */
    public static C20714f m81886n() {
        if (f76055e == null) {
            synchronized (C20714f.class) {
                try {
                    if (f76055e == null) {
                        f76055e = new C20714f(C6759c.m24570a());
                    }
                } finally {
                }
            }
        }
        return f76055e;
    }

    /* renamed from: s */
    public static boolean m81889s(EMMessage emMessage) {
        if (emMessage == null || emMessage.getChatType() != EMMessage.ChatType.GroupChat) {
            return false;
        }
        return m81890t(emMessage.conversationId());
    }

    /* renamed from: B */
    public final void m81893B() throws PackageManager.NameNotFoundException {
        if (PushClient.getInstance(this.f36805a).isSupport()) {
            C6335d.m22919d().m23008u().mo22909i(f76054d, "registerVivoPush..");
            try {
                PushClient.getInstance(this.f36805a).initialize(new PushConfig.Builder().agreePrivacyStatement(PrivacyPolicyHelper.m31548e(this.f36805a)).build());
                PushClient.getInstance(this.f36805a).turnOnPush(new e());
            } catch (VivoPushException e11) {
                C6335d.m22919d().m23008u().mo22907e(f76054d, "Vivo init failed: " + e11.getCode() + " " + e11.getMessage());
            }
        }
    }

    /* renamed from: D */
    public void m81895D(String currentUser) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91372k(this.f36805a, f76056f + currentUser);
    }

    /* renamed from: F */
    public final void m81897F(EMPushConfigs pushConfigs) throws IllegalArgumentException {
        if (pushConfigs == null) {
            return;
        }
        m81896E(pushConfigs.getDisplayNickname());
        m81909X();
    }

    /* renamed from: N */
    public final void m81901N() {
        try {
            HmsInstanceId.getInstance(this.f36805a).deleteToken(C13476g.f46371m, HmsMessaging.DEFAULT_TOKEN_SCOPE);
            C6335d.m22919d().m23008u().mo22909i(f76054d, "token deleted successfully");
        } catch (Throwable unused) {
            C6335d.m22919d().m23008u().mo22909i(f76054d, "token deleted error");
        }
    }

    /* renamed from: O */
    public final void m81902O() throws PackageManager.NameNotFoundException {
        if (HeytapPushManager.isSupportPush(this.f36805a)) {
            m81910k(C13476g.f46377s, "");
            return;
        }
        if (PushClient.getInstance(this.f36805a).isSupport()) {
            m81911l("");
            return;
        }
        if (MzSystemUtils.isBrandMeizu(this.f36805a)) {
            m81910k(C13476g.f46374p, "");
        } else if (!HonorPushClient.getInstance().checkSupportHonorPush(this.f36805a)) {
            m81910k(C13476g.f46371m, "");
        } else {
            m81910k(C13476g.f46370l, "");
            m81910k(C13476g.f46371m, "");
        }
    }

    /* renamed from: P */
    public final void m81903P() {
        PushManager.unRegister(this.f36805a, C13476g.f46374p, C13476g.f46375q);
        C6335d.m22919d().m23008u().mo22909i(f76054d, "unRegisterMeizuPush");
    }

    /* renamed from: S */
    public final void m81906S() {
        PushClient.getInstance(this.f36805a).turnOffPush(new IPushActionListener() { // from class: com.chaoxing.mobile.push.d
            @Override // com.vivo.push.IPushActionListener
            public final void onStateChanged(int i11) {
                C6335d.m22919d().m23008u().mo22909i(C20714f.f76054d, "unRegisterVivoPush onStateChanged = " + i11);
            }
        });
    }

    /* renamed from: T */
    public final void m81907T() {
        MiPushClient.unregisterPush(this.f36805a);
        C6335d.m22919d().m23008u().mo22909i(f76054d, "unRegisterXiaoMiPush");
    }

    /* renamed from: l */
    public final void m81911l(String regId) throws PackageManager.NameNotFoundException {
        String str;
        ApplicationInfo applicationInfo;
        String string = "";
        try {
            applicationInfo = this.f36805a.getPackageManager().getApplicationInfo(this.f36805a.getPackageName(), 128);
            str = applicationInfo.metaData.getInt("com.vivo.push.app_id") + "";
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            str = "";
        }
        try {
            string = applicationInfo.metaData.getString("com.vivo.push.api_key");
        } catch (PackageManager.NameNotFoundException e12) {
            e = e12;
            C6335d.m22919d().m23008u().mo22907e(f76054d, "NameNotFoundException: " + e.getMessage());
            m81910k(str + "#" + string, regId);
        }
        m81910k(str + "#" + string, regId);
    }

    /* renamed from: q */
    public final void m81913q() {
        try {
            Map<String, EMConversation> allConversations = EMClient.getInstance().chatManager().getAllConversations();
            if (allConversations != null && !allConversations.isEmpty()) {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (EMConversation eMConversation : new ArrayList(allConversations.values())) {
                    if (eMConversation != null) {
                        if (m81888r(eMConversation)) {
                            map.put(eMConversation.conversationId(), eMConversation);
                        } else {
                            map2.put(eMConversation.conversationId(), eMConversation);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(map.keySet());
                ArrayList arrayList2 = new ArrayList();
                List<String> noPushGroups = EMClient.getInstance().pushManager().getNoPushGroups();
                C6335d.m22919d().m23008u().mo22909i(f76054d, "ifHasNewDataResetOld..start noPushNew = " + map.keySet() + " old = " + noPushGroups);
                if (noPushGroups != null && !noPushGroups.isEmpty()) {
                    for (int size = noPushGroups.size() - 1; size >= 0; size--) {
                        String str = noPushGroups.get(size);
                        if (str != null) {
                            if (((EMConversation) map.get(str)) != null) {
                                arrayList.remove(str);
                            }
                            if (((EMConversation) map2.get(str)) != null) {
                                arrayList2.add(str);
                            }
                        }
                    }
                }
                C6335d.m22919d().m23008u().mo22909i(f76054d, "ifHasNewDataResetOld..end needNoPushToOld = " + arrayList + "； needOpenPushToOld = " + arrayList2);
                m81874W(arrayList, true);
                m81874W(arrayList2, false);
                EventBus.getDefault().post(new C32561l0());
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f76054d, "ifHasNewDataResetOld = ", e11);
        }
    }

    /* renamed from: y */
    public final void m81917y() {
        if (MzSystemUtils.isBrandMeizu(this.f36805a)) {
            String pushId = PushManager.getPushId(this.f36805a);
            C6335d.m22919d().m23008u().mo22909i(f76054d, "registerMeizuPush..pushId = " + pushId);
            if (TextUtils.isEmpty(pushId)) {
                PushManager.register(this.f36805a, C13476g.f46374p, C13476g.f46375q);
            } else {
                m81910k(C13476g.f46374p, pushId);
            }
        }
    }

    /* renamed from: z */
    public final void m81918z() {
        if (HeytapPushManager.isSupportPush(this.f36805a)) {
            C6335d.m22919d().m23008u().mo22909i(f76054d, "registerOppoPush..");
            HeytapPushManager.register(this.f36805a, C13476g.f46377s, C13476g.f46378t, new d());
        }
    }

    public C20714f(Context mContext) {
        super(mContext);
        this.f76060c = false;
    }

    /* renamed from: I */
    public static void m81870I(EMPushManager.EMPushRemindType type, EMValueCallBack<EMSilentModeResult> callBack, boolean syncToOldService) {
        boolean z11;
        C6335d.m22919d().m23008u().mo22909i(f76054d, "setSilentModeForAll = " + type);
        EMSilentModeParam remindType = new EMSilentModeParam(EMSilentModeParam.EMSilentModeParamType.REMIND_TYPE).setRemindType(type);
        if (callBack == null) {
            callBack = new j();
        }
        EMClient.getInstance().pushManager().setSilentModeForAll(remindType, callBack);
        if (syncToOldService) {
            if (type == EMPushManager.EMPushRemindType.ALL) {
                z11 = true;
            } else {
                z11 = false;
            }
            m81885m(z11);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m81875a(C20714f c20714f) {
        c20714f.getClass();
        try {
            if (HeytapPushManager.isSupportPush(c20714f.f36805a)) {
                c20714f.m81904Q();
            } else if (PushClient.getInstance(c20714f.f36805a).isSupport()) {
                c20714f.m81906S();
            } else if (MzSystemUtils.isBrandMeizu(c20714f.f36805a)) {
                c20714f.m81903P();
            } else if (HonorPushClient.getInstance().checkSupportHonorPush(c20714f.f36805a)) {
                c20714f.m81900M();
            } else {
                c20714f.m81907T();
                c20714f.m81901N();
            }
            return null;
        } catch (Throwable th2) {
            C6335d.m22919d().m23008u().mo22908e(f76054d, "unRegisterPushToEM failed.", th2);
            return null;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ Object m81878d(List list, boolean z11) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m81872K((String) it.next(), z11, false);
        }
        m81874W(list, z11);
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Void m81879e(C20714f c20714f, boolean z11) {
        c20714f.getClass();
        try {
            String currentUser = EMClient.getInstance().getCurrentUser();
            if (!((Boolean) C22775j0.m91366e(c20714f.f36805a, f76056f + currentUser, Boolean.FALSE)).booleanValue()) {
                EMPushConfigs pushConfigsFromServer = EMClient.getInstance().pushManager().getPushConfigsFromServer();
                c20714f.m81899L(currentUser, false);
                m81871J(!pushConfigsFromServer.isNoDisturbOn(), false);
                m81869G(pushConfigsFromServer);
                c20714f.m81897F(pushConfigsFromServer);
            } else if (!z11) {
                EMPushConfigs pushConfigsFromServer2 = EMClient.getInstance().pushManager().getPushConfigsFromServer();
                c20714f.m81899L(currentUser, true);
                m81887p(pushConfigsFromServer2, true);
                m81869G(pushConfigsFromServer2);
                c20714f.m81897F(pushConfigsFromServer2);
            }
            return null;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f76054d, "updateOfflinePushStatus = " + e11);
            return null;
        }
    }

    /* renamed from: m */
    public static void m81885m(boolean isReceiveMsg) {
        C40496a.m164887c().mo31222a(new k(isReceiveMsg)).execute();
    }

    /* renamed from: p */
    public static void m81887p(EMPushConfigs pushConfigs, boolean syncToOldService) {
        C6335d.m22919d().m23008u().mo22909i(f76054d, "getSilentModeForAll...");
        EMClient.getInstance().pushManager().getSilentModeForAll(new a(syncToOldService, pushConfigs));
    }

    /* renamed from: t */
    public static boolean m81890t(String conversationId) {
        return m81888r(EMClient.getInstance().chatManager().getConversation(conversationId, EMConversation.EMConversationType.GroupChat, false));
    }

    /* renamed from: v */
    public static void m81891v() {
        if (EMClient.getInstance().isSdkInited() && EMClient.getInstance().isLoggedIn()) {
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.push.b
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C20714f.m81876b();
                }
            }).execute();
        }
    }

    /* renamed from: A */
    public void m81892A() throws PackageManager.NameNotFoundException {
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        C6335d.m22919d().m23008u().mo22909i(f76054d, "pushType = " + pushType);
        if (pushType != null && pushType != EMPushType.NORMAL) {
            return;
        }
        if (HeytapPushManager.isSupportPush(this.f36805a)) {
            m81918z();
            return;
        }
        if (PushClient.getInstance(this.f36805a).isSupport()) {
            m81893B();
            return;
        }
        if (MzSystemUtils.isBrandMeizu(this.f36805a)) {
            m81917y();
            return;
        }
        if (HonorPushClient.getInstance().checkSupportHonorPush(this.f36805a)) {
            m81915w();
            return;
        }
        if (TextUtils.isEmpty(MiPushClient.getRegId(this.f36805a))) {
            MiPushClient.registerPush(this.f36805a, C13476g.f46372n, C13476g.f46373o);
        }
        C20715g.m81927b().m81928a(this.f36805a);
        C6335d.m22919d().m23008u().mo22909i(f76054d, "registerPush = " + Build.BRAND + " " + Build.MODEL);
    }

    /* renamed from: E */
    public final void m81896E(String name) {
        C6335d.m22919d().m23008u().mo22909i(f76054d, "saveIMPushName..." + name);
        String currentUser = EMClient.getInstance().getCurrentUser();
        C22775j0.m91371j(this.f36805a, f76058h + currentUser, name);
    }

    /* renamed from: H */
    public void m81898H(boolean shake) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (EMClient.getInstance().isSdkInited() && EMClient.getInstance().isLoggedIn()) {
            String currentUser = EMClient.getInstance().getCurrentUser();
            C22775j0.m91370i(this.f36805a, f76057g + currentUser, Boolean.valueOf(shake));
            C16961r.f60299d = shake;
        }
    }

    /* renamed from: L */
    public void m81899L(String currentUser, boolean ifHasNewDataResetOld) {
        if (EMClient.getInstance().isSdkInited() && EMClient.getInstance().isLoggedIn() && !this.f76060c) {
            EMClient.getInstance().pushManager().syncSilentModeConversationsFromServer(new i(currentUser, ifHasNewDataResetOld));
        }
    }

    /* renamed from: M */
    public final void m81900M() {
        HonorPushClient.getInstance().deletePushToken(new c());
    }

    /* renamed from: Q */
    public final void m81904Q() {
        HeytapPushManager.unRegister();
        C6335d.m22919d().m23008u().mo22909i(f76054d, "unRegisterOppoPush successfully");
    }

    /* renamed from: R */
    public void m81905R() throws PackageManager.NameNotFoundException {
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.push.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C20714f.m81875a(this.f76051a);
            }
        }).execute();
        m81902O();
    }

    /* renamed from: U */
    public void m81908U(final boolean autoLogin) {
        if (EMClient.getInstance().isSdkInited() && EMClient.getInstance().isLoggedIn() && !this.f76059b) {
            C6335d.m22919d().m23008u().mo22909i(f76054d, "updateOfflinePushStatus...");
            this.f76059b = true;
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.push.a
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C20714f.m81879e(this.f76049a, autoLogin);
                }
            }).execute();
        }
    }

    /* renamed from: X */
    public void m81909X() throws IllegalArgumentException {
        String currentUser = EMClient.getInstance().getCurrentUser();
        String name = AccountManager.m97946E().m97969F().getName();
        String strM91367f = C22775j0.m91367f(this.f36805a, f76058h + currentUser, "");
        if (C8717g0.m33281h1() && !TextUtils.isEmpty(name) && !TextUtils.equals(name, strM91367f)) {
            C6335d.m22919d().m23008u().mo22909i(f76054d, strM91367f + " = uploadIMPushName.= " + name);
            try {
                EMClient.getInstance().pushManager().updatePushNickname(name);
                m81896E(name);
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22908e(f76054d, "uploadIMPushName.", e11);
            }
        }
    }

    /* renamed from: k */
    public void m81910k(String appid, String token) {
        if (EMClient.getInstance().isSdkInited()) {
            C6335d.m22919d().m23008u().mo22909i(f76054d, "bindDeviceTokenToEM appid = " + appid + " token " + token);
            if (!TextUtils.isEmpty(appid)) {
                EMClient.getInstance().pushManager().bindDeviceToken(appid, token, new g());
            }
        }
    }

    /* renamed from: o */
    public boolean m81912o() {
        if (EMClient.getInstance().isSdkInited() && EMClient.getInstance().isLoggedIn()) {
            String currentUser = EMClient.getInstance().getCurrentUser();
            return ((Boolean) C22775j0.m91366e(this.f36805a, f76057g + currentUser, Boolean.TRUE)).booleanValue();
        }
        return true;
    }

    /* renamed from: u */
    public final void m81914u(String currentUser) throws InterruptedException {
        try {
            List<String> noPushGroups = EMClient.getInstance().pushManager().getNoPushGroups();
            if (noPushGroups != null && !noPushGroups.isEmpty()) {
                for (String str : noPushGroups) {
                    EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str, EMConversation.EMConversationType.GroupChat, false);
                    if (conversation != null && conversation.pushRemindType() != EMPushManager.EMPushRemindType.MENTION_ONLY) {
                        m81872K(str, true, false);
                    }
                }
                try {
                    Thread.sleep(1000L);
                } catch (Exception unused) {
                }
            }
            C22775j0.m91370i(this.f36805a, f76056f + currentUser, Boolean.TRUE);
            EventBus.getDefault().post(new C32561l0());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f76054d, "er = ", e11);
        }
    }

    /* renamed from: w */
    public void m81915w() {
        if (!HonorPushClient.getInstance().checkSupportHonorPush(this.f36805a)) {
            return;
        }
        try {
            HonorPushClient.getInstance().init(this.f36805a, false);
            HonorPushClient.getInstance().getPushToken(new f());
        } catch (Throwable th2) {
            C6335d.m22919d().m23008u().mo22908e(f76054d, "registerHonorPush", th2);
        }
    }

    /* renamed from: x */
    public void m81916x(String token) {
        boolean zCheckSupportHonorPush = HonorPushClient.getInstance().checkSupportHonorPush(this.f36805a);
        C6335d.m22919d().m23008u().mo22909i(f76054d, "registerHuaweiIfNoHonor support = " + zCheckSupportHonorPush);
        if (zCheckSupportHonorPush) {
            m81915w();
        } else {
            m81910k(C13476g.f46371m, token);
        }
    }
}
