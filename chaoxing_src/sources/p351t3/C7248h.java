package p351t3;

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
public final class C7248h {

    /* renamed from: a */
    public static volatile boolean f22701a = true;

    /* renamed from: b */
    public static Drawable m24244b(Context context, Context context2, @DrawableRes int i9) {
        return m24245c(context, context2, i9, null);
    }

    /* renamed from: c */
    public static Drawable m24245c(Context context, Context context2, @DrawableRes int i9, @Nullable Resources.Theme theme) {
        try {
            if (f22701a) {
                return m24247e(context2, i9, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return ContextCompat.getDrawable(context2, i9);
        } catch (NoClassDefFoundError unused2) {
            f22701a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m24246d(context2, i9, theme);
    }

    /* renamed from: e */
    public static Drawable m24247e(Context context, @DrawableRes int i9, @Nullable Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.getDrawable(context, i9);
    }

    /* renamed from: a */
    public static Drawable m24243a(Context context, @DrawableRes int i9, @Nullable Resources.Theme theme) {
        return m24245c(context, context, i9, theme);
    }

    /* renamed from: d */
    public static Drawable m24246d(Context context, @DrawableRes int i9, @Nullable Resources.Theme theme) {
        return ResourcesCompat.getDrawable(context.getResources(), i9, theme);
    }
}
