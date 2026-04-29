package com.chaoxing.study.course.scanner;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Observer;
import androidx.profileinstaller.ExecutorC1856c;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.C2582a;
import androidx.window.layout.WindowLayoutInfo;
import com.chaoxing.android.cxcamera.C6205c0;
import com.chaoxing.android.cxcamera.C6212j;
import com.chaoxing.android.cxcamera.CameraOptions;
import com.chaoxing.android.cxcamera.CameraView;
import com.chaoxing.android.cxcamera.InterfaceC6218p;
import com.chaoxing.android.cxcamera.InterfaceC6219q;
import com.chaoxing.android.cxscan.C6302f;
import com.chaoxing.android.cxscan.C6306h;
import com.chaoxing.android.cxscan.Code;
import com.chaoxing.android.util.C6515e;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p509d9.C32466b;
import p781n9.C37895a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OptionScannerActivity extends AppCompatActivity {

    /* renamed from: s */
    public static final String f93502s = "id";

    /* renamed from: a */
    public Size f93503a;

    /* renamed from: b */
    public Toolbar f93504b;

    /* renamed from: c */
    public CameraView f93505c;

    /* renamed from: d */
    public OptionLocationView f93506d;

    /* renamed from: e */
    public WindowInfoTrackerCallbackAdapter f93507e;

    /* renamed from: g */
    public ActivityResultLauncher<String> f93509g;

    /* renamed from: h */
    public ActivityResultLauncher<Intent> f93510h;

    /* renamed from: i */
    public C6205c0 f93511i;

    /* renamed from: j */
    public C37895a f93512j;

    /* renamed from: k */
    public boolean f93513k;

    /* renamed from: l */
    public OptionScan f93514l;

    /* renamed from: m */
    public InterfaceC24565a f93515m;

    /* renamed from: f */
    public final C24562j f93508f = new C24562j();

    /* renamed from: n */
    public final View.OnTouchListener f93516n = new ViewOnTouchListenerC24556d();

    /* renamed from: o */
    public final InterfaceC6219q f93517o = new C24557e();

    /* renamed from: p */
    public final InterfaceC6218p f93518p = new C24560h();

    /* renamed from: q */
    public final Camera.PreviewCallback f93519q = new C24561i();

    /* renamed from: r */
    public int f93520r = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$a */
    public class ViewOnApplyWindowInsetsListenerC24553a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f93521a;

        public ViewOnApplyWindowInsetsListenerC24553a(Rect rect) {
            this.f93521a = rect;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            Toolbar toolbar = OptionScannerActivity.this.f93504b;
            int i11 = rect.left;
            Rect rect2 = this.f93521a;
            toolbar.setPadding(i11 + rect2.left, rect.top + rect2.top, rect.right + rect2.right, rect2.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$b */
    public class ViewOnClickListenerC24554b implements View.OnClickListener {
        public ViewOnClickListenerC24554b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            OptionScannerActivity.this.m100460l5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$c */
    public class C24555c implements Observer<C6306h> {
        public C24555c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6306h c6306h) {
            if (c6306h.m22825b()) {
                ArrayList arrayList = new ArrayList(Arrays.asList(c6306h.f19416a));
                ArrayList<Option> arrayList2 = new ArrayList();
                if (OptionScannerActivity.this.f93515m != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Option optionMo100473a = OptionScannerActivity.this.f93515m.mo100473a((Code) it.next());
                        if (optionMo100473a != null) {
                            arrayList2.add(optionMo100473a);
                        }
                    }
                }
                OptionScannerActivity.this.f93506d.setOptionList(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (Option option : arrayList2) {
                    if (!(option instanceof InvalidOption) && option.cardholder != null) {
                        arrayList3.add(option);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    C24568c c24568c = new C24568c(1, OptionScannerActivity.this.f93514l.m100435d(), arrayList3);
                    if (OptionScannerActivity.this.f93514l.m100438g()) {
                        OptionScannerActivity.this.f93514l.m100436e().setValue(c24568c);
                        return;
                    }
                    return;
                }
                return;
            }
            OptionScannerActivity.this.f93506d.m100428c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$d */
    public class ViewOnTouchListenerC24556d implements View.OnTouchListener {
        public ViewOnTouchListenerC24556d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (OptionScannerActivity.this.f93505c.m22239i()) {
                OptionScannerActivity.this.f93511i.m22406d(view, motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                view.performClick();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$e */
    public class C24557e implements InterfaceC6219q {
        public C24557e() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6219q
        /* renamed from: a */
        public void mo22309a(@NonNull C6212j c6212j) {
            OptionScannerActivity.this.f93511i.m22404b(c6212j);
            c6212j.m22496u0(OptionScannerActivity.this.f93519q);
            if (OptionScannerActivity.this.f93513k) {
                c6212j.m22456T();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$f */
    public class C24558f implements ActivityResultCallback<Boolean> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$f$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                OptionScannerActivity.this.f93509g.launch("android.permission.CAMERA");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$f$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", OptionScannerActivity.this.getPackageName(), null));
                OptionScannerActivity.this.f93510h.launch(intent);
            }
        }

        public C24558f() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Boolean bool) {
            if (bool == Boolean.TRUE) {
                OptionScannerActivity.this.m100462q5();
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(OptionScannerActivity.this, "android.permission.CAMERA")) {
                new MaterialAlertDialogBuilder(OptionScannerActivity.this).setTitle(C24563R.string.classroom_scanner_title_enable_permissions).setMessage((CharSequence) OptionScannerActivity.this.getString(C24563R.string.classroom_scanner_permission_camera_scan)).setCancelable(false).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new a()).create().show();
            } else {
                new MaterialAlertDialogBuilder(OptionScannerActivity.this).setTitle(C24563R.string.classroom_scanner_title_enable_permissions).setMessage((CharSequence) OptionScannerActivity.this.getString(C24563R.string.classroom_scanner_permission_settings_camera_scan)).setCancelable(false).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new b()).create().show();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$g */
    public class C24559g implements ActivityResultCallback<ActivityResult> {
        public C24559g() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            if (ContextCompat.checkSelfPermission(OptionScannerActivity.this, "android.permission.CAMERA") == 0) {
                OptionScannerActivity.this.m100462q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$h */
    public class C24560h implements InterfaceC6218p {
        public C24560h() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6218p
        /* renamed from: a */
        public void mo22310a(@Nullable Throwable th2) {
            Toast.makeText(OptionScannerActivity.this, C24563R.string.classroom_scanner_prompt_scan_open_camera_failed, 0).show();
            OptionScannerActivity.this.m100460l5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$i */
    public class C24561i implements Camera.PreviewCallback {
        public C24561i() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            if (OptionScannerActivity.this.f93513k) {
                return;
            }
            C6212j c6212jM22244n = OptionScannerActivity.this.f93505c.m22244n();
            Camera.Parameters parametersM22503y = c6212jM22244n.m22503y();
            OptionScannerActivity.this.f93512j.m22792j(new C6302f(bArr, parametersM22503y.getPreviewFormat(), new Size(parametersM22503y.getPreviewSize().width, parametersM22503y.getPreviewSize().height), OptionScannerActivity.this.m100461n5(), c6212jM22244n.m22487q(), c6212jM22244n.m22485p()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionScannerActivity$j */
    public class C24562j implements Consumer<WindowLayoutInfo> {
        public C24562j() {
        }

        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo windowLayoutInfo) {
            OptionScannerActivity.this.m100465u5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m100460l5() {
        setResult(0);
        finish();
    }

    private void init() throws IllegalArgumentException {
        this.f93507e = new WindowInfoTrackerCallbackAdapter(C2582a.m2323b(this));
        m100463s5();
        this.f93511i = new C6205c0();
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
            m100462q5();
        } else {
            this.f93509g.launch("android.permission.CAMERA");
        }
        C37895a c37895a = new C37895a();
        this.f93512j = c37895a;
        c37895a.m155880l(0, 0, 0);
        this.f93512j.m155880l(64, 0, 1);
        this.f93512j.m22787e().observe(this, new C24555c());
        this.f93515m = new C24567b(this.f93514l).m100476a();
    }

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(C24563R.id.toolbar);
        this.f93504b = toolbar;
        toolbar.setTitle(this.f93514l.m100437f());
        this.f93504b.setNavigationOnClickListener(new ViewOnClickListenerC24554b());
        CameraView cameraView = (CameraView) findViewById(C24563R.id.cameraView);
        this.f93505c = cameraView;
        cameraView.setScaleType(CameraView.ScaleType.CROP);
        this.f93505c.setOnCameraOpenedListener(this.f93517o);
        this.f93505c.setOnCameraOpenErrorListener(this.f93518p);
        this.f93505c.setOnTouchListener(this.f93516n);
        this.f93506d = (OptionLocationView) findViewById(C24563R.id.optionLocationView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public int m100461n5() {
        if (this.f93520r == -1) {
            int rotation = getWindowManager().getDefaultDisplay().getRotation();
            this.f93520r = rotation == 1 ? 90 : rotation == 2 ? 180 : rotation == 3 ? 270 : 0;
        }
        return this.f93520r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m100462q5() {
        this.f93505c.m22241k(new CameraOptions.C6162e().m22219o());
    }

    /* renamed from: s5 */
    private void m100463s5() {
        this.f93509g = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new C24558f());
        this.f93510h = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C24559g());
    }

    /* renamed from: v5 */
    public void m100466v5(double d11) {
        if (this.f93505c.m22239i()) {
            C6212j c6212jM22244n = this.f93505c.m22244n();
            Camera.Parameters parametersM22503y = c6212jM22244n.m22503y();
            if (parametersM22503y.isZoomSupported()) {
                List<Integer> zoomRatios = parametersM22503y.getZoomRatios();
                int size = d11 >= ((double) ((float) Math.round(((float) zoomRatios.get(zoomRatios.size() - 1).intValue()) / 100.0f))) ? zoomRatios.size() - 1 : -1;
                for (int i11 = 1; i11 < zoomRatios.size(); i11++) {
                    double d12 = 100.0d * d11;
                    if (zoomRatios.get(i11).intValue() >= d12 && zoomRatios.get(i11 - 1).intValue() <= d12) {
                        size = i11;
                    }
                }
                if (size >= 0) {
                    parametersM22503y.setZoom(size);
                    c6212jM22244n.m22490r0(parametersM22503y);
                }
            }
        }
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
        window.getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC24553a(new Rect(this.f93504b.getPaddingStart(), this.f93504b.getPaddingTop(), this.f93504b.getPaddingEnd(), this.f93504b.getPaddingBottom())));
    }

    /* renamed from: t5 */
    private void m100464t5() {
        Size sizeM23596a = C6515e.m23596a(this);
        if (!sizeM23596a.equals(this.f93503a)) {
            ViewGroup.LayoutParams layoutParams = this.f93505c.getLayoutParams();
            layoutParams.width = 0;
            layoutParams.height = -1;
            this.f93505c.setLayoutParams(layoutParams);
            this.f93503a = sizeM23596a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m100465u5() {
        int i11;
        if (C32466b.m132284e(this)) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        setRequestedOrientation(i11);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m100464t5();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IllegalArgumentException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        OptionScan optionScanM100432c = OptionScan.m100432c(getIntent().getStringExtra("id"));
        this.f93514l = optionScanM100432c;
        if (optionScanM100432c == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        setContentView(C24563R.layout.classroom_scanner_activity_classroom_scanner);
        this.f93503a = C6515e.m23597b(getWindowManager());
        m100465u5();
        initView();
        setSystemUI();
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f93513k = true;
        this.f93505c.m22243m();
        if (this.f93514l.m100438g()) {
            this.f93514l.m100436e().setValue(new C24568c(0, null, null));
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
        this.f93507e.addWindowLayoutInfoListener((Activity) this, (Executor) new ExecutorC1856c(), (Consumer<WindowLayoutInfo>) this.f93508f);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f93507e.removeWindowLayoutInfoListener(this.f93508f);
    }
}
