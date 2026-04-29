package com.chaoxing.android.cxfile.filepicker;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.cxfile.filepicker.PickedFileListDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FilePickerActivity extends AppCompatActivity {

    /* renamed from: j */
    public static final String f19240j = "options";

    /* renamed from: k */
    public static final String f19241k = "files";

    /* renamed from: a */
    public FilePickerViewModel f19242a;

    /* renamed from: b */
    public ActivityResultLauncher<String> f19243b;

    /* renamed from: c */
    public ActivityResultLauncher<Intent> f19244c;

    /* renamed from: d */
    public View f19245d;

    /* renamed from: e */
    public View f19246e;

    /* renamed from: f */
    public MaterialButton f19247f;

    /* renamed from: g */
    public TextView f19248g;

    /* renamed from: h */
    public MaterialButton f19249h;

    /* renamed from: i */
    public final View.OnClickListener f19250i = new ViewOnClickListenerC6259b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerActivity$a */
    public class ViewOnApplyWindowInsetsListenerC6258a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19251a;

        public ViewOnApplyWindowInsetsListenerC6258a(Rect rect) {
            this.f19251a = rect;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            View view2 = FilePickerActivity.this.f19246e;
            Rect rect2 = this.f19251a;
            view2.setPadding(rect2.left + rect.left, rect2.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerActivity$b */
    public class ViewOnClickListenerC6259b implements View.OnClickListener {
        public ViewOnClickListenerC6259b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 != C6273R.id.btnArrow && id2 != C6273R.id.pickBar) {
                if (id2 == C6273R.id.btnDone) {
                    int i11 = FilePickerActivity.this.f19242a.m22667p().quantityLimit;
                    if (i11 > 0 && FilePickerActivity.this.f19242a.m22670s().size() > i11) {
                        FilePickerActivity filePickerActivity = FilePickerActivity.this;
                        Toast.makeText(filePickerActivity, filePickerActivity.getString(C6273R.string.cxfile_picker_prompt_picked_more_than_maximum, Integer.valueOf(i11)), 0).show();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    FilePickerActivity.this.f19242a.m22658E(FilePickerActivity.this);
                }
            } else {
                PickedFileListDialogFragment pickedFileListDialogFragment = new PickedFileListDialogFragment();
                pickedFileListDialogFragment.m22713o9(new PickedFileListDialogFragment.InterfaceC6272c() { // from class: g9.o
                    @Override // com.chaoxing.android.cxfile.filepicker.PickedFileListDialogFragment.InterfaceC6272c
                    public final void onDismiss() {
                        FilePickerActivity.this.f19245d.animate().alpha(1.0f).translationY(0.0f).setDuration(300L).start();
                    }
                });
                pickedFileListDialogFragment.show(FilePickerActivity.this.getSupportFragmentManager(), "PickedListDialogFragment");
                FilePickerActivity.this.f19245d.animate().alpha(0.0f).translationY(FilePickerActivity.this.f19245d.getHeight()).setDuration(300L).start();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerActivity$c */
    public class C6260c implements ActivityResultCallback<Boolean> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerActivity$c$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                FilePickerActivity.this.m22634g5();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerActivity$c$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", FilePickerActivity.this.getPackageName(), null));
                FilePickerActivity.this.f19244c.launch(intent);
            }
        }

        public C6260c() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Boolean bool) {
            if (bool == Boolean.TRUE) {
                FilePickerActivity.this.recreate();
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(FilePickerActivity.this, "android.permission.READ_EXTERNAL_STORAGE")) {
                new MaterialAlertDialogBuilder(FilePickerActivity.this).setTitle(C6273R.string.cxfile_picker_enable_permissions).setMessage(C6273R.string.cxfile_picker_read_external_storage).setCancelable(false).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new a()).create().show();
            } else {
                new MaterialAlertDialogBuilder(FilePickerActivity.this).setTitle(C6273R.string.cxfile_picker_enable_permissions).setMessage(C6273R.string.cxfile_picker_settings_read_external_storage).setCancelable(false).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new b()).create().show();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerActivity$d */
    public class C6261d implements ActivityResultCallback<ActivityResult> {
        public C6261d() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            if (FilePickerActivity.this.m22633e5()) {
                FilePickerActivity.this.recreate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public boolean m22633e5() {
        return ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m22634g5() {
        this.f19243b.launch("android.permission.READ_EXTERNAL_STORAGE");
    }

    /* renamed from: i5 */
    private void m22635i5() {
        int size = this.f19242a.m22670s().size();
        if (size > 0) {
            this.f19248g.setText(getString(C6273R.string.cxfile_picker_title_picked_count, Integer.valueOf(size)));
        } else {
            this.f19248g.setText((CharSequence) null);
        }
    }

    private void initView() {
        View viewFindViewById = findViewById(C6273R.id.pickBar);
        this.f19245d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f19250i);
        this.f19246e = findViewById(C6273R.id.pickBarLayout);
        MaterialButton materialButton = (MaterialButton) findViewById(C6273R.id.btnArrow);
        this.f19247f = materialButton;
        materialButton.setOnClickListener(this.f19250i);
        this.f19248g = (TextView) findViewById(C6273R.id.tvTitle);
        MaterialButton materialButton2 = (MaterialButton) findViewById(C6273R.id.btnDone);
        this.f19249h = materialButton2;
        materialButton2.setOnClickListener(this.f19250i);
        this.f19249h.setEnabled(false);
    }

    /* renamed from: c5 */
    public final void m22636c5() {
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6258a(new Rect(this.f19246e.getPaddingLeft(), this.f19246e.getPaddingTop(), this.f19246e.getPaddingRight(), this.f19246e.getPaddingBottom())));
    }

    /* renamed from: f5 */
    public final void m22637f5() {
        this.f19243b = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new C6260c());
        this.f19244c = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6261d());
    }

    /* renamed from: h5 */
    public final void m22638h5() {
        this.f19249h.setEnabled(!this.f19242a.m22670s().isEmpty());
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m22625O4(FilePickerActivity filePickerActivity, List list) {
        filePickerActivity.m22635i5();
        filePickerActivity.m22638h5();
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m22626Q4(FilePickerActivity filePickerActivity, List list) {
        if (filePickerActivity.m22633e5()) {
            filePickerActivity.f19242a.m22660G();
        }
    }

    private void init() {
        m22637f5();
        if (!m22633e5()) {
            m22634g5();
        }
        this.f19242a.m22674w().observe(this, new Observer() { // from class: g9.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FilePickerActivity.m22626Q4(this.f127776a, (List) obj);
            }
        });
        this.f19242a.m22669r().observe(this, new Observer() { // from class: g9.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FilePickerActivity.m22625O4(this.f127777a, (List) obj);
            }
        });
    }

    private void setSystemUI() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        boolean z11 = false;
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            z11 = true;
        }
        insetsController.setAppearanceLightStatusBars(!z11);
        insetsController.setAppearanceLightNavigationBars(!z11);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C6273R.layout.cxfile_picker_activity_file_picker);
        PickOptions pickOptionsM22691d = (PickOptions) getIntent().getParcelableExtra("options");
        if (pickOptionsM22691d == null) {
            pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        }
        FilePickerViewModel filePickerViewModel = (FilePickerViewModel) new ViewModelProvider(this).get(FilePickerViewModel.class);
        this.f19242a = filePickerViewModel;
        filePickerViewModel.m22656C(pickOptionsM22691d);
        setSystemUI();
        initView();
        m22636c5();
        init();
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
        if (m22633e5()) {
            this.f19242a.m22659F();
            this.f19242a.m22660G();
        }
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
