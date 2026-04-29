package com.vivo.push.p486f;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.speech.utils.AsrError;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.C31715m;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.C31777ab;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.NotifyAdapterUtil;
import java.security.PublicKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31673aa extends AbstractRunnableC31762s {

    /* renamed from: b */
    protected PushMessageCallback f121419b;

    /* renamed from: c */
    private int f121420c;

    /* renamed from: a */
    public final void m127796a(PushMessageCallback pushMessageCallback) {
        this.f121419b = pushMessageCallback;
    }

    /* renamed from: a */
    public final boolean m127797a(PublicKey publicKey, String str, String str2) {
        if (!C31715m.m127857a().m127886d()) {
            C31802u.m128151d("OnVerifyCallBackCommand", "vertify is not support , vertify is ignore");
            return true;
        }
        if (publicKey == null) {
            C31802u.m128151d("OnVerifyCallBackCommand", "vertify key is null");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            C31802u.m128151d("OnVerifyCallBackCommand", "contentTag is null");
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            C31802u.m128151d("OnVerifyCallBackCommand", "vertify id is null");
            return false;
        }
        try {
            C31802u.m128151d("OnVerifyCallBackCommand", str.hashCode() + " = " + str2);
            if (C31777ab.m128036a(str.getBytes("UTF-8"), publicKey, Base64.decode(str2, 2))) {
                C31802u.m128151d("OnVerifyCallBackCommand", "vertify id is success");
                return true;
            }
            C31802u.m128151d("OnVerifyCallBackCommand", "vertify fail srcDigest is ".concat(str));
            C31802u.m128150c(this.f121596a, "vertify fail srcDigest is ".concat(str));
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128151d("OnVerifyCallBackCommand", "vertify exception");
            return false;
        }
    }

    /* renamed from: b */
    public final int m127798b() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 24) {
            return 0;
        }
        NotificationManager notificationManager = (NotificationManager) this.f121596a.getSystemService("notification");
        if (notificationManager != null && !notificationManager.areNotificationsEnabled()) {
            return AsrError.ERROR_NETWORK_FAIL_AGENT_READ_DOWN;
        }
        if (i11 < 26 || notificationManager == null) {
            return 0;
        }
        try {
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(NotifyAdapterUtil.PRIMARY_CHANNEL);
            if (notificationChannel != null) {
                return notificationChannel.getImportance() == 0 ? 2121 : 0;
            }
            return 0;
        } catch (Exception unused) {
            C31802u.m128143b("OnVerifyCallBackCommand", "判断通知通道出现系统错误");
            return 0;
        }
    }

    /* renamed from: c */
    public final int m127799c() {
        return this.f121420c;
    }

    public AbstractC31673aa(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
        this.f121420c = 0;
    }

    /* renamed from: a */
    public final int m127794a(NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        if (notifyArriveCallbackByUser == null) {
            C31802u.m128143b("OnVerifyCallBackCommand", "pkg name : " + this.f121596a.getPackageName() + " 应用到达回调返回值为空，不做处理");
            C31802u.m128145b(this.f121596a, "应用到达回调返回值异常，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回正确的对象");
            return 2163;
        }
        if (!notifyArriveCallbackByUser.isIntercept()) {
            return 0;
        }
        C31802u.m128143b("OnVerifyCallBackCommand", "pkg name : " + this.f121596a.getPackageName() + " 应用主动拦截通知");
        C31802u.m128145b(this.f121596a, "应用主动拦截通知，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回false");
        return 2120;
    }

    /* renamed from: a */
    public final void m127795a(int i11) {
        this.f121420c = i11;
    }
}
