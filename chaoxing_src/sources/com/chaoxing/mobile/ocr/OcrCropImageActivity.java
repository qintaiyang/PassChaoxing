package com.chaoxing.mobile.ocr;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.ocr.core.bean.ImageOcrData;
import com.chaoxing.ocr.core.bean.ImageOcrItem;
import com.chaoxing.ocr.model.ImageOcrResult;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.CropImageView;
import gq.C33380b;
import ie.C33960f;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p521dq.C32638a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OcrCropImageActivity extends BaseActivity implements CropImageView.InterfaceC30444g, CropImageView.InterfaceC30440c {

    /* renamed from: p */
    public static final String f72609p = "image_path";

    /* renamed from: a */
    public String f72610a;

    /* renamed from: b */
    public CropImageView f72611b;

    /* renamed from: c */
    public WordsLocationOverlayView f72612c;

    /* renamed from: d */
    public TextView f72613d;

    /* renamed from: e */
    public View f72614e;

    /* renamed from: g */
    public boolean f72616g;

    /* renamed from: h */
    public ImageOcrData f72617h;

    /* renamed from: j */
    public int f72619j;

    /* renamed from: m */
    public boolean f72622m;

    /* renamed from: n */
    public boolean f72623n;

    /* renamed from: o */
    public boolean f72624o;

    /* renamed from: f */
    public Rect f72615f = new Rect();

    /* renamed from: i */
    public List<ImageOcrItem> f72618i = new ArrayList();

    /* renamed from: k */
    public View.OnClickListener f72620k = new ViewOnClickListenerC19749a();

    /* renamed from: l */
    public View.OnTouchListener f72621l = new ViewOnTouchListenerC19750b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.ocr.OcrCropImageActivity$a */
    public class ViewOnClickListenerC19749a implements View.OnClickListener {
        public ViewOnClickListenerC19749a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_cancel) {
                OcrCropImageActivity.this.finish();
            } else if (id2 == C8207R.id.tv_ok) {
                if (OcrCropImageActivity.this.f72611b.m123452u()) {
                    if (!OcrCropImageActivity.this.f72616g) {
                        OcrCropImageActivity.this.f72616g = true;
                        OcrCropImageActivity.this.f72611b.getCroppedImageAsync();
                    }
                } else if (OcrCropImageActivity.this.f72617h != null) {
                    OcrCropImageActivity ocrCropImageActivity = OcrCropImageActivity.this;
                    ocrCropImageActivity.m77782z5(ocrCropImageActivity.f72617h, OcrCropImageActivity.this.f72610a, OcrCropImageActivity.this.f72618i);
                } else {
                    OcrCropImageActivity ocrCropImageActivity2 = OcrCropImageActivity.this;
                    ocrCropImageActivity2.m77779v5(ocrCropImageActivity2.f72610a);
                }
            } else if (id2 == C8207R.id.tv_select_all) {
                if (!OcrCropImageActivity.this.f72611b.m123452u() && OcrCropImageActivity.this.f72617h != null) {
                    if (Objects.equals(OcrCropImageActivity.this.f72613d.getText().toString(), OcrCropImageActivity.this.getString(C8207R.string.ocr_select_all))) {
                        OcrCropImageActivity.this.m77775w5();
                    } else if (Objects.equals(OcrCropImageActivity.this.f72613d.getText().toString(), OcrCropImageActivity.this.getString(C8207R.string.ocr_clear))) {
                        OcrCropImageActivity.this.m77774t5();
                    }
                }
            } else if (id2 == C8207R.id.iv_rotate && OcrCropImageActivity.this.f72611b.m123452u()) {
                OcrCropImageActivity.this.f72611b.m123422A(90);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocr.OcrCropImageActivity$b */
    public class ViewOnTouchListenerC19750b implements View.OnTouchListener {
        public ViewOnTouchListenerC19750b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (v11.getId() == C8207R.id.words_location_overlay_view && event.getAction() == 0 && OcrCropImageActivity.this.f72617h != null) {
                OcrCropImageActivity.this.m77780x5((int) event.getX(), (int) event.getY());
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocr.OcrCropImageActivity$c */
    public class C19751c implements Observer<ImageOcrResult> {

        /* renamed from: a */
        public final /* synthetic */ File f72627a;

        public C19751c(final File val$file) {
            this.f72627a = val$file;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ImageOcrResult result) {
            OcrCropImageActivity.this.f72614e.setVisibility(8);
            OcrCropImageActivity.this.f72622m = false;
            if (result == null || !result.isSuccess()) {
                if (!OcrCropImageActivity.this.isFinishing() && OcrCropImageActivity.this.f72611b.m123452u()) {
                    OcrCropImageActivity.this.f72614e.setVisibility(8);
                    C6518a.m23606k(OcrCropImageActivity.this, "哎呀，程序开小差了~请稍后再试").m23623s();
                    OcrCropImageActivity.this.finish();
                    return;
                }
                return;
            }
            OcrCropImageActivity.this.f72617h = result.getData();
            String strM135243a = C33380b.m135243a(result.getData());
            if (OcrCropImageActivity.this.f72611b.m123452u()) {
                OcrCropImageActivity.this.m77776A5(strM135243a, this.f72627a.getAbsolutePath());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocr.OcrCropImageActivity$d */
    public class C19752d implements Observer<ImageOcrResult> {
        public C19752d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ImageOcrResult result) {
            OcrCropImageActivity.this.f72623n = false;
            OcrCropImageActivity.this.f72614e.setVisibility(8);
            if (result == null || !result.isSuccess()) {
                if (!OcrCropImageActivity.this.isFinishing() && OcrCropImageActivity.this.f72611b.m123452u()) {
                    OcrCropImageActivity.this.f72614e.setVisibility(8);
                    C6518a.m23606k(OcrCropImageActivity.this, "哎呀，程序开小差了~请稍后再试").m23623s();
                    OcrCropImageActivity.this.finish();
                    return;
                }
                return;
            }
            if (result.getData() != null && !result.getData().getItemList().isEmpty()) {
                OcrCropImageActivity.this.f72617h = result.getData();
                String strM135243a = C33380b.m135243a(result.getData());
                OcrCropImageActivity ocrCropImageActivity = OcrCropImageActivity.this;
                ocrCropImageActivity.m77776A5(strM135243a, ocrCropImageActivity.f72610a);
                return;
            }
            if (!OcrCropImageActivity.this.isFinishing() && OcrCropImageActivity.this.f72611b.m123452u()) {
                OcrCropImageActivity.this.f72614e.setVisibility(8);
                C6518a.m23606k(OcrCropImageActivity.this, "哎呀，程序开小差了~请稍后再试").m23623s();
                OcrCropImageActivity.this.finish();
            }
        }
    }

    /* renamed from: C5 */
    public final void m77777C5(List wordList, String imagePath) {
        if (!C33960f.m137141q(wordList)) {
            m77776A5("", imagePath);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < wordList.size(); i11++) {
            sb2.append(wordList.get(i11));
            sb2.append("<br>");
        }
        m77776A5(sb2.toString(), imagePath);
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.InterfaceC30440c
    /* renamed from: k3 */
    public void mo57198k3(CropImageView cropImageView, CropImageView.C30439b cropResult) {
        Bitmap bitmap;
        this.f72616g = false;
        if (!isFinishing() && this.f72611b.m123452u() && cropResult.isSuccessful() && (bitmap = cropResult.getBitmap()) != null) {
            try {
                File file = new File(getCacheDir() + File.separator + System.currentTimeMillis() + C19747o.f72588d);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file));
                m77778u5(file);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m77774t5() {
        this.f72618i.clear();
        this.f72612c.m77788b();
        this.f72613d.setText(C8207R.string.ocr_select_all);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m77775w5() {
        this.f72618i.clear();
        ArrayList arrayList = new ArrayList();
        for (ImageOcrItem imageOcrItem : this.f72617h.getItemList()) {
            this.f72618i.add(imageOcrItem);
            arrayList.add(imageOcrItem.getLocation());
        }
        this.f72612c.setSelectedLocationList(arrayList);
        this.f72613d.setText(C8207R.string.ocr_clear);
    }

    /* renamed from: A5 */
    public final void m77776A5(String text, String imagePath) {
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(imagePath);
        ArrayList arrayList = new ArrayList();
        arrayList.add(forwardPictureInfo);
        if (this.f72619j != C10883e.f36841Y) {
            C18599q.m73228o(this, null, true, true, arrayList, "", text);
            finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("pictureInfo", forwardPictureInfo);
        intent.putExtra("ocrText", text);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: u5 */
    public final void m77778u5(File file) {
        if (this.f72622m) {
            this.f72614e.setVisibility(0);
            return;
        }
        this.f72622m = true;
        this.f72614e.setVisibility(0);
        C32638a.m132639a(this, Uri.fromFile(file)).m132641b("1").m132642c(AccountManager.m97946E().m97969F().getPuid()).mo132640a().observe(this, new C19751c(file));
    }

    /* renamed from: v5 */
    public final void m77779v5(String imagePath) {
        if (this.f72623n) {
            this.f72614e.setVisibility(0);
            return;
        }
        this.f72614e.setVisibility(0);
        this.f72623n = true;
        C32638a.m132639a(this, Uri.fromFile(new File(imagePath))).m132641b("1").m132642c(AccountManager.m97946E().m97969F().getPuid()).mo132640a().observe(this, new C19752d());
    }

    /* renamed from: x5 */
    public final void m77780x5(int x11, int y11) {
        List<ImageOcrItem> itemList = this.f72617h.getItemList();
        for (ImageOcrItem imageOcrItem : itemList) {
            if (imageOcrItem.getLocation().contains(x11, y11)) {
                if (this.f72618i.contains(imageOcrItem)) {
                    this.f72618i.remove(imageOcrItem);
                } else {
                    this.f72618i.add(imageOcrItem);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<ImageOcrItem> it = this.f72618i.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getLocation());
                }
                if (arrayList.size() < itemList.size()) {
                    this.f72613d.setText(C8207R.string.ocr_select_all);
                } else {
                    this.f72613d.setText(C8207R.string.ocr_clear);
                }
                this.f72612c.setSelectedLocationList(arrayList);
            }
        }
    }

    /* renamed from: y5 */
    public final void m77781y5(List<Rect> locationRectList) {
        if (this.f72611b.m123452u()) {
            return;
        }
        this.f72612c.setLocationList(locationRectList);
        this.f72612c.setVisibility(0);
    }

    /* renamed from: z5 */
    public final void m77782z5(ImageOcrData result, String imagePath, List<ImageOcrItem> selectedWordList) {
        ArrayList arrayList = new ArrayList();
        for (ImageOcrItem imageOcrItem : result.getItemList()) {
            if (selectedWordList.contains(imageOcrItem)) {
                arrayList.add(imageOcrItem);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            sb2.append(((ImageOcrItem) arrayList.get(i11)).getText());
            sb2.append("<br>");
        }
        m77776A5(sb2.toString(), imagePath);
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.InterfaceC30444g
    /* renamed from: a2 */
    public void mo57194a2(CropImageView view, Uri uri, Exception error) {
        if (isFinishing()) {
            return;
        }
        if (error == null) {
            Rect wholeImageRect = view.getWholeImageRect();
            int rotatedDegrees = this.f72611b.getRotatedDegrees();
            if (rotatedDegrees == 90 || rotatedDegrees == 270) {
                wholeImageRect.set(0, 0, wholeImageRect.height(), wholeImageRect.width());
            }
            this.f72615f.set(wholeImageRect.left, wholeImageRect.top, wholeImageRect.right, wholeImageRect.bottom);
            if (wholeImageRect.width() > 20 && wholeImageRect.height() > 20) {
                this.f72611b.setCropRect(new Rect(wholeImageRect.left + 10, wholeImageRect.top + 10, wholeImageRect.right - 10, wholeImageRect.bottom - 10));
            } else {
                this.f72611b.setCropRect(wholeImageRect);
            }
            this.f72611b.setShowCropOverlay(false);
            m77779v5(this.f72610a);
            return;
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT > 28) {
            getWindow().setNavigationBarColor(0);
        }
        setContentView(C8207R.layout.activity_ocr_crop);
        this.f72610a = getIntent().getStringExtra(f72609p);
        this.f72619j = getIntent().getIntExtra(C10883e.f36843a, -1);
        File file = null;
        try {
            if (this.f72610a != null) {
                file = new File(this.f72610a);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (file != null && file.exists()) {
            CropImageView cropImageView = (CropImageView) findViewById(C8207R.id.crop_image_view);
            this.f72611b = cropImageView;
            cropImageView.setShowProgressBar(false);
            this.f72611b.setOnSetImageUriCompleteListener(this);
            this.f72611b.setImageUriAsync(Uri.fromFile(file));
            WordsLocationOverlayView wordsLocationOverlayView = (WordsLocationOverlayView) findViewById(C8207R.id.words_location_overlay_view);
            this.f72612c = wordsLocationOverlayView;
            wordsLocationOverlayView.setOnTouchListener(this.f72621l);
            findViewById(C8207R.id.tv_cancel).setOnClickListener(this.f72620k);
            findViewById(C8207R.id.tv_ok).setOnClickListener(this.f72620k);
            TextView textView = (TextView) findViewById(C8207R.id.tv_select_all);
            this.f72613d = textView;
            textView.setOnClickListener(this.f72620k);
            findViewById(C8207R.id.iv_rotate).setOnClickListener(this.f72620k);
            View viewFindViewById = findViewById(C8207R.id.pb_loading);
            this.f72614e = viewFindViewById;
            viewFindViewById.setVisibility(8);
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        finish();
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
        this.f72611b.setOnCropImageCompleteListener(this);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f72611b.setOnCropImageCompleteListener(null);
    }
}
