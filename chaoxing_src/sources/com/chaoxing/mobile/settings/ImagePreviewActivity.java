package com.chaoxing.mobile.settings;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.RightFlingFinishActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImagePreviewActivity extends RightFlingFinishActivity {

    /* renamed from: i */
    public static final String f80934i = "preview_image";

    /* renamed from: j */
    public static final String f80935j = "flag";

    /* renamed from: k */
    public static final String f80936k = "imagePath";

    /* renamed from: b */
    public ImageLoader f80937b;

    /* renamed from: c */
    public Button f80938c;

    /* renamed from: d */
    public Button f80939d;

    /* renamed from: e */
    public ImageView f80940e;

    /* renamed from: f */
    public ProgressBar f80941f;

    /* renamed from: g */
    public Intent f80942g;

    /* renamed from: h */
    public Bitmap f80943h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.ImagePreviewActivity$a */
    public class ViewOnClickListenerC21921a implements View.OnClickListener {
        public ViewOnClickListenerC21921a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ImagePreviewActivity.this.onBackPressed();
            ImagePreviewActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.ImagePreviewActivity$b */
    public class ViewOnClickListenerC21922b implements View.OnClickListener {
        public ViewOnClickListenerC21922b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ImagePreviewActivity imagePreviewActivity = ImagePreviewActivity.this;
            imagePreviewActivity.setResult(-1, imagePreviewActivity.f80942g);
            ImagePreviewActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.ImagePreviewActivity$c */
    public class C21923c implements ImageLoadingListener {

        /* renamed from: a */
        public final /* synthetic */ String f80946a;

        public C21923c(final String val$savePath) {
            this.f80946a = val$savePath;
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingCancelled(String arg0, View arg1) {
            ImagePreviewActivity.this.f80941f.setVisibility(8);
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String arg0, View arg1, Bitmap bitmap) throws IOException {
            ImagePreviewActivity.this.f80941f.setVisibility(8);
            ImagePreviewActivity.this.f80940e.setImageBitmap(bitmap);
            if (this.f80946a != null) {
                File file = new File(this.f80946a);
                if (file.exists()) {
                    return;
                }
                ImagePreviewActivity.this.m87548g5(bitmap, file);
                ImagePreviewActivity.this.m87544f5(file);
            }
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingFailed(String arg0, View arg1, FailReason arg2) {
            ImagePreviewActivity.this.f80941f.setVisibility(8);
            C6518a.m23605j(ImagePreviewActivity.this, C25727R.string.loading_failed).m23623s();
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingStarted(String arg0, View arg1) {
            ImagePreviewActivity.this.f80941f.setVisibility(0);
        }
    }

    /* renamed from: g5 */
    public boolean m87548g5(Bitmap bitmap, File saveFile) throws IOException {
        if (bitmap != null && saveFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(saveFile);
                bitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                m87544f5(saveFile);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m87544f5(File file) {
        if (file == null) {
            return;
        }
        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
    }

    /* renamed from: b5 */
    public final void m87545b5() {
        this.f80941f = (ProgressBar) findViewById(C8207R.id.pbLoading);
        this.f80940e = (ImageView) findViewById(C8207R.id.ivSeletedImage);
        Button button = (Button) findViewById(C8207R.id.ibtnGoBack);
        this.f80938c = button;
        button.setOnClickListener(new ViewOnClickListenerC21921a());
        Button button2 = (Button) findViewById(C8207R.id.btnSubmit);
        this.f80939d = button2;
        button2.setOnClickListener(new ViewOnClickListenerC21922b());
    }

    /* renamed from: c5 */
    public final void m87546c5(Uri imageUri, final String savePath) {
        if (imageUri == null) {
            C6518a.m23606k(this, "图片地址为空").m23623s();
        } else {
            this.f80937b.loadImage(imageUri.toString(), new DisplayImageOptions.Builder().cacheInMemory(false).cacheOnDisk(false).build(), new C21923c(savePath));
        }
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m87547e5(Intent intent) {
        Uri data = intent.getData();
        String stringExtra = intent.getStringExtra("flag");
        String stringExtra2 = intent.getStringExtra(f80936k);
        if (data == null && C26117w.m106865q(stringExtra2)) {
            return;
        }
        if (f80934i.equals(intent.getAction())) {
            this.f80939d.setVisibility(8);
        }
        if (!C26117w.m106865q(stringExtra2)) {
            this.f80943h = NBSBitmapFactoryInstrumentation.decodeFile(stringExtra2);
            this.f80941f.setVisibility(8);
            Bitmap bitmap = this.f80943h;
            if (bitmap != null) {
                this.f80940e.setImageBitmap(bitmap);
                return;
            } else if (data == null) {
                C6518a.m23605j(this, C25727R.string.loading_failed).m23623s();
                return;
            } else {
                m87546c5(data, stringExtra);
                return;
            }
        }
        m87546c5(data, stringExtra);
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_image_preview);
        this.f80937b = ImageLoader.getInstance();
        this.f80942g = getIntent();
        m87545b5();
        m87547e5(this.f80942g);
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
