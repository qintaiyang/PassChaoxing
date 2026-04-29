package com.chaoxing.reader.epub;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.util.C23881f;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ShowImageActivity extends AppCompatActivity {

    /* renamed from: c */
    public static final String f87855c = "filePath";

    /* renamed from: a */
    public SubsamplingScaleImageView f87856a;

    /* renamed from: b */
    public String f87857b;

    /* renamed from: O4 */
    public static /* synthetic */ void m95335O4(ShowImageActivity showImageActivity, View view) {
        showImageActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        showImageActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: Q4 */
    public final void m95336Q4(final File file) {
        if (!isFinishing() && file != null && file.exists()) {
            this.f87857b = file.getAbsolutePath();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDensity = 2;
            this.f87856a.setImage(ImageSource.bitmap(NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath(), options)));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(C23502R.anim.lib_reader_popup_alpha_in, C23502R.anim.lib_reader_popup_alpha_out);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        C23881f.m97066y(this, false, true);
        super.onCreate(savedInstanceState);
        setContentView(C23502R.layout.lib_reader_activity_show_image);
        this.f87856a = (SubsamplingScaleImageView) findViewById(C23502R.id.iv_reader);
        String stringExtra = getIntent().getStringExtra("filePath");
        this.f87857b = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            onBackPressed();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m95336Q4(new File(this.f87857b));
            this.f87856a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.b2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShowImageActivity.m95335O4(this.f87981a, view);
                }
            });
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
