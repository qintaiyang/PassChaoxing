package gl;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C13476g;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.push.C20731s;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import org.android.agoo.control.NotifManager;
import org.android.agoo.oppo.OppoMsgParseImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33366a {

    /* renamed from: a */
    public static final String f127952a = "OppoPush";

    /* renamed from: b */
    public static final String f127953b = "OPPO_TOKEN";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gl.a$a */
    public class a implements ICallBackResultService {

        /* renamed from: a */
        public final /* synthetic */ Context f127954a;

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onError(int errorCode, String message, String packageName, String miniProgramPkg) {
            ALog.m122468i("OppoPush", "onError", new Object[0]);
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onGetNotificationStatus(int i11, int i12) {
            ALog.m122468i("OppoPush", "onGetNotificationStatus", new Object[0]);
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onGetPushStatus(int i11, int i12) {
            ALog.m122468i("OppoPush", "onGetPushStatus", new Object[0]);
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onSetPushTime(int i11, String s11) {
            ALog.m122468i("OppoPush", "onSetPushTime", new Object[0]);
        }

        public a(final Context val$cxt) {
            this.f127954a = val$cxt;
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onRegister(int responseCode, String registerID, String packageName, String miniPackageName) {
            ALog.m122468i("OppoPush", "onRegister regid=" + registerID, new Object[0]);
            C6335d.m22919d().m23008u().mo22909i(C20731s.f76153g, "友盟推送注册成功：oppoRegId：-------->  " + registerID);
            C33366a.m135232c(this.f127954a, registerID);
            C20714f.m81886n().m81910k(C13476g.f46377s, registerID);
        }

        @Override // com.heytap.msp.push.callback.ICallBackResultService
        public void onUnRegister(int responseCode, String packageName, String miniProgramPkg) {
            ALog.m122467e("OppoPush", "onUnRegister code=" + responseCode, new Object[0]);
        }
    }

    /* renamed from: b */
    public static void m135231b(Context context, String appKey, String appSecret) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m122468i("OppoPush", "not in main process, return", new Object[0]);
                return;
            }
            HeytapPushManager.init(applicationContext, (applicationContext.getApplicationInfo().flags & 2) != 0);
            if (!HeytapPushManager.isSupportPush(context)) {
                ALog.m122468i("OppoPush", "not support oppo push", new Object[0]);
                return;
            }
            BaseNotifyClickActivity.addNotifyListener(new OppoMsgParseImpl());
            ALog.m122468i("OppoPush", "register oppo begin ", new Object[0]);
            HeytapPushManager.register(applicationContext, appKey, appSecret, new a(applicationContext));
        } catch (Throwable th2) {
            ALog.m122466e("OppoPush", "register error", th2, new Object[0]);
        }
    }

    /* renamed from: c */
    public static void m135232c(Context context, String token) {
        if (!TextUtils.isEmpty(token) && context != null) {
            NotifManager notifManager = new NotifManager();
            notifManager.init(context.getApplicationContext());
            notifManager.reportThirdPushToken(token, "OPPO_TOKEN", true);
        }
    }
}
