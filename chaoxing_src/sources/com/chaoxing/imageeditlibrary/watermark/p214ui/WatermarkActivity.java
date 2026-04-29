package com.chaoxing.imageeditlibrary.watermark.p214ui;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.view.PinchImageView;
import com.chaoxing.imageeditlibrary.watermark.CWatermark;
import com.chaoxing.imageeditlibrary.watermark.bean.WaterMarkUploadResult;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkColor;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkData;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkParams;
import com.chaoxing.imageeditlibrary.watermark.p214ui.WatermarkActivity;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.C7597h;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.StickerConfig;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.WatermarkStickerView;
import com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel;
import com.chaoxing.imageeditlibrary.watermark.p214ui.viewmodel.WatermarkViewModel;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import lc.InterfaceC37433b;
import p1119yd.C41628a;
import p20.C38876c;
import p984uc.C40494a;
import p984uc.C40495b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkActivity extends BaseActivity implements CToolbar.InterfaceC8173c, WatermarkPanel.InterfaceC7605b, WatermarkStickerView.InterfaceC7589a {

    /* renamed from: r */
    public static final int f24380r = 8193;

    /* renamed from: s */
    public static final int f24381s = 8194;

    /* renamed from: t */
    public static final int f24382t = 0;

    /* renamed from: u */
    public static final int f24383u = 1;

    /* renamed from: a */
    public CToolbar f24384a;

    /* renamed from: b */
    public PinchImageView f24385b;

    /* renamed from: c */
    public ImageView f24386c;

    /* renamed from: d */
    public WatermarkStickerView f24387d;

    /* renamed from: e */
    public WatermarkPanel f24388e;

    /* renamed from: f */
    public View f24389f;

    /* renamed from: g */
    public int f24390g;

    /* renamed from: h */
    public String f24391h;

    /* renamed from: i */
    public WatermarkParams f24392i;

    /* renamed from: j */
    public String f24393j;

    /* renamed from: k */
    public WatermarkViewModel f24394k;

    /* renamed from: l */
    public StickerConfig f24395l;

    /* renamed from: n */
    public boolean f24397n;

    /* renamed from: m */
    public Handler f24396m = new Handler(Looper.getMainLooper());

    /* renamed from: o */
    public Observer<List<WatermarkFont>> f24398o = new C7585a();

    /* renamed from: p */
    public Observer<C40495b<File>> f24399p = new Observer() { // from class: vc.i
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            WatermarkActivity.m28438f5(this.f148350a, (C40495b) obj);
        }
    };

    /* renamed from: q */
    public final InterfaceC37433b.a f24400q = new C7587c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.WatermarkActivity$a */
    public class C7585a implements Observer<List<WatermarkFont>> {
        public C7585a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<WatermarkFont> list) {
            WatermarkActivity.this.f24388e.setFontData(list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.WatermarkActivity$b */
    public class DialogInterfaceOnClickListenerC7586b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7586b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            WatermarkActivity.this.m28448F5(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.WatermarkActivity$c */
    public class C7587c implements InterfaceC37433b.a {
        public C7587c() {
        }

        @Override // lc.InterfaceC37433b.a
        /* renamed from: a */
        public void mo28472a(String str, long j11, long j12) {
            WatermarkFont watermarkFontM28624n = WatermarkActivity.this.f24394k.m28624n(str);
            if (watermarkFontM28624n != null) {
                watermarkFontM28624n.setProgress((int) ((j11 * 100) / j12));
                if (WatermarkActivity.this.f24388e != null) {
                    WatermarkActivity.this.f24388e.m28606k(watermarkFontM28624n);
                }
            }
        }

        @Override // lc.InterfaceC37433b.a
        /* renamed from: c */
        public void mo28474c(String str, File file) {
            WatermarkFont watermarkFontM28624n = WatermarkActivity.this.f24394k.m28624n(str);
            if (watermarkFontM28624n != null) {
                watermarkFontM28624n.setProgress(100);
                watermarkFontM28624n.setFontPath(file.getAbsolutePath());
                if (WatermarkActivity.this.f24388e != null) {
                    WatermarkActivity.this.f24388e.m28606k(watermarkFontM28624n);
                }
                if (WatermarkActivity.this.f24387d == null || !watermarkFontM28624n.isSelected()) {
                    return;
                }
                WatermarkActivity.this.f24387d.setFontFamily(watermarkFontM28624n);
            }
        }

        @Override // lc.InterfaceC37433b.a
        /* renamed from: e */
        public void mo28475e(String str) {
        }

        @Override // lc.InterfaceC37433b.a
        /* renamed from: b */
        public void mo28473b(String str, String str2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.WatermarkActivity$d */
    public @interface InterfaceC7588d {
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: h0 */
    public void mo28457h0() {
        m28448F5(false);
    }

    /* renamed from: A5 */
    private void m28426A5() {
        this.f24389f.setVisibility(8);
    }

    /* renamed from: C5 */
    private void m28427C5() {
        this.f24384a.setOnActionClickListener(this);
        this.f24385b.m28332n(new PinchImageView.InterfaceC7568g() { // from class: vc.d
            @Override // com.chaoxing.imageeditlibrary.editimage.view.PinchImageView.InterfaceC7568g
            /* renamed from: a */
            public final void mo28137a(PinchImageView pinchImageView) {
                this.f148344a.m28445z5(pinchImageView);
            }
        });
        this.f24388e.setPanelCallback(this);
        this.f24387d.setStickerCallback(this);
    }

    /* renamed from: K5 */
    private void m28428K5() {
        this.f24389f.setVisibility(0);
    }

    /* renamed from: P5 */
    private void m28429P5() {
        this.f24394k.m28621k().observe(this, this.f24398o);
        this.f24394k.m28623m().observe(this, this.f24399p);
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m28432W4(WatermarkActivity watermarkActivity, WaterMarkUploadResult waterMarkUploadResult) {
        if (waterMarkUploadResult != null) {
            watermarkActivity.getClass();
            if (waterMarkUploadResult.getResult() == 1) {
                watermarkActivity.m28466v5(watermarkActivity.m28467w5(waterMarkUploadResult.getObjectId(), watermarkActivity.f24387d.getCommitScale()));
                return;
            }
        }
        watermarkActivity.m28426A5();
        watermarkActivity.f24397n = false;
        if (waterMarkUploadResult != null) {
            C6518a.m23606k(watermarkActivity, waterMarkUploadResult.getMessage()).m23623s();
        }
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m28437e5(WatermarkActivity watermarkActivity, C40494a c40494a) {
        if (c40494a == null) {
            watermarkActivity.getClass();
            return;
        }
        watermarkActivity.m28445z5(watermarkActivity.f24385b);
        watermarkActivity.f24387d.m28525a(c40494a, watermarkActivity.f24385b.m28339u(null));
        watermarkActivity.f24387d.setIsOperation(true);
    }

    private void initData() {
        this.f24394k.m28620j(this, this.f24392i.getImageUrl());
        if (this.f24390g == 1) {
            this.f24394k.m28625o();
        }
    }

    private void initView() {
        this.f24389f = findViewById(C7489R.id.view_loading);
        CToolbar cToolbar = (CToolbar) findViewById(C7489R.id.toolbar);
        this.f24384a = cToolbar;
        cToolbar.setTitle("添加水印");
        this.f24385b = (PinchImageView) findViewById(C7489R.id.iv_source);
        this.f24386c = (ImageView) findViewById(C7489R.id.iv_sticker_preview);
        this.f24387d = (WatermarkStickerView) findViewById(C7489R.id.sticker_view);
        this.f24388e = (WatermarkPanel) findViewById(C7489R.id.panel_bottom);
        m28451I5();
        this.f24387d.setStickerConfig(this.f24395l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m28445z5(PinchImageView pinchImageView) {
        if (pinchImageView == null || !pinchImageView.m28342y()) {
            return;
        }
        this.f24387d.m28539p(pinchImageView.m28341w(null), pinchImageView.m28339u(null));
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: A0 */
    public void mo28446A0(boolean z11) {
        StickerConfig stickerConfig;
        if (z11 && (stickerConfig = this.f24395l) != null && stickerConfig.m28512o()) {
            this.f24388e.m28607l(true);
        }
        WatermarkStickerView watermarkStickerView = this.f24387d;
        if (watermarkStickerView != null) {
            watermarkStickerView.setTiled(z11);
        }
    }

    /* renamed from: E5 */
    public final void m28447E5() {
        m28445z5(this.f24385b);
        RectF rectFM28339u = this.f24385b.m28339u(null);
        this.f24395l.m28522y(r1.m28506i() / rectFM28339u.width());
        int iWidth = (int) (rectFM28339u.width() - (C6514d.m23592a(this, 15.0f) * 2.0f));
        int iHeight = (int) ((rectFM28339u.height() - (C6514d.m23592a(this, 10.0f) * 2.0f)) - (C6514d.m23592a(this, 15.0f) * 2.0f));
        this.f24395l.m28496F(iWidth);
        this.f24395l.m28495E(iHeight);
        this.f24387d.setMainImageFitRectF(rectFM28339u);
        int i11 = this.f24390g;
        if (i11 == 1) {
            m28461s5();
        } else if (i11 == 0) {
            m28460q5();
        }
    }

    /* renamed from: F5 */
    public final void m28448F5(boolean z11) {
        this.f24394k.m28617g(this);
        Intent intent = new Intent();
        intent.putExtra("success", z11);
        setResult(-1, intent);
        super.onBackPressed();
        if (z11) {
            CWatermark.m28403b().m28405d();
        }
    }

    /* renamed from: H5 */
    public final void m28450H5(String str) {
        this.f24393j = str;
        this.f24387d.m28532i(str);
    }

    /* renamed from: I5 */
    public final void m28451I5() {
        this.f24395l.m28520w((int) C6514d.m23592a(this, 100.0f));
        this.f24395l.m28515r(50);
        this.f24395l.m28517t("#999999");
        this.f24395l.m28518u((int) C6514d.m23592a(this, 17.0f));
        int fileType = this.f24392i.getFileType();
        if (fileType == 0) {
            this.f24395l.m28492B(StickerConfig.Position.RightTop);
            this.f24395l.m28494D(true);
            this.f24395l.m28497G(false);
            this.f24395l.m28493C(this.f24390g == 1);
            this.f24395l.m28519v(StickerConfig.FormatMode.horizontal);
            this.f24395l.m28491A(StickerConfig.PosMode.P9);
        } else if (fileType == 1) {
            this.f24395l.m28492B(StickerConfig.Position.RightTop);
            this.f24395l.m28494D(true);
            this.f24395l.m28497G(false);
            this.f24395l.m28493C(this.f24390g == 1);
            this.f24395l.m28519v(StickerConfig.FormatMode.horizontal);
            this.f24395l.m28491A(StickerConfig.PosMode.P9);
        } else if (fileType == 2) {
            this.f24395l.m28492B(StickerConfig.Position.RightTop);
            this.f24395l.m28494D(false);
            this.f24395l.m28493C(false);
            this.f24395l.m28491A(StickerConfig.PosMode.P5);
        } else if (fileType == 3) {
            this.f24395l.m28492B(StickerConfig.Position.Center);
            this.f24395l.m28494D(false);
            this.f24395l.m28493C(this.f24390g == 1);
            this.f24395l.m28519v(StickerConfig.FormatMode.oblique);
            this.f24395l.m28491A(StickerConfig.PosMode.P0);
        }
        this.f24388e.m28608m(this.f24390g == 0, this.f24395l);
    }

    /* renamed from: J5 */
    public final void m28452J5(final File file) {
        this.f24385b.post(new Runnable() { // from class: vc.f
            @Override // java.lang.Runnable
            public final void run() {
                WatermarkActivity watermarkActivity = this.f148346a;
                watermarkActivity.f24394k.m28626p(file.getAbsolutePath(), watermarkActivity.f24385b.getMeasuredWidth(), watermarkActivity.f24385b.getMeasuredHeight(), 0).observe(watermarkActivity, new Observer() { // from class: vc.j
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        WatermarkActivity.m28430T4(watermarkActivity, (C40494a) obj);
                    }
                });
            }
        });
    }

    /* renamed from: L5 */
    public final void m28453L5() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B("水印正在制作中，不必在此等候，稍后在列表页查看");
        dialogC8106g.m31025J("知道了", new DialogInterfaceOnClickListenerC7586b());
        dialogC8106g.setCancelable(false);
        dialogC8106g.setCanceledOnTouchOutside(false);
        dialogC8106g.show();
    }

    /* renamed from: O5 */
    public final void m28454O5() {
        this.f24385b.m28326B();
        this.f24387d.setVisibility(8);
        this.f24388e.setVisibility(8);
        this.f24386c.setImageBitmap(this.f24387d.getPreviewShot());
        this.f24386c.setVisibility(0);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: g3 */
    public void mo28456g3(WatermarkFont watermarkFont) {
        if (watermarkFont == null) {
            return;
        }
        if (watermarkFont.getProgress() != 100 || !C33960f.m137137m(watermarkFont.getFontPath())) {
            if (watermarkFont.getProgress() == -1) {
                watermarkFont.setProgress(0);
                this.f24388e.m28606k(watermarkFont);
                this.f24394k.m28619i(watermarkFont, this.f24400q);
                return;
            }
            return;
        }
        if (new File(watermarkFont.getFontPath()).exists()) {
            this.f24387d.setFontFamily(watermarkFont);
            return;
        }
        watermarkFont.setProgress(0);
        this.f24388e.m28606k(watermarkFont);
        this.f24394k.m28619i(watermarkFont, this.f24400q);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: m2 */
    public void mo28458m2() {
        if (this.f24390g == 0) {
            m28463t5();
        } else {
            m28465u5();
        }
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == this.f24384a.getLeftAction()) {
            onBackPressed();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        if (this.f24397n) {
            return;
        }
        m28448F5(false);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WatermarkStickerView watermarkStickerView = this.f24387d;
        if (watermarkStickerView != null) {
            watermarkStickerView.m28538o();
        }
        super.onDestroy();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.WatermarkStickerView.InterfaceC7589a
    public void onEditClick(View view) {
        String strM28569n = this.f24387d.getCurSticker() instanceof C7597h ? ((C7597h) this.f24387d.getCurSticker()).m28569n() : "";
        Intent intent = new Intent(this, (Class<?>) WatermarkTextEditActivity.class);
        intent.putExtra("content", strM28569n);
        startActivityForResult(intent, 8194);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.WatermarkStickerView.InterfaceC7589a
    /* renamed from: p0 */
    public void mo28459p0(StickerConfig.Position position) {
        StickerConfig stickerConfig = this.f24395l;
        if (stickerConfig == null || !stickerConfig.m28512o()) {
            return;
        }
        if (position == StickerConfig.Position.Center) {
            this.f24388e.m28607l(true);
        } else {
            this.f24388e.m28607l(false);
            this.f24387d.setFormatMode(StickerConfig.FormatMode.horizontal);
        }
    }

    /* renamed from: q5 */
    public final void m28460q5() {
        if (!C33960f.m137137m(this.f24391h) || !new File(this.f24391h).exists()) {
            C6518a.m23606k(this, "水印图片不存在").m23623s();
        } else {
            int iM28503f = this.f24395l.m28503f();
            this.f24394k.m28626p(this.f24391h, iM28503f, iM28503f, 1).observe(this, new Observer() { // from class: vc.k
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    WatermarkActivity.m28437e5(this.f148352a, (C40494a) obj);
                }
            });
        }
    }

    /* renamed from: s5 */
    public final void m28461s5() {
        m28445z5(this.f24385b);
        this.f24387d.m28526b("", this.f24385b.m28339u(null));
        this.f24387d.setIsOperation(true);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: t0 */
    public void mo28462t0(int i11) {
        WatermarkStickerView watermarkStickerView = this.f24387d;
        if (watermarkStickerView != null) {
            watermarkStickerView.setAlpha(i11);
        }
    }

    /* renamed from: t5 */
    public final void m28463t5() {
        LiveData<WaterMarkUploadResult> liveDataMo28409b;
        if (C33960f.m137127c(this.f24391h)) {
            C6518a.m23606k(this, "水印图片不存在").m23623s();
            return;
        }
        File file = new File(this.f24391h);
        if (!file.exists()) {
            C6518a.m23606k(this, "水印图片不存在").m23623s();
            return;
        }
        if (CWatermark.m28403b().m28404c() == null || (liveDataMo28409b = CWatermark.m28403b().m28404c().mo28409b(this, file)) == null) {
            this.f24397n = false;
            return;
        }
        m28428K5();
        this.f24397n = true;
        liveDataMo28409b.observe(this, new Observer() { // from class: vc.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatermarkActivity.m28432W4(this.f148343a, (WaterMarkUploadResult) obj);
            }
        });
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: u3 */
    public void mo28464u3(StickerConfig.FormatMode formatMode) {
        WatermarkStickerView watermarkStickerView = this.f24387d;
        if (watermarkStickerView != null) {
            watermarkStickerView.setFormatMode(formatMode);
        }
    }

    /* renamed from: u5 */
    public final void m28465u5() {
        if (C33960f.m137127c(this.f24393j)) {
            return;
        }
        m28466v5(m28468x5(this.f24387d.getCommitScale()));
    }

    /* renamed from: w5 */
    public final WatermarkData m28467w5(String str, float f11) {
        WatermarkData watermarkData = new WatermarkData();
        watermarkData.setResId(this.f24392i.getResId());
        watermarkData.setObjectId(this.f24392i.getObjectId());
        watermarkData.setFileType(this.f24392i.getFileType());
        watermarkData.setMarkObjectId(str);
        watermarkData.setImageMark(true);
        watermarkData.setOpacity((this.f24395l.m28498a() * 1.0f) / 100.0f);
        watermarkData.setScale(f11);
        watermarkData.setTiled(this.f24395l.m28514q() ? 1 : 0);
        if (this.f24395l.m28512o() && this.f24395l.m28502e() == StickerConfig.FormatMode.oblique) {
            watermarkData.setRotation(45);
        }
        watermarkData.setPos(this.f24395l.m28508k().value());
        return watermarkData;
    }

    /* renamed from: x5 */
    public final WatermarkData m28468x5(float f11) {
        WatermarkData watermarkData = new WatermarkData();
        watermarkData.setResId(this.f24392i.getResId());
        watermarkData.setObjectId(this.f24392i.getObjectId());
        watermarkData.setFileType(this.f24392i.getFileType());
        watermarkData.setImageMark(false);
        watermarkData.setOpacity((this.f24395l.m28498a() * 1.0f) / 100.0f);
        watermarkData.setContent(this.f24393j);
        watermarkData.setFontsize((int) (this.f24395l.m28501d() * f11));
        watermarkData.setFontColor(this.f24395l.m28500c());
        if (this.f24395l.m28499b() != null) {
            watermarkData.setFontfamily(this.f24395l.m28499b().getName());
        }
        watermarkData.setTiled(this.f24395l.m28514q() ? 1 : 0);
        if (this.f24395l.m28512o() && this.f24395l.m28502e() == StickerConfig.FormatMode.oblique) {
            watermarkData.setRotation(45);
        }
        watermarkData.setPos(this.f24395l.m28508k().value());
        return watermarkData;
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkPanel.InterfaceC7605b
    /* renamed from: z0 */
    public void mo28470z0(WatermarkColor watermarkColor) {
        WatermarkStickerView watermarkStickerView = this.f24387d;
        if (watermarkStickerView != null) {
            watermarkStickerView.setFontColor(watermarkColor.getColor());
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m28430T4(final WatermarkActivity watermarkActivity, C40494a c40494a) {
        watermarkActivity.getClass();
        if (c40494a != null && c40494a.m164869a() != null && !c40494a.m164869a().isRecycled()) {
            watermarkActivity.f24395l.m28523z(c40494a.m164876h());
            watermarkActivity.f24395l.m28521x(c40494a.m164875g());
            watermarkActivity.f24385b.setImageBitmap(c40494a.m164869a());
            watermarkActivity.f24396m.postDelayed(new Runnable() { // from class: vc.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f148342a.m28447E5();
                }
            }, 300L);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m28431U4(WatermarkActivity watermarkActivity, DataModel dataModel) {
        watermarkActivity.m28426A5();
        if (dataModel != null && dataModel.getResult() == 1) {
            watermarkActivity.m28454O5();
            watermarkActivity.m28453L5();
        } else {
            watermarkActivity.f24397n = false;
            if (dataModel != null) {
                C6518a.m23606k(watermarkActivity, dataModel.getErrorMsg()).m23623s();
            }
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m28433X4(WatermarkActivity watermarkActivity, String str) {
        watermarkActivity.getClass();
        if (C33960f.m137137m(str)) {
            watermarkActivity.f24391h = str;
            watermarkActivity.m28460q5();
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m28435b5(WatermarkActivity watermarkActivity, Throwable th2) {
        watermarkActivity.getClass();
        C6518a.m23606k(watermarkActivity, C41628a.m168537a(th2)).m23623s();
        watermarkActivity.onBackPressed();
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m28436c5(WatermarkActivity watermarkActivity, Boolean bool) {
        watermarkActivity.getClass();
        if (bool.booleanValue()) {
            watermarkActivity.m28469y5();
        } else {
            C6518a.m23606k(watermarkActivity, "请开启存储权限").m23623s();
        }
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m28438f5(WatermarkActivity watermarkActivity, C40495b c40495b) {
        watermarkActivity.getClass();
        if (c40495b != null && c40495b.m164884g()) {
            watermarkActivity.m28452J5((File) c40495b.m164880c());
        }
    }

    private void init() {
        boolean z11 = false;
        this.f24390g = getIntent().getIntExtra("mark_mode", 0);
        this.f24391h = getIntent().getStringExtra("path");
        WatermarkParams watermarkParams = (WatermarkParams) getIntent().getParcelableExtra("params");
        this.f24392i = watermarkParams;
        if (watermarkParams == null) {
            watermarkParams = new WatermarkParams();
        }
        this.f24392i = watermarkParams;
        this.f24394k = (WatermarkViewModel) new ViewModelProvider(this).get(WatermarkViewModel.class);
        if (this.f24390g == 0) {
            z11 = true;
        }
        this.f24395l = new StickerConfig(z11);
    }

    /* renamed from: G5 */
    public final void m28449G5(Intent intent) {
        Uri uriMo28412e;
        if (CWatermark.m28403b().m28404c() != null && (uriMo28412e = CWatermark.m28403b().m28404c().mo28412e(intent)) != null) {
            this.f24394k.m28618h(uriMo28412e).observe(this, new Observer() { // from class: vc.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    WatermarkActivity.m28433X4(this.f148341a, (String) obj);
                }
            });
        }
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.WatermarkStickerView.InterfaceC7589a
    /* renamed from: P0 */
    public void mo28455P0() {
        if (CWatermark.m28403b().m28404c() != null) {
            CWatermark.m28403b().m28404c().mo28408a(this, 8193);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 8193) {
            if (i12 == -1 && intent != null) {
                m28449G5(intent);
                return;
            }
            return;
        }
        if (i11 == 8194 && i12 == -1 && intent != null) {
            m28450H5(intent.getStringExtra("content"));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7489R.layout.image_edit_watermark_activity);
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: vc.g
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                WatermarkActivity.m28436c5(this.f148348a, (Boolean) obj);
            }
        }, new InterfaceC39432g() { // from class: vc.h
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                WatermarkActivity.m28435b5(this.f148349a, (Throwable) obj);
            }
        });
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

    /* renamed from: v5 */
    public final void m28466v5(WatermarkData watermarkData) {
        LiveData<DataModel> liveDataMo28411d;
        if (CWatermark.m28403b().m28404c() != null && (liveDataMo28411d = CWatermark.m28403b().m28404c().mo28411d(this, watermarkData)) != null) {
            m28428K5();
            this.f24397n = true;
            liveDataMo28411d.observe(this, new Observer() { // from class: vc.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    WatermarkActivity.m28431U4(this.f148345a, (DataModel) obj);
                }
            });
            return;
        }
        this.f24397n = false;
    }

    /* renamed from: y5 */
    public final void m28469y5() {
        init();
        initView();
        m28429P5();
        m28427C5();
        initData();
    }
}
