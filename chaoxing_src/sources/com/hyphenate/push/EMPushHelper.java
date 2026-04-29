package com.hyphenate.push;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.core.C28122a;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.push.common.C28163a;
import com.hyphenate.push.platform.AbstractC28164a;
import com.hyphenate.push.platform.fcm.C28165a;
import com.hyphenate.push.platform.hms.C28166a;
import com.hyphenate.push.platform.honor.C28167a;
import com.hyphenate.push.platform.meizu.C28168a;
import com.hyphenate.push.platform.normal.C28170a;
import com.hyphenate.push.platform.oppo.EMOppoPush;
import com.hyphenate.push.platform.p322mi.C28169a;
import com.hyphenate.push.platform.vivo.EMVivoPush;
import com.hyphenate.util.DeviceUuidFactory;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMPushHelper {

    /* renamed from: l */
    private static final String f105818l = "EMPushHelper";

    /* renamed from: m */
    private static final int f105819m = 3;

    /* renamed from: n */
    private static final int f105820n = 0;

    /* renamed from: o */
    private static final int f105821o = 1;

    /* renamed from: p */
    private static final int f105822p = 2;

    /* renamed from: a */
    private Context f105823a;

    /* renamed from: b */
    private EMPushConfig f105824b;

    /* renamed from: c */
    private AbstractC28164a f105825c;

    /* renamed from: d */
    private Handler f105826d;

    /* renamed from: e */
    private EMPushType f105827e;

    /* renamed from: f */
    private String f105828f;

    /* renamed from: g */
    private boolean f105829g;

    /* renamed from: h */
    private final Object f105830h;

    /* renamed from: i */
    private final Object f105831i;

    /* renamed from: j */
    private PushListener f105832j;

    /* renamed from: k */
    private boolean f105833k;

    public int randomDelay(int i11) {
        return i11 == 0 ? new Random().nextInt(5) + 1 : i11 == 1 ? new Random().nextInt(54) + 6 : new Random().nextInt(540) + 60;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.push.EMPushHelper$2 */
    public static /* synthetic */ class C281622 {

        /* renamed from: a */
        static final /* synthetic */ int[] f105835a;

        static {
            int[] iArr = new int[EMPushType.values().length];
            f105835a = iArr;
            try {
                iArr[EMPushType.FCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f105835a[EMPushType.MIPUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f105835a[EMPushType.OPPOPUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f105835a[EMPushType.VIVOPUSH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f105835a[EMPushType.MEIZUPUSH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f105835a[EMPushType.HMSPUSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f105835a[EMPushType.HONORPUSH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f105835a[EMPushType.NORMAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InstanceHolder {

        /* renamed from: a */
        static EMPushHelper f105836a = new EMPushHelper();

        private InstanceHolder() {
        }
    }

    private EMPushHelper() {
        this.f105830h = new Object();
        this.f105831i = new Object();
        this.f105833k = false;
        HandlerThread handlerThread = new HandlerThread("token-uploader");
        handlerThread.start();
        this.f105826d = new Handler(handlerThread.getLooper()) { // from class: com.hyphenate.push.EMPushHelper.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                if (i11 == 0) {
                    synchronized (EMPushHelper.this.f105830h) {
                        try {
                            String str = (String) message.obj;
                            EMPushHelper eMPushHelper = EMPushHelper.this;
                            if (eMPushHelper.m113189a(eMPushHelper.f105825c.m113199a(), str)) {
                                removeMessages(0);
                                EMPushHelper eMPushHelper2 = EMPushHelper.this;
                                eMPushHelper2.onBindTokenSuccess(eMPushHelper2.f105827e, str);
                                return;
                            } else if (!hasMessages(0)) {
                                EMPushHelper eMPushHelper3 = EMPushHelper.this;
                                eMPushHelper3.onErrorResponse(eMPushHelper3.f105827e, 1501L);
                                EMPushHelper.this.m113183a(EMPushType.NORMAL);
                            }
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                } else if (i11 != 1) {
                    if (i11 != 2) {
                        super.handleMessage(message);
                    } else {
                        Bundle data = message.getData();
                        if (data == null) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        String string = data.getString("type", "");
                        if (TextUtils.isEmpty(string)) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } else {
                            EMPushHelper.this.m113193c(EMPushType.getType(string), (String) message.obj);
                        }
                    }
                } else {
                    EMPushHelper eMPushHelper4 = EMPushHelper.this;
                    eMPushHelper4.f105829g = eMPushHelper4.m113189a(eMPushHelper4.f105825c.m113199a(), "");
                    if (!EMPushHelper.this.f105829g) {
                        EMPushHelper eMPushHelper5 = EMPushHelper.this;
                        eMPushHelper5.onErrorResponse(eMPushHelper5.f105827e, 1502L);
                    }
                    synchronized (EMPushHelper.this.f105831i) {
                        try {
                            EMPushHelper.this.f105831i.notifyAll();
                        } finally {
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: b */
    private void m113191b(EMPushType eMPushType, String str) {
        Message messageObtainMessage = this.f105826d.obtainMessage(2, str);
        Bundle bundle = new Bundle();
        bundle.putString("type", eMPushType.getName());
        messageObtainMessage.setData(bundle);
        this.f105826d.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m113193c(EMPushType eMPushType, String str) {
        synchronized (this.f105830h) {
            try {
                this.f105826d.removeMessages(0);
                m113184a(eMPushType, true);
                for (int i11 = -1; i11 < 3; i11++) {
                    Message messageObtainMessage = this.f105826d.obtainMessage(0, str);
                    if (i11 == -1) {
                        this.f105826d.sendMessage(messageObtainMessage);
                    } else {
                        int iRandomDelay = randomDelay(i11);
                        EMLog.m113212i(f105818l, "Retry upload after " + iRandomDelay + "s if failed.");
                        this.f105826d.sendMessageDelayed(messageObtainMessage, (long) (iRandomDelay * 1000));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static EMPushHelper getInstance() {
        return InstanceHolder.f105836a;
    }

    public String getPushToken() {
        return this.f105828f;
    }

    public EMPushType getPushType() {
        return this.f105827e;
    }

    public void init(Context context, EMPushConfig eMPushConfig) {
        EMLog.m113211e(f105818l, "EMPushHelper init, config: " + eMPushConfig.toString());
        if (context != null) {
            this.f105823a = context.getApplicationContext();
            this.f105824b = eMPushConfig;
            return;
        }
        throw new IllegalArgumentException("Null parameters, context=" + context + ", config=" + eMPushConfig);
    }

    public void onBindTokenSuccess(EMPushType eMPushType, String str) {
        EMLog.m113211e(f105818l, "onBindTokenSuccess: " + eMPushType);
        PushListener pushListener = this.f105832j;
        if (pushListener != null) {
            pushListener.onBindTokenSuccess(eMPushType, str);
        }
    }

    public void onErrorResponse(EMPushType eMPushType, long j11) {
        EMLog.m113211e(f105818l, "onErrorResponse: " + eMPushType + " - " + j11);
        if (!this.f105833k) {
            EMLog.m113211e(f105818l, "EMPushHelper is not registered, abort error response action.");
            return;
        }
        if (j11 == 1500) {
            m113183a(EMPushType.NORMAL);
        }
        PushListener pushListener = this.f105832j;
        if (pushListener != null) {
            pushListener.onError(eMPushType, j11);
        }
    }

    public void onReceiveToken(EMPushType eMPushType, String str) {
        EMLog.m113211e(f105818l, "onReceiveToken: " + eMPushType + " - " + str);
        if (!this.f105833k) {
            EMLog.m113211e(f105818l, "EMPushHelper is not registered, abort token upload action.");
            PushListener pushListener = this.f105832j;
            if (pushListener != null) {
                pushListener.onError(eMPushType, 1L);
                return;
            }
            return;
        }
        this.f105828f = str;
        if (m113188a(eMPushType, str)) {
            EMLog.m113210d(f105818l, "push token changed, upload to server");
            m113191b(eMPushType, str);
        } else if (!EMClient.getInstance().getChatConfigPrivate().m112951M()) {
            EMLog.m113211e(f105818l, "EMPushHelper not first login, ignore token upload action.");
        } else {
            EMLog.m113210d(f105818l, "push token not change, but last login is not on this device, upload to server");
            m113191b(eMPushType, str);
        }
    }

    public void register() {
        EMPushConfig eMPushConfig;
        if (this.f105823a == null || (eMPushConfig = this.f105824b) == null) {
            EMLog.m113211e(f105818l, "EMPushHelper#init(Context, EMPushConfig) method not call previously.");
            return;
        }
        EMPushType eMPushTypeM113178a = m113178a(eMPushConfig);
        EMLog.m113211e(f105818l, "EMPushHelper register, prefer push type: " + eMPushTypeM113178a);
        m113183a(eMPushTypeM113178a);
    }

    public void setPushListener(PushListener pushListener) {
        this.f105832j = pushListener;
    }

    public boolean unregister(boolean z11) {
        EMLog.m113211e(f105818l, "EMPushHelper unregister, unbind token: " + z11);
        if (!this.f105833k) {
            EMLog.m113211e(f105818l, "EMPushHelper is not registered previously, return true directly.");
            return true;
        }
        this.f105833k = false;
        this.f105825c.m113204b(this.f105823a);
        this.f105826d.removeMessages(2);
        this.f105826d.removeMessages(0);
        if (!z11) {
            this.f105827e = null;
            return true;
        }
        EMPushType eMPushType = this.f105827e;
        if (eMPushType == null || eMPushType == EMPushType.NORMAL) {
            this.f105829g = true;
            this.f105827e = null;
        } else {
            m113180a();
            synchronized (this.f105831i) {
                try {
                    this.f105831i.wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f105829g) {
                this.f105827e = null;
            }
        }
        EMLog.m113211e(f105818l, "Push type after unregister is " + this.f105827e);
        return this.f105829g;
    }

    public String getFCMPushToken() {
        return C28122a.m113031l().m113055i();
    }

    public String getPushTokenWithType(EMPushType eMPushType) {
        return C28122a.m113031l().m113033a(eMPushType);
    }

    public void setFCMPushToken(String str) {
        C28122a.m113031l().m113046d(str);
    }

    public void setPushTokenWithType(EMPushType eMPushType, String str) {
        C28122a.m113031l().m113035a(eMPushType, str);
    }

    /* renamed from: a */
    private boolean m113188a(EMPushType eMPushType, String str) {
        String pushTokenWithType = getInstance().getPushTokenWithType(eMPushType);
        return pushTokenWithType == null || !pushTokenWithType.equals(str);
    }

    /* renamed from: a */
    private void m113184a(@NonNull EMPushType eMPushType, boolean z11) {
        if (this.f105827e == eMPushType) {
            EMLog.m113211e(f105818l, "Push type " + eMPushType + " no change, return. ");
            return;
        }
        if (this.f105825c != null) {
            EMLog.m113211e(f105818l, this.f105825c.mo113203b() + " push already exists, unregister it and change to " + eMPushType + " push.");
            this.f105825c.m113204b(this.f105823a);
        }
        this.f105827e = eMPushType;
        switch (C281622.f105835a[eMPushType.ordinal()]) {
            case 1:
                this.f105825c = new C28165a();
                break;
            case 2:
                this.f105825c = new C28169a();
                break;
            case 3:
                this.f105825c = new EMOppoPush();
                break;
            case 4:
                this.f105825c = new EMVivoPush();
                break;
            case 5:
                this.f105825c = new C28168a();
                break;
            case 6:
                this.f105825c = new C28166a();
                break;
            case 7:
                this.f105825c = new C28167a();
                break;
            default:
                this.f105825c = new C28170a();
                break;
        }
        this.f105833k = true;
        if (z11) {
            return;
        }
        this.f105825c.m113205b(this.f105823a, this.f105824b, this.f105832j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113183a(@NonNull EMPushType eMPushType) {
        m113184a(eMPushType, false);
    }

    /* renamed from: a */
    private void m113180a() {
        this.f105826d.obtainMessage(1).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m113189a(String str, String str2) {
        int iIntValue;
        String str3;
        if (TextUtils.isEmpty(str)) {
            EMLog.m113211e(f105818l, "uploadTokenInternal notifierName is null, return. current push type: " + this.f105827e);
            return false;
        }
        String str4 = EMClient.getInstance().getChatConfigPrivate().m112958a(true, false) + "/users/" + EMClient.getInstance().getCurrentUser() + "/push/binding";
        DeviceUuidFactory deviceUuidFactory = new DeviceUuidFactory(EMClient.getInstance().getContext());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, str2);
            jSONObject.put("notifier_name", str);
            jSONObject.put("device_id", deviceUuidFactory.getDeviceUuid().toString());
        } catch (Exception e11) {
            EMLog.m113211e(f105818l, "uploadTokenInternal put json exception: " + e11.toString());
        }
        int i11 = 2;
        do {
            try {
                EMLog.m113211e(f105818l, "uploadTokenInternal, token=" + str2 + ", url=" + str4 + ", notifier name=" + str);
                Pair<Integer, String> pairSendRequestWithToken = EMHttpClient.getInstance().sendRequestWithToken(str4, jSONObject.toString(), EMHttpClient.PUT);
                iIntValue = ((Integer) pairSendRequestWithToken.first).intValue();
                str3 = (String) pairSendRequestWithToken.second;
            } catch (Exception e12) {
                EMLog.m113211e(f105818l, "uploadTokenInternal exception: " + e12.toString());
                str4 = EMClient.getInstance().getChatConfigPrivate().m112958a(true, true) + "/users/" + EMClient.getInstance().getCurrentUser();
            }
            if (iIntValue == 200) {
                EMLog.m113211e(f105818l, "uploadTokenInternal success.");
                getInstance().setPushTokenWithType(this.f105827e, str2);
                return true;
            }
            EMLog.m113211e(f105818l, "uploadTokenInternal failed: " + str3);
            str4 = EMClient.getInstance().getChatConfigPrivate().m112958a(true, true) + "/users/" + EMClient.getInstance().getCurrentUser();
            i11--;
        } while (i11 > 0);
        return false;
    }

    /* renamed from: a */
    private EMPushType m113178a(EMPushConfig eMPushConfig) {
        EMPushType[] eMPushTypeArr = {EMPushType.FCM, EMPushType.MIPUSH, EMPushType.HMSPUSH, EMPushType.MEIZUPUSH, EMPushType.OPPOPUSH, EMPushType.VIVOPUSH, EMPushType.HONORPUSH};
        ArrayList<EMPushType> enabledPushTypes = eMPushConfig.getEnabledPushTypes();
        for (int i11 = 0; i11 < 7; i11++) {
            EMPushType eMPushType = eMPushTypeArr[i11];
            if (enabledPushTypes.contains(eMPushType) && m113187a(eMPushType, eMPushConfig)) {
                return eMPushType;
            }
        }
        return EMPushType.NORMAL;
    }

    /* renamed from: a */
    private boolean m113187a(EMPushType eMPushType, EMPushConfig eMPushConfig) throws Throwable {
        boolean zM113198a;
        PushListener pushListener = this.f105832j;
        if (pushListener != null) {
            zM113198a = pushListener.isSupportPush(eMPushType, eMPushConfig);
        } else {
            zM113198a = C28163a.m113198a(eMPushType, eMPushConfig);
        }
        EMLog.m113212i(f105818l, "isSupportPush: " + eMPushType + " - " + zM113198a);
        return zM113198a;
    }
}
