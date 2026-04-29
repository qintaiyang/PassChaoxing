package p955t3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40150h {

    /* renamed from: a */
    public static volatile boolean f146354a = true;

    /* renamed from: b */
    public static Drawable m163144b(Context context, Context context2, @DrawableRes int i11) {
        return m163145c(context, context2, i11, null);
    }

    /* renamed from: c */
    public static Drawable m163145c(Context context, Context context2, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        try {
            if (f146354a) {
                return m163147e(context2, i11, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e11) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e11;
            }
            return ContextCompat.getDrawable(context2, i11);
        } catch (NoClassDefFoundError unused2) {
            f146354a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m163146d(context2, i11, theme);
    }

    /* renamed from: e */
    public static Drawable m163147e(Context context, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.getDrawable(context, i11);
    }

    /* renamed from: a */
    public static Drawable m163143a(Context context, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        return m163145c(context, context, i11, theme);
    }

    /* renamed from: d */
    public static Drawable m163146d(Context context, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        return ResourcesCompat.getDrawable(context.getResources(), i11, theme);
    }
}
