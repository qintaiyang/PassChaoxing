package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleableRes;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TypedArrayKt {
    private static final void checkAttribute(TypedArray typedArray, @StyleableRes int i11) {
        if (typedArray.hasValue(i11)) {
        } else {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
    }

    public static final boolean getBooleanOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getBoolean(i11, false);
    }

    @ColorInt
    public static final int getColorOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getColor(i11, 0);
    }

    @NotNull
    public static final ColorStateList getColorStateListOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        ColorStateList colorStateList = typedArray.getColorStateList(i11);
        if (colorStateList != null) {
            return colorStateList;
        }
        throw new IllegalStateException("Attribute value was not a color or color state list.");
    }

    public static final float getDimensionOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getDimension(i11, 0.0f);
    }

    @Dimension
    public static final int getDimensionPixelOffsetOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getDimensionPixelOffset(i11, 0);
    }

    @Dimension
    public static final int getDimensionPixelSizeOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getDimensionPixelSize(i11, 0);
    }

    @NotNull
    public static final Drawable getDrawableOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        Drawable drawable = typedArray.getDrawable(i11);
        C35645f0.m144273m(drawable);
        return drawable;
    }

    public static final float getFloatOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getFloat(i11, 0.0f);
    }

    @RequiresApi(26)
    @NotNull
    public static final Typeface getFontOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return TypedArrayApi26ImplKt.getFont(typedArray, i11);
    }

    public static final int getIntOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getInt(i11, 0);
    }

    public static final int getIntegerOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getInteger(i11, 0);
    }

    @AnyRes
    public static final int getResourceIdOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getResourceId(i11, 0);
    }

    @NotNull
    public static final String getStringOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        String string = typedArray.getString(i11);
        if (string != null) {
            return string;
        }
        throw new IllegalStateException("Attribute value could not be coerced to String.");
    }

    @NotNull
    public static final CharSequence[] getTextArrayOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        return typedArray.getTextArray(i11);
    }

    @NotNull
    public static final CharSequence getTextOrThrow(@NotNull TypedArray typedArray, @StyleableRes int i11) {
        checkAttribute(typedArray, i11);
        CharSequence text = typedArray.getText(i11);
        if (text != null) {
            return text;
        }
        throw new IllegalStateException("Attribute value could not be coerced to CharSequence.");
    }

    public static final <R> R use(@NotNull TypedArray typedArray, @NotNull InterfaceC39210l<? super TypedArray, ? extends R> interfaceC39210l) {
        R rInvoke = interfaceC39210l.invoke(typedArray);
        typedArray.recycle();
        return rInvoke;
    }
}
