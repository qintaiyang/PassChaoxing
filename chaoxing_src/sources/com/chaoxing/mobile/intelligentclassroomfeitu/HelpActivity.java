package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HelpActivity extends BaseActivity {

    /* renamed from: a */
    public ImageView f57906a;

    /* renamed from: b */
    public View f57907b;

    /* renamed from: c */
    public View f57908c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.HelpActivity$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC16195a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC16195a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            HelpActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) HelpActivity.this.f57907b.getLayoutParams();
            layoutParams.leftMargin = (int) (C6514d.m23592a(HelpActivity.this, 135.0f) + HelpActivity.this.f57906a.getLeft());
            layoutParams.topMargin = (int) (C6514d.m23592a(HelpActivity.this, 80.0f) + HelpActivity.this.f57906a.getTop());
            HelpActivity.this.f57907b.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) HelpActivity.this.f57908c.getLayoutParams();
            layoutParams2.leftMargin = (int) (C6514d.m23592a(HelpActivity.this, 135.0f) + HelpActivity.this.f57906a.getLeft());
            layoutParams2.topMargin = (int) (C6514d.m23592a(HelpActivity.this, 500.0f) + HelpActivity.this.f57906a.getTop());
            HelpActivity.this.f57908c.setLayoutParams(layoutParams2);
        }
    }

    private void init() {
        this.f57906a = (ImageView) findViewById(C8207R.id.help_img);
        View viewFindViewById = findViewById(C8207R.id.copy);
        this.f57907b = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpActivity.m62636U4(this.f58342a, view);
            }
        });
        View viewFindViewById2 = findViewById(C8207R.id.close);
        this.f57908c = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpActivity.m62635T4(this.f58347a, view);
            }
        });
        getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC16195a());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62635T4(HelpActivity helpActivity, View view) {
        helpActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        helpActivity.finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62636U4(HelpActivity helpActivity, View view) {
        helpActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C32778a c32778aM133243c = C32778a.m133243c(helpActivity);
        if (c32778aM133243c != null) {
            c32778aM133243c.m133251i(ClipData.newRawUri("Label", Uri.parse("https://apps.chaoxing.com/d/app/108.html")));
            C6518a.m23605j(helpActivity, C8207R.string.ic_copy).m23623s();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_student_show_help);
        C8121c.m31110c(this).m31129n(false);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
