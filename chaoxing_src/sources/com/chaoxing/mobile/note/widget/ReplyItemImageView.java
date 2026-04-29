package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import java.io.File;
import java.util.Objects;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplyItemImageView extends RoundedImageView {

    /* renamed from: A */
    public C18882b f68899A;

    /* renamed from: B */
    public int f68900B;

    /* renamed from: z */
    public TopicImage f68901z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ReplyItemImageView$a */
    public class C18881a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ C18882b f68902d;

        public C18881a(final C18882b val$showImageInfo) {
            this.f68902d = val$showImageInfo;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap resource, @Nullable InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(ReplyItemImageView.this.getContext()) || this.f68902d != ReplyItemImageView.this.f68899A || resource == null) {
                return;
            }
            ReplyItemImageView.this.setImageBitmapData(resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ReplyItemImageView$b */
    public class C18882b {

        /* renamed from: a */
        public String f68904a;

        /* renamed from: b */
        public int f68905b;

        /* renamed from: c */
        public int f68906c;

        public C18882b() {
        }

        public boolean equals(Object o11) {
            C18882b c18882b;
            int i11;
            int i12;
            if (this == o11) {
                return true;
            }
            return o11 != null && getClass() == o11.getClass() && (i11 = this.f68905b) == (i12 = (c18882b = (C18882b) o11).f68905b) && i11 == i12 && Objects.equals(this.f68904a, c18882b.f68904a);
        }

        public /* synthetic */ C18882b(ReplyItemImageView replyItemImageView, C18881a c18881a) {
            this();
        }

        public int hashCode() {
            return Objects.hash(this.f68904a, Integer.valueOf(this.f68905b), Integer.valueOf(this.f68905b));
        }
    }

    public ReplyItemImageView(Context context) {
        this(context, null);
    }

    /* renamed from: s */
    private boolean m74452s(TopicImage topicImage) {
        if (topicImage == null) {
            return false;
        }
        if (TextUtils.isEmpty(this.f68901z.getImgUrl())) {
            return !TextUtils.isEmpty(this.f68901z.getLocalPath()) && new File(this.f68901z.getLocalPath()).isFile();
        }
        return true;
    }

    public ReplyItemImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setClickable(false);
    }

    private C18882b getImageInfo() {
        TopicImage topicImage = this.f68901z;
        C18881a c18881a = null;
        if (topicImage == null || !m74452s(topicImage)) {
            return null;
        }
        C18882b c18882b = new C18882b(this, c18881a);
        if (TextUtils.isEmpty(this.f68901z.getImgUrl())) {
            c18882b.f68904a = this.f68901z.getLocalPath();
            return c18882b;
        }
        if (this.f68901z.getWidth() == 0 || this.f68901z.getHeight() == 0) {
            c18882b.f68904a = this.f68901z.getImgUrl();
            return c18882b;
        }
        c18882b.f68904a = ImageUrlBuilder.m98169l(this.f68901z.getImgUrl()).m98175f(this.f68901z.getWidth(), this.f68901z.getHeight(), this.f68900B).m98171b();
        return c18882b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageBitmapData(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        if (bitmap.getWidth() * 2 < this.f68899A.f68905b || bitmap.getHeight() * 2 < this.f68899A.f68906c) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            setScaleType(ImageView.ScaleType.CENTER);
        } else {
            setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        setImageBitmap(bitmap);
    }

    /* renamed from: r */
    public final boolean m74453r(C18882b showImageInfo) {
        if (showImageInfo == this.f68899A) {
            return false;
        }
        if (showImageInfo == null) {
            return true;
        }
        return !showImageInfo.equals(r0);
    }

    /* renamed from: t */
    public void m74454t(TopicImage topicImage, int benchmark) {
        this.f68901z = topicImage;
        this.f68900B = benchmark;
        m74451q();
    }

    /* renamed from: q */
    private void m74451q() {
        if (getMeasuredWidth() > 0) {
            C18882b imageInfo = getImageInfo();
            if (imageInfo != null) {
                imageInfo.f68905b = getMeasuredWidth();
                imageInfo.f68906c = getMeasuredHeight();
                if (m74453r(imageInfo)) {
                    this.f68899A = imageInfo;
                    try {
                        ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.bg_img_default).mo18257A(C8207R.drawable.bg_img_default).mo18337y(C8207R.drawable.bg_img_default)).mo17592t().load(this.f68899A.f68904a).m17544j1(new C18881a(imageInfo));
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            Context context = getContext();
            int i11 = C8207R.drawable.bg_img_default;
            C26119y.m106944r(context, "", this, i11, i11);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        m74451q();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }
}
