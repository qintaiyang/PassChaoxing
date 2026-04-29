package com.google.android.material.resources;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import com.google.android.material.C26201R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MaterialAttributes {
    public static int resolveOrThrow(@NonNull Context context, @AttrRes int i11, @NonNull String str) {
        return resolveTypedValueOrThrow(context, i11, str).data;
    }

    @NonNull
    public static TypedValue resolveTypedValueOrThrow(@NonNull View view, @AttrRes int i11) {
        return resolveTypedValueOrThrow(view.getContext(), i11, view.getClass().getCanonicalName());
    }

    @Nullable
    public static TypedValue resolve(@NonNull Context context, @AttrRes int i11) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i11, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    @Px
    public static int resolveMinimumAccessibleTouchTarget(@NonNull Context context) {
        return resolveDimension(context, C26201R.attr.minTouchTargetSize, C26201R.dimen.mtrl_min_touch_target_size);
    }

    public static int resolveOrThrow(@NonNull View view, @AttrRes int i11) {
        return resolveTypedValueOrThrow(view, i11).data;
    }

    public static boolean resolveBoolean(@NonNull Context context, @AttrRes int i11, boolean z11) {
        TypedValue typedValueResolve = resolve(context, i11);
        if (typedValueResolve != null && typedValueResolve.type == 18) {
            if (typedValueResolve.data != 0) {
                return true;
            }
            return false;
        }
        return z11;
    }

    public static boolean resolveBooleanOrThrow(@NonNull Context context, @AttrRes int i11, @NonNull String str) {
        if (resolveOrThrow(context, i11, str) != 0) {
            return true;
        }
        return false;
    }

    @Px
    public static int resolveDimension(@NonNull Context context, @AttrRes int i11, @DimenRes int i12) throws Resources.NotFoundException {
        float dimension;
        TypedValue typedValueResolve = resolve(context, i11);
        if (typedValueResolve != null && typedValueResolve.type == 5) {
            dimension = typedValueResolve.getDimension(context.getResources().getDisplayMetrics());
        } else {
            dimension = context.getResources().getDimension(i12);
        }
        return (int) dimension;
    }

    public static int resolveInteger(@NonNull Context context, @AttrRes int i11, int i12) {
        TypedValue typedValueResolve = resolve(context, i11);
        if (typedValueResolve != null && typedValueResolve.type == 16) {
            return typedValueResolve.data;
        }
        return i12;
    }

    @NonNull
    public static TypedValue resolveTypedValueOrThrow(@NonNull Context context, @AttrRes int i11, @NonNull String str) {
        TypedValue typedValueResolve = resolve(context, i11);
        if (typedValueResolve != null) {
            return typedValueResolve;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i11)));
    }
}
