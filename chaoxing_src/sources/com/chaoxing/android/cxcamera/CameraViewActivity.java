package com.chaoxing.android.cxcamera;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Property;
import android.util.Size;
import android.view.Display;
import android.view.GestureDetector;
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
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.profileinstaller.ExecutorC1856c;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.C2582a;
import androidx.window.layout.WindowLayoutInfo;
import ba.C2934b;
import com.chaoxing.android.cxcamera.C6200a;
import com.chaoxing.android.cxcamera.C6217o;
import com.chaoxing.android.cxcamera.CameraView;
import com.chaoxing.android.cxcamera.CameraViewActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraViewActivity extends AppCompatActivity {

    /* renamed from: H */
    public static final String f18954H = "CameraViewActivity";

    /* renamed from: I */
    public static final String f18955I = "options";

    /* renamed from: J */
    public static final String f18956J = "capture";

    /* renamed from: K */
    public static final String f18957K = "options";

    /* renamed from: L */
    public static final /* synthetic */ boolean f18958L = false;

    /* renamed from: a */
    public CameraViewActivityOptions f18966a;

    /* renamed from: b */
    public Size f18967b;

    /* renamed from: c */
    public ActivityResultLauncher<String[]> f18968c;

    /* renamed from: d */
    public ActivityResultLauncher<Intent> f18969d;

    /* renamed from: e */
    public ActivityResultLauncher<Intent> f18970e;

    /* renamed from: f */
    public ActivityResultLauncher<Intent> f18971f;

    /* renamed from: g */
    public WindowInfoTrackerCallbackAdapter f18972g;

    /* renamed from: i */
    public View f18974i;

    /* renamed from: j */
    public MaterialButton f18975j;

    /* renamed from: k */
    public View f18976k;

    /* renamed from: l */
    public CameraView f18977l;

    /* renamed from: m */
    public FocusView f18978m;

    /* renamed from: n */
    public MaterialButton f18979n;

    /* renamed from: o */
    public MaterialButton f18980o;

    /* renamed from: p */
    public MaterialButton f18981p;

    /* renamed from: q */
    public ShutterView f18982q;

    /* renamed from: r */
    public View f18983r;

    /* renamed from: s */
    public C6215m f18984s;

    /* renamed from: t */
    public C6205c0 f18985t;

    /* renamed from: u */
    public GestureDetectorCompat f18986u;

    /* renamed from: w */
    public InterfaceC6226y<Uri> f18988w;

    /* renamed from: h */
    public final C6182s f18973h = new C6182s();

    /* renamed from: v */
    public final MutableLiveData<Capture> f18987v = new MutableLiveData<>();

    /* renamed from: x */
    public final MutableLiveData<C6211i<Uri>> f18989x = new MutableLiveData<>();

    /* renamed from: y */
    public final View.OnClickListener f18990y = new ViewOnClickListenerC6176m();

    /* renamed from: z */
    public final View.OnLongClickListener f18991z = new ViewOnLongClickListenerC6177n();

    /* renamed from: A */
    public final View.OnTouchListener f18959A = new ViewOnTouchListenerC6178o();

    /* renamed from: B */
    public final GestureDetector.SimpleOnGestureListener f18960B = new C6179p();

    /* renamed from: C */
    public final InterfaceC6221t f18961C = new C6180q();

    /* renamed from: D */
    public final InterfaceC6220s f18962D = new C6181r();

    /* renamed from: E */
    public final InterfaceC6222u f18963E = new C6164a();

    /* renamed from: F */
    public final InterfaceC6219q f18964F = new C6169f();

    /* renamed from: G */
    public final InterfaceC6218p f18965G = new C6170g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$a */
    public class C6164a implements InterfaceC6222u {
        public C6164a() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6222u
        /* renamed from: a */
        public void mo22304a() {
            CameraViewActivity.this.m22299k6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$b */
    public class C6165b implements ActivityResultCallback<Map<String, Boolean>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$b$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                CameraViewActivity.this.m22292b6();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$b$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", CameraViewActivity.this.getPackageName(), null));
                CameraViewActivity.this.f18969d.launch(intent);
            }
        }

        public C6165b() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Map<String, Boolean> map) {
            if (CameraViewActivity.this.m22282L5()) {
                CameraViewActivity.this.m22261Y5();
                return;
            }
            CaptureType captureType = CameraViewActivity.this.f18966a.cameraOptions.getCaptureType();
            CaptureType captureType2 = CaptureType.PICTURE;
            if (captureType != captureType2 ? ActivityCompat.shouldShowRequestPermissionRationale(CameraViewActivity.this, "android.permission.CAMERA") || ActivityCompat.shouldShowRequestPermissionRationale(CameraViewActivity.this, "android.permission.RECORD_AUDIO") || (Build.VERSION.SDK_INT < 29 && ActivityCompat.shouldShowRequestPermissionRationale(CameraViewActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE")) : ActivityCompat.shouldShowRequestPermissionRationale(CameraViewActivity.this, "android.permission.CAMERA") || (Build.VERSION.SDK_INT < 29 && ActivityCompat.shouldShowRequestPermissionRationale(CameraViewActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE"))) {
                new MaterialAlertDialogBuilder(CameraViewActivity.this).setTitle(C6194R.string.cxcamera_title_enable_permissions).setMessage((CharSequence) (CameraViewActivity.this.f18966a.cameraOptions.getCaptureType() == captureType2 ? Build.VERSION.SDK_INT >= 29 ? CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_take_picture) : CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_take_picture2) : Build.VERSION.SDK_INT >= 29 ? CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_take_picture_video) : CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_take_picture_video2))).setCancelable(false).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new a()).create().show();
            } else {
                new MaterialAlertDialogBuilder(CameraViewActivity.this).setTitle(C6194R.string.cxcamera_title_enable_permissions).setMessage((CharSequence) (CameraViewActivity.this.f18966a.cameraOptions.getCaptureType() == captureType2 ? Build.VERSION.SDK_INT >= 29 ? CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_settings_take_picture) : CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_settings_take_picture2) : Build.VERSION.SDK_INT >= 29 ? CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_settings_take_picture_video) : CameraViewActivity.this.getString(C6194R.string.cxcamera_permission_settings_take_picture_video2))).setCancelable(false).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new b()).create().show();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$c */
    public class C6166c implements ActivityResultCallback<ActivityResult> {
        public C6166c() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            if (CameraViewActivity.this.m22282L5()) {
                CameraViewActivity.this.m22261Y5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$d */
    public class C6167d implements ActivityResultCallback<ActivityResult> {
        public C6167d() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            Capture capture;
            Intent data = activityResult.getData();
            if (data != null && data.getData() != null) {
                capture = new Capture(CaptureType.PICTURE, data.getData());
            } else {
                capture = null;
            }
            if (activityResult.getResultCode() == -1) {
                if (capture != null) {
                    CameraViewActivity.this.m22288W5(capture);
                }
            } else if (capture != null) {
                CameraViewActivity.this.m22284P5(capture);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$e */
    public class C6168e implements ActivityResultCallback<ActivityResult> {
        public C6168e() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            Capture capture;
            Intent data = activityResult.getData();
            if (data != null && data.getData() != null) {
                capture = new Capture(CaptureType.VIDEO, data.getData());
            } else {
                capture = null;
            }
            if (activityResult.getResultCode() == -1) {
                if (capture != null) {
                    CameraViewActivity.this.m22288W5(capture);
                }
            } else if (capture != null) {
                CameraViewActivity.this.m22284P5(capture);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$f */
    public class C6169f implements InterfaceC6219q {
        public C6169f() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6219q
        /* renamed from: a */
        public void mo22309a(@NonNull C6212j c6212j) {
            CameraViewActivity.this.f18984s.m22519e(c6212j);
            CameraViewActivity.this.f18985t.m22404b(c6212j);
            CameraViewActivity.this.m22296g6(c6212j.m22489r());
            CameraViewActivity.this.m22294d6(c6212j.m22485p());
            c6212j.m22486p0(CameraViewActivity.this.f18962D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$g */
    public class C6170g implements InterfaceC6218p {
        public C6170g() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6218p
        /* renamed from: a */
        public void mo22310a(@Nullable Throwable th2) {
            Toast.makeText(CameraViewActivity.this, C6194R.string.cxcamera_prompt_camera_failed_open, 0).show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$h */
    public class C6171h implements Observer<C6211i<Bitmap>> {
        public C6171h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ void m22311a(C6171h c6171h, Context context, C6211i c6211i) throws IOException {
            CameraViewActivity cameraViewActivity = CameraViewActivity.this;
            CaptureType captureType = CaptureType.PICTURE;
            File fileM22283O5 = cameraViewActivity.m22283O5(context, captureType);
            Uri uriFromFile = Uri.fromFile(fileM22283O5);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileM22283O5);
                try {
                    ((Bitmap) c6211i.f19113b).compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                    CameraViewActivity.this.f18987v.postValue(new Capture(captureType, uriFromFile));
                    fileOutputStream.close();
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                C2934b.m4126j().m4162i(CameraViewActivity.f18954H).m4157d(null, e11);
                Toast.makeText(CameraViewActivity.this, C6194R.string.cxcamera_prompt_error, 0).show();
                CameraViewActivity.this.m22284P5(new Capture(CaptureType.PICTURE, uriFromFile));
            }
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final C6211i<Bitmap> c6211i) {
            if (c6211i.m22410b()) {
                final Context applicationContext = CameraViewActivity.this.getApplicationContext();
                new Thread(new Runnable() { // from class: com.chaoxing.android.cxcamera.h
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        CameraViewActivity.C6171h.m22311a(this.f19109a, applicationContext, c6211i);
                    }
                }).start();
            } else {
                C2934b.m4126j().m4162i(CameraViewActivity.f18954H).m4157d(null, c6211i.f19114c);
                Toast.makeText(CameraViewActivity.this, C6194R.string.cxcamera_prompt_error, 0).show();
                CameraViewActivity.this.m22291a6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$i */
    public class C6172i implements Observer<C6211i<Uri>> {

        /* renamed from: a */
        public final /* synthetic */ Uri f19002a;

        public C6172i(Uri uri) {
            this.f19002a = uri;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6211i<Uri> c6211i) {
            CameraViewActivity.this.f18988w = null;
            CameraViewActivity.this.m22298j6();
            CameraViewActivity.this.f18982q.setTakingVideo(false);
            if (c6211i.m22410b()) {
                CameraViewActivity.this.m22289X5(new Capture(CaptureType.VIDEO, c6211i.f19113b));
            } else {
                C2934b.m4126j().m4162i(CameraViewActivity.f18954H).m4157d(null, c6211i.f19114c);
                Toast.makeText(CameraViewActivity.this, C6194R.string.cxcamera_prompt_error, 0).show();
                CameraViewActivity.this.m22284P5(new Capture(CaptureType.VIDEO, this.f19002a));
                CameraViewActivity.this.m22291a6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$j */
    public class ViewOnApplyWindowInsetsListenerC6173j implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19004a;

        /* renamed from: b */
        public final /* synthetic */ Rect f19005b;

        public ViewOnApplyWindowInsetsListenerC6173j(Rect rect, Rect rect2) {
            this.f19004a = rect;
            this.f19005b = rect2;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            View view2 = CameraViewActivity.this.f18974i;
            int i11 = rect.left;
            Rect rect2 = this.f19004a;
            view2.setPadding(i11 + rect2.left, rect.top + rect2.top, rect.right + rect2.right, rect2.bottom);
            View view3 = CameraViewActivity.this.f18976k;
            int i12 = rect.left;
            Rect rect3 = this.f19005b;
            view3.setPadding(i12 + rect3.left, rect3.top, rect.right + rect3.right, rect3.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$k */
    public class C6174k implements Observer<Capture> {
        public C6174k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Capture capture) {
            CameraViewActivity.this.m22289X5(capture);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$l */
    public class C6175l implements Observer<C6211i<Uri>> {
        public C6175l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6211i<Uri> c6211i) {
            CameraViewActivity.this.f18983r.setVisibility(8);
            if (c6211i.m22410b()) {
                CameraViewActivity.this.m22297i6(new Capture(c6211i.f19112a, c6211i.f19113b));
                return;
            }
            Toast.makeText(CameraViewActivity.this, C6194R.string.cxcamera_prompt_error, 0).show();
            CameraViewActivity.this.m22298j6();
            if (CameraViewActivity.this.f18977l.m22239i()) {
                try {
                    CameraViewActivity.this.f18977l.m22244n().m22500w0(CameraViewActivity.this.f18977l.getHolder());
                    CameraViewActivity.this.f18977l.m22244n().m22441K0();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$m */
    public class ViewOnClickListenerC6176m implements View.OnClickListener {
        public ViewOnClickListenerC6176m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C6194R.id.btnBack) {
                CameraViewActivity.this.m22297i6(null);
            } else if (id2 == C6194R.id.btnFlashSwitch) {
                CameraViewActivity.this.m22301n6();
            } else if (id2 == C6194R.id.btnExpand) {
                CameraViewActivity.this.m22300m6();
            } else if (id2 == C6194R.id.shutterView) {
                if (CameraViewActivity.this.f18977l.m22239i()) {
                    if (CameraViewActivity.this.f18977l.m22244n().m22448O()) {
                        CameraViewActivity.this.m22299k6();
                    } else {
                        CameraViewActivity.this.m22302o6();
                    }
                }
            } else if (id2 == C6194R.id.btnFlipCamera) {
                CameraViewActivity.this.m22285R5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$n */
    public class ViewOnLongClickListenerC6177n implements View.OnLongClickListener {
        public ViewOnLongClickListenerC6177n() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (view.getId() == C6194R.id.shutterView) {
                CameraViewActivity.this.m22303p6();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$o */
    public class ViewOnTouchListenerC6178o implements View.OnTouchListener {
        public ViewOnTouchListenerC6178o() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (CameraViewActivity.this.f18966a.canZoom && CameraViewActivity.this.f18977l.m22239i()) {
                CameraViewActivity.this.f18985t.m22406d(view, motionEvent);
            }
            CameraViewActivity.this.f18986u.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                view.performClick();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$p */
    public class C6179p extends GestureDetector.SimpleOnGestureListener {
        public C6179p() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (!CameraViewActivity.this.f18966a.canFocus || !CameraViewActivity.this.f18977l.m22239i()) {
                return super.onSingleTapUp(motionEvent);
            }
            CameraViewActivity.this.f18984s.m22522h(CameraViewActivity.this.f18977l.getWidth(), CameraViewActivity.this.f18977l.getHeight(), motionEvent.getX(), motionEvent.getY());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$q */
    public class C6180q implements InterfaceC6221t {
        public C6180q() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6221t
        /* renamed from: a */
        public void mo22316a(@NonNull Rect rect) {
            CameraViewActivity.this.f18978m.m22359f(rect.width(), rect.height());
            CameraViewActivity.this.f18978m.setTranslationX(rect.left);
            CameraViewActivity.this.f18978m.setTranslationY(rect.top);
            CameraViewActivity.this.f18978m.m22360g();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$r */
    public class C6181r implements InterfaceC6220s {
        public C6181r() {
        }

        @Override // com.chaoxing.android.cxcamera.InterfaceC6220s
        /* renamed from: a */
        public void mo22317a(int i11) {
            CameraViewActivity.this.m22294d6(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivity$s */
    public class C6182s implements Consumer<WindowLayoutInfo> {
        public C6182s() {
        }

        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo windowLayoutInfo) {
            CameraViewActivity.this.m22298j6();
        }
    }

    /* renamed from: T5 */
    private int m22257T5() {
        int rotation;
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = getDisplay();
            rotation = display != null ? display.getRotation() : 0;
        } else {
            rotation = getWindowManager().getDefaultDisplay().getRotation();
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return 180;
        }
        return rotation == 3 ? 270 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m22261Y5() {
        this.f18977l.m22241k(this.f18966a.cameraOptions);
    }

    private void initView() {
        this.f18974i = findViewById(C6194R.id.toolbar);
        MaterialButton materialButton = (MaterialButton) findViewById(C6194R.id.btnBack);
        this.f18975j = materialButton;
        materialButton.setOnClickListener(this.f18990y);
        this.f18976k = findViewById(C6194R.id.cameraActionLayout);
        this.f18977l = (CameraView) findViewById(C6194R.id.cameraView);
        this.f18977l.setScaleType(this.f18966a.cameraViewCrop ? CameraView.ScaleType.CROP : m22286U5() ? CameraView.ScaleType.FIT_HEIGHT : CameraView.ScaleType.FIT_WIDTH);
        this.f18977l.setOnCameraOpenedListener(this.f18964F);
        this.f18977l.setOnCameraOpenErrorListener(this.f18965G);
        this.f18977l.setOnTouchListener(this.f18959A);
        this.f18986u = new GestureDetectorCompat(this, this.f18960B);
        FocusView focusView = (FocusView) findViewById(C6194R.id.focusView);
        this.f18978m = focusView;
        focusView.setVisibility(8);
        MaterialButton materialButton2 = (MaterialButton) findViewById(C6194R.id.btnFlipCamera);
        this.f18979n = materialButton2;
        materialButton2.setOnClickListener(this.f18990y);
        MaterialButton materialButton3 = this.f18979n;
        CameraViewActivityOptions cameraViewActivityOptions = this.f18966a;
        materialButton3.setVisibility((cameraViewActivityOptions.showFlipControl && cameraViewActivityOptions.showCaptureOrientation) ? 0 : 8);
        MaterialButton materialButton4 = (MaterialButton) findViewById(C6194R.id.btnFlashSwitch);
        this.f18980o = materialButton4;
        materialButton4.setOnClickListener(this.f18990y);
        this.f18980o.setVisibility(this.f18966a.showFlashControl ? 0 : 8);
        this.f18981p = (MaterialButton) findViewById(C6194R.id.btnExpand);
        m22295e6();
        this.f18981p.setOnClickListener(this.f18990y);
        this.f18981p.setVisibility(this.f18966a.expandView ? 0 : 8);
        this.f18982q = (ShutterView) findViewById(C6194R.id.shutterView);
        CaptureType captureType = this.f18966a.cameraOptions.getCaptureType();
        if (captureType == CaptureType.PICTURE || captureType == CaptureType.MIXED) {
            this.f18982q.setOnClickListener(this.f18990y);
        }
        if (captureType == CaptureType.VIDEO || captureType == CaptureType.MIXED) {
            this.f18982q.setOnLongClickListener(this.f18991z);
        }
        this.f18982q.setOnTakeVideoPressUpListener(this.f18963E);
        View viewFindViewById = findViewById(C6194R.id.processingView);
        this.f18983r = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: L5 */
    public final boolean m22282L5() {
        return this.f18966a.cameraOptions.getCaptureType() == CaptureType.PICTURE ? ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0 && (Build.VERSION.SDK_INT >= 29 || ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) : ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0 && (Build.VERSION.SDK_INT >= 29 || ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0);
    }

    /* renamed from: P5 */
    public final void m22284P5(Capture capture) {
        String path = capture.uri.getPath();
        if (path != null) {
            final File file = new File(path);
            new Thread(new Runnable() { // from class: com.chaoxing.android.cxcamera.g
                @Override // java.lang.Runnable
                public final void run() {
                    CameraViewActivity.m22254O4(file);
                }
            }).start();
        }
    }

    /* renamed from: R5 */
    public final void m22285R5() {
        if (this.f18977l.m22239i()) {
            this.f18977l.m22243m();
        }
        CameraViewActivityOptions cameraViewActivityOptionsM22333m = this.f18966a.newBuilder().m22334n(this.f18966a.cameraOptions.newBuilder().m22221q(this.f18966a.cameraOptions.getFacing() == 0 ? 1 : 0).m22219o()).m22333m();
        this.f18966a = cameraViewActivityOptionsM22333m;
        this.f18977l.m22241k(cameraViewActivityOptionsM22333m.cameraOptions);
    }

    /* renamed from: V5 */
    public final void m22287V5() {
        if (this.f18977l.m22239i()) {
            int iM22485p = this.f18977l.m22244n().m22485p();
            if (iM22485p == 0 || iM22485p == 180) {
                setRequestedOrientation(1);
            } else if (iM22485p == 90) {
                setRequestedOrientation(0);
            } else if (iM22485p == 270) {
                setRequestedOrientation(8);
            }
        }
    }

    /* renamed from: W5 */
    public final void m22288W5(final Capture capture) {
        this.f18983r.setVisibility(0);
        if (this.f18977l.m22239i()) {
            this.f18977l.m22244n().m22456T();
        }
        m22287V5();
        final Context applicationContext = getApplicationContext();
        new Thread(new Runnable() { // from class: com.chaoxing.android.cxcamera.f
            @Override // java.lang.Runnable
            public final void run() {
                CameraViewActivity.m22255Q4(this.f19105a, capture, applicationContext);
            }
        }).start();
    }

    /* renamed from: X5 */
    public final void m22289X5(Capture capture) {
        if (!this.f18966a.reviewCapture) {
            m22288W5(capture);
            return;
        }
        CaptureType captureType = capture.type;
        if (captureType == CaptureType.PICTURE) {
            Intent intent = new Intent(this, (Class<?>) PicturePreviewActivity.class);
            intent.setData(capture.uri);
            this.f18970e.launch(intent);
        } else if (captureType == CaptureType.VIDEO) {
            Intent intent2 = new Intent(this, (Class<?>) VideoPreviewActivity.class);
            intent2.setData(capture.uri);
            this.f18971f.launch(intent2);
        }
    }

    /* renamed from: Z5 */
    public final void m22290Z5() {
        this.f18968c = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new C6165b());
        this.f18969d = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6166c());
        this.f18970e = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6167d());
        this.f18971f = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6168e());
    }

    /* renamed from: a6 */
    public final void m22291a6() {
        this.f18977l.m22243m();
        this.f18977l.m22241k(this.f18966a.cameraOptions);
    }

    /* renamed from: b6 */
    public final void m22292b6() {
        if (this.f18966a.cameraOptions.getCaptureType() == CaptureType.PICTURE) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f18968c.launch(new String[]{"android.permission.CAMERA"});
                return;
            } else {
                this.f18968c.launch(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"});
                return;
            }
        }
        if (this.f18966a.cameraOptions.getCaptureType() == CaptureType.VIDEO || this.f18966a.cameraOptions.getCaptureType() == CaptureType.MIXED) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f18968c.launch(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
            } else {
                this.f18968c.launch(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE"});
            }
        }
    }

    /* renamed from: d6 */
    public final void m22294d6(int i11) {
        float rotation = this.f18979n.getRotation();
        float fAbs = Math.abs(i11 - m22257T5());
        if (rotation != fAbs && fAbs - rotation > 180.0f) {
            fAbs = -90.0f;
        }
        if (fAbs != rotation) {
            ObjectAnimator.ofFloat(this.f18979n, (Property<MaterialButton, Float>) View.ROTATION, rotation, fAbs).start();
        }
    }

    /* renamed from: e6 */
    public final void m22295e6() {
        this.f18981p.setIcon(AppCompatResources.getDrawable(this, this.f18977l.getScaleType() == CameraView.ScaleType.CROP ? C6194R.drawable.cxscanner_collapse_24 : C6194R.drawable.cxscanner_expand_24));
    }

    /* renamed from: g6 */
    public final void m22296g6(String str) {
        if ("auto".equals(str)) {
            this.f18980o.setIcon(getDrawable(C6194R.drawable.cxcamera_flash_auto_24));
        } else if (C37120q0.f137321d.equals(str)) {
            this.f18980o.setIcon(getDrawable(C6194R.drawable.cxcamera_flash_on_24));
        } else {
            this.f18980o.setIcon(getDrawable(C6194R.drawable.cxcamera_flash_off_24));
        }
    }

    /* renamed from: i6 */
    public final void m22297i6(Capture capture) {
        if (capture == null) {
            setResult(0);
            finish();
        } else {
            Intent intent = new Intent();
            intent.putExtra(f18956J, capture);
            setResult(-1, intent);
            finish();
        }
    }

    /* renamed from: k6 */
    public final void m22299k6() {
        InterfaceC6226y<Uri> interfaceC6226y = this.f18988w;
        if (interfaceC6226y != null) {
            interfaceC6226y.stop();
            this.f18988w = null;
        }
        m22298j6();
    }

    /* renamed from: m6 */
    public final void m22300m6() {
        CameraView.ScaleType scaleType = this.f18977l.getScaleType();
        CameraView.ScaleType scaleType2 = CameraView.ScaleType.CROP;
        if (scaleType == scaleType2) {
            scaleType2 = m22286U5() ? CameraView.ScaleType.FIT_HEIGHT : CameraView.ScaleType.FIT_WIDTH;
        }
        this.f18977l.setScaleType(scaleType2);
        m22295e6();
    }

    /* renamed from: n6 */
    public final void m22301n6() {
        if (this.f18977l.m22239i()) {
            C6212j c6212jM22244n = this.f18977l.m22244n();
            String strM22489r = c6212jM22244n.m22489r();
            String str = "auto";
            if ("auto".equals(strM22489r)) {
                str = C37120q0.f137321d;
            } else if (C37120q0.f137321d.equals(strM22489r)) {
                str = C37120q0.f137322e;
            }
            if (c6212jM22244n.m22469g0(str)) {
                this.f18966a = this.f18966a.newBuilder().m22334n(this.f18966a.cameraOptions.newBuilder().m22222r(str).m22219o()).m22333m();
                m22296g6(str);
            }
        }
    }

    /* renamed from: o6 */
    public final void m22302o6() {
        Size size;
        Rect rect;
        if (this.f18977l.m22239i()) {
            C6212j c6212jM22244n = this.f18977l.m22244n();
            if (c6212jM22244n.m22446N()) {
                return;
            }
            if (!c6212jM22244n.m22448O() || (c6212jM22244n.m22448O() && c6212jM22244n.m22450P())) {
                if (this.f18977l.getScaleType() == CameraView.ScaleType.CROP) {
                    size = new Size(this.f18977l.getWidth(), this.f18977l.getHeight());
                    rect = new Rect();
                    this.f18977l.getLocalVisibleRect(rect);
                } else {
                    size = null;
                    rect = null;
                }
                new C6200a.b(this, c6212jM22244n).m22392h(size, rect).m22390f().mo22383a().observe(this, new C6171h());
            }
        }
    }

    /* renamed from: p6 */
    public final void m22303p6() {
        if (this.f18977l.m22239i()) {
            C6212j c6212jM22244n = this.f18977l.m22244n();
            if (c6212jM22244n.m22444M()) {
                return;
            }
            Uri uriFromFile = Uri.fromFile(m22283O5(this, CaptureType.VIDEO));
            m22287V5();
            this.f18982q.setTakingVideo(true);
            C6217o c6217oM22532e = new C6217o.b(this, c6212jM22244n, uriFromFile).m22532e();
            this.f18988w = c6217oM22532e;
            c6217oM22532e.mo22525a(this.f18977l.getHolder().getSurface()).observe(this, new C6172i(uriFromFile));
        }
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m22254O4(File file) {
        try {
            file.delete();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m22255Q4(CameraViewActivity cameraViewActivity, Capture capture, Context context) {
        Uri uriFromFile;
        ContentValues contentValues;
        ContentValues contentValues2;
        Uri uriInsert;
        cameraViewActivity.getClass();
        CaptureType captureType = capture.type;
        CaptureType captureType2 = CaptureType.PICTURE;
        if (captureType == captureType2) {
            uriFromFile = cameraViewActivity.f18966a.pictureOutputUri;
        } else if (captureType == CaptureType.VIDEO) {
            uriFromFile = cameraViewActivity.f18966a.videoOutputUri;
        } else {
            uriFromFile = null;
        }
        if (uriFromFile == null) {
            String name = new File(capture.uri.getPath()).getName();
            CaptureType captureType3 = capture.type;
            if (captureType3 == captureType2) {
                if (Build.VERSION.SDK_INT >= 29) {
                    contentValues2 = new ContentValues();
                    contentValues2.put("_display_name", name);
                    contentValues2.put("mime_type", "image/jpeg");
                    contentValues2.put("relative_path", Environment.DIRECTORY_PICTURES);
                    contentValues2.put("is_pending", (Integer) 1);
                    uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                    ContentValues contentValues3 = contentValues2;
                    uriFromFile = uriInsert;
                    contentValues = contentValues3;
                } else {
                    File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                    if (!externalStoragePublicDirectory.exists()) {
                        externalStoragePublicDirectory.mkdirs();
                    }
                    uriFromFile = Uri.fromFile(new File(externalStoragePublicDirectory, name));
                    contentValues = null;
                }
            } else {
                if (captureType3 == CaptureType.VIDEO) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        contentValues2 = new ContentValues();
                        contentValues2.put("_display_name", name);
                        contentValues2.put("mime_type", "video/mp4");
                        contentValues2.put("relative_path", Environment.DIRECTORY_PICTURES);
                        contentValues2.put("is_pending", (Integer) 1);
                        uriInsert = context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues2);
                        ContentValues contentValues32 = contentValues2;
                        uriFromFile = uriInsert;
                        contentValues = contentValues32;
                    } else {
                        File externalStoragePublicDirectory2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                        if (!externalStoragePublicDirectory2.exists()) {
                            externalStoragePublicDirectory2.mkdirs();
                        }
                        uriFromFile = Uri.fromFile(new File(externalStoragePublicDirectory2, name));
                    }
                }
                contentValues = null;
            }
        } else {
            contentValues = null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(capture.uri);
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriFromFile);
                    try {
                        byte[] bArr = new byte[2097152];
                        while (true) {
                            int i11 = inputStreamOpenInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            } else {
                                outputStreamOpenOutputStream.write(bArr, 0, i11);
                            }
                        }
                        if (contentValues != null) {
                            contentValues.put("is_pending", (Integer) 0);
                            contentResolver.update(uriFromFile, contentValues, null, null);
                        }
                        cameraViewActivity.f18989x.postValue(C6211i.m22409c(capture.type, uriFromFile));
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                        inputStreamOpenInputStream.close();
                        cameraViewActivity.m22284P5(capture);
                    } finally {
                    }
                } catch (Throwable th2) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (contentValues != null) {
                    try {
                        contentResolver.delete(uriFromFile, null, null);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                cameraViewActivity.f18989x.postValue(C6211i.m22408a(capture.type, e11));
                cameraViewActivity.m22284P5(capture);
            }
        } catch (Throwable th4) {
            cameraViewActivity.m22284P5(capture);
            throw th4;
        }
    }

    private void init() {
        m22290Z5();
        C6215m c6215m = new C6215m(this);
        this.f18984s = c6215m;
        c6215m.m22521g(this.f18961C);
        this.f18985t = new C6205c0();
        this.f18972g = new WindowInfoTrackerCallbackAdapter(C2582a.m2323b(this));
        this.f18987v.observe(this, new C6174k());
        this.f18989x.observe(this, new C6175l());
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
        window.getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6173j(new Rect(this.f18974i.getPaddingStart(), this.f18974i.getPaddingTop(), this.f18974i.getPaddingEnd(), this.f18974i.getPaddingBottom()), new Rect(this.f18976k.getPaddingLeft(), this.f18976k.getPaddingTop(), this.f18976k.getPaddingRight(), this.f18976k.getPaddingBottom())));
    }

    /* renamed from: O5 */
    public final File m22283O5(Context context, CaptureType captureType) {
        String strM22396d = C6202b.m22396d(captureType);
        File file = new File(context.getCacheDir(), "camera");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, strM22396d);
    }

    /* renamed from: U5 */
    public final boolean m22286U5() {
        int iM22257T5 = m22257T5();
        if (iM22257T5 != 90 && iM22257T5 != 270) {
            return false;
        }
        return true;
    }

    /* renamed from: c6 */
    public final void m22293c6() {
        Size sizeM22397e = C6202b.m22397e(this);
        if (!sizeM22397e.equals(this.f18967b)) {
            if (m22286U5()) {
                ViewGroup.LayoutParams layoutParams = this.f18977l.getLayoutParams();
                layoutParams.width = 0;
                layoutParams.height = -1;
                this.f18977l.setLayoutParams(layoutParams);
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.f18977l.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = 0;
                this.f18977l.setLayoutParams(layoutParams2);
            }
            this.f18967b = sizeM22397e;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j6 */
    public final void m22298j6() {
        int i11;
        if (C6202b.m22402j(this)) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        setRequestedOrientation(i11);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m22293c6();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        if (bundle != null) {
            this.f18966a = (CameraViewActivityOptions) bundle.getParcelable("options");
        }
        setContentView(C6194R.layout.cxcamera_activity_camera_view);
        if (this.f18966a == null) {
            this.f18966a = (CameraViewActivityOptions) getIntent().getParcelableExtra("options");
        }
        this.f18967b = C6202b.m22397e(this);
        m22298j6();
        initView();
        setSystemUI();
        init();
        if (m22282L5()) {
            m22261Y5();
        } else {
            m22292b6();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        InterfaceC6226y<Uri> interfaceC6226y = this.f18988w;
        if (interfaceC6226y != null) {
            interfaceC6226y.stop();
            this.f18988w = null;
        }
        this.f18977l.m22243m();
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

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("options", this.f18966a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        this.f18972g.addWindowLayoutInfoListener((Activity) this, (Executor) new ExecutorC1856c(), (Consumer<WindowLayoutInfo>) this.f18973h);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f18972g.removeWindowLayoutInfoListener(this.f18973h);
    }
}
