package com.chaoxing.mobile.meeting;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.interfaces.InitCallBack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.meeting.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17144k {

    /* renamed from: c */
    public static final String f61229c = "k";

    /* renamed from: d */
    public static final int f61230d = 1;

    /* renamed from: e */
    public static C17144k f61231e;

    /* renamed from: a */
    public Handler f61232a;

    /* renamed from: b */
    public Handler f61233b = new a(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.meeting.k$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            if (msg.what == 1 && C17144k.this.f61232a != null) {
                Message messageObtainMessage = C17144k.this.f61232a.obtainMessage();
                messageObtainMessage.what = 1;
                messageObtainMessage.arg1 = msg.arg1;
                messageObtainMessage.sendToTarget();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.k$b */
    public class b implements InitCallBack {
        public b() {
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onFail(int arg0) {
            Message messageObtainMessage = C17144k.this.f61233b.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.arg1 = arg0;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onSuccess() {
            RKCloudMeeting.init();
            Message messageObtainMessage = C17144k.this.f61233b.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.arg1 = 0;
            messageObtainMessage.sendToTarget();
        }
    }

    /* renamed from: e */
    public static C17144k m66425e() {
        if (f61231e == null) {
            f61231e = new C17144k();
        }
        return f61231e;
    }

    /* renamed from: a */
    public void m66426a(final Context mContext, final String userName, final String pwd) {
        RKCloud.init(mContext, userName, pwd, new b());
    }

    /* renamed from: d */
    public void m66427d(Handler uiHandler) {
        this.f61232a = uiHandler;
    }
}
