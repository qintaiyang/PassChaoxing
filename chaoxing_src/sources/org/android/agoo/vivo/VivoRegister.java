package org.android.agoo.vivo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.listener.IPushQueryActionListener;
import com.xiaomi.mipush.sdk.MiPushClient;
import org.android.agoo.control.NotifManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class VivoRegister {
    public static final String TAG = "VivoRegister";
    public static final String VERSION = "2.1.0";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.android.agoo.vivo.VivoRegister$a */
    public class C38311a implements IPushActionListener {

        /* renamed from: a */
        public final /* synthetic */ Context f141265a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: org.android.agoo.vivo.VivoRegister$a$a */
        public class a implements IPushQueryActionListener {
            public a() {
            }

            @Override // com.vivo.push.listener.IPushRequestListener
            public void onFail(Integer num) {
            }

            @Override // com.vivo.push.listener.IPushRequestListener
            public void onSuccess(String str) {
                String str2 = str;
                try {
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    NotifManager notifManager = new NotifManager();
                    notifManager.init(C38311a.this.f141265a);
                    notifManager.reportThirdPushToken(str2, PushMessageReceiverImpl.VIVO_TOKEN, "2.0.0", true);
                } catch (Throwable th2) {
                    ALog.m122466e(VivoRegister.TAG, "report token failed:", th2, new Object[0]);
                }
            }
        }

        public C38311a(Context context) {
            this.f141265a = context;
        }

        @Override // com.vivo.push.IPushActionListener
        public void onStateChanged(int i11) {
            ALog.m122468i(VivoRegister.TAG, "turnOnPush", "state", Integer.valueOf(i11));
            if (i11 == 0) {
                VivoRegister.getToken(this.f141265a, new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.android.agoo.vivo.VivoRegister$b */
    public class C38312b implements IPushQueryActionListener {

        /* renamed from: a */
        public final /* synthetic */ IPushQueryActionListener f141267a;

        @Override // com.vivo.push.listener.IPushRequestListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFail(Integer num) {
            ALog.m122467e(VivoRegister.TAG, "getToken failed, code", num);
            IPushQueryActionListener iPushQueryActionListener = this.f141267a;
            if (iPushQueryActionListener != null) {
                iPushQueryActionListener.onFail(num);
            }
        }

        public C38312b(IPushQueryActionListener iPushQueryActionListener) {
            this.f141267a = iPushQueryActionListener;
        }

        @Override // com.vivo.push.listener.IPushRequestListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            ALog.m122467e(VivoRegister.TAG, "getToken regId", str);
            IPushQueryActionListener iPushQueryActionListener = this.f141267a;
            if (iPushQueryActionListener != null) {
                iPushQueryActionListener.onSuccess(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.android.agoo.vivo.VivoRegister$c */
    public class C38313c implements IPushActionListener {
        @Override // com.vivo.push.IPushActionListener
        public void onStateChanged(int i11) {
            ALog.m122468i(VivoRegister.TAG, "turnOffPush", "state", Integer.valueOf(i11));
        }
    }

    public static void register(Context context) {
        if (context == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m122468i(TAG, "not in main process, skipped.", new Object[0]);
                return;
            }
            if (!PushClient.getInstance(applicationContext).isSupport()) {
                ALog.m122468i(TAG, "device check, skipped.", new Object[0]);
                return;
            }
            ALog.m122468i(TAG, "ver:", "2.1.0");
            ALog.m122468i(TAG, "register start", new Object[0]);
            BaseNotifyClickActivity.addNotifyListener(new VivoMsgParseImpl());
            PushClient.getInstance(applicationContext).initialize(new PushConfig.Builder().agreePrivacyStatement(true).build());
            PushClient.getInstance(applicationContext).turnOnPush(new C38311a(applicationContext));
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "register failed:", th2, new Object[0]);
        }
    }

    public static void unregister(Context context) {
        try {
            ALog.m122468i(TAG, MiPushClient.COMMAND_UNREGISTER, new Object[0]);
            PushClient.getInstance(context).turnOffPush(new C38313c());
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "unregister failed:", th2, new Object[0]);
        }
    }

    public static void getToken(Context context, IPushQueryActionListener iPushQueryActionListener) {
        try {
            PushClient.getInstance(context).getRegId(new C38312b(iPushQueryActionListener));
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getToken failed:", th2, new Object[0]);
        }
    }
}
