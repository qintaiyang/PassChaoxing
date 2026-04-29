package com.chaoxing.aivoiceui.p209ui.share;

import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.chaoxing.aivoiceui.p209ui.share.ShareImagePreviewActivity;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import p006a5.C0094d;
import p1038w4.C41127j;
import p1110y4.C41540c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShareImagePreviewActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f18780a;

    /* renamed from: b */
    public AiToolbar f18781b;

    /* renamed from: c */
    public SubsamplingScaleImageView f18782c;

    /* renamed from: d */
    public TextView f18783d;

    /* renamed from: e */
    public ImageView f18784e;

    /* renamed from: f */
    public Uri f18785f;

    /* renamed from: g */
    public final SubsamplingScaleImageView.OnImageEventListener f18786g = new C6134a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.ShareImagePreviewActivity$a */
    public class C6134a extends SubsamplingScaleImageView.DefaultOnImageEventListener {
        public C6134a() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.DefaultOnImageEventListener, com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onReady() {
            float width = (ShareImagePreviewActivity.this.f18782c.getWidth() * 1.0f) / ShareImagePreviewActivity.this.f18782c.getSWidth();
            PointF pointF = new PointF(ShareImagePreviewActivity.this.f18782c.getSWidth() / 2.0f, 0.0f);
            ShareImagePreviewActivity.this.f18782c.setMaxScale(width);
            ShareImagePreviewActivity.this.f18782c.setMinScale(width);
            ShareImagePreviewActivity.this.f18782c.setScaleAndCenter(width, pointF);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m22011U4(ShareImagePreviewActivity shareImagePreviewActivity, Boolean bool) {
        if (bool != Boolean.TRUE) {
            shareImagePreviewActivity.getClass();
            C5664i.m18856j(shareImagePreviewActivity, C5947R.string.cxai_permission_storage_failed).m18874s();
        } else {
            C41127j.m166309u(shareImagePreviewActivity, shareImagePreviewActivity.f18785f);
            C5664i.m18856j(shareImagePreviewActivity, C5947R.string.cxai_image_save_to_gallery).m18874s();
            EventBus.getDefault().post(AiCheckEvent.m20257a());
            shareImagePreviewActivity.onBackPressed();
        }
    }

    /* renamed from: f5 */
    public static void m22013f5(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) ShareImagePreviewActivity.class);
        intent.putExtra("image_uri", uri);
        context.startActivity(intent);
    }

    private void initView() {
        this.f18780a = (RelativeLayout) findViewById(C5947R.id.rl_root);
        this.f18781b = (AiToolbar) findViewById(C5947R.id.toolbar);
        this.f18782c = (SubsamplingScaleImageView) findViewById(C5947R.id.iv_image);
        this.f18783d = (TextView) findViewById(C5947R.id.tv_save_image);
        this.f18784e = (ImageView) findViewById(C5947R.id.iv_color_bg);
        this.f18781b.setCallback(new AiToolbar.InterfaceC6143a() { // from class: t8.b
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view) {
                this.f146537a.m22015a5(aiToolbar, view);
            }
        });
        this.f18783d.setOnClickListener(this);
        this.f18782c.setOnImageEventListener(this.f18786g);
    }

    private void setSystemUI() {
        ViewCompat.setOnApplyWindowInsetsListener(this.f18780a, new OnApplyWindowInsetsListener() { // from class: t8.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ShareImagePreviewActivity.m22008O4(this.f146539a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: X4 */
    public final void m22014X4() {
        new Handler().postDelayed(new Runnable() { // from class: t8.a
            @Override // java.lang.Runnable
            public final void run() {
                EventBus.getDefault().post(AiCheckEvent.m20257a());
            }
        }, 400L);
    }

    /* renamed from: b5 */
    public final void m22016b5() {
        new C41540c(this).m168057q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: t8.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ShareImagePreviewActivity.m22011U4(this.f146538a, (Boolean) obj);
            }
        });
    }

    /* renamed from: c5 */
    public final void m22017c5() {
        this.f18782c.setMinimumScaleType(3);
        Uri uri = (Uri) getIntent().getParcelableExtra("image_uri");
        this.f18785f = uri;
        if (uri != null) {
            this.f18782c.setImage(ImageSource.uri(uri));
        }
    }

    /* renamed from: e5 */
    public final void m22018e5() {
        this.f18781b.setTitle(getString(C5947R.string.cxai_share_big_image));
        this.f18781b.setLeftImage(C5947R.drawable.cxai_ic_close);
        this.f18781b.getTagView().setVisibility(8);
        this.f18784e.setVisibility(C0094d.m405e().m19009k().m19057a() ? 8 : 0);
    }

    /* renamed from: O4 */
    public static /* synthetic */ WindowInsetsCompat m22008O4(ShareImagePreviewActivity shareImagePreviewActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        shareImagePreviewActivity.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        shareImagePreviewActivity.f18780a.setPadding(0, 0, 0, insets.bottom);
        if (C0094d.m405e().m19009k().m19057a()) {
            shareImagePreviewActivity.f18781b.setPadding(insets.left, insets.f152649top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    private void init() {
        setSystemUI();
        m22018e5();
        m22017c5();
    }

    /* renamed from: a5 */
    public final void m22015a5(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18783d) {
            m22016b5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(C5947R.layout.cxai_activity_share_image_preview);
        initView();
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
