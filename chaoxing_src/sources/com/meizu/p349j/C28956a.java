package com.meizu.p349j;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.meizu.p339e.C28920a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.j.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28956a {

    /* renamed from: a */
    private Context f108919a;

    /* renamed from: b */
    private C28920a f108920b;

    /* renamed from: c */
    private int f108921c;

    /* renamed from: d */
    private Notification f108922d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.j.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DebugLogger.m115482d("AdNotification", "ad priority valid time out");
            C28956a.this.m115815a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    private void m115813b() {
        this.f108921c = 0;
        this.f108922d = null;
        C28920a c28920a = this.f108920b;
        if (c28920a != null) {
            try {
                try {
                    c28920a.m115611a();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } finally {
                this.f108920b = null;
            }
        }
    }

    /* renamed from: a */
    public void m115815a() {
        if (this.f108921c <= 0 || this.f108922d == null) {
            return;
        }
        try {
            ((NotificationManager) this.f108919a.getSystemService("notification")).notify(this.f108921c, this.f108922d);
            DebugLogger.m115482d("AdNotification", "again show old ad notification, notifyId:" + this.f108921c);
        } catch (Exception e11) {
            e11.printStackTrace();
            DebugLogger.m115483e("AdNotification", "again show old ad notification error:" + e11.getMessage());
        }
        m115813b();
    }

    /* renamed from: b */
    private void m115814b(int i11) {
        if (i11 <= 0) {
            return;
        }
        C28920a c28920a = this.f108920b;
        if (c28920a != null) {
            try {
                try {
                    c28920a.m115611a();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } finally {
                this.f108920b = null;
            }
        }
        C28920a c28920a2 = new C28920a(this.f108919a, new a(), i11 * 60000);
        this.f108920b = c28920a2;
        c28920a2.m115612c();
    }

    /* renamed from: a */
    public void m115816a(int i11) {
        int i12;
        if (i11 <= 0 || (i12 = this.f108921c) <= 0 || i11 != i12) {
            return;
        }
        m115813b();
        DebugLogger.m115482d("AdNotification", "clean ad notification, notifyId:" + i11);
    }

    public C28956a(Context context) {
        this.f108919a = context;
    }

    /* renamed from: a */
    private void m115812a(int i11, Notification notification) {
        this.f108921c = i11;
        this.f108922d = notification;
    }

    /* renamed from: a */
    public void m115817a(int i11, Notification notification, int i12) {
        if (i11 <= 0 || notification == null) {
            return;
        }
        m115812a(i11, notification);
        m115814b(i12);
        DebugLogger.m115482d("AdNotification", "save ad notification, notifyId:" + i11);
    }

    /* renamed from: a */
    public void m115818a(MessageV3 messageV3) {
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        if (advanceSetting != null) {
            advanceSetting.getNotifyType().setSound(false);
            advanceSetting.getNotifyType().setLights(false);
            advanceSetting.getNotifyType().setVibrate(false);
        }
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSettingEx != null) {
            advanceSettingEx.setSoundTitle(null);
            if (Build.VERSION.SDK_INT < 29 || advanceSetting == null || !advanceSetting.isHeadUpNotification()) {
                advanceSettingEx.setPriorityDisplay(0);
            } else {
                advanceSettingEx.setPriorityDisplay(1);
            }
        }
    }
}
