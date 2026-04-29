package com.chaoxing.aivoiceui.image;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.image.AiImagePreviewActivity;
import com.chaoxing.aivoiceui.image.photoview.PhotoView;
import com.chaoxing.aivoiceui.image.photoview.ViewOnTouchListenerC5974b;
import com.chaoxing.aivoiceui.p209ui.view.AiPanelOptionItem;
import com.chaoxing.aivoiceui.p209ui.view.C6144a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p005a4.InterfaceC0070f;
import p1038w4.C41127j;
import p1110y4.C41540c;
import p1144z3.AbstractC41852e;
import p1144z3.InterfaceC41863p;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiImagePreviewActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public ConstraintLayout f17475a;

    /* renamed from: b */
    public ImageView f17476b;

    /* renamed from: c */
    public PhotoView f17477c;

    /* renamed from: d */
    public View f17478d;

    /* renamed from: e */
    public TextView f17479e;

    /* renamed from: f */
    public FrameLayout f17480f;

    /* renamed from: g */
    public FrameLayout f17481g;

    /* renamed from: h */
    public FrameLayout f17482h;

    /* renamed from: i */
    public Uri f17483i;

    /* renamed from: j */
    public Uri f17484j;

    /* renamed from: k */
    public Bitmap f17485k;

    /* renamed from: l */
    public String f17486l = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.AiImagePreviewActivity$a */
    public class ViewOnApplyWindowInsetsListenerC5950a implements View.OnApplyWindowInsetsListener {
        public ViewOnApplyWindowInsetsListenerC5950a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            if (AiImagePreviewActivity.this.f17475a != null) {
                AiImagePreviewActivity.this.f17475a.setPadding(0, windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
            }
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.AiImagePreviewActivity$b */
    public class C5951b implements C6144a.e {
        public C5951b() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.view.C6144a.e
        /* renamed from: a */
        public void mo20290a(AiPanelOptionItem aiPanelOptionItem) {
            AiImagePreviewActivity.this.m20276h5(aiPanelOptionItem);
        }

        @Override // com.chaoxing.aivoiceui.p209ui.view.C6144a.e
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.AiImagePreviewActivity$c */
    public class C5952c extends AbstractC41852e<Bitmap> {
        public C5952c() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            AiImagePreviewActivity aiImagePreviewActivity = AiImagePreviewActivity.this;
            aiImagePreviewActivity.f17485k = aiImagePreviewActivity.m20275g5(bitmap, aiImagePreviewActivity.f17486l);
            AiImagePreviewActivity.this.f17477c.setImageBitmap(AiImagePreviewActivity.this.f17485k);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: f */
        public void mo17499f(@Nullable Drawable drawable) {
            AiImagePreviewActivity.this.f17477c.setImageDrawable(drawable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.AiImagePreviewActivity$d */
    public class C5953d implements InterfaceC5575g<File> {
        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object obj, InterfaceC41863p<File> interfaceC41863p, DataSource dataSource, boolean z11) {
            if (file != null && file.isFile() && file.exists()) {
                AiImagePreviewActivity.this.m20281q5(Uri.fromFile(file));
            } else {
                AiImagePreviewActivity.this.f17478d.setVisibility(0);
            }
            return false;
        }

        public C5953d() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException glideException, Object obj, InterfaceC41863p<File> interfaceC41863p, boolean z11) {
            AiImagePreviewActivity.this.f17478d.setVisibility(0);
            return false;
        }
    }

    /* renamed from: A5 */
    public static void m20262A5(Context context, Uri uri) {
        m20263C5(context, uri, null);
    }

    /* renamed from: C5 */
    public static void m20263C5(Context context, Uri uri, String str) {
        Intent intent = new Intent(context, (Class<?>) AiImagePreviewActivity.class);
        intent.putExtra("image_uri", uri);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("watermark_text", str);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m20264O4(AiImagePreviewActivity aiImagePreviewActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            aiImagePreviewActivity.m20287x5();
        } else {
            aiImagePreviewActivity.getClass();
            C5664i.m18856j(aiImagePreviewActivity, C5947R.string.cxai_permission_storage_failed).m18874s();
        }
    }

    private void initView() {
        this.f17475a = (ConstraintLayout) findViewById(C5947R.id.cl_container);
        this.f17476b = (ImageView) findViewById(C5947R.id.iv_back);
        this.f17477c = (PhotoView) findViewById(C5947R.id.view_photo);
        this.f17478d = findViewById(C5947R.id.rl_error_view);
        this.f17479e = (TextView) findViewById(C5947R.id.tv_retry);
        this.f17480f = (FrameLayout) findViewById(C5947R.id.fl_save);
        this.f17481g = (FrameLayout) findViewById(C5947R.id.fl_share);
        this.f17482h = (FrameLayout) findViewById(C5947R.id.fl_more);
        this.f17476b.setOnClickListener(this);
        this.f17477c.setOnViewTapListener(new ViewOnTouchListenerC5974b.g() { // from class: d7.a
            @Override // com.chaoxing.aivoiceui.image.photoview.ViewOnTouchListenerC5974b.g
            /* renamed from: e */
            public final void mo20486e(View view, float f11, float f12) {
                this.f125422a.finish();
            }
        });
        this.f17479e.setOnClickListener(this);
        this.f17480f.setOnClickListener(this);
        this.f17481g.setOnClickListener(this);
        this.f17482h.setOnClickListener(this);
    }

    /* renamed from: g5 */
    public final Bitmap m20275g5(Bitmap bitmap, String str) {
        if (bitmap != null && !TextUtils.isEmpty(str)) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setColor(-1);
                paint.setTextSize((int) C5659d.m18810a(this, 10.0f));
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                paint2.setColor(-1);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth((int) C5659d.m18810a(this, 1.0f));
                Rect rect = new Rect();
                paint.getTextBounds(str, 0, str.length(), rect);
                int iM18810a = (int) C5659d.m18810a(this, 12.0f);
                int iM18810a2 = (int) C5659d.m18810a(this, 4.0f);
                int i11 = iM18810a2 * 2;
                float fWidth = rect.width() + i11;
                float fHeight = rect.height() + i11;
                float width = bitmap.getWidth() - iM18810a;
                float height = bitmap.getHeight() - iM18810a;
                float f11 = width - fWidth;
                float f12 = height - fHeight;
                RectF rectF = new RectF(f11, f12, width, height);
                float fM18810a = C5659d.m18810a(this, 4.0f);
                canvas.drawRoundRect(rectF, fM18810a, fM18810a, paint2);
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f13 = fontMetrics.descent;
                float f14 = fontMetrics.ascent;
                canvas.drawText(str, f11 + iM18810a2, (f12 + ((fHeight - (f13 - f14)) / 2.0f)) - f14, paint);
                return bitmapCreateBitmap;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return bitmap;
    }

    /* renamed from: j5 */
    public final AiPanelOptionItem m20278j5(String str, int i11) {
        AiPanelOptionItem aiPanelOptionItem = new AiPanelOptionItem();
        aiPanelOptionItem.setTitle(str);
        aiPanelOptionItem.setIcon(i11);
        return aiPanelOptionItem;
    }

    /* renamed from: l5 */
    public final List<AiPanelOptionItem> m20279l5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m20278j5(getResources().getString(C5947R.string.cxai_save_image_to_gallery), C5947R.drawable.cxai_ic_option_save));
        arrayList.add(m20278j5(getResources().getString(C5947R.string.cxai_save_cloud), C5947R.drawable.cxai_ic_option_cloud));
        arrayList.add(m20278j5(getResources().getString(C5947R.string.cxai_forward_shard), C5947R.drawable.cxai_ic_option_share));
        arrayList.add(m20278j5(getResources().getString(C5947R.string.cxai_forward_copy), C5947R.drawable.cxai_ic_option_copy));
        arrayList.add(m20278j5(getString(C5947R.string.cxai_ocr_text_recognition), C5947R.drawable.cxai_ic_option_ocr));
        arrayList.add(m20278j5(getResources().getString(C5947R.string.cxai_topic_Report), C5947R.drawable.cxai_ic_option_report));
        return arrayList;
    }

    /* renamed from: n5 */
    public final void m20280n5(Uri uri) {
        if (uri == null) {
            this.f17478d.setVisibility(0);
            return;
        }
        this.f17478d.setVisibility(8);
        String scheme = uri.getScheme();
        if (TextUtils.equals(scheme, "http") || TextUtils.equals(scheme, "https")) {
            m20282s5(uri);
        } else {
            m20281q5(uri);
        }
    }

    /* renamed from: q5 */
    public final void m20281q5(Uri uri) {
        this.f17484j = uri;
        ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17509k(uri).mo17535b(new C5576h().mo18336x0(C5947R.drawable.cxai_ic_image_preview_default).mo18261C()).m17544j1(new C5952c());
    }

    /* renamed from: w5 */
    public final void m20286w5() {
        new C41540c(this).m168057q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: d7.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AiImagePreviewActivity.m20264O4(this.f125423a, (Boolean) obj);
            }
        });
    }

    /* renamed from: x5 */
    public final void m20287x5() {
        Bitmap bitmap = this.f17485k;
        if (bitmap != null) {
            C41127j.m166307s(this, bitmap);
            C5664i.m18856j(this, C5947R.string.cxai_image_save_to_gallery).m18874s();
            return;
        }
        Uri uri = this.f17484j;
        if (uri != null) {
            C41127j.m166309u(this, uri);
            C5664i.m18856j(this, C5947R.string.cxai_image_save_to_gallery).m18874s();
        }
    }

    /* renamed from: z5 */
    public final void m20289z5() {
        C6144a c6144a = new C6144a();
        c6144a.m22140p(this, this.f17477c, m20279l5(), false);
        c6144a.m22139o(new C5951b());
    }

    private void initData() {
        this.f17483i = (Uri) getIntent().getParcelableExtra("image_uri");
        String stringExtra = getIntent().getStringExtra("watermark_text");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f17486l = stringExtra;
        } else {
            this.f17486l = getString(C5947R.string.cxai_aigc_tip);
        }
        m20280n5(this.f17483i);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    /* renamed from: h5 */
    public final void m20276h5(AiPanelOptionItem aiPanelOptionItem) {
        if (Objects.equals(getResources().getString(C5947R.string.cxai_save_image_to_gallery), aiPanelOptionItem.getTitle())) {
            m20286w5();
            return;
        }
        if (Objects.equals(getResources().getString(C5947R.string.cxai_save_cloud), aiPanelOptionItem.getTitle())) {
            m20285v5();
            return;
        }
        if (Objects.equals(getResources().getString(C5947R.string.cxai_forward_shard), aiPanelOptionItem.getTitle())) {
            m20288y5();
            return;
        }
        if (Objects.equals(getResources().getString(C5947R.string.cxai_forward_copy), aiPanelOptionItem.getTitle())) {
            m20277i5();
        } else if (Objects.equals(getString(C5947R.string.cxai_ocr_text_recognition), aiPanelOptionItem.getTitle())) {
            m20283t5();
        } else if (Objects.equals(getResources().getString(C5947R.string.cxai_topic_Report), aiPanelOptionItem.getTitle())) {
            m20284u5();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17476b) {
            finish();
        } else if (view == this.f17480f) {
            m20286w5();
        } else if (view == this.f17481g) {
            m20288y5();
        } else if (view == this.f17482h) {
            m20289z5();
        } else if (view == this.f17479e) {
            m20280n5(this.f17483i);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        super.onCreate(bundle);
        setContentView(C5947R.layout.cxai_activity_image_preview);
        if (Build.VERSION.SDK_INT >= 23) {
            setSystemUI();
        }
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.f17485k;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f17485k.recycle();
            this.f17485k = null;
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

    /* renamed from: s5 */
    public final void m20282s5(Uri uri) {
        ComponentCallbacks2C5403c.m17357H(this).mo17562A().mo17550o1(new C5953d()).mo17509k(uri).m17518A1();
    }

    @RequiresApi(api = 23)
    public final void setSystemUI() {
        Window window = getWindow();
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 5888);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        decorView.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC5950a());
    }

    /* renamed from: i5 */
    public final void m20277i5() {
    }

    /* renamed from: t5 */
    public final void m20283t5() {
    }

    /* renamed from: u5 */
    public final void m20284u5() {
    }

    /* renamed from: v5 */
    public final void m20285v5() {
    }

    /* renamed from: y5 */
    public final void m20288y5() {
    }
}
