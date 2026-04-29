package com.chaoxing.webkit.layer.video;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import bi.C2983h;
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p501d1.InterfaceC32369r;
import p791nt.C38014g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LargeVideoActivity extends FragmentActivity implements View.OnClickListener {

    /* renamed from: a */
    public AttachmentVideoPlayer f95566a;

    /* renamed from: b */
    public boolean f95567b = true;

    /* renamed from: c */
    public boolean f95568c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.webkit.layer.video.LargeVideoActivity$a */
    public class RunnableC25077a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25077a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LargeVideoActivity largeVideoActivity = LargeVideoActivity.this;
            largeVideoActivity.setContentView(largeVideoActivity.m102769T4());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.webkit.layer.video.LargeVideoActivity$b */
    public class ViewOnClickListenerC25078b implements View.OnClickListener {
        public ViewOnClickListenerC25078b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LargeVideoActivity.this.f95567b = false;
            LargeVideoActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.video.LargeVideoActivity$c */
    public class C25079c extends C38014g {
        public C25079c() {
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            C25087b.m102809d();
            LargeVideoActivity.this.finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        JniLib.m107279cV(LargeVideoActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125169S0));
    }

    /* renamed from: W4 */
    public static void m102768W4(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        activity.getWindow().setNavigationBarColor(-16777216);
    }

    /* renamed from: T4 */
    public final View m102769T4() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(-16777216);
        if (C25086a.m102804b().m102806c() == null) {
            return relativeLayout;
        }
        AttachmentVideoPlayer attachmentVideoPlayerM102475b3 = C25086a.m102804b().m102806c().m102475b3(this);
        this.f95566a = attachmentVideoPlayerM102475b3;
        attachmentVideoPlayerM102475b3.setFullscreenButtonListener(new ViewOnClickListenerC25078b());
        this.f95566a.setVideoAllCallBack(new C25079c());
        this.f95566a.getBackButton().setOnClickListener(this);
        this.f95566a.getShareButton().setVisibility(0);
        this.f95566a.getShareButton().setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (m102770U4()) {
            layoutParams.leftMargin = 75;
        }
        relativeLayout.addView(this.f95566a, layoutParams);
        return relativeLayout;
    }

    /* renamed from: U4 */
    public final boolean m102770U4() {
        if (C2983h.m4434c(this) && !this.f95568c) {
            return true;
        }
        return false;
    }

    /* renamed from: X4 */
    public final void m102771X4() {
        boolean zM102224R1 = C25086a.m102804b().m102806c().m102224R1();
        this.f95568c = zM102224R1;
        if (!zM102224R1) {
            setRequestedOrientation(0);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f95566a.getBackButton()) {
            this.f95567b = false;
            finish();
        } else if (v11 == this.f95566a.getShareButton()) {
            C25087b.m102810e(this);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AttachmentVideoPlayer attachmentVideoPlayerM102806c = C25086a.m102804b().m102806c();
        if (attachmentVideoPlayerM102806c != null) {
            attachmentVideoPlayerM102806c.m102474a3(this.f95566a);
            C25086a.m102804b().m102805a();
            C25086a.f95594c = false;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95566a;
        if (attachmentVideoPlayer != null && this.f95567b) {
            attachmentVideoPlayer.mo81229a();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95566a;
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.mo81239n();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
