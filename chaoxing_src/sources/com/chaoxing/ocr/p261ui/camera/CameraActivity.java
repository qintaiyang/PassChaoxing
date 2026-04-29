package com.chaoxing.ocr.p261ui.camera;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.ocr.p261ui.C23449R;
import com.chaoxing.ocr.p261ui.camera.CameraView;
import com.chaoxing.ocr.p261ui.crop.CropView;
import com.chaoxing.ocr.p261ui.crop.FrameOverlayView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CameraActivity extends Activity {

    /* renamed from: A */
    public static final String f86722A = "general";

    /* renamed from: B */
    public static final String f86723B = "IDCardFront";

    /* renamed from: C */
    public static final String f86724C = "IDCardBack";

    /* renamed from: D */
    public static final String f86725D = "bankCard";

    /* renamed from: E */
    public static final String f86726E = "passport";

    /* renamed from: F */
    public static final int f86727F = 100;

    /* renamed from: G */
    public static final int f86728G = 800;

    /* renamed from: H */
    public static final int f86729H = 801;

    /* renamed from: y */
    public static final String f86730y = "outputFilePath";

    /* renamed from: z */
    public static final String f86731z = "contentType";

    /* renamed from: a */
    public File f86732a;

    /* renamed from: b */
    public String f86733b;

    /* renamed from: d */
    public OCRCameraLayout f86735d;

    /* renamed from: e */
    public OCRCameraLayout f86736e;

    /* renamed from: f */
    public OCRCameraLayout f86737f;

    /* renamed from: g */
    public ImageView f86738g;

    /* renamed from: h */
    public CameraView f86739h;

    /* renamed from: i */
    public ImageView f86740i;

    /* renamed from: j */
    public CropView f86741j;

    /* renamed from: k */
    public FrameOverlayView f86742k;

    /* renamed from: l */
    public MaskView f86743l;

    /* renamed from: m */
    public ImageView f86744m;

    /* renamed from: c */
    public Handler f86734c = new Handler();

    /* renamed from: n */
    public InterfaceC23472e f86745n = new C23453d();

    /* renamed from: o */
    public View.OnClickListener f86746o = new ViewOnClickListenerC23454e();

    /* renamed from: p */
    public View.OnClickListener f86747p = new ViewOnClickListenerC23455f();

    /* renamed from: q */
    public View.OnClickListener f86748q = new ViewOnClickListenerC23456g();

    /* renamed from: r */
    public CameraView.InterfaceC23466e f86749r = new C23457h();

    /* renamed from: s */
    public CameraView.InterfaceC23466e f86750s = new C23458i();

    /* renamed from: t */
    public View.OnClickListener f86751t = new ViewOnClickListenerC23459j();

    /* renamed from: u */
    public View.OnClickListener f86752u = new ViewOnClickListenerC23460k();

    /* renamed from: v */
    public View.OnClickListener f86753v = new ViewOnClickListenerC23450a();

    /* renamed from: w */
    public View.OnClickListener f86754w = new ViewOnClickListenerC23451b();

    /* renamed from: x */
    public View.OnClickListener f86755x = new ViewOnClickListenerC23452c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$a */
    public class ViewOnClickListenerC23450a implements View.OnClickListener {
        public ViewOnClickListenerC23450a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CameraActivity.this.m94112s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$b */
    public class ViewOnClickListenerC23451b implements View.OnClickListener {
        public ViewOnClickListenerC23451b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CameraActivity.this.f86740i.setImageBitmap(null);
            CameraActivity.this.m94118y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$c */
    public class ViewOnClickListenerC23452c implements View.OnClickListener {
        public ViewOnClickListenerC23452c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CameraActivity.this.f86741j.m94237g(90);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$d */
    public class C23453d implements InterfaceC23472e {
        public C23453d() {
        }

        @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23472e
        /* renamed from: a */
        public boolean mo94120a() {
            ActivityCompat.requestPermissions(CameraActivity.this, new String[]{"android.permission.CAMERA"}, 800);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$e */
    public class ViewOnClickListenerC23454e implements View.OnClickListener {
        public ViewOnClickListenerC23454e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ContextCompat.checkSelfPermission(CameraActivity.this.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                ActivityCompat.requestPermissions(CameraActivity.this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 801);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                Intent intent = new Intent("android.intent.action.PICK");
                intent.setType("image/*");
                CameraActivity.this.startActivityForResult(intent, 100);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$f */
    public class ViewOnClickListenerC23455f implements View.OnClickListener {
        public ViewOnClickListenerC23455f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CameraActivity.this.f86739h.getCameraControl().getFlashMode() == 0) {
                CameraActivity.this.f86739h.getCameraControl().setFlashMode(1);
            } else {
                CameraActivity.this.f86739h.getCameraControl().setFlashMode(0);
            }
            CameraActivity.this.m94119z();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$g */
    public class ViewOnClickListenerC23456g implements View.OnClickListener {
        public ViewOnClickListenerC23456g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CameraActivity.this.f86739h.m94136o(CameraActivity.this.f86732a, CameraActivity.this.f86750s);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$h */
    public class C23457h implements CameraView.InterfaceC23466e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;

            public a(Bitmap bitmap) {
                this.val$bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(CameraActivity.this.f86732a);
                    this.val$bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    this.val$bitmap.recycle();
                    fileOutputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                Intent intent = new Intent();
                intent.putExtra(CameraActivity.f86731z, CameraActivity.this.f86733b);
                CameraActivity.this.setResult(-1, intent);
                CameraActivity.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C23457h() {
        }

        @Override // com.chaoxing.ocr.p261ui.camera.CameraView.InterfaceC23466e
        /* renamed from: a */
        public void mo94121a(Bitmap bitmap) {
            C23470c.m94230c(new a(bitmap));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$i */
    public class C23458i implements CameraView.InterfaceC23466e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;

            public a(Bitmap bitmap) {
                this.val$bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CameraActivity.this.f86735d.setVisibility(4);
                if (CameraActivity.this.f86743l.getMaskType() == 0) {
                    CameraActivity.this.f86741j.setFilePath(CameraActivity.this.f86732a.getAbsolutePath());
                    CameraActivity.this.m94116w();
                } else if (CameraActivity.this.f86743l.getMaskType() == 11) {
                    CameraActivity.this.f86741j.setFilePath(CameraActivity.this.f86732a.getAbsolutePath());
                    CameraActivity.this.f86743l.setVisibility(4);
                    CameraActivity.this.f86742k.setVisibility(0);
                    CameraActivity.this.f86742k.m94249j();
                    CameraActivity.this.m94116w();
                } else {
                    CameraActivity.this.f86740i.setImageBitmap(this.val$bitmap);
                    CameraActivity.this.m94117x();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C23458i() {
        }

        @Override // com.chaoxing.ocr.p261ui.camera.CameraView.InterfaceC23466e
        /* renamed from: a */
        public void mo94121a(Bitmap bitmap) {
            CameraActivity.this.f86734c.post(new a(bitmap));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$j */
    public class ViewOnClickListenerC23459j implements View.OnClickListener {
        public ViewOnClickListenerC23459j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CameraActivity.this.f86741j.setFilePath(null);
            CameraActivity.this.m94118y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$k */
    public class ViewOnClickListenerC23460k implements View.OnClickListener {
        public ViewOnClickListenerC23460k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Rect frameRect;
            NBSActionInstrumentation.onClickEventEnter(view);
            int maskType = CameraActivity.this.f86743l.getMaskType();
            if (maskType != 1 && maskType != 2 && maskType != 11) {
                frameRect = CameraActivity.this.f86742k.getFrameRect();
            } else {
                frameRect = CameraActivity.this.f86743l.getFrameRect();
            }
            CameraActivity.this.f86740i.setImageBitmap(CameraActivity.this.f86741j.m94235e(frameRect));
            CameraActivity.this.m94110q();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraActivity$l */
    public class RunnableC23461l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23461l() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(CameraActivity.this.f86732a);
                ((BitmapDrawable) CameraActivity.this.f86740i.getDrawable()).getBitmap().compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            Intent intent = new Intent();
            intent.putExtra(CameraActivity.f86731z, CameraActivity.this.f86733b);
            CameraActivity.this.setResult(-1, intent);
            CameraActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: q */
    public final void m94110q() {
        this.f86739h.getCameraControl().pause();
        m94119z();
        m94112s();
    }

    /* renamed from: s */
    public final void m94112s() {
        C23470c.m94230c(new RunnableC23461l());
    }

    /* renamed from: w */
    public final void m94116w() {
        this.f86739h.getCameraControl().pause();
        m94119z();
        this.f86735d.setVisibility(4);
        this.f86737f.setVisibility(4);
        this.f86736e.setVisibility(0);
    }

    /* renamed from: x */
    public final void m94117x() {
        this.f86739h.getCameraControl().pause();
        m94119z();
        this.f86735d.setVisibility(4);
        this.f86737f.setVisibility(0);
        this.f86736e.setVisibility(4);
    }

    /* renamed from: y */
    public final void m94118y() {
        this.f86739h.getCameraControl().resume();
        m94119z();
        this.f86735d.setVisibility(0);
        this.f86737f.setVisibility(4);
        this.f86736e.setVisibility(4);
    }

    /* renamed from: z */
    public final void m94119z() {
        if (this.f86739h.getCameraControl().getFlashMode() == 1) {
            this.f86738g.setImageResource(C23449R.drawable.bd_ocr_light_on);
        } else {
            this.f86738g.setImageResource(C23449R.drawable.bd_ocr_light_off);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 100) {
            if (i12 == -1) {
                this.f86741j.setFilePath(m94113t(intent.getData()));
                m94116w();
                return;
            }
            this.f86739h.getCameraControl().resume();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m94115v(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23449R.layout.cx_ocr_activity_camera);
        this.f86735d = (OCRCameraLayout) findViewById(C23449R.id.take_picture_container);
        this.f86737f = (OCRCameraLayout) findViewById(C23449R.id.confirm_result_container);
        CameraView cameraView = (CameraView) findViewById(C23449R.id.camera_view);
        this.f86739h = cameraView;
        cameraView.getCameraControl().mo94177e(this.f86745n);
        ImageView imageView = (ImageView) findViewById(C23449R.id.light_button);
        this.f86738g = imageView;
        imageView.setOnClickListener(this.f86747p);
        this.f86744m = (ImageView) findViewById(C23449R.id.take_photo_button);
        findViewById(C23449R.id.album_button).setOnClickListener(this.f86746o);
        this.f86744m.setOnClickListener(this.f86748q);
        this.f86740i = (ImageView) findViewById(C23449R.id.display_image_view);
        this.f86737f.findViewById(C23449R.id.confirm_button).setOnClickListener(this.f86753v);
        this.f86737f.findViewById(C23449R.id.cancel_button).setOnClickListener(this.f86754w);
        findViewById(C23449R.id.rotate_button).setOnClickListener(this.f86755x);
        this.f86741j = (CropView) findViewById(C23449R.id.crop_view);
        this.f86736e = (OCRCameraLayout) findViewById(C23449R.id.crop_container);
        this.f86742k = (FrameOverlayView) findViewById(C23449R.id.overlay_view);
        this.f86736e.findViewById(C23449R.id.confirm_button).setOnClickListener(this.f86752u);
        this.f86743l = (MaskView) this.f86736e.findViewById(C23449R.id.crop_mask_view);
        this.f86736e.findViewById(C23449R.id.cancel_button).setOnClickListener(this.f86751t);
        m94115v(getResources().getConfiguration());
        m94114u();
        this.f86739h.setAutoPictureCallback(this.f86749r);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m94111r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f86739h.m94135n();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != 800) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            this.f86739h.getCameraControl().mo94176d();
        } else {
            Toast.makeText(getApplicationContext(), C23449R.string.camera_permission_required, 1).show();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f86739h.m94134m();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: r */
    public final void m94111r() {
        C23470c.m94228a();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m94113t(Uri uri) {
        Uri uri2;
        Cursor cursorQuery;
        try {
            uri2 = uri;
        } catch (Throwable th2) {
            th = th2;
            uri2 = uri;
        }
        try {
            cursorQuery = getContentResolver().query(uri2, null, null, null, null);
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            cursorQuery = null;
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery != null) {
            return uri2.getPath();
        }
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
        cursorQuery.close();
        return string;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m94114u() {
        int i11;
        String stringExtra = getIntent().getStringExtra(f86730y);
        if (stringExtra == null) {
            File file = new File(C39258a.m159706h(getApplicationContext()).getDirectory(), "picture");
            if (!file.exists()) {
                file.mkdirs();
            }
            stringExtra = file.getAbsolutePath() + System.currentTimeMillis() + C19747o.f72588d;
        }
        if (stringExtra != null) {
            this.f86732a = new File(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra(f86731z);
        this.f86733b = stringExtra2;
        if (stringExtra2 == null) {
            this.f86733b = f86722A;
        }
        String str = this.f86733b;
        switch (str.hashCode()) {
            case -1859618964:
                if (str.equals(f86725D)) {
                    this.f86742k.setVisibility(4);
                    i11 = 11;
                    break;
                } else {
                    this.f86743l.setVisibility(4);
                    i11 = 0;
                    break;
                }
            case -1070661090:
                if (str.equals(f86723B)) {
                    this.f86742k.setVisibility(4);
                    i11 = 1;
                    break;
                }
                break;
            case -80148248:
                str.equals(f86722A);
                this.f86743l.setVisibility(4);
                i11 = 0;
                break;
            case 242421330:
                if (str.equals(f86724C)) {
                    this.f86742k.setVisibility(4);
                    i11 = 2;
                    break;
                }
                break;
            case 1216777234:
                if (str.equals(f86726E)) {
                    this.f86742k.setVisibility(4);
                    i11 = 21;
                    break;
                }
                break;
        }
        this.f86739h.m94132k(i11, this);
        this.f86743l.setMaskType(i11);
    }

    /* renamed from: v */
    public final void m94115v(Configuration configuration) {
        int i11;
        int rotation = getWindowManager().getDefaultDisplay().getRotation();
        int i12 = configuration.orientation;
        int i13 = 0;
        if (i12 != 1) {
            if (i12 != 2) {
                i11 = OCRCameraLayout.f86806l;
                this.f86739h.setOrientation(0);
            } else {
                i11 = OCRCameraLayout.f86807m;
                i13 = (rotation == 0 || rotation == 1) ? 90 : 270;
            }
        } else {
            i11 = OCRCameraLayout.f86806l;
        }
        this.f86735d.setOrientation(i11);
        this.f86739h.setOrientation(i13);
        this.f86736e.setOrientation(i11);
        this.f86737f.setOrientation(i11);
    }
}
