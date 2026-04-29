package com.umeng.message.component;

import android.app.Application;
import android.content.Intent;
import android.text.TextUtils;
import android.util.LruCache;
import com.tencent.open.SocialConstants;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.message.UmengMessageService;
import com.umeng.message.api.UPushMessageHandler;
import com.umeng.message.api.UPushRegisterCallback;
import com.umeng.message.api.UPushSettingCallback;
import com.umeng.message.api.UPushThirdTokenCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31283w8;
import com.umeng.message.proguard.AbstractC31313z5;
import com.umeng.message.proguard.AbstractC31317z9;
import com.umeng.message.proguard.AbstractServiceC31016ao;
import com.umeng.message.proguard.C31287x1;
import com.umeng.message.proguard.C31312z4;
import com.umeng.message.proguard.RunnableC31041bc;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengMessageHandlerService extends AbstractServiceC31016ao {

    /* renamed from: a */
    public static final LruCache f119617a = new LruCache(3);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    @Override // com.umeng.message.proguard.AbstractServiceC31016ao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onHandleWork(Intent intent) {
        UPushMessageHandler messageHandler;
        Application applicationM126914a = AbstractC31313z5.m126914a();
        if (applicationM126914a == null) {
            UPLog.m126627i("MsgSvc", "context null!");
        }
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("um_command");
        UPLog.m126627i("MsgSvc", "action:", action, stringExtra);
        if (!TextUtils.equals("com.umeng.message.action", action) || stringExtra == null || stringExtra.isEmpty()) {
            return;
        }
        switch (stringExtra) {
            case "enable":
                try {
                    boolean booleanExtra = intent.getBooleanExtra("status", false);
                    UPushSettingCallback uPushSettingCallback = AbstractC31283w8.f120324a.f120331g;
                    UPLog.m126627i("MsgSvc", "push open status:" + booleanExtra);
                    if (!booleanExtra) {
                        if (uPushSettingCallback != null) {
                            uPushSettingCallback.onFailure(intent.getStringExtra("code"), intent.getStringExtra(SocialConstants.PARAM_APP_DESC));
                            break;
                        }
                    } else if (uPushSettingCallback != null) {
                        uPushSettingCallback.onSuccess();
                        break;
                    }
                } catch (Throwable th2) {
                    UPLog.m126625e("MsgSvc", th2);
                    return;
                }
                break;
            case "handle":
                try {
                    String stringExtra2 = intent.getStringExtra("body");
                    if (stringExtra2 != null) {
                        UMessage uMessage = new UMessage(new JSONObject(stringExtra2));
                        if ((!"notification".equals(uMessage.getDisplayType()) || !uMessage.hasResourceFromInternet() || !C31312z4.f120396b.m126913a(intent)) && (messageHandler = AbstractC31283w8.f120324a.getMessageHandler()) != null) {
                            messageHandler.handleMessage(applicationM126914a, uMessage);
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th3) {
                    UPLog.m126625e("MsgSvc", th3);
                    return;
                }
                break;
            case "register":
                try {
                    String stringExtra3 = intent.getStringExtra("registration_id");
                    boolean booleanExtra2 = intent.getBooleanExtra("status", false);
                    UPLog.m126627i("MsgSvc", "deviceToken:", stringExtra3, "status:", Boolean.valueOf(booleanExtra2));
                    UPushRegisterCallback uPushRegisterCallback = AbstractC31283w8.f120324a.f120329e;
                    if (!booleanExtra2) {
                        if (uPushRegisterCallback != null) {
                            uPushRegisterCallback.onFailure(intent.getStringExtra("code"), intent.getStringExtra(SocialConstants.PARAM_APP_DESC));
                            break;
                        }
                    } else {
                        AbstractC31173m8.m126779a(new RunnableC31041bc(applicationM126914a, stringExtra3, uPushRegisterCallback));
                        break;
                    }
                } catch (Throwable th4) {
                    UPLog.m126625e("MsgSvc", th4);
                    return;
                }
                break;
            case "send":
                try {
                    String stringExtra4 = intent.getStringExtra("send_message");
                    if (stringExtra4 != null) {
                        String stringExtra5 = intent.getStringExtra("um_px_path");
                        JSONObject jSONObject = new JSONObject(stringExtra4);
                        jSONObject.put("um_px_path", stringExtra5);
                        UMWorkDispatch.sendEvent(applicationM126914a, 16388, C31287x1.f120348a, jSONObject.toString());
                        break;
                    } else {
                        break;
                    }
                } catch (Throwable th5) {
                    UPLog.m126625e("MsgSvc", th5);
                    return;
                }
            case "third_token":
                try {
                    String stringExtra6 = intent.getStringExtra("third_token");
                    String stringExtra7 = intent.getStringExtra("type");
                    AtomicInteger atomicInteger = AbstractC31273v9.f120306a;
                    if (!TextUtils.isEmpty(stringExtra7)) {
                        stringExtra7.getClass();
                        switch (stringExtra7) {
                            case "NIOPUSH_TOKEN":
                                stringExtra7 = UPushThirdTokenCallback.TYPE_NIO;
                                break;
                            case "HW_TOKEN":
                                stringExtra7 = "huawei";
                                break;
                            case "MI_TOKEN":
                                stringExtra7 = "xiaomi";
                                break;
                            case "gcm":
                                stringExtra7 = UPushThirdTokenCallback.TYPE_FCM;
                                break;
                            case "HONOR_TOKEN":
                                stringExtra7 = "honor";
                                break;
                            case "OPPO_TOKEN":
                                stringExtra7 = "oppo";
                                break;
                            case "VIVO_TOKEN":
                                stringExtra7 = "vivo";
                                break;
                            case "MZ_TOKEN":
                                stringExtra7 = "meizu";
                                break;
                        }
                    } else {
                        stringExtra7 = "unknown";
                    }
                    if (!TextUtils.isEmpty(stringExtra7) && !TextUtils.isEmpty(stringExtra6)) {
                        LruCache lruCache = f119617a;
                        if (!TextUtils.equals((String) lruCache.get(stringExtra7), stringExtra6)) {
                            UPLog.m126627i("MsgSvc", "third push type:", stringExtra7, "token:", stringExtra6);
                            UPushThirdTokenCallback uPushThirdTokenCallback = AbstractC31283w8.f120324a.f120330f;
                            if (uPushThirdTokenCallback != null) {
                                uPushThirdTokenCallback.onToken(stringExtra7, stringExtra6);
                            }
                            lruCache.put(stringExtra7, stringExtra6);
                            Class clsM126917a = AbstractC31317z9.m126917a(applicationM126914a);
                            if (UmengMessageService.class.isAssignableFrom(clsM126917a)) {
                                Intent intent2 = new Intent("com.umeng.message.action");
                                intent2.putExtra("um_command", "third_token");
                                intent2.putExtra("third_token", stringExtra6);
                                intent2.putExtra("type", stringExtra7);
                                AbstractServiceC31016ao.enqueueWork(applicationM126914a, clsM126917a, intent2);
                                break;
                            }
                        } else {
                            UPLog.m126627i("MsgSvc", "third push callback skipped! already called.");
                            break;
                        }
                    } else {
                        UPLog.m126627i("MsgSvc", "third push skipped! type:", stringExtra7, "token:", stringExtra6);
                        break;
                    }
                } catch (Throwable th6) {
                    UPLog.m126625e("MsgSvc", th6);
                    return;
                }
                break;
            case "disable":
                try {
                    boolean booleanExtra3 = intent.getBooleanExtra("status", false);
                    UPushSettingCallback uPushSettingCallback2 = AbstractC31283w8.f120324a.f120331g;
                    UPLog.m126627i("MsgSvc", "push close status:" + booleanExtra3);
                    if (!booleanExtra3) {
                        if (uPushSettingCallback2 != null) {
                            uPushSettingCallback2.onFailure(intent.getStringExtra("code"), intent.getStringExtra(SocialConstants.PARAM_APP_DESC));
                            break;
                        }
                    } else if (uPushSettingCallback2 != null) {
                        uPushSettingCallback2.onSuccess();
                        break;
                    }
                } catch (Throwable th7) {
                    UPLog.m126625e("MsgSvc", th7);
                    return;
                }
                break;
        }
    }
}
