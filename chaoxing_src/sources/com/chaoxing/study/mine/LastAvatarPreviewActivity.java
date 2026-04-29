package com.chaoxing.study.mine;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.photoview.PhotoView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1089xk.C41427m;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LastAvatarPreviewActivity extends AppCompatActivity {

    /* renamed from: a */
    public String[] f93559a;

    /* renamed from: b */
    public Toolbar f93560b;

    /* renamed from: c */
    public PhotoView f93561c;

    /* renamed from: d */
    public Button f93562d;

    /* renamed from: e */
    public boolean f93563e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.LastAvatarPreviewActivity$a */
    public class C24573a extends OnBackPressedCallback {
        public C24573a(boolean enabled) {
            super(enabled);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            LastAvatarPreviewActivity.this.m100506c5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.LastAvatarPreviewActivity$b */
    public class GestureDetectorOnDoubleTapListenerC24574b implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(@NonNull MotionEvent e11) {
            return false;
        }

        public GestureDetectorOnDoubleTapListenerC24574b() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            if (LastAvatarPreviewActivity.this.f93561c.getScale() < 2.0f) {
                LastAvatarPreviewActivity.this.f93561c.setScale(2.0f);
                return true;
            }
            LastAvatarPreviewActivity.this.f93561c.setScale(1.0f);
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NonNull MotionEvent e11) {
            LastAvatarPreviewActivity.this.m100506c5();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.LastAvatarPreviewActivity$c */
    public class ViewOnApplyWindowInsetsListenerC24575c implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f93566a;

        /* renamed from: b */
        public final /* synthetic */ Rect f93567b;

        public ViewOnApplyWindowInsetsListenerC24575c(final Rect val$toolbarPadding, final Rect val$btnApplyPadding) {
            this.f93566a = val$toolbarPadding;
            this.f93567b = val$btnApplyPadding;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsets insets) {
            Rect rect = new Rect(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(), insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            Toolbar toolbar = LastAvatarPreviewActivity.this.f93560b;
            Rect rect2 = this.f93566a;
            toolbar.setPadding(rect2.left + rect.left, rect2.top + rect.top, rect2.right + rect.right, rect2.bottom);
            Button button = LastAvatarPreviewActivity.this.f93562d;
            Rect rect3 = this.f93567b;
            button.setPadding(rect3.left, rect3.top, rect3.right, rect3.bottom + rect.bottom);
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.LastAvatarPreviewActivity$d */
    public class C24576d implements Observer<C35109t<ResponseData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.mine.LastAvatarPreviewActivity$d$a */
        public class a implements InterfaceC24070g0 {

            /* renamed from: a */
            public final /* synthetic */ C35109t f93570a;

            public a(final C35109t val$response) {
                this.f93570a = val$response;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setPic((String) ((ResponseData) this.f93570a.m139286g()).data);
                return true;
            }
        }

        public C24576d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<String>> response) {
            if (response.isSuccessful()) {
                if (response.m139286g().status == 1) {
                    AccountManager.m97946E().m98006X0(new a(response));
                    LastAvatarPreviewActivity.this.f93563e = true;
                } else {
                    LastAvatarPreviewActivity.this.f93562d.setEnabled(true);
                }
                C6518a.m23606k(LastAvatarPreviewActivity.this, response.m139286g().message).m23623s();
                return;
            }
            LastAvatarPreviewActivity.this.f93562d.setEnabled(true);
            C6518a.m23605j(LastAvatarPreviewActivity.this, C8207R.string.personal_update_avatar_failed).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m100506c5() {
        setResult(this.f93563e ? -1 : 0);
        finish();
    }

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(C8207R.id.toolbar);
        this.f93560b = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.mine.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LastAvatarPreviewActivity.m100500Q4(this.f93945a, view);
            }
        });
        PhotoView photoView = (PhotoView) findViewById(C8207R.id.ivAvatar);
        this.f93561c = photoView;
        photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f93561c.setMinimumScale(1.0f);
        this.f93561c.setMaximumScale(2.0f);
        this.f93561c.setOnDoubleTapListener(new GestureDetectorOnDoubleTapListenerC24574b());
        Button button = (Button) findViewById(C8207R.id.btnApply);
        this.f93562d = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.mine.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f93946a.m100507b5(view);
            }
        });
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC24575c(new Rect(this.f93560b.getPaddingLeft(), this.f93560b.getPaddingTop(), this.f93560b.getPaddingRight(), this.f93560b.getPaddingBottom()), new Rect(this.f93562d.getPaddingLeft(), this.f93562d.getPaddingTop(), this.f93562d.getPaddingRight(), this.f93562d.getPaddingBottom())));
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m100500Q4(LastAvatarPreviewActivity lastAvatarPreviewActivity, View view) {
        lastAvatarPreviewActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lastAvatarPreviewActivity.getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setSystemUI() {
        Window window = getWindow();
        boolean z11 = true;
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
        if ((getResources().getConfiguration().uiMode & 48) != 32) {
            z11 = false;
        }
        insetsController.setAppearanceLightStatusBars(!z11);
        insetsController.setAppearanceLightNavigationBars(z11);
    }

    /* renamed from: b5 */
    public final void m100507b5(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        this.f93562d.setEnabled(false);
        C41427m.m167723a(this.f93559a[1]).observe(this, new C24576d());
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_last_avatar_preview);
        setSystemUI();
        this.f93559a = getIntent().getStringArrayExtra("lastAvatar");
        initView();
        ComponentCallbacks2C5403c.m17355F(this.f93561c).load(ImageUrlBuilder.m98169l(this.f93559a[0]).m98176g().m98171b()).mo18332v0(Integer.MIN_VALUE).m17547m1(this.f93561c);
        getOnBackPressedDispatcher().addCallback(new C24573a(true));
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
