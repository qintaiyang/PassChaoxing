package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.imageeditlibrary.coper.CropImage;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomTextWindow;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.ocr.model.ImageOcrResult;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gq.C33380b;
import ie.C33960f;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import p521dq.C32638a;
import p878q9.C39258a;
import p878q9.C39261d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OcrResultActivity extends BaseActivity {

    /* renamed from: p */
    public static final String f53320p = "OcrResultActivity";

    /* renamed from: a */
    public ImageView f53321a;

    /* renamed from: b */
    public ImageView f53322b;

    /* renamed from: c */
    public ImageView f53323c;

    /* renamed from: d */
    public ImageView f53324d;

    /* renamed from: e */
    public TextView f53325e;

    /* renamed from: f */
    public BottomTextWindow f53326f;

    /* renamed from: g */
    public Uri f53327g;

    /* renamed from: h */
    public File f53328h;

    /* renamed from: i */
    public boolean f53329i;

    /* renamed from: j */
    public int f53330j;

    /* renamed from: k */
    public int f53331k;

    /* renamed from: l */
    public View.OnClickListener f53332l = new ViewOnClickListenerC15263a();

    /* renamed from: m */
    public boolean f53333m = false;

    /* renamed from: n */
    public int f53334n;

    /* renamed from: o */
    public String f53335o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.OcrResultActivity$a */
    public class ViewOnClickListenerC15263a implements View.OnClickListener {
        public ViewOnClickListenerC15263a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_close) {
                OcrResultActivity.this.setResult(-1);
                OcrResultActivity.this.finish();
            } else if (id2 == C8207R.id.iv_back) {
                OcrResultActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.iv_crop) {
                OcrResultActivity.this.m58941j5();
            } else if (id2 == C8207R.id.tv_ocr) {
                OcrResultActivity.this.m58945n5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OcrResultActivity$b */
    public class C15264b implements Observer<ImageOcrResult> {
        public C15264b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ImageOcrResult result) {
            OcrResultActivity.this.f53333m = false;
            if (result != null) {
                if (result.isSuccess()) {
                    if (result.getData() == null || result.getData().getItemList().isEmpty()) {
                        OcrResultActivity ocrResultActivity = OcrResultActivity.this;
                        ocrResultActivity.m58950w5("", ocrResultActivity.f53327g);
                        return;
                    } else {
                        String strM135243a = C33380b.m135243a(result.getData());
                        OcrResultActivity ocrResultActivity2 = OcrResultActivity.this;
                        ocrResultActivity2.m58950w5(strM135243a, ocrResultActivity2.f53327g);
                        return;
                    }
                }
                OcrResultActivity.this.f53333m = false;
                OcrResultActivity.m58936c5(OcrResultActivity.this);
                if (OcrResultActivity.this.f53334n < 3) {
                    OcrResultActivity.this.m58945n5();
                    return;
                }
                OcrResultActivity ocrResultActivity3 = OcrResultActivity.this;
                ocrResultActivity3.m58950w5("", ocrResultActivity3.f53327g);
                OcrResultActivity.this.isFinishing();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OcrResultActivity$c */
    public class C15265c implements BottomTextWindow.InterfaceC10897g {

        /* renamed from: a */
        public final /* synthetic */ Uri f53338a;

        /* renamed from: b */
        public final /* synthetic */ String f53339b;

        public C15265c(final Uri val$uri, final String val$result) {
            this.f53338a = val$uri;
            this.f53339b = val$result;
        }

        @Override // com.chaoxing.mobile.common.view.BottomTextWindow.InterfaceC10897g
        /* renamed from: a */
        public void mo41518a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f53338a);
            C6335d.m22919d().m23008u().mo22909i(OcrResultActivity.f53320p, "onClickPositive: mShowMode " + OcrResultActivity.this.f53331k);
            if (OcrResultActivity.this.f53331k != JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
                OcrResultActivity.this.m58942s5(1, arrayList, null, this.f53339b);
                return;
            }
            ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
            forwardPictureInfo.setLocalPath(((Uri) arrayList.get(0)).toString());
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(forwardPictureInfo);
            C18599q.m73229p(OcrResultActivity.this, null, true, true, true, true, false, arrayList2, false, 0, "", this.f53339b);
            OcrResultActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.common.view.BottomTextWindow.InterfaceC10897g
        /* renamed from: b */
        public void mo41519b() {
            OcrResultActivity.this.onBackPressed();
        }

        @Override // com.chaoxing.mobile.common.view.BottomTextWindow.InterfaceC10897g
        public void onClose() {
            OcrResultActivity.this.f53326f.setVisibility(8);
            OcrResultActivity.this.finish();
        }
    }

    /* renamed from: l5 */
    public final Bitmap m58944l5(Uri uri, boolean isVertical, int angle) {
        FileNotFoundException fileNotFoundException;
        Bitmap bitmap = null;
        try {
            Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor());
            if (isVertical) {
                return bitmapDecodeFileDescriptor;
            }
            try {
                Matrix matrix = new Matrix();
                matrix.postScale(bitmapDecodeFileDescriptor.getHeight(), bitmapDecodeFileDescriptor.getWidth());
                matrix.setRotate(360 - angle, bitmapDecodeFileDescriptor.getWidth() / 2, bitmapDecodeFileDescriptor.getHeight() / 2);
                return Bitmap.createBitmap(bitmapDecodeFileDescriptor, 0, 0, bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight(), matrix, true);
            } catch (FileNotFoundException e11) {
                fileNotFoundException = e11;
                bitmap = bitmapDecodeFileDescriptor;
                fileNotFoundException.printStackTrace();
                return bitmap;
            }
        } catch (FileNotFoundException e12) {
            fileNotFoundException = e12;
        }
    }

    /* renamed from: c5 */
    public static /* synthetic */ int m58936c5(OcrResultActivity ocrResultActivity) {
        int i11 = ocrResultActivity.f53334n;
        ocrResultActivity.f53334n = i11 + 1;
        return i11;
    }

    private void initView() {
        this.f53321a = (ImageView) findViewById(C8207R.id.iv_close);
        this.f53322b = (ImageView) findViewById(C8207R.id.iv_back);
        this.f53323c = (ImageView) findViewById(C8207R.id.iv_crop);
        this.f53324d = (ImageView) findViewById(C8207R.id.iv_image);
        this.f53325e = (TextView) findViewById(C8207R.id.tv_ocr);
        this.f53326f = (BottomTextWindow) findViewById(C8207R.id.popWindow);
        this.f53321a.setOnClickListener(this.f53332l);
        this.f53322b.setOnClickListener(this.f53332l);
        this.f53323c.setOnClickListener(this.f53332l);
        this.f53324d.setOnClickListener(this.f53332l);
        this.f53325e.setOnClickListener(this.f53332l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m58942s5(int optModeCamera, List<Uri> uris, Uri videoUri, String ocrText) {
        JCameraResult jCameraResult = new JCameraResult();
        jCameraResult.setImageUris(uris);
        jCameraResult.setOptMode(optModeCamera);
        jCameraResult.setVideoUri(videoUri);
        jCameraResult.setOcrResult(ocrText);
        Intent intent = new Intent();
        intent.putExtra("data", jCameraResult);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: i5 */
    public String m58943i5() {
        try {
            File file = new File(this.f53335o, C39261d.m159734k("jpg"));
            C39261d.m159725b(this, this.f53327g, file);
            return file.getAbsolutePath();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: n5 */
    public final void m58945n5() {
        if (this.f53333m) {
            return;
        }
        this.f53333m = true;
        String strM58943i5 = m58943i5();
        if (C33960f.m137127c(strM58943i5)) {
            this.f53333m = false;
        } else {
            m58949v5();
            C32638a.m132639a(this, Uri.fromFile(new File(strM58943i5))).m132641b("1").m132642c(AccountManager.m97946E().m97969F().getPuid()).mo132640a().observe(this, new C15264b());
        }
    }

    /* renamed from: q5 */
    public final String m58946q5(List wordList) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < wordList.size(); i11++) {
            sb2.append(wordList.get(i11));
            if (i11 < wordList.size() - 1) {
                sb2.append("<br>");
            }
        }
        return sb2.toString();
    }

    /* renamed from: u5 */
    public final void m58948u5(boolean fitXy) {
        if (m58944l5(this.f53327g, this.f53329i, this.f53330j) != null) {
            this.f53324d.setImageBitmap(m58944l5(this.f53327g, this.f53329i, this.f53330j));
            this.f53324d.setScaleType(fitXy ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
    }

    /* renamed from: v5 */
    public final void m58949v5() {
        this.f53326f.setTips(getApplicationContext().getResources().getString(C8207R.string.ocr_identifying));
        this.f53326f.setVisibility(0);
        if (this.f53331k == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
            this.f53326f.setVisibilityOrGone(0);
        } else {
            this.f53326f.setVisibilityOrGone(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m58941j5() {
        String strM61442h = C15916q.m61442h();
        if (strM61442h == null) {
            C6518a.m23606k(this, getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        this.f53328h = new File(strM61442h, System.currentTimeMillis() + C19747o.f72588d);
        CropImage.m27860b(this.f53327g).m27924w(CropImageView.Guidelines.ON).m27916o(-1).m27912k(-1).m27914m(-5.0f).m27915n(10.0f).m27927z(0.0f).m27888K(Uri.fromFile(this.f53328h)).m27896S(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        CropImage.ActivityResult activityResultM27861c;
        Uri uri;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 203 && data != null && resultCode == -1 && (activityResultM27861c = CropImage.m27861c(data)) != null && (uri = activityResultM27861c.getUri()) != null) {
            this.f53327g = uri;
            m58948u5(false);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        m58947t5();
        setContentView(C8207R.layout.activity_ocr_result);
        this.f53327g = (Uri) getIntent().getParcelableExtra("uri");
        this.f53329i = getIntent().getBooleanExtra("isVertical", false);
        this.f53330j = getIntent().getIntExtra("angle", 0);
        this.f53331k = getIntent().getIntExtra("showMode", -1);
        if (this.f53327g == null) {
            finish();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C39258a.m159704f(this).getDirectory().getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("ocr");
        sb2.append(str);
        sb2.append("images");
        sb2.append(str);
        this.f53335o = sb2.toString();
        initView();
        m58948u5(true);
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

    /* renamed from: t5 */
    public void m58947t5() {
        getWindow().addFlags(1024);
        getWindow().getDecorView().setSystemUiVisibility(4102);
    }

    /* renamed from: w5 */
    public final void m58950w5(String result, Uri uri) {
        if (C33960f.m137127c(result)) {
            this.f53326f.setTips(getApplicationContext().getResources().getString(C8207R.string.ocr_not_recognized_retake));
            if (this.f53331k == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
                this.f53326f.setVisibilityOrGone(1);
            } else {
                this.f53326f.setVisibilityOrGone(3);
            }
        } else {
            this.f53326f.setText(((Object) Html.fromHtml(result)) + "");
            if (this.f53331k == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
                this.f53326f.setVisibilityOrGone(2);
            } else {
                this.f53326f.setVisibilityOrGone(3);
            }
        }
        this.f53326f.setOnOptionsClickedListener(new C15265c(uri, result));
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
    }
}
