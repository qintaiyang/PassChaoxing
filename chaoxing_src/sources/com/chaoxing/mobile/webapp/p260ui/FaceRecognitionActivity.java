package com.chaoxing.mobile.webapp.p260ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.util.CameraParamUtil;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.C22889e;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FaceRecognitionActivity extends BaseActivity {

    /* renamed from: v */
    public static final int f85931v = 0;

    /* renamed from: w */
    public static final int f85932w = 1;

    /* renamed from: x */
    public static final int f85933x = 2;

    /* renamed from: y */
    public static final int f85934y = 3;

    /* renamed from: z */
    public static final int f85935z = 65280;

    /* renamed from: a */
    public Camera f85936a;

    /* renamed from: b */
    public SurfaceHolder f85937b;

    /* renamed from: c */
    public Button f85938c;

    /* renamed from: e */
    public TextView f85940e;

    /* renamed from: f */
    public int f85941f;

    /* renamed from: g */
    public int f85942g;

    /* renamed from: h */
    public View f85943h;

    /* renamed from: i */
    public SurfaceView f85944i;

    /* renamed from: l */
    public String f85947l;

    /* renamed from: n */
    public AsyncTaskC23308j f85949n;

    /* renamed from: o */
    public String f85950o;

    /* renamed from: p */
    public String f85951p;

    /* renamed from: q */
    public String f85952q;

    /* renamed from: d */
    public int f85939d = 90;

    /* renamed from: j */
    public int f85945j = 0;

    /* renamed from: k */
    public boolean f85946k = true;

    /* renamed from: m */
    public int f85948m = 1;

    /* renamed from: r */
    public float f85953r = 0.0f;

    /* renamed from: s */
    public float f85954s = 0.0f;

    /* renamed from: t */
    public Handler f85955t = new Handler();

    /* renamed from: u */
    public Runnable f85956u = new RunnableC23301c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$a */
    public class C23299a implements Camera.PictureCallback {
        public C23299a() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bytes, Camera camera) throws Throwable {
            FaceRecognitionActivity.this.m93392T4(bytes);
            FaceRecognitionActivity.this.m93385C5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$b */
    public class RunnableC23300b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ViewGroup.LayoutParams val$finalLayoutParams;

        public RunnableC23300b(final ViewGroup.LayoutParams val$finalLayoutParams) {
            this.val$finalLayoutParams = val$finalLayoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (FaceRecognitionActivity.this.f85944i != null && this.val$finalLayoutParams != null) {
                FaceRecognitionActivity.this.f85944i.setLayoutParams(this.val$finalLayoutParams);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$c */
    public class RunnableC23301c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23301c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (FaceRecognitionActivity.this.f85946k) {
                FaceRecognitionActivity.this.m93396X5();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$d */
    public class DialogInterfaceOnClickListenerC23302d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23302d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            FaceRecognitionActivity.this.m93384A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$e */
    public class RunnableC23303e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ResponseResult val$result;

        public RunnableC23303e(final ResponseResult val$result) {
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22889e.m91885a().m91886b(this.val$result);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$f */
    public class RunnableC23304f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$msg;
        final /* synthetic */ int val$result;

        public RunnableC23304f(final int val$result, final String val$msg) {
            this.val$result = val$result;
            this.val$msg = val$msg;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (FaceRecognitionActivity.this.isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.val$result == 1) {
                FaceRecognitionActivity.this.f85948m = 3;
                FaceRecognitionActivity faceRecognitionActivity = FaceRecognitionActivity.this;
                faceRecognitionActivity.m93390I5(faceRecognitionActivity.f85948m);
                FaceRecognitionActivity faceRecognitionActivity2 = FaceRecognitionActivity.this;
                faceRecognitionActivity2.m93394U5(faceRecognitionActivity2.f85951p, 2);
            } else {
                FaceRecognitionActivity.this.f85948m = 2;
                FaceRecognitionActivity faceRecognitionActivity3 = FaceRecognitionActivity.this;
                faceRecognitionActivity3.m93390I5(faceRecognitionActivity3.f85948m);
                if (!C26117w.m106867s(this.val$msg)) {
                    C6518a.m23606k(FaceRecognitionActivity.this, this.val$msg).m23623s();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$g */
    public class ViewOnClickListenerC23305g implements View.OnClickListener {
        public ViewOnClickListenerC23305g() {
        }

        public /* synthetic */ ViewOnClickListenerC23305g(FaceRecognitionActivity faceRecognitionActivity, C23299a c23299a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnCollection) {
                if (FaceRecognitionActivity.this.f85948m == 1) {
                    FaceRecognitionActivity.this.onBackPressed();
                } else if (FaceRecognitionActivity.this.f85948m == 2) {
                    FaceRecognitionActivity.this.f85948m = 1;
                    FaceRecognitionActivity faceRecognitionActivity = FaceRecognitionActivity.this;
                    faceRecognitionActivity.m93390I5(faceRecognitionActivity.f85948m);
                    FaceRecognitionActivity.this.m93384A5();
                } else if (FaceRecognitionActivity.this.f85948m == 3) {
                    Intent intent = new Intent();
                    intent.putExtra("url", FaceRecognitionActivity.this.f85951p);
                    intent.putExtra("id", FaceRecognitionActivity.this.f85952q);
                    FaceRecognitionActivity.this.setResult(-1, intent);
                    FaceRecognitionActivity.this.finish();
                }
            } else if (id2 == C8207R.id.rlBack) {
                FaceRecognitionActivity.this.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$h */
    public class C23306h implements Camera.FaceDetectionListener {
        public C23306h() {
        }

        public /* synthetic */ C23306h(FaceRecognitionActivity faceRecognitionActivity, C23299a c23299a) {
            this();
        }

        @Override // android.hardware.Camera.FaceDetectionListener
        public void onFaceDetection(Camera.Face[] faces, Camera camera) {
            FaceRecognitionActivity.this.m93386E5(faces);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$i */
    public class SurfaceHolderCallbackC23307i implements SurfaceHolder.Callback {
        public SurfaceHolderCallbackC23307i() {
        }

        public /* synthetic */ SurfaceHolderCallbackC23307i(FaceRecognitionActivity faceRecognitionActivity, C23299a c23299a) {
            this();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) throws IOException {
            if (FaceRecognitionActivity.this.f85936a == null) {
                return;
            }
            try {
                Camera.Parameters parameters = FaceRecognitionActivity.this.f85936a.getParameters();
                parameters.setPictureFormat(256);
                Camera.Size previewSize = CameraParamUtil.getInstance().getPreviewSize(parameters.getSupportedPreviewSizes(), 1200, FaceRecognitionActivity.this.f85953r);
                parameters.setPreviewSize(previewSize.width, previewSize.height);
                Camera.Size pictureSize = CameraParamUtil.getInstance().getPictureSize(parameters.getSupportedPictureSizes(), 1200, FaceRecognitionActivity.this.f85953r);
                parameters.setPictureSize(pictureSize.width, pictureSize.height);
                int i11 = previewSize.height;
                if (i11 != 0) {
                    FaceRecognitionActivity.this.f85954s = previewSize.width / i11;
                }
                FaceRecognitionActivity.this.m93395W5();
                if (parameters.getSupportedFocusModes().contains("continuous-video")) {
                    parameters.setFocusMode("continuous-video");
                }
                FaceRecognitionActivity.this.f85936a.setParameters(parameters);
                FaceRecognitionActivity.this.f85936a.setPreviewDisplay(surfaceHolder);
                FaceRecognitionActivity.this.f85936a.setDisplayOrientation(FaceRecognitionActivity.this.f85939d);
                FaceRecognitionActivity.this.m93384A5();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (FaceRecognitionActivity.this.f85936a != null) {
                FaceRecognitionActivity.this.f85936a.stopPreview();
                FaceRecognitionActivity.this.f85936a.release();
                FaceRecognitionActivity.this.f85936a = null;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.FaceRecognitionActivity$j */
    public class AsyncTaskC23308j extends AsyncTask<Void, Void, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private AsyncTaskC23308j() {
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void[] voids) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voids);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        public /* synthetic */ AsyncTaskC23308j(FaceRecognitionActivity faceRecognitionActivity, C23299a c23299a) {
            this();
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Void doInBackground2(Void... voids) {
            String strM106676i;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(FaceRecognitionActivity.this.f85947l) || !new File(FaceRecognitionActivity.this.f85947l).exists()) {
                FaceRecognitionActivity faceRecognitionActivity = FaceRecognitionActivity.this;
                faceRecognitionActivity.m93391J5(0, faceRecognitionActivity.getString(C8207R.string.face_result_error_message_local));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            HashMap map = new HashMap();
            try {
                map.put("imageData", C22784o.m91410j(FaceRecognitionActivity.this.f85947l));
                strM106676i = C26107m.m106676i(FaceRecognitionActivity.this.f85950o, map);
            } catch (Exception e11) {
                e11.printStackTrace();
                FaceRecognitionActivity faceRecognitionActivity2 = FaceRecognitionActivity.this;
                faceRecognitionActivity2.m93391J5(0, faceRecognitionActivity2.getString(C8207R.string.face_result_error_message_unknowable));
            }
            if (C26117w.m106867s(strM106676i)) {
                FaceRecognitionActivity faceRecognitionActivity3 = FaceRecognitionActivity.this;
                faceRecognitionActivity3.m93391J5(0, faceRecognitionActivity3.getString(C8207R.string.face_result_error_message_web));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM106676i);
            int iOptInt = jSONObject.optInt("result");
            FaceRecognitionActivity.this.f85951p = jSONObject.optString("url");
            FaceRecognitionActivity.this.f85952q = jSONObject.optString("objectId");
            FaceRecognitionActivity.this.m93391J5(iOptInt, jSONObject.optString("msg"));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: T5 */
    public void m93393T5() {
        try {
            Camera cameraOpen = Camera.open(1);
            this.f85936a = cameraOpen;
            cameraOpen.setFaceDetectionListener(new C23306h(this, null));
        } catch (Exception e11) {
            e11.printStackTrace();
            finish();
            C6518a.m23606k(this, "相机打开失败，请到权限管理里检查是否开启了拍照,存储权限").m23623s();
        }
    }

    /* renamed from: Y5 */
    public final void m93397Y5() {
        this.f85945j = 0;
        this.f85946k = true;
        this.f85955t.postDelayed(this.f85956u, 10000L);
    }

    /* renamed from: a6 */
    public final void m93399a6() {
        this.f85945j = 0;
        this.f85946k = false;
        this.f85955t.removeCallbacks(this.f85956u);
    }

    /* renamed from: K5 */
    private void m93354K5() {
        C23299a c23299a = null;
        this.f85938c.setOnClickListener(new ViewOnClickListenerC23305g(this, c23299a));
        this.f85943h.setOnClickListener(new ViewOnClickListenerC23305g(this, c23299a));
        this.f85937b.addCallback(new SurfaceHolderCallbackC23307i(this, c23299a));
    }

    /* renamed from: O5 */
    private void m93356O5() {
        this.f85944i = (SurfaceView) findViewById(C8207R.id.surfaceView);
        this.f85938c = (Button) findViewById(C8207R.id.btnCollection);
        this.f85943h = findViewById(C8207R.id.rlBack);
        this.f85940e = (TextView) findViewById(C8207R.id.tvStatus);
    }

    /* renamed from: P5 */
    public static void m93357P5(Activity context, String url, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) FaceRecognitionActivity.class);
        intent.putExtra("url", url);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: R5 */
    public static void m93358R5(Fragment fragment, String url, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) FaceRecognitionActivity.class);
        intent.putExtra("url", url);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: V5 */
    public static void m93360V5(Matrix matrix, boolean mirror, int displayOrientation, int viewWidth, int viewHeight) {
        matrix.setScale(mirror ? -1.0f : 1.0f, 1.0f);
        matrix.postRotate(displayOrientation);
        float f11 = viewWidth;
        float f12 = viewHeight;
        matrix.postScale(f11 / 2000.0f, f12 / 2000.0f);
        matrix.postTranslate(f11 / 2.0f, f12 / 2.0f);
    }

    private void initData() {
        this.f85937b = this.f85944i.getHolder();
        m93389H5();
    }

    /* renamed from: C5 */
    public final void m93385C5() {
        AsyncTaskC23308j asyncTaskC23308j = new AsyncTaskC23308j(this, null);
        this.f85949n = asyncTaskC23308j;
        asyncTaskC23308j.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* renamed from: E5 */
    public final void m93386E5(Camera.Face[] faces) {
        RectF rectF = new RectF();
        Matrix matrix = new Matrix();
        m93360V5(matrix, true, 90, this.f85941f, this.f85942g);
        for (Camera.Face face : faces) {
            rectF.set(face.rect);
            matrix.mapRect(rectF);
            float f11 = rectF.left;
            int i11 = this.f85941f;
            if (f11 > i11 / 5 && rectF.right < (i11 / 5) * 4) {
                float f12 = rectF.top;
                int i12 = this.f85942g;
                if (f12 > i12 / 4 && rectF.bottom < i12 * 0.6d) {
                    m93365b6();
                }
            }
        }
    }

    /* renamed from: G5 */
    public final Camera.Size m93388G5(List<Camera.Size> sizeList, int n11) {
        if (sizeList == null || sizeList.size() <= 0) {
            return null;
        }
        int i11 = this.f85941f * n11;
        int size = sizeList.size();
        int[] iArr = new int[size];
        Iterator<Camera.Size> it = sizeList.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            iArr[i12] = Math.abs(it.next().width - i11);
            i12++;
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            if (i15 == 0) {
                i14 = iArr[i15];
                i13 = 0;
            } else {
                int i16 = iArr[i15];
                if (i16 < i14) {
                    i13 = i15;
                    i14 = i16;
                }
            }
        }
        return sizeList.get(i13);
    }

    /* renamed from: I5 */
    public final void m93390I5(int status) {
        if (status == 0) {
            this.f85938c.setVisibility(8);
            this.f85940e.setVisibility(8);
            return;
        }
        if (status == 1) {
            this.f85938c.setText(getString(C8207R.string.comment_cancle));
            this.f85940e.setText(getString(C8207R.string.face_result_uploading));
            this.f85938c.setVisibility(0);
            this.f85940e.setVisibility(0);
            return;
        }
        if (status == 2) {
            this.f85938c.setText(getString(C8207R.string.retry));
            this.f85940e.setText(getString(C8207R.string.face_result_error));
            this.f85938c.setVisibility(0);
            this.f85940e.setVisibility(0);
            return;
        }
        if (status != 3) {
            return;
        }
        this.f85938c.setText(getString(C8207R.string.comment_finish));
        this.f85940e.setText(getString(C8207R.string.face_result_success));
        this.f85938c.setVisibility(0);
        this.f85940e.setVisibility(0);
    }

    /* renamed from: J5 */
    public final void m93391J5(final int result, final String msg) {
        runOnUiThread(new RunnableC23304f(result, msg));
    }

    /* renamed from: T4 */
    public void m93392T4(byte[] paramArrayOfByte) throws Throwable {
        Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(paramArrayOfByte, 0, paramArrayOfByte.length, new BitmapFactory.Options());
        int width = bitmapDecodeByteArray.getWidth();
        int height = bitmapDecodeByteArray.getHeight();
        Matrix matrix = new Matrix();
        matrix.postRotate(-90.0f, height / 2, width / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
        String strM93387F5 = m93387F5();
        this.f85947l = strM93387F5;
        C26119y.m106933l0(bitmapCreateBitmap, strM93387F5, Bitmap.CompressFormat.JPEG, 80);
    }

    /* renamed from: U5 */
    public final void m93394U5(String url, int status) {
        ResponseResult responseResult = new ResponseResult();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", url);
            jSONObject.put("result", status);
            responseResult.setRawData(jSONObject.toString());
            runOnUiThread(new RunnableC23303e(responseResult));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W5 */
    public final void m93395W5() {
        SurfaceView surfaceView;
        try {
            if (this.f85954s == 0.0f || (surfaceView = this.f85944i) == null) {
                return;
            }
            int measuredHeight = surfaceView.getMeasuredHeight();
            int measuredWidth = this.f85944i.getMeasuredWidth();
            float f11 = measuredHeight / this.f85954s;
            ViewGroup.LayoutParams layoutParams = this.f85944i.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams((int) f11, measuredHeight);
            }
            if (f11 <= 800.0f || Math.abs(f11 - measuredWidth) <= 0.1f * f11) {
                return;
            }
            layoutParams.width = (int) f11;
            this.f85944i.post(new RunnableC23300b(layoutParams));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Z5 */
    public final void m93398Z5() {
        Camera camera = this.f85936a;
        if (camera != null) {
            camera.stopPreview();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f85948m == 3) {
            Intent intent = new Intent();
            intent.putExtra("url", this.f85951p);
            intent.putExtra("id", this.f85952q);
            setResult(-1, intent);
        }
        finish();
    }

    /* renamed from: L5 */
    private boolean m93355L5() {
        Intent intent = getIntent();
        if (intent == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra("url");
        this.f85950o = stringExtra;
        if (C26117w.m106867s(stringExtra)) {
            return false;
        }
        return true;
    }

    /* renamed from: b6 */
    private void m93365b6() {
        try {
            m93399a6();
            this.f85936a.takePicture(null, null, new C23299a());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: A5 */
    public final void m93384A5() {
        m93397Y5();
        this.f85948m = 1;
        m93390I5(1);
        try {
            Camera camera = this.f85936a;
            if (camera != null) {
                camera.startPreview();
                if (this.f85936a.getParameters().getMaxNumDetectedFaces() > 1) {
                    this.f85936a.startFaceDetection();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C6518a.m23606k(this, "打开相机异常").m23623s();
        }
    }

    /* renamed from: F5 */
    public final String m93387F5() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new File(C39258a.m159705g(this, "image", new String[0]).getDirectory(), jCurrentTimeMillis + C19747o.f72588d).getAbsolutePath();
    }

    /* renamed from: H5 */
    public final void m93389H5() {
        this.f85941f = getWindowManager().getDefaultDisplay().getWidth();
        int height = getWindowManager().getDefaultDisplay().getHeight();
        this.f85942g = height;
        int i11 = this.f85941f;
        if (i11 != 0) {
            this.f85953r = height / i11;
        }
    }

    /* renamed from: X5 */
    public final void m93396X5() {
        if (isFinishing()) {
            return;
        }
        this.f85946k = false;
        m93398Z5();
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getString(C8207R.string.face_long_time_title));
        customerDialog.m24858C(getString(C8207R.string.face_long_time_message));
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.m24869N(getString(C8207R.string.retry), new DialogInterfaceOnClickListenerC23302d());
        customerDialog.show();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_facerecognition);
        C8121c.m31110c(this).m31129n(false);
        if (!m93355L5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m93356O5();
            initData();
            m93354K5();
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
        m93390I5(this.f85948m);
        m93393T5();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
