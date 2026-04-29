package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.Objects;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicItemImageView extends RoundedImageView {

    /* renamed from: E */
    public static final int f68381E = 720;

    /* renamed from: F */
    public static Bitmap f68382F;

    /* renamed from: A */
    public C18778b f68383A;

    /* renamed from: B */
    public int f68384B;

    /* renamed from: C */
    public Paint f68385C;

    /* renamed from: D */
    public int f68386D;

    /* renamed from: z */
    public TopicImage f68387z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemImageView$a */
    public class C18777a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ C18778b f68388d;

        public C18777a(final C18778b val$showImageInfo) {
            this.f68388d = val$showImageInfo;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap resource, @Nullable InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(DynamicItemImageView.this.getContext()) || this.f68388d != DynamicItemImageView.this.f68383A || resource == null) {
                return;
            }
            DynamicItemImageView.this.setImageBitmapData(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemImageView$b */
    public class C18778b {

        /* renamed from: a */
        public String f68390a;

        /* renamed from: b */
        public int f68391b;

        /* renamed from: c */
        public int f68392c;

        /* renamed from: d */
        public boolean f68393d;

        public C18778b() {
        }

        public boolean equals(Object o11) {
            C18778b c18778b;
            int i11;
            int i12;
            if (this == o11) {
                return true;
            }
            return o11 != null && getClass() == o11.getClass() && (i11 = this.f68391b) == (i12 = (c18778b = (C18778b) o11).f68391b) && i11 == i12 && Objects.equals(this.f68390a, c18778b.f68390a);
        }

        public /* synthetic */ C18778b(DynamicItemImageView dynamicItemImageView, C18777a c18777a) {
            this();
        }

        public int hashCode() {
            return Objects.hash(this.f68390a, Integer.valueOf(this.f68391b), Integer.valueOf(this.f68391b), Boolean.valueOf(this.f68393d));
        }
    }

    public DynamicItemImageView(Context context) {
        this(context, null);
    }

    /* renamed from: t */
    public final boolean m74141t(TopicImage topicImage) {
        if (topicImage == null) {
            return false;
        }
        if (TextUtils.isEmpty(this.f68387z.getImgUrl())) {
            return !TextUtils.isEmpty(this.f68387z.getLocalPath()) && new File(this.f68387z.getLocalPath()).isFile();
        }
        return true;
    }

    public DynamicItemImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setClickable(false);
        m74139r();
    }

    private C18778b getImageInfo() {
        TopicImage topicImage = this.f68387z;
        C18777a c18777a = null;
        if (topicImage == null || !m74141t(topicImage)) {
            return null;
        }
        C18778b c18778b = new C18778b(this, c18777a);
        String imgUrl = this.f68387z.getImgUrl();
        if (TextUtils.isEmpty(imgUrl)) {
            c18778b.f68390a = this.f68387z.getLocalPath();
            if (c18778b.f68390a == null || !c18778b.f68390a.toLowerCase().endsWith(".gif")) {
                c18778b.f68393d = false;
                return c18778b;
            }
            c18778b.f68393d = true;
            return c18778b;
        }
        if (imgUrl.toLowerCase().contains(".gif")) {
            c18778b.f68393d = true;
        } else {
            c18778b.f68393d = false;
        }
        if (this.f68387z.getWidth() == 0 || this.f68387z.getHeight() == 0) {
            c18778b.f68390a = imgUrl;
            return c18778b;
        }
        c18778b.f68390a = ImageUrlBuilder.m98169l(imgUrl).m98175f(this.f68387z.getWidth(), this.f68387z.getHeight(), this.f68384B).m98171b();
        return c18778b;
    }

    private void setImage(File file) {
        if (file == null || !file.exists()) {
            setImageResource(C8207R.drawable.bg_img_default);
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath(), options);
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        int i13 = (i11 > 720 || i12 > 720) ? i11 >= i12 ? i11 / 720 : i12 / 720 : 1;
        options.inJustDecodeBounds = false;
        options.inSampleSize = i13;
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath(), options);
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        setImageBitmap(bitmapDecodeFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageBitmapData(Bitmap bitmap) {
        if (bitmap == null) {
            setImageResource(C8207R.drawable.bg_img_default);
            return;
        }
        if (bitmap.getWidth() * 2 < this.f68383A.f68391b || bitmap.getHeight() * 2 < this.f68383A.f68392c) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        setImageBitmap(bitmap);
    }

    public TopicImage getTopicImage() {
        return this.f68387z;
    }

    /* renamed from: r */
    public final void m74139r() {
        Paint paint = new Paint(1);
        this.f68385C = paint;
        paint.setColor(Color.parseColor("#d9d9d9"));
        this.f68385C.setStrokeWidth(1.0f);
        this.f68385C.setStyle(Paint.Style.STROKE);
        this.f68386D = 1;
        setOval(false);
        setCornerRadius(C6514d.m23592a(getContext(), 4.0f));
        setBorderWidth(1.0f);
        setBorderColor(Color.parseColor("#d9d9d9"));
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    /* renamed from: s */
    public final boolean m74140s(C18778b showImageInfo) {
        if (showImageInfo == this.f68383A) {
            return false;
        }
        if (showImageInfo == null) {
            return true;
        }
        return !showImageInfo.equals(r0);
    }

    /* renamed from: u */
    public void m74142u(TopicImage topicImage, int benchmark) {
        this.f68387z = topicImage;
        this.f68384B = benchmark;
        m74138q();
    }

    static {
        Drawable drawable = ContextCompat.getDrawable(C6759c.m24570a(), C8207R.drawable.icon_gif_log);
        f68382F = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(f68382F);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        super.onDraw(canvas);
        C18778b imageInfo = getImageInfo();
        if (imageInfo != null && imageInfo.f68393d && (bitmap = f68382F) != null) {
            canvas.drawBitmap(bitmap, (getWidth() - f68382F.getWidth()) - C6514d.m23592a(getContext(), 4.0f), (getHeight() - f68382F.getHeight()) - C6514d.m23592a(getContext(), 4.0f), this.f68385C);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        m74138q();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }

    /* renamed from: q */
    public final void m74138q() {
        if (getMeasuredWidth() > 0) {
            C18778b imageInfo = getImageInfo();
            if (imageInfo != null) {
                imageInfo.f68391b = getMeasuredWidth();
                imageInfo.f68392c = getMeasuredHeight();
                if (m74140s(imageInfo)) {
                    this.f68383A = imageInfo;
                    if (!TextUtils.isEmpty(imageInfo.f68390a) && !this.f68383A.f68390a.startsWith("http")) {
                        setImage(new File(this.f68383A.f68390a));
                        return;
                    }
                    setImageResource(C8207R.drawable.bg_img_default);
                    try {
                        ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.bg_img_default).mo18257A(C8207R.drawable.bg_img_default).mo18337y(C8207R.drawable.bg_img_default)).mo17592t().load(this.f68383A.f68390a).m17544j1(new C18777a(imageInfo));
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            setImageResource(C8207R.drawable.bg_img_default);
        }
    }
}
