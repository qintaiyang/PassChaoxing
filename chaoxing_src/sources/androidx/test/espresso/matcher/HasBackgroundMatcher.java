package androidx.test.espresso.matcher;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class HasBackgroundMatcher extends TypeSafeMatcher<View> {
    private static final String TAG = "HasBackgroundMatcher";
    private final int drawableId;

    @Override // org.hamcrest.TypeSafeMatcher
    public boolean matchesSafely(View view) {
        return assertDrawable(view.getBackground(), this.drawableId, view);
    }

    private static boolean assertDrawable(Drawable drawable, int i11, View view) throws Throwable {
        Bitmap bitmapDecodeResource;
        if (drawable == null || !(drawable instanceof BitmapDrawable)) {
            return false;
        }
        try {
            bitmapDecodeResource = BitmapFactory.decodeResource(view.getContext().getResources(), i11);
            try {
                boolean zSameAs = ((BitmapDrawable) drawable).getBitmap().sameAs(bitmapDecodeResource);
                if (bitmapDecodeResource != null) {
                    bitmapDecodeResource.recycle();
                }
                return zSameAs;
            } catch (Throwable th2) {
                th = th2;
                if (bitmapDecodeResource != null) {
                    bitmapDecodeResource.recycle();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmapDecodeResource = null;
        }
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("has background with drawable ID: " + this.drawableId);
    }

    public HasBackgroundMatcher(int i11) {
        this.drawableId = i11;
    }
}
