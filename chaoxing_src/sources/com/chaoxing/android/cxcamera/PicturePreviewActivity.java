package com.chaoxing.android.cxcamera;

import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.github.chrisbanes.photoview.PhotoView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PicturePreviewActivity extends AppCompatActivity {

    /* renamed from: a */
    public Uri f19043a;

    /* renamed from: b */
    public Toolbar f19044b;

    /* renamed from: c */
    public PhotoView f19045c;

    /* renamed from: d */
    public final Toolbar.OnMenuItemClickListener f19046d = new C6193b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.PicturePreviewActivity$a */
    public class ViewOnApplyWindowInsetsListenerC6192a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19047a;

        public ViewOnApplyWindowInsetsListenerC6192a(Rect rect) {
            this.f19047a = rect;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            Toolbar toolbar = PicturePreviewActivity.this.f19044b;
            int i11 = rect.left;
            Rect rect2 = this.f19047a;
            toolbar.setPadding(i11 + rect2.left, rect.top + rect2.top, rect.right + rect2.right, rect2.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.PicturePreviewActivity$b */
    public class C6193b implements Toolbar.OnMenuItemClickListener {
        public C6193b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            if (menuItem.getItemId() == C6194R.id.done) {
                PicturePreviewActivity.this.m22364U4();
            }
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    private void cancel() {
        Intent intent = new Intent();
        intent.setData(this.f19043a);
        setResult(0, intent);
        finish();
    }

    private void init() {
        this.f19045c.setImageURI(this.f19043a);
    }

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(C6194R.id.toolbar);
        this.f19044b = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.cxcamera.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PicturePreviewActivity.m22361O4(this.f19166a, view);
            }
        });
        this.f19044b.setOnMenuItemClickListener(this.f19046d);
        this.f19045c = (PhotoView) findViewById(C6194R.id.ivCapture);
    }

    /* renamed from: U4 */
    public final void m22364U4() {
        Intent intent = new Intent();
        intent.setData(this.f19043a);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m22361O4(PicturePreviewActivity picturePreviewActivity, View view) {
        picturePreviewActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        picturePreviewActivity.cancel();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setSystemUI() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        insetsController.hide(WindowInsetsCompat.Type.statusBars());
        insetsController.setSystemBarsBehavior(2);
        window.getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6192a(new Rect(this.f19044b.getPaddingStart(), this.f19044b.getPaddingTop(), this.f19044b.getPaddingEnd(), this.f19044b.getPaddingBottom())));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        cancel();
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C6194R.layout.cxcamera_activity_picture_preview);
        Uri data = getIntent().getData();
        this.f19043a = data;
        if (data == null) {
            cancel();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            setSystemUI();
            init();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
