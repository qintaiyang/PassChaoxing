package com.umeng.message.proguard;

import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.inapp.UmengSplashMessageActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.bo */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31053bo {

    /* renamed from: a */
    public final long f119818a;

    /* renamed from: b */
    public final long f119819b;

    /* renamed from: c */
    public long f119820c;

    /* renamed from: d */
    public long f119821d;

    /* renamed from: e */
    public boolean f119822e = false;

    /* renamed from: f */
    public final HandlerC31024aw f119823f = new HandlerC31024aw(this, Looper.getMainLooper());

    /* renamed from: g */
    public final /* synthetic */ UmengSplashMessageActivity f119824g;

    /* renamed from: a */
    public final synchronized void m126675a() {
        this.f119822e = true;
        this.f119823f.removeMessages(1);
    }

    /* renamed from: c */
    public final synchronized void m126678c() {
        this.f119822e = false;
        long jElapsedRealtime = this.f119820c - SystemClock.elapsedRealtime();
        this.f119821d = jElapsedRealtime;
        if (jElapsedRealtime <= 0) {
            return;
        }
        this.f119823f.removeMessages(1);
        HandlerC31024aw handlerC31024aw = this.f119823f;
        handlerC31024aw.sendMessageAtFrontOfQueue(handlerC31024aw.obtainMessage(2));
    }

    /* renamed from: d */
    public final synchronized void m126679d() {
        this.f119822e = false;
        if (this.f119821d <= 0) {
            return;
        }
        this.f119823f.removeMessages(2);
        this.f119820c = SystemClock.elapsedRealtime() + this.f119821d;
        HandlerC31024aw handlerC31024aw = this.f119823f;
        handlerC31024aw.sendMessageAtFrontOfQueue(handlerC31024aw.obtainMessage(1));
    }

    /* renamed from: e */
    public final synchronized void m126680e() {
        this.f119822e = false;
        if (this.f119818a <= 0) {
            m126677b();
            return;
        }
        this.f119820c = SystemClock.elapsedRealtime() + this.f119818a;
        HandlerC31024aw handlerC31024aw = this.f119823f;
        handlerC31024aw.sendMessage(handlerC31024aw.obtainMessage(1));
    }

    public C31053bo(UmengSplashMessageActivity umengSplashMessageActivity, long j11, long j12) {
        this.f119824g = umengSplashMessageActivity;
        this.f119818a = j11;
        this.f119819b = j12;
    }

    /* renamed from: b */
    public final void m126677b() {
        boolean z11;
        UmengSplashMessageActivity umengSplashMessageActivity = this.f119824g;
        int i11 = UmengSplashMessageActivity.f119646t;
        synchronized (umengSplashMessageActivity) {
            z11 = umengSplashMessageActivity.f119661o;
            umengSplashMessageActivity.f119661o = true;
        }
        if (z11 && this.f119824g.f119652f) {
            return;
        }
        UmengSplashMessageActivity umengSplashMessageActivity2 = this.f119824g;
        if (!umengSplashMessageActivity2.f119652f) {
            C31040bb c31040bbM126673a = C31040bb.m126673a(umengSplashMessageActivity2.f119647a);
            UmengSplashMessageActivity umengSplashMessageActivity3 = this.f119824g;
            UInAppMessage uInAppMessage = umengSplashMessageActivity3.f119656j;
            String str = uInAppMessage.msg_id;
            int i12 = uInAppMessage.msg_type;
            boolean z12 = umengSplashMessageActivity3.f119658l;
            boolean z13 = umengSplashMessageActivity3.f119659m;
            boolean z14 = umengSplashMessageActivity3.f119660n;
            int i13 = uInAppMessage.display_time * 1000;
            c31040bbM126673a.getClass();
            AbstractC31173m8.m126779a(new RunnableC31027az(c31040bbM126673a, str, i12, 1, z12 ? 1 : 0, z13 ? 1 : 0, z14 ? 1 : 0, 0, i13, 0));
        }
        UmengSplashMessageActivity.m126639a(this.f119824g);
        this.f119824g.finish();
    }

    /* renamed from: a */
    public final void m126676a(long j11) {
        UmengSplashMessageActivity umengSplashMessageActivity = this.f119824g;
        if (umengSplashMessageActivity.f119652f) {
            return;
        }
        umengSplashMessageActivity.f119651e.setVisibility(0);
        TextView textView = this.f119824g.f119651e;
        StringBuilder sb2 = new StringBuilder();
        int i11 = UmengSplashMessageActivity.f119646t;
        sb2.append((int) Math.ceil((j11 * 1.0d) / 1000));
        sb2.append(" ");
        sb2.append(this.f119824g.f119656j.display_name);
        textView.setText(sb2.toString());
    }
}
