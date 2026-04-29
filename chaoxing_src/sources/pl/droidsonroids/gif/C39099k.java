package pl.droidsonroids.gif;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RawRes;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39099k {

    /* renamed from: a */
    public static final String f142190a = "http://schemas.android.com/apk/res/android";

    /* renamed from: b */
    public static final List<String> f142191b = Arrays.asList("raw", "drawable", "mipmap");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.k$a */
    public static class a extends b {

        /* renamed from: c */
        public final int f142192c;

        /* renamed from: d */
        public final int f142193d;

        public a(ImageView imageView, AttributeSet attributeSet, int i11, int i12) {
            super(imageView, attributeSet, i11, i12);
            this.f142192c = m159223a(imageView, attributeSet, true);
            this.f142193d = m159223a(imageView, attributeSet, false);
        }

        /* renamed from: a */
        public static int m159223a(ImageView imageView, AttributeSet attributeSet, boolean z11) {
            int attributeResourceValue = attributeSet.getAttributeResourceValue(C39099k.f142190a, z11 ? MapBundleKey.MapObjKey.OBJ_SRC : "background", 0);
            if (attributeResourceValue > 0) {
                if (C39099k.f142191b.contains(imageView.getResources().getResourceTypeName(attributeResourceValue)) && !C39099k.m159222e(imageView, z11, attributeResourceValue)) {
                    return attributeResourceValue;
                }
            }
            return 0;
        }

        public a() {
            this.f142192c = 0;
            this.f142193d = 0;
        }
    }

    /* renamed from: a */
    public static void m159218a(int i11, Drawable drawable) {
        if (drawable instanceof C39093e) {
            ((C39093e) drawable).m159143F(i11);
        }
    }

    /* renamed from: b */
    public static float m159219b(@NonNull Resources resources, @DrawableRes @RawRes int i11) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i11, typedValue, true);
        int i12 = typedValue.density;
        if (i12 == 0) {
            i12 = 160;
        } else if (i12 == 65535) {
            i12 = 0;
        }
        int i13 = resources.getDisplayMetrics().densityDpi;
        if (i12 <= 0 || i13 <= 0) {
            return 1.0f;
        }
        return i13 / i12;
    }

    /* renamed from: c */
    public static a m159220c(ImageView imageView, AttributeSet attributeSet, int i11, int i12) {
        if (attributeSet == null || imageView.isInEditMode()) {
            return new a();
        }
        a aVar = new a(imageView, attributeSet, i11, i12);
        int i13 = aVar.f142195b;
        if (i13 >= 0) {
            m159218a(i13, imageView.getDrawable());
            m159218a(i13, imageView.getBackground());
        }
        return aVar;
    }

    /* renamed from: d */
    public static boolean m159221d(ImageView imageView, Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            imageView.setImageDrawable(new C39093e(imageView.getContext().getContentResolver(), uri));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m159222e(ImageView imageView, boolean z11, int i11) throws Resources.NotFoundException {
        Resources resources = imageView.getResources();
        if (resources != null) {
            try {
                if (!f142191b.contains(resources.getResourceTypeName(i11))) {
                    return false;
                }
                C39093e c39093e = new C39093e(resources, i11);
                if (z11) {
                    imageView.setImageDrawable(c39093e);
                    return true;
                }
                imageView.setBackground(c39093e);
                return true;
            } catch (Resources.NotFoundException | IOException unused) {
            }
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.k$b */
    public static class b {

        /* renamed from: a */
        public boolean f142194a;

        /* renamed from: b */
        public final int f142195b;

        public b(View view, AttributeSet attributeSet, int i11, int i12) {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C39088R.styleable.GifView, i11, i12);
            this.f142194a = typedArrayObtainStyledAttributes.getBoolean(C39088R.styleable.GifView_freezesAnimation, false);
            this.f142195b = typedArrayObtainStyledAttributes.getInt(C39088R.styleable.GifView_loopCount, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b() {
            this.f142194a = false;
            this.f142195b = -1;
        }
    }
}
