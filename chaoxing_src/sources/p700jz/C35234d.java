package p700jz;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.ImageView;
import com.squareup.picasso.Transformation;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jz.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C35234d {

    /* renamed from: b */
    public float[] f133121b = {0.0f, 0.0f, 0.0f, 0.0f};

    /* renamed from: c */
    public boolean f133122c = false;

    /* renamed from: d */
    public float f133123d = 0.0f;

    /* renamed from: e */
    public ColorStateList f133124e = ColorStateList.valueOf(-16777216);

    /* renamed from: f */
    public ImageView.ScaleType f133125f = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: a */
    public final DisplayMetrics f133120a = Resources.getSystem().getDisplayMetrics();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jz.d$a */
    public class a implements Transformation {
        public a() {
        }

        /* renamed from: a */
        public String m140231a() {
            return "r:" + Arrays.toString(C35234d.this.f133121b) + "b:" + C35234d.this.f133123d + "c:" + C35234d.this.f133124e + "o:" + C35234d.this.f133122c;
        }

        /* renamed from: b */
        public Bitmap m140232b(Bitmap bitmap) {
            Bitmap bitmapM140193C = C35233c.m140188d(bitmap).m140214z(C35234d.this.f133125f).m140211w(C35234d.this.f133121b[0], C35234d.this.f133121b[1], C35234d.this.f133121b[2], C35234d.this.f133121b[3]).m140209u(C35234d.this.f133123d).m140208t(C35234d.this.f133124e).m140213y(C35234d.this.f133122c).m140193C();
            if (!bitmap.equals(bitmapM140193C)) {
                bitmap.recycle();
            }
            return bitmapM140193C;
        }
    }

    /* renamed from: i */
    public C35234d m140223i(float f11) {
        this.f133123d = TypedValue.applyDimension(1, f11, this.f133120a);
        return this;
    }

    /* renamed from: m */
    public C35234d m140227m(float f11) {
        return m140225k(TypedValue.applyDimension(1, f11, this.f133120a));
    }

    /* renamed from: n */
    public C35234d m140228n(int i11, float f11) {
        return m140226l(i11, TypedValue.applyDimension(1, f11, this.f133120a));
    }

    /* renamed from: g */
    public C35234d m140221g(ColorStateList colorStateList) {
        this.f133124e = colorStateList;
        return this;
    }

    /* renamed from: h */
    public C35234d m140222h(float f11) {
        this.f133123d = f11;
        return this;
    }

    /* renamed from: j */
    public Transformation m140224j() {
        return new a();
    }

    /* renamed from: k */
    public C35234d m140225k(float f11) {
        float[] fArr = this.f133121b;
        fArr[0] = f11;
        fArr[1] = f11;
        fArr[2] = f11;
        fArr[3] = f11;
        return this;
    }

    /* renamed from: l */
    public C35234d m140226l(int i11, float f11) {
        this.f133121b[i11] = f11;
        return this;
    }

    /* renamed from: o */
    public C35234d m140229o(boolean z11) {
        this.f133122c = z11;
        return this;
    }

    /* renamed from: p */
    public C35234d m140230p(ImageView.ScaleType scaleType) {
        this.f133125f = scaleType;
        return this;
    }

    /* renamed from: f */
    public C35234d m140220f(int i11) {
        this.f133124e = ColorStateList.valueOf(i11);
        return this;
    }
}
