package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.photoview.PhotoView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p005a4.InterfaceC0070f;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserAvatarViewerActivity extends BaseActivity implements InterfaceC2930m {

    /* renamed from: a */
    public Bundle f55409a;

    /* renamed from: b */
    public String f55410b;

    /* renamed from: c */
    public RelativeLayout f55411c;

    /* renamed from: d */
    public PhotoView f55412d;

    /* renamed from: e */
    public ProgressBar f55413e;

    /* renamed from: f */
    public View f55414f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$a */
    public class GestureDetectorOnDoubleTapListenerC15757a implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e11) {
            return false;
        }

        public GestureDetectorOnDoubleTapListenerC15757a() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            if (UserAvatarViewerActivity.this.f55412d.getScale() < 2.0f) {
                UserAvatarViewerActivity.this.f55412d.setScale(2.0f);
                return true;
            }
            UserAvatarViewerActivity.this.f55412d.setScale(1.0f);
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            UserAvatarViewerActivity.this.finish();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$b */
    public class C15758b implements Observer<InterfaceC2930m.a> {
        public C15758b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            if (UserAvatarViewerActivity.this.f55414f != null) {
                UserAvatarViewerActivity.this.f55414f.setPadding(UserAvatarViewerActivity.this.f55414f.getPaddingLeft(), UserAvatarViewerActivity.this.f55414f.getPaddingTop(), UserAvatarViewerActivity.this.f55414f.getPaddingRight(), insets.f2962a.bottom);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$c */
    public class C15759c extends AbstractC41861n<Bitmap> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$c$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                UserAvatarViewerActivity.this.m60949e5();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15759c() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            if (UserAvatarViewerActivity.this.isFinishing()) {
                return;
            }
            UserAvatarViewerActivity.this.f55413e.setVisibility(8);
            if (resource == null || resource.isRecycled() || UserAvatarViewerActivity.this.f55412d == null) {
                return;
            }
            UserAvatarViewerActivity.this.f55412d.setImageBitmap(resource);
            UserAvatarViewerActivity.this.f55412d.setScaleType(ImageView.ScaleType.FIT_CENTER);
            UserAvatarViewerActivity.this.m60950f5(resource);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(@Nullable Drawable placeholder) {
            UserAvatarViewerActivity.this.f55412d.setOnClickListener(null);
            UserAvatarViewerActivity.this.f55412d.setBackgroundColor(UserAvatarViewerActivity.this.getResources().getColor(R.color.transparent));
            UserAvatarViewerActivity.this.f55413e.setVisibility(0);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            if (UserAvatarViewerActivity.this.isFinishing()) {
                return;
            }
            UserAvatarViewerActivity.this.f55413e.setVisibility(8);
            UserAvatarViewerActivity.this.f55412d.setBackgroundResource(C8207R.drawable.ic_default_image_load_failed);
            UserAvatarViewerActivity.this.f55412d.setOnClickListener(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$d */
    public class ViewOnLongClickListenerC15760d implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f55419a;

        public ViewOnLongClickListenerC15760d(final Bitmap val$bitmap) {
            this.f55419a = val$bitmap;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            Bitmap bitmap = this.f55419a;
            if (bitmap != null && !bitmap.isRecycled()) {
                UserAvatarViewerActivity.this.m60951g5(this.f55419a);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$e */
    public class C15761e implements Observer<InterfaceC2930m.a> {

        /* renamed from: a */
        public final /* synthetic */ View f55421a;

        /* renamed from: b */
        public final /* synthetic */ int f55422b;

        public C15761e(final View val$menu, final int val$paddingBottom) {
            this.f55421a = val$menu;
            this.f55422b = val$paddingBottom;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            View view = this.f55421a;
            view.setPadding(view.getPaddingLeft(), this.f55421a.getPaddingTop(), this.f55421a.getPaddingRight(), this.f55422b + insets.f2962a.bottom);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$f */
    public class C15762f implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ Observer f55424a;

        public C15762f(final Observer val$observer) {
            this.f55424a = val$observer;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            UserAvatarViewerActivity.this.mo4115L0().removeObserver(this.f55424a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$g */
    public class ViewOnClickListenerC15763g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f55426a;

        public ViewOnClickListenerC15763g(final PopupWindow val$pw) {
            this.f55426a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f55426a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f55426a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$h */
    public class ViewOnClickListenerC15764h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f55428a;

        /* renamed from: b */
        public final /* synthetic */ Bitmap f55429b;

        public ViewOnClickListenerC15764h(final PopupWindow val$pw, final Bitmap val$bitmap) {
            this.f55428a = val$pw;
            this.f55429b = val$bitmap;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f55428a.dismiss();
            C26119y.m106939o0(UserAvatarViewerActivity.this, this.f55429b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.UserAvatarViewerActivity$i */
    public class ViewOnClickListenerC15765i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f55431a;

        public ViewOnClickListenerC15765i(final PopupWindow val$pw) {
            this.f55431a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f55431a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.f55414f = findViewById(C8207R.id.viewContainer);
        this.f55411c = (RelativeLayout) findViewById(C8207R.id.rlContainer);
        this.f55411c.startAnimation(AnimationUtils.loadAnimation(this, C8207R.anim.scale_user_avatar));
        this.f55412d = (PhotoView) findViewById(C8207R.id.ivImage);
        this.f55413e = (ProgressBar) findViewById(C8207R.id.pbLoading);
        this.f55412d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f55412d.setMinimumScale(1.0f);
        this.f55412d.setMaximumScale(2.0f);
        this.f55412d.setOnDoubleTapListener(new GestureDetectorOnDoubleTapListenerC15757a());
        m60949e5();
    }

    /* renamed from: c5 */
    public final void m60948c5(boolean enable) {
        if (enable) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
            return;
        }
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
        getWindow().clearFlags(512);
    }

    /* renamed from: e5 */
    public final void m60949e5() {
        this.f55410b = ImageUrlBuilder.m98169l(this.f55410b).m98176g().m98171b();
        ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17535b(new C5576h().mo18261C().mo18332v0(Integer.MIN_VALUE)).load(this.f55410b).m17544j1(new C15759c());
    }

    /* renamed from: f5 */
    public final void m60950f5(final Bitmap bitmap) {
        this.f55412d.setOnLongClickListener(new ViewOnLongClickListenerC15760d(bitmap));
    }

    private void setSystemUI() {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        mo4116Z1(window.getDecorView());
        window.getDecorView().setSystemUiVisibility(1792);
        mo4115L0().observe(this, new C15758b());
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m60951g5(final Bitmap bitmap) {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.pw_put_image_to_gallery, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.popmenu);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        if (Build.VERSION.SDK_INT > 29) {
            C15761e c15761e = new C15761e(viewFindViewById, viewFindViewById.getPaddingBottom());
            mo4115L0().observe(this, c15761e);
            popupWindow.setClippingEnabled(false);
            popupWindow.setOnDismissListener(new C15762f(c15761e));
        }
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC15763g(popupWindow));
        popupWindow.showAtLocation(findViewById(C8207R.id.viewContainer), 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((Button) viewInflate.findViewById(C8207R.id.btnSave)).setOnClickListener(new ViewOnClickListenerC15764h(popupWindow, bitmap));
        ((Button) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC15765i(popupWindow));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_user_avatar_viewer);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f55409a = bundleExtra;
        this.f55410b = bundleExtra.getString("imageUrl");
        initView();
        setSystemUI();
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
