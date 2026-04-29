package com.umeng.message.inapp;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31222r2;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AsyncTaskC31058c3;
import com.umeng.message.proguard.C31040bb;
import com.umeng.message.proguard.C31051bm;
import com.umeng.message.proguard.C31052bn;
import com.umeng.message.proguard.C31053bo;
import com.umeng.message.proguard.C31286x0;
import com.umeng.message.proguard.HandlerC31024aw;
import com.umeng.message.proguard.RunnableC31025ax;
import com.umeng.message.proguard.RunnableC31039ba;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengSplashMessageActivity extends Activity {

    /* renamed from: t */
    public static final /* synthetic */ int f119646t = 0;

    /* renamed from: a */
    public UmengSplashMessageActivity f119647a;

    /* renamed from: b */
    public AsyncTaskC31058c3 f119648b;

    /* renamed from: c */
    public ImageView f119649c;

    /* renamed from: d */
    public ImageView f119650d;

    /* renamed from: e */
    public TextView f119651e;

    /* renamed from: h */
    public C31053bo f119654h;

    /* renamed from: i */
    public C31053bo f119655i;

    /* renamed from: j */
    public UInAppMessage f119656j;

    /* renamed from: k */
    public UInAppHandler f119657k;

    /* renamed from: p */
    public long f119662p;

    /* renamed from: q */
    public long f119663q;

    /* renamed from: f */
    public boolean f119652f = true;

    /* renamed from: g */
    public boolean f119653g = true;

    /* renamed from: l */
    public boolean f119658l = false;

    /* renamed from: m */
    public boolean f119659m = false;

    /* renamed from: n */
    public boolean f119660n = false;

    /* renamed from: o */
    public boolean f119661o = false;

    /* renamed from: r */
    public final C31051bm f119664r = new C31051bm(this);

    /* renamed from: s */
    public final C31052bn f119665s = new C31052bn(this);

    /* renamed from: a */
    public static void m126639a(UmengSplashMessageActivity umengSplashMessageActivity) {
        synchronized (umengSplashMessageActivity) {
            if (umengSplashMessageActivity.f119653g) {
                umengSplashMessageActivity.f119653g = false;
                Intent intent = new Intent();
                intent.setClassName(umengSplashMessageActivity.f119647a, InAppMessageManager.getInstance(umengSplashMessageActivity).f119625b);
                intent.setFlags(536870912);
                try {
                    umengSplashMessageActivity.f119647a.startActivity(intent);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f119647a = this;
        if ((getIntent().getFlags() & 4194304) > 0) {
            finish();
            return;
        }
        if (onCustomPretreatment()) {
            return;
        }
        setRequestedOrientation(1);
        FrameLayout frameLayout = new FrameLayout(this.f119647a);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.f119647a);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 13.0f);
        ImageView imageView = new ImageView(this.f119647a);
        this.f119649c = imageView;
        imageView.setLayoutParams(layoutParams);
        ImageView imageView2 = this.f119649c;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView2.setScaleType(scaleType);
        linearLayout.addView(this.f119649c);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0, 3.0f);
        ImageView imageView3 = new ImageView(this.f119647a);
        this.f119650d = imageView3;
        imageView3.setLayoutParams(layoutParams2);
        this.f119650d.setScaleType(scaleType);
        linearLayout.addView(this.f119650d);
        frameLayout.addView(linearLayout);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 5;
        layoutParams3.rightMargin = AbstractC31222r2.m126806a(30.0f);
        layoutParams3.topMargin = AbstractC31222r2.m126806a(20.0f);
        TextView textView = new TextView(this.f119647a);
        this.f119651e = textView;
        textView.setLayoutParams(layoutParams3);
        int iM126806a = AbstractC31222r2.m126806a(6.0f);
        int i11 = iM126806a / 3;
        this.f119651e.setPadding(iM126806a, i11, iM126806a, i11);
        this.f119651e.setTextSize(14.0f);
        this.f119651e.setBackgroundColor(Color.parseColor("#80000000"));
        this.f119651e.setTextColor(-1);
        this.f119651e.setVisibility(8);
        frameLayout.addView(this.f119651e);
        setContentView(frameLayout);
        if (InAppMessageManager.f119621e) {
            C31040bb c31040bbM126673a = C31040bb.m126673a(this);
            C31052bn c31052bn = this.f119665s;
            c31040bbM126673a.getClass();
            if (AbstractC31273v9.m126868b()) {
                UPLog.m126627i("UmengInAppMessageTracker", "getSplashMsg failed, silent mode!");
            } else {
                if (C31040bb.f119801b) {
                    UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog已经在队列里，忽略该请求");
                } else {
                    C31040bb.f119801b = true;
                    UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog开始");
                    AbstractC31173m8.m126779a(new RunnableC31039ba(c31040bbM126673a));
                }
                AbstractC31173m8.m126779a(new RunnableC31025ax(c31040bbM126673a, c31052bn));
            }
        } else if (System.currentTimeMillis() - Long.parseLong(C31286x0.m126871a(InAppMessageManager.getInstance(this.f119647a).f119627d.m126875a("KEY_SPLASH_TS"), "0")) > InAppMessageManager.f119623g) {
            C31040bb c31040bbM126673a2 = C31040bb.m126673a(this);
            C31052bn c31052bn2 = this.f119665s;
            c31040bbM126673a2.getClass();
            if (AbstractC31273v9.m126868b()) {
                UPLog.m126627i("UmengInAppMessageTracker", "getSplashMsg failed, silent mode!");
            } else {
                if (C31040bb.f119801b) {
                    UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog已经在队列里，忽略该请求");
                } else {
                    C31040bb.f119801b = true;
                    UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog开始");
                    AbstractC31173m8.m126779a(new RunnableC31039ba(c31040bbM126673a2));
                }
                AbstractC31173m8.m126779a(new RunnableC31025ax(c31040bbM126673a2, c31052bn2));
            }
        } else {
            this.f119665s.mo126648a(null);
        }
        this.f119657k = InAppMessageManager.getInstance(this.f119647a).getInAppHandler();
        C31053bo c31053bo = new C31053bo(this, 2000, 1000);
        this.f119654h = c31053bo;
        synchronized (c31053bo) {
            try {
                c31053bo.f119822e = false;
                if (c31053bo.f119818a <= 0) {
                    c31053bo.m126677b();
                    return;
                }
                c31053bo.f119820c = SystemClock.elapsedRealtime() + c31053bo.f119818a;
                HandlerC31024aw handlerC31024aw = c31053bo.f119823f;
                handlerC31024aw.sendMessage(handlerC31024aw.obtainMessage(1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean onCustomPretreatment() {
        return false;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C31053bo c31053bo = this.f119654h;
        if (c31053bo != null) {
            synchronized (c31053bo) {
                c31053bo.f119822e = true;
                c31053bo.f119823f.removeMessages(1);
            }
        }
        C31053bo c31053bo2 = this.f119655i;
        if (c31053bo2 != null) {
            c31053bo2.m126675a();
        }
        AsyncTaskC31058c3 asyncTaskC31058c3 = this.f119648b;
        if (asyncTaskC31058c3 != null) {
            asyncTaskC31058c3.f119834a = null;
        }
        this.f119661o = false;
        this.f119658l = false;
        this.f119659m = false;
        this.f119660n = false;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C31053bo c31053bo = this.f119654h;
        if (c31053bo != null) {
            synchronized (c31053bo) {
                c31053bo.f119822e = false;
                long jElapsedRealtime = c31053bo.f119820c - SystemClock.elapsedRealtime();
                c31053bo.f119821d = jElapsedRealtime;
                if (jElapsedRealtime > 0) {
                    c31053bo.f119823f.removeMessages(1);
                    HandlerC31024aw handlerC31024aw = c31053bo.f119823f;
                    handlerC31024aw.sendMessageAtFrontOfQueue(handlerC31024aw.obtainMessage(2));
                }
            }
        }
        if (this.f119655i != null) {
            this.f119663q = (SystemClock.elapsedRealtime() - this.f119662p) + this.f119663q;
            this.f119655i.m126678c();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C31053bo c31053bo = this.f119654h;
        if (c31053bo != null) {
            synchronized (c31053bo) {
                c31053bo.f119822e = false;
                if (c31053bo.f119821d > 0) {
                    c31053bo.f119823f.removeMessages(2);
                    c31053bo.f119820c = SystemClock.elapsedRealtime() + c31053bo.f119821d;
                    HandlerC31024aw handlerC31024aw = c31053bo.f119823f;
                    handlerC31024aw.sendMessageAtFrontOfQueue(handlerC31024aw.obtainMessage(1));
                }
            }
        }
        if (this.f119655i != null) {
            this.f119662p = SystemClock.elapsedRealtime();
            this.f119655i.m126679d();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
    }
}
