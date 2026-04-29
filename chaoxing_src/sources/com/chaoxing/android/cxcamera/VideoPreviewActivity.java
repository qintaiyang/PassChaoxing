package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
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
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoPreviewActivity extends AppCompatActivity {

    /* renamed from: a */
    public Uri f19065a;

    /* renamed from: b */
    public Toolbar f19066b;

    /* renamed from: c */
    public ImageView f19067c;

    /* renamed from: d */
    public final MutableLiveData<Bitmap> f19068d = new MutableLiveData<>();

    /* renamed from: e */
    public final Toolbar.OnMenuItemClickListener f19069e = new C6198c();

    /* renamed from: f */
    public final View.OnClickListener f19070f = new ViewOnClickListenerC6199d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.VideoPreviewActivity$a */
    public class ViewOnApplyWindowInsetsListenerC6196a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19071a;

        public ViewOnApplyWindowInsetsListenerC6196a(Rect rect) {
            this.f19071a = rect;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            Toolbar toolbar = VideoPreviewActivity.this.f19066b;
            int i11 = rect.left;
            Rect rect2 = this.f19071a;
            toolbar.setPadding(i11 + rect2.left, rect.top + rect2.top, rect.right + rect2.right, rect2.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.VideoPreviewActivity$b */
    public class C6197b implements Observer<Bitmap> {
        public C6197b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Bitmap bitmap) {
            VideoPreviewActivity.this.f19067c.setImageBitmap(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.VideoPreviewActivity$c */
    public class C6198c implements Toolbar.OnMenuItemClickListener {
        public C6198c() {
        }

        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NBSActionInstrumentation.onMenuItemClickEnter(menuItem);
            if (menuItem.getItemId() == C6194R.id.done) {
                VideoPreviewActivity.this.m22376a5();
            }
            NBSActionInstrumentation.onMenuItemClickExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.VideoPreviewActivity$d */
    public class ViewOnClickListenerC6199d implements View.OnClickListener {
        public ViewOnClickListenerC6199d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.getId() == C6194R.id.ivCapture) {
                VideoPreviewActivity.this.m22378c5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a5 */
    public void m22376a5() {
        Intent intent = new Intent();
        intent.setData(this.f19065a);
        setResult(-1, intent);
        finish();
    }

    private void cancel() {
        Intent intent = new Intent();
        intent.setData(this.f19065a);
        setResult(0, intent);
        finish();
    }

    private void init() {
        this.f19068d.observe(this, new C6197b());
        m22377b5();
    }

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(C6194R.id.toolbar);
        this.f19066b = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.cxcamera.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPreviewActivity.m22371Q4(this.f19095a, view);
            }
        });
        this.f19066b.setOnMenuItemClickListener(this.f19069e);
        ImageView imageView = (ImageView) findViewById(C6194R.id.ivCapture);
        this.f19067c = imageView;
        imageView.setOnClickListener(this.f19070f);
    }

    /* renamed from: c5 */
    public final void m22378c5() {
        Intent intent = new Intent("android.intent.action.VIEW", this.f19065a);
        intent.addFlags(1);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m22370O4(VideoPreviewActivity videoPreviewActivity, Context context) throws IOException {
        videoPreviewActivity.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Bitmap frameAtTime = null;
        try {
            try {
                mediaMetadataRetriever.setDataSource(context, videoPreviewActivity.f19065a);
                if (Build.VERSION.SDK_INT >= 28) {
                    frameAtTime = mediaMetadataRetriever.getFrameAtIndex(0);
                } else {
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    if (strExtractMetadata != null) {
                        frameAtTime = mediaMetadataRetriever.getFrameAtTime(Math.min(Long.parseLong(strExtractMetadata), 1000L));
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            videoPreviewActivity.f19068d.postValue(frameAtTime);
        } catch (Throwable th2) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e13) {
                e13.printStackTrace();
            }
            throw th2;
        }
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m22371Q4(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        videoPreviewActivity.cancel();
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
        window.getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6196a(new Rect(this.f19066b.getPaddingStart(), this.f19066b.getPaddingTop(), this.f19066b.getPaddingEnd(), this.f19066b.getPaddingBottom())));
    }

    /* renamed from: b5 */
    public final void m22377b5() {
        final Context applicationContext = getApplicationContext();
        new Thread(new Runnable() { // from class: com.chaoxing.android.cxcamera.a0
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                VideoPreviewActivity.m22370O4(this.f19093a, applicationContext);
            }
        }).start();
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
        setContentView(C6194R.layout.cxcamera_activity_video_preview);
        Uri data = getIntent().getData();
        this.f19065a = data;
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
