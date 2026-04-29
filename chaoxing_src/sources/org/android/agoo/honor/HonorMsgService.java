package org.android.agoo.honor;

import android.text.TextUtils;
import com.hihonor.push.sdk.HonorMessageService;
import com.hihonor.push.sdk.HonorPushDataMsg;
import com.taobao.accs.utl.ALog;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HonorMsgService extends HonorMessageService {
    public static final String HONOR_TOKEN = "HONOR_TOKEN";
    public static final String MSG_SOURCE = "honor";
    public static final String TAG = "HonorMsgService";
    public AgooFactory agooFactory;

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
        try {
            String data = honorPushDataMsg.getData();
            ALog.m122468i(TAG, "onPushMsg", "content", data);
            if (data == null) {
                return;
            }
            if (this.agooFactory == null) {
                AgooFactory agooFactory = new AgooFactory();
                this.agooFactory = agooFactory;
                agooFactory.init(this, null, null);
            }
            this.agooFactory.msgRecevie(data.getBytes(), "honor");
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "onPushMsg", th2, new Object[0]);
        }
    }

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onNewToken(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ALog.m122468i(TAG, "onToken", "token", str);
            NotifManager notifManager = new NotifManager();
            notifManager.init(getApplicationContext());
            notifManager.reportThirdPushToken(str, HONOR_TOKEN);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "onToken", th2, new Object[0]);
        }
    }
}
