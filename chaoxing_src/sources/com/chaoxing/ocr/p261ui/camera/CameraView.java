package com.chaoxing.ocr.p261ui.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.ocr.p261ui.C23449R;
import com.chaoxing.ocr.p261ui.camera.InterfaceC23471d;
import com.chaoxing.ocr.p261ui.camera.MaskView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p582fq.C33129a;
import p582fq.C33130b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CameraView extends FrameLayout {

    /* renamed from: n */
    public static final int f86767n = 0;

    /* renamed from: o */
    public static final int f86768o = 90;

    /* renamed from: p */
    public static final int f86769p = 270;

    /* renamed from: q */
    public static final int f86770q = 0;

    /* renamed from: r */
    public static final int f86771r = 10;

    /* renamed from: s */
    public static final int f86772s = 11;

    /* renamed from: t */
    public static final int f86773t = 12;

    /* renamed from: a */
    public int f86774a;

    /* renamed from: b */
    public final int f86775b;

    /* renamed from: c */
    public int f86776c;

    /* renamed from: d */
    public C23465d f86777d;

    /* renamed from: e */
    public InterfaceC23471d f86778e;

    /* renamed from: f */
    public View f86779f;

    /* renamed from: g */
    public MaskView f86780g;

    /* renamed from: h */
    public ImageView f86781h;

    /* renamed from: i */
    public TextView f86782i;

    /* renamed from: j */
    public LinearLayout f86783j;

    /* renamed from: k */
    public boolean f86784k;

    /* renamed from: l */
    public Handler f86785l;

    /* renamed from: m */
    public InterfaceC23466e f86786m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$a */
    public class C23462a implements InterfaceC23471d.b {
        public C23462a() {
        }

        @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d.b
        /* renamed from: a */
        public int mo94137a(byte[] bArr, int i11) {
            return CameraView.this.m94128g(bArr, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$b */
    public class C23463b implements InterfaceC23471d.b {
        public C23463b() {
        }

        @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d.b
        /* renamed from: a */
        public int mo94137a(byte[] bArr, int i11) {
            return CameraView.this.m94128g(bArr, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$c */
    public class RunnableC23464c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$status;

        public RunnableC23464c(int i11) {
            this.val$status = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$status == 0) {
                CameraView.this.f86782i.setVisibility(4);
            } else if (!CameraView.this.f86778e.mo94179g().get()) {
                CameraView.this.f86782i.setVisibility(0);
                CameraView.this.f86782i.setText(CameraView.this.m94129h(this.val$status));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$d */
    public class C23465d implements InterfaceC23471d.c {

        /* renamed from: a */
        public File f86789a;

        /* renamed from: b */
        public InterfaceC23466e f86790b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ byte[] val$data;

            public a(byte[] bArr) {
                this.val$data = bArr;
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                int iM134518c = C33130b.m134518c(this.val$data);
                C23465d c23465d = C23465d.this;
                C23465d.this.f86790b.mo94121a(CameraView.this.m94127f(c23465d.f86789a, this.val$data, iM134518c));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C23465d() {
        }

        public /* synthetic */ C23465d(CameraView cameraView, C23462a c23462a) {
            this();
        }

        @Override // com.chaoxing.ocr.p261ui.camera.InterfaceC23471d.c
        /* renamed from: b */
        public void mo94142b(byte[] bArr) {
            C23470c.m94230c(new a(bArr));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$e */
    public interface InterfaceC23466e {
        /* renamed from: a */
        void mo94121a(Bitmap bitmap);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.CameraView$f */
    public @interface InterfaceC23467f {
    }

    public CameraView(Context context) {
        super(context);
        this.f86775b = 0;
        this.f86776c = 0;
        this.f86777d = new C23465d(this, null);
        this.f86785l = new Handler(Looper.getMainLooper());
        m94130i();
    }

    /* renamed from: f */
    public final Bitmap m94127f(File file, byte[] bArr, int i11) throws IOException {
        try {
            Rect rectMo94175c = this.f86778e.mo94175c();
            if (this.f86780g.getWidth() != 0 && this.f86780g.getHeight() != 0 && rectMo94175c.width() != 0 && rectMo94175c.height() != 0) {
                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, true);
                int width = i11 % 180 == 0 ? bitmapRegionDecoderNewInstance.getWidth() : bitmapRegionDecoderNewInstance.getHeight();
                int height = i11 % 180 == 0 ? bitmapRegionDecoderNewInstance.getHeight() : bitmapRegionDecoderNewInstance.getWidth();
                Rect frameRect = this.f86780g.getFrameRect();
                int width2 = (frameRect.left * width) / this.f86780g.getWidth();
                int height2 = (frameRect.top * height) / this.f86780g.getHeight();
                int width3 = (frameRect.right * width) / this.f86780g.getWidth();
                int height3 = (frameRect.bottom * height) / this.f86780g.getHeight();
                if (rectMo94175c.top < 0) {
                    int iHeight = (rectMo94175c.height() * getWidth()) / rectMo94175c.width();
                    int iHeight2 = (((iHeight - frameRect.height()) / 2) * getWidth()) / rectMo94175c.width();
                    int iHeight3 = (((iHeight + frameRect.height()) / 2) * getWidth()) / rectMo94175c.width();
                    height2 = (iHeight2 * height) / rectMo94175c.height();
                    height3 = (iHeight3 * height) / rectMo94175c.height();
                } else if (rectMo94175c.left < 0) {
                    int iWidth = (rectMo94175c.width() * getHeight()) / rectMo94175c.height();
                    int iWidth2 = (((iWidth - this.f86780g.getFrameRect().width()) / 2) * getHeight()) / rectMo94175c.height();
                    int iWidth3 = (((iWidth + this.f86780g.getFrameRect().width()) / 2) * getHeight()) / rectMo94175c.height();
                    width2 = (iWidth2 * width) / rectMo94175c.width();
                    width3 = (iWidth3 * width) / rectMo94175c.width();
                }
                Rect rect = new Rect();
                rect.left = width2;
                rect.top = height2;
                rect.right = width3;
                rect.bottom = height3;
                if (i11 % 180 == 90) {
                    int width4 = bitmapRegionDecoderNewInstance.getWidth() / 2;
                    int height4 = bitmapRegionDecoderNewInstance.getHeight() / 2;
                    int iHeight4 = rect.height();
                    int iWidth4 = rect.width();
                    rect.left = width4 - (iHeight4 / 2);
                    rect.top = height4 - (iWidth4 / 2);
                    rect.right = width4 + (iHeight4 / 2);
                    rect.bottom = height4 + (iWidth4 / 2);
                    rect.sort();
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                int iMin = Math.min(Math.min(bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight()), 2560);
                options.inSampleSize = C33130b.m134516a(options, iMin, iMin);
                options.inScaled = true;
                options.inDensity = Math.max(options.outWidth, options.outHeight);
                options.inTargetDensity = iMin;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                if (i11 != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i11);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix, false);
                    if (bitmapDecodeRegion != bitmapCreateBitmap) {
                        bitmapDecodeRegion.recycle();
                    }
                    bitmapDecodeRegion = bitmapCreateBitmap;
                }
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return bitmapDecodeRegion;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return null;
                }
            }
            return null;
        } catch (IOException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public final int m94128g(byte[] bArr, int i11) throws IOException {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        int i12 = this.f86776c;
        if (i12 != 0) {
            m94133l(i12);
            return 1;
        }
        if (this.f86778e.mo94179g().get()) {
            return 0;
        }
        Rect rectMo94175c = this.f86778e.mo94175c();
        if (this.f86780g.getWidth() == 0 || this.f86780g.getHeight() == 0 || rectMo94175c.width() == 0 || rectMo94175c.height() == 0) {
            return 0;
        }
        try {
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, true);
        } catch (IOException e11) {
            e11.printStackTrace();
            bitmapRegionDecoderNewInstance = null;
        }
        int i13 = i11 % 180;
        int width = i13 == 0 ? bitmapRegionDecoderNewInstance.getWidth() : bitmapRegionDecoderNewInstance.getHeight();
        int height = i13 == 0 ? bitmapRegionDecoderNewInstance.getHeight() : bitmapRegionDecoderNewInstance.getWidth();
        Rect frameRectExtend = this.f86780g.getFrameRectExtend();
        int width2 = (frameRectExtend.left * width) / this.f86780g.getWidth();
        int height2 = (frameRectExtend.top * height) / this.f86780g.getHeight();
        int width3 = (frameRectExtend.right * width) / this.f86780g.getWidth();
        int height3 = (frameRectExtend.bottom * height) / this.f86780g.getHeight();
        if (rectMo94175c.top < 0) {
            int iHeight = (rectMo94175c.height() * getWidth()) / rectMo94175c.width();
            int iHeight2 = (((iHeight - frameRectExtend.height()) / 2) * getWidth()) / rectMo94175c.width();
            int iHeight3 = (((iHeight + frameRectExtend.height()) / 2) * getWidth()) / rectMo94175c.width();
            height2 = (iHeight2 * height) / rectMo94175c.height();
            height3 = (iHeight3 * height) / rectMo94175c.height();
        } else if (rectMo94175c.left < 0) {
            int iWidth = (rectMo94175c.width() * getHeight()) / rectMo94175c.height();
            int iWidth2 = (((iWidth - this.f86780g.getFrameRect().width()) / 2) * getHeight()) / rectMo94175c.height();
            int iWidth3 = (((iWidth + this.f86780g.getFrameRect().width()) / 2) * getHeight()) / rectMo94175c.height();
            width2 = (iWidth2 * width) / rectMo94175c.width();
            width3 = (iWidth3 * width) / rectMo94175c.width();
        }
        Rect rect = new Rect();
        rect.left = width2;
        rect.top = height2;
        rect.right = width3;
        rect.bottom = height3;
        if (i13 == 90) {
            int width4 = bitmapRegionDecoderNewInstance.getWidth() / 2;
            int height4 = bitmapRegionDecoderNewInstance.getHeight() / 2;
            int iHeight4 = rect.height();
            int iWidth4 = rect.width();
            int i14 = iHeight4 / 2;
            rect.left = width4 - i14;
            int i15 = iWidth4 / 2;
            rect.top = height4 - i15;
            rect.right = width4 + i14;
            rect.bottom = height4 + i15;
            rect.sort();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int iMin = Math.min(Math.min(bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight()), 2560);
        options.inSampleSize = C33130b.m134516a(options, iMin, iMin);
        options.inScaled = true;
        options.inDensity = Math.max(options.outWidth, options.outHeight);
        options.inTargetDensity = iMin;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
        if (i11 != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(i11);
            if (bitmapDecodeRegion != Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix, false)) {
                bitmapDecodeRegion.recycle();
            }
        }
        m94133l(1);
        return 1;
    }

    public InterfaceC23471d getCameraControl() {
        return this.f86778e;
    }

    /* renamed from: i */
    public final void m94130i() {
        C23468a c23468a = new C23468a(getContext());
        this.f86778e = c23468a;
        View viewMo94173a = c23468a.mo94173a();
        this.f86779f = viewMo94173a;
        addView(viewMo94173a);
        MaskView maskView = new MaskView(getContext());
        this.f86780g = maskView;
        addView(maskView);
        ImageView imageView = new ImageView(getContext());
        this.f86781h = imageView;
        addView(imageView);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f86783j = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C33129a.m134515a(25));
        layoutParams.gravity = 17;
        TextView textView = new TextView(getContext());
        this.f86782i = textView;
        textView.setBackgroundResource(C23449R.drawable.bd_ocr_round_corner);
        this.f86782i.setAlpha(0.5f);
        this.f86782i.setPadding(C33129a.m134515a(10), 0, C33129a.m134515a(10), 0);
        this.f86783j.addView(this.f86782i, layoutParams);
        this.f86782i.setGravity(17);
        this.f86782i.setTextColor(-1);
        this.f86782i.setTextSize(2, 14.0f);
        this.f86782i.setText(m94129h(-1));
        addView(this.f86783j, layoutParams);
    }

    /* renamed from: k */
    public void m94132k(@MaskView.MaskType int i11, Context context) {
        this.f86780g.setMaskType(i11);
        boolean z11 = false;
        this.f86780g.setVisibility(0);
        this.f86781h.setVisibility(0);
        int i12 = C23449R.drawable.bd_ocr_hint_align_id_card;
        this.f86774a = i11;
        if (i11 == 1 || i11 == 2) {
            i12 = C23449R.drawable.bd_ocr_round_corner;
        } else {
            if (i11 == 11) {
                i12 = C23449R.drawable.bd_ocr_hint_align_bank_card;
            } else if (i11 != 21) {
                this.f86780g.setVisibility(4);
                this.f86781h.setVisibility(4);
            } else {
                this.f86781h.setVisibility(4);
            }
            z11 = true;
        }
        if (z11) {
            this.f86781h.setImageResource(i12);
            this.f86783j.setVisibility(4);
        }
        if (i11 == 1 && this.f86784k) {
            this.f86778e.mo94180h(new C23462a());
        }
        if (i11 == 2 && this.f86784k) {
            this.f86778e.mo94180h(new C23463b());
        }
    }

    /* renamed from: l */
    public final void m94133l(int i11) {
        this.f86785l.post(new RunnableC23464c(i11));
    }

    /* renamed from: m */
    public void m94134m() {
        this.f86778e.start();
        setKeepScreenOn(true);
    }

    /* renamed from: n */
    public void m94135n() {
        this.f86778e.stop();
        setKeepScreenOn(false);
    }

    /* renamed from: o */
    public void m94136o(File file, InterfaceC23466e interfaceC23466e) {
        this.f86777d.f86789a = file;
        this.f86777d.f86790b = interfaceC23466e;
        this.f86778e.mo94178f(this.f86777d);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15 = i14 - i12;
        this.f86779f.layout(i11, 0, i13, i15);
        this.f86780g.layout(i11, 0, i13, i15);
        int iM134515a = C33129a.m134515a(250);
        int iM134515a2 = C33129a.m134515a(25);
        int width = (getWidth() - iM134515a) / 2;
        int iM134515a3 = this.f86780g.getFrameRect().bottom + C33129a.m134515a(16);
        int i16 = iM134515a + width;
        int i17 = iM134515a2 + iM134515a3;
        this.f86783j.layout(width, iM134515a3, i16, i17);
        this.f86781h.layout(width, iM134515a3, i16, i17);
    }

    public void setAutoPictureCallback(InterfaceC23466e interfaceC23466e) {
        this.f86786m = interfaceC23466e;
    }

    public void setEnableScan(boolean z11) {
        this.f86784k = z11;
    }

    public void setInitNativeStatus(int i11) {
        this.f86776c = i11;
    }

    public void setOrientation(@InterfaceC23467f int i11) {
        this.f86778e.mo94174b(i11);
    }

    /* renamed from: h */
    public final String m94129h(int i11) {
        switch (i11) {
            case 0:
                return "";
            case 1:
            case 8:
            case 9:
            default:
                return "请将身份证置于取景框内";
            case 2:
                return "身份证模糊，请重新尝试";
            case 3:
                return "身份证反光，请重新尝试";
            case 4:
                return "请将身份证前后反转再进行识别";
            case 5:
                return "请拿稳镜头和身份证";
            case 6:
                return "请将镜头靠近身份证";
            case 7:
                return "请将身份证完整置于取景框内";
            case 10:
                return "本地SO库加载失败";
            case 11:
                return "本地质量控制授权失败";
            case 12:
                return "本地模型加载失败";
        }
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86775b = 0;
        this.f86776c = 0;
        this.f86777d = new C23465d(this, null);
        this.f86785l = new Handler(Looper.getMainLooper());
        m94130i();
    }

    public CameraView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f86775b = 0;
        this.f86776c = 0;
        this.f86777d = new C23465d(this, null);
        this.f86785l = new Handler(Looper.getMainLooper());
        m94130i();
    }

    /* renamed from: j */
    public void m94131j() {
    }
}
