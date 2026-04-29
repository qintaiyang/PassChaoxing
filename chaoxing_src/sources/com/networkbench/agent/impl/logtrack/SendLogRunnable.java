package com.networkbench.agent.impl.logtrack;

import android.text.TextUtils;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class SendLogRunnable implements Runnable {
    public static final int FINISH = 10002;
    public static final int SENDING = 10001;

    /* renamed from: a */
    private C29529h f111362a;

    /* renamed from: b */
    private OnSendLogCallBackListener f111363b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnSendLogCallBackListener {
        void onCallBack(int i11);
    }

    /* renamed from: a */
    public void m118721a(C29529h c29529h) {
        this.f111362a = c29529h;
    }

    public abstract void sendLog(File file);

    /* renamed from: a */
    public void m118720a(OnSendLogCallBackListener onSendLogCallBackListener) {
        this.f111363b = onSendLogCallBackListener;
    }

    public void finish() {
        OnSendLogCallBackListener onSendLogCallBackListener = this.f111363b;
        if (onSendLogCallBackListener != null) {
            onSendLogCallBackListener.onCallBack(10002);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C29529h c29529h = this.f111362a;
        if (c29529h == null || TextUtils.isEmpty(c29529h.f111449b)) {
            finish();
        } else if (TextUtils.isEmpty(this.f111362a.f111450c)) {
            finish();
        } else {
            sendLog(new File(this.f111362a.f111450c));
        }
    }
}
