package com.chaoxing.mobile.intelligentclassroom;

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
    public ImageView f57592a;

    /* renamed from: b */
    public View f57593b;

    /* renamed from: c */
    public View f57594c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.HelpActivity$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC16090a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC16090a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            HelpActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) HelpActivity.this.f57593b.getLayoutParams();
            layoutParams.leftMargin = (int) (C6514d.m23592a(HelpActivity.this, 135.0f) + HelpActivity.this.f57592a.getLeft());
            layoutParams.topMargin = (int) (C6514d.m23592a(HelpActivity.this, 80.0f) + HelpActivity.this.f57592a.getTop());
            HelpActivity.this.f57593b.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) HelpActivity.this.f57594c.getLayoutParams();
            layoutParams2.leftMargin = (int) (C6514d.m23592a(HelpActivity.this, 135.0f) + HelpActivity.this.f57592a.getLeft());
            layoutParams2.topMargin = (int) (C6514d.m23592a(HelpActivity.this, 500.0f) + HelpActivity.this.f57592a.getTop());
            HelpActivity.this.f57594c.setLayoutParams(layoutParams2);
        }
    }

    private void init() {
        this.f57592a = (ImageView) findViewById(C8207R.id.help_img);
        View viewFindViewById = findViewById(C8207R.id.copy);
        this.f57593b = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpActivity.m62341U4(this.f57656a, view);
            }
        });
        View viewFindViewById2 = findViewById(C8207R.id.close);
        this.f57594c = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpActivity.m62340T4(this.f57663a, view);
            }
        });
        getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC16090a());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62340T4(HelpActivity helpActivity, View view) {
        helpActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        helpActivity.finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62341U4(HelpActivity helpActivity, View view) {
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
