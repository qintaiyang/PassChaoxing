package com.chaoxing.aivoiceui.p176ui.share;

import a5.d;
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
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.chaoxing.aivoiceui.p176ui.share.ShareImagePreviewActivity;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import p382w4.C7687j;
import p402y4.C7811c;
import r40.g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShareImagePreviewActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f17053a;

    /* renamed from: b */
    public AiToolbar f17054b;

    /* renamed from: c */
    public SubsamplingScaleImageView f17055c;

    /* renamed from: d */
    public TextView f17056d;

    /* renamed from: e */
    public ImageView f17057e;

    /* renamed from: f */
    public Uri f17058f;

    /* renamed from: g */
    public final SubsamplingScaleImageView.OnImageEventListener f17059g = new C5608a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.ShareImagePreviewActivity$a */
    public class C5608a extends SubsamplingScaleImageView.DefaultOnImageEventListener {
        public C5608a() {
        }

        public void onReady() {
            float width = (ShareImagePreviewActivity.this.f17055c.getWidth() * 1.0f) / ShareImagePreviewActivity.this.f17055c.getSWidth();
            PointF pointF = new PointF(ShareImagePreviewActivity.this.f17055c.getSWidth() / 2.0f, 0.0f);
            ShareImagePreviewActivity.this.f17055c.setMaxScale(width);
            ShareImagePreviewActivity.this.f17055c.setMinScale(width);
            ShareImagePreviewActivity.this.f17055c.setScaleAndCenter(width, pointF);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m18772U4(ShareImagePreviewActivity shareImagePreviewActivity, Boolean bool) {
        if (bool != Boolean.TRUE) {
            shareImagePreviewActivity.getClass();
            C5138i.m15596j(shareImagePreviewActivity, C5421R.string.cxai_permission_storage_failed).m15614s();
        } else {
            C7687j.m25166u(shareImagePreviewActivity, shareImagePreviewActivity.f17058f);
            C5138i.m15596j(shareImagePreviewActivity, C5421R.string.cxai_image_save_to_gallery).m15614s();
            EventBus.getDefault().post(AiCheckEvent.m16998a());
            shareImagePreviewActivity.onBackPressed();
        }
    }

    /* renamed from: f5 */
    public static void m18774f5(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) ShareImagePreviewActivity.class);
        intent.putExtra("image_uri", uri);
        context.startActivity(intent);
    }

    private void initView() {
        this.f17053a = (RelativeLayout) findViewById(C5421R.id.rl_root);
        this.f17054b = (AiToolbar) findViewById(C5421R.id.toolbar);
        this.f17055c = findViewById(C5421R.id.iv_image);
        this.f17056d = (TextView) findViewById(C5421R.id.tv_save_image);
        this.f17057e = (ImageView) findViewById(C5421R.id.iv_color_bg);
        this.f17054b.setCallback(new AiToolbar.InterfaceC5617a() { // from class: t8.b
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view) {
                this.f22822a.m18776a5(aiToolbar, view);
            }
        });
        this.f17056d.setOnClickListener(this);
        this.f17055c.setOnImageEventListener(this.f17059g);
    }

    private void setSystemUI() {
        ViewCompat.setOnApplyWindowInsetsListener(this.f17053a, new OnApplyWindowInsetsListener() { // from class: t8.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ShareImagePreviewActivity.m18769O4(this.f22824a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: X4 */
    public final void m18775X4() {
        new Handler().postDelayed(new Runnable() { // from class: t8.a
            @Override // java.lang.Runnable
            public final void run() {
                EventBus.getDefault().post(AiCheckEvent.m16998a());
            }
        }, 400L);
    }

    /* renamed from: b5 */
    public final void m18777b5() {
        new C7811c(this).m25794q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new g() { // from class: t8.c
            public final void accept(Object obj) {
                ShareImagePreviewActivity.m18772U4(this.f22823a, (Boolean) obj);
            }
        });
    }

    /* renamed from: c5 */
    public final void m18778c5() {
        this.f17055c.setMinimumScaleType(3);
        Uri uri = (Uri) getIntent().getParcelableExtra("image_uri");
        this.f17058f = uri;
        if (uri != null) {
            this.f17055c.setImage(ImageSource.uri(uri));
        }
    }

    /* renamed from: e5 */
    public final void m18779e5() {
        this.f17054b.setTitle(getString(C5421R.string.cxai_share_big_image));
        this.f17054b.setLeftImage(C5421R.drawable.cxai_ic_close);
        this.f17054b.getTagView().setVisibility(8);
        this.f17057e.setVisibility(d.e().m15749k().m15797a() ? 8 : 0);
    }

    /* renamed from: O4 */
    public static /* synthetic */ WindowInsetsCompat m18769O4(ShareImagePreviewActivity shareImagePreviewActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        shareImagePreviewActivity.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        shareImagePreviewActivity.f17053a.setPadding(0, 0, 0, insets.bottom);
        if (d.e().m15749k().m15797a()) {
            shareImagePreviewActivity.f17054b.setPadding(insets.left, insets.f24885top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    private void init() {
        setSystemUI();
        m18779e5();
        m18778c5();
    }

    /* renamed from: a5 */
    public final void m18776a5(AiToolbar aiToolbar, View view) {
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
        if (view == this.f17056d) {
            m18777b5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(C5421R.layout.cxai_activity_share_image_preview);
        initView();
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i9);
        return super.onKeyDown(i9, keyEvent);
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
