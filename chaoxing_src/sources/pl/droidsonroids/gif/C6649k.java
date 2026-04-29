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
public final class C6649k {

    /* renamed from: a */
    public static final String f20062a = "http://schemas.android.com/apk/res/android";

    /* renamed from: b */
    public static final List<String> f20063b = Arrays.asList("raw", "drawable", "mipmap");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.k$a */
    public static class a extends b {

        /* renamed from: c */
        public final int f20064c;

        /* renamed from: d */
        public final int f20065d;

        public a(ImageView imageView, AttributeSet attributeSet, int i9, int i10) {
            super(imageView, attributeSet, i9, i10);
            this.f20064c = m21959a(imageView, attributeSet, true);
            this.f20065d = m21959a(imageView, attributeSet, false);
        }

        /* renamed from: a */
        public static int m21959a(ImageView imageView, AttributeSet attributeSet, boolean z9) {
            int attributeResourceValue = attributeSet.getAttributeResourceValue(C6649k.f20062a, z9 ? MapBundleKey.MapObjKey.OBJ_SRC : "background", 0);
            if (attributeResourceValue > 0) {
                if (C6649k.f20063b.contains(imageView.getResources().getResourceTypeName(attributeResourceValue)) && !C6649k.m21958e(imageView, z9, attributeResourceValue)) {
                    return attributeResourceValue;
                }
            }
            return 0;
        }

        public a() {
            this.f20064c = 0;
            this.f20065d = 0;
        }
    }

    /* renamed from: a */
    public static void m21954a(int i9, Drawable drawable) {
        if (drawable instanceof C6643e) {
            ((C6643e) drawable).m21879F(i9);
        }
    }

    /* renamed from: b */
    public static float m21955b(@NonNull Resources resources, @DrawableRes @RawRes int i9) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i9, typedValue, true);
        int i10 = typedValue.density;
        if (i10 == 0) {
            i10 = 160;
        } else if (i10 == 65535) {
            i10 = 0;
        }
        int i11 = resources.getDisplayMetrics().densityDpi;
        if (i10 <= 0 || i11 <= 0) {
            return 1.0f;
        }
        return i11 / i10;
    }

    /* renamed from: c */
    public static a m21956c(ImageView imageView, AttributeSet attributeSet, int i9, int i10) {
        if (attributeSet == null || imageView.isInEditMode()) {
            return new a();
        }
        a aVar = new a(imageView, attributeSet, i9, i10);
        int i11 = aVar.f20067b;
        if (i11 >= 0) {
            m21954a(i11, imageView.getDrawable());
            m21954a(i11, imageView.getBackground());
        }
        return aVar;
    }

    /* renamed from: d */
    public static boolean m21957d(ImageView imageView, Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            imageView.setImageDrawable(new C6643e(imageView.getContext().getContentResolver(), uri));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m21958e(ImageView imageView, boolean z9, int i9) throws Resources.NotFoundException {
        Resources resources = imageView.getResources();
        if (resources != null) {
            try {
                if (!f20063b.contains(resources.getResourceTypeName(i9))) {
                    return false;
                }
                C6643e c6643e = new C6643e(resources, i9);
                if (z9) {
                    imageView.setImageDrawable(c6643e);
                    return true;
                }
                imageView.setBackground(c6643e);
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
        public boolean f20066a;

        /* renamed from: b */
        public final int f20067b;

        public b(View view, AttributeSet attributeSet, int i9, int i10) {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C6638R.styleable.GifView, i9, i10);
            this.f20066a = typedArrayObtainStyledAttributes.getBoolean(C6638R.styleable.GifView_freezesAnimation, false);
            this.f20067b = typedArrayObtainStyledAttributes.getInt(C6638R.styleable.GifView_loopCount, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b() {
            this.f20066a = false;
            this.f20067b = -1;
        }
    }
}
