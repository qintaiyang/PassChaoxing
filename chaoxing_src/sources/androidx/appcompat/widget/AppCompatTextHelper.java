package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0269R;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.TypedValueCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class AppCompatTextHelper {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private static final int TEXT_FONT_WEIGHT_UNSPECIFIED = -1;
    private boolean mAsyncFontPending;

    @NonNull
    private final AppCompatTextViewAutoSizeHelper mAutoSizeTextHelper;
    private TintInfo mDrawableBottomTint;
    private TintInfo mDrawableEndTint;
    private TintInfo mDrawableLeftTint;
    private TintInfo mDrawableRightTint;
    private TintInfo mDrawableStartTint;
    private TintInfo mDrawableTint;
    private TintInfo mDrawableTopTint;
    private Typeface mFontTypeface;

    @NonNull
    private final TextView mView;
    private int mStyle = 0;
    private int mFontWeight = -1;

    private void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.mView;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.mView.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.mView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
        TextView textView2 = this.mView;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(21)
    public static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        public static Locale forLanguageTag(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(24)
    public static class Api24Impl {
        private Api24Impl() {
        }

        @DoNotInline
        public static LocaleList forLanguageTags(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @DoNotInline
        public static void setTextLocales(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(26)
    public static class Api26Impl {
        private Api26Impl() {
        }

        @DoNotInline
        public static int getAutoSizeStepGranularity(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @DoNotInline
        public static void setAutoSizeTextTypeUniformWithConfiguration(TextView textView, int i11, int i12, int i13, int i14) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
        }

        @DoNotInline
        public static void setAutoSizeTextTypeUniformWithPresetSizes(TextView textView, int[] iArr, int i11) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
        }

        @DoNotInline
        public static boolean setFontVariationSettings(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(28)
    public static class Api28Impl {
        private Api28Impl() {
        }

        @DoNotInline
        public static Typeface create(Typeface typeface, int i11, boolean z11) {
            return Typeface.create(typeface, i11, z11);
        }
    }

    private void applyCompoundDrawableTint(Drawable drawable, TintInfo tintInfo) {
        if (drawable == null || tintInfo == null) {
            return;
        }
        AppCompatDrawableManager.tintDrawable(drawable, tintInfo, this.mView.getDrawableState());
    }

    private void setCompoundTints() {
        TintInfo tintInfo = this.mDrawableTint;
        this.mDrawableLeftTint = tintInfo;
        this.mDrawableTopTint = tintInfo;
        this.mDrawableRightTint = tintInfo;
        this.mDrawableBottomTint = tintInfo;
        this.mDrawableStartTint = tintInfo;
        this.mDrawableEndTint = tintInfo;
    }

    private void setTextSizeInternal(int i11, float f11) {
        this.mAutoSizeTextHelper.setTextSizeInternal(i11, f11);
    }

    private void updateTypefaceAndStyle(Context context, TintTypedArray tintTypedArray) {
        String string;
        this.mStyle = tintTypedArray.getInt(C0269R.styleable.TextAppearance_android_textStyle, this.mStyle);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int i12 = tintTypedArray.getInt(C0269R.styleable.TextAppearance_android_textFontWeight, -1);
            this.mFontWeight = i12;
            if (i12 != -1) {
                this.mStyle &= 2;
            }
        }
        if (!tintTypedArray.hasValue(C0269R.styleable.TextAppearance_android_fontFamily) && !tintTypedArray.hasValue(C0269R.styleable.TextAppearance_fontFamily)) {
            if (tintTypedArray.hasValue(C0269R.styleable.TextAppearance_android_typeface)) {
                this.mAsyncFontPending = false;
                int i13 = tintTypedArray.getInt(C0269R.styleable.TextAppearance_android_typeface, 1);
                if (i13 == 1) {
                    this.mFontTypeface = Typeface.SANS_SERIF;
                    return;
                } else if (i13 == 2) {
                    this.mFontTypeface = Typeface.SERIF;
                    return;
                } else {
                    if (i13 != 3) {
                        return;
                    }
                    this.mFontTypeface = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.mFontTypeface = null;
        int i14 = tintTypedArray.hasValue(C0269R.styleable.TextAppearance_fontFamily) ? C0269R.styleable.TextAppearance_fontFamily : C0269R.styleable.TextAppearance_android_fontFamily;
        final int i15 = this.mFontWeight;
        final int i16 = this.mStyle;
        if (!context.isRestricted()) {
            final WeakReference weakReference = new WeakReference(this.mView);
            try {
                Typeface font = tintTypedArray.getFont(i14, this.mStyle, new ResourcesCompat.FontCallback() { // from class: androidx.appcompat.widget.AppCompatTextHelper.1
                    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                    public void onFontRetrieved(@NonNull Typeface typeface) {
                        int i17;
                        if (Build.VERSION.SDK_INT >= 28 && (i17 = i15) != -1) {
                            typeface = Api28Impl.create(typeface, i17, (i16 & 2) != 0);
                        }
                        AppCompatTextHelper.this.onAsyncTypefaceReceived(weakReference, typeface);
                    }

                    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                    public void onFontRetrievalFailed(int i17) {
                    }
                });
                if (font != null) {
                    if (i11 < 28 || this.mFontWeight == -1) {
                        this.mFontTypeface = font;
                    } else {
                        this.mFontTypeface = Api28Impl.create(Typeface.create(font, 0), this.mFontWeight, (this.mStyle & 2) != 0);
                    }
                }
                this.mAsyncFontPending = this.mFontTypeface == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.mFontTypeface != null || (string = tintTypedArray.getString(i14)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.mFontWeight == -1) {
            this.mFontTypeface = Typeface.create(string, this.mStyle);
        } else {
            this.mFontTypeface = Api28Impl.create(Typeface.create(string, 0), this.mFontWeight, (this.mStyle & 2) != 0);
        }
    }

    public void applyCompoundDrawablesTints() {
        if (this.mDrawableLeftTint != null || this.mDrawableTopTint != null || this.mDrawableRightTint != null || this.mDrawableBottomTint != null) {
            Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
            applyCompoundDrawableTint(compoundDrawables[0], this.mDrawableLeftTint);
            applyCompoundDrawableTint(compoundDrawables[1], this.mDrawableTopTint);
            applyCompoundDrawableTint(compoundDrawables[2], this.mDrawableRightTint);
            applyCompoundDrawableTint(compoundDrawables[3], this.mDrawableBottomTint);
        }
        if (this.mDrawableStartTint == null && this.mDrawableEndTint == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
        applyCompoundDrawableTint(compoundDrawablesRelative[0], this.mDrawableStartTint);
        applyCompoundDrawableTint(compoundDrawablesRelative[2], this.mDrawableEndTint);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void autoSizeText() {
        this.mAutoSizeTextHelper.autoSizeText();
    }

    public int getAutoSizeMaxTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMaxTextSize();
    }

    public int getAutoSizeMinTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMinTextSize();
    }

    public int getAutoSizeStepGranularity() {
        return this.mAutoSizeTextHelper.getAutoSizeStepGranularity();
    }

    public int[] getAutoSizeTextAvailableSizes() {
        return this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
    }

    public int getAutoSizeTextType() {
        return this.mAutoSizeTextHelper.getAutoSizeTextType();
    }

    @Nullable
    public ColorStateList getCompoundDrawableTintList() {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo != null) {
            return tintInfo.mTintList;
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getCompoundDrawableTintMode() {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo != null) {
            return tintInfo.mTintMode;
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean isAutoSizeEnabled() {
        return this.mAutoSizeTextHelper.isAutoSizeEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ed  */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadFromAttributes(@Nullable AttributeSet attributeSet, int i11) {
        String string;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        boolean z11;
        boolean z12;
        String string2;
        boolean z13;
        boolean z14;
        Typeface typeface;
        TintTypedArray tintTypedArrayObtainStyledAttributes;
        int resourceId;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        int i12;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i13;
        float dimensionPixelSize3;
        int i14;
        int[] autoSizeTextAvailableSizes;
        Context context = this.mView.getContext();
        AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
        TintTypedArray tintTypedArrayObtainStyledAttributes2 = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0269R.styleable.AppCompatTextHelper, i11, 0);
        TextView textView = this.mView;
        ViewCompat.saveAttributeDataForStyleable(textView, textView.getContext(), C0269R.styleable.AppCompatTextHelper, attributeSet, tintTypedArrayObtainStyledAttributes2.getWrappedTypeArray(), i11, 0);
        int resourceId2 = tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (tintTypedArrayObtainStyledAttributes2.hasValue(C0269R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.mDrawableLeftTint = createTintInfo(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (tintTypedArrayObtainStyledAttributes2.hasValue(C0269R.styleable.AppCompatTextHelper_android_drawableTop)) {
            this.mDrawableTopTint = createTintInfo(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (tintTypedArrayObtainStyledAttributes2.hasValue(C0269R.styleable.AppCompatTextHelper_android_drawableRight)) {
            this.mDrawableRightTint = createTintInfo(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (tintTypedArrayObtainStyledAttributes2.hasValue(C0269R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.mDrawableBottomTint = createTintInfo(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (tintTypedArrayObtainStyledAttributes2.hasValue(C0269R.styleable.AppCompatTextHelper_android_drawableStart)) {
            this.mDrawableStartTint = createTintInfo(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (tintTypedArrayObtainStyledAttributes2.hasValue(C0269R.styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.mDrawableEndTint = createTintInfo(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes2.getResourceId(C0269R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        tintTypedArrayObtainStyledAttributes2.recycle();
        boolean z15 = this.mView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId2 != -1) {
            TintTypedArray tintTypedArrayObtainStyledAttributes3 = TintTypedArray.obtainStyledAttributes(context, resourceId2, C0269R.styleable.TextAppearance);
            if (z15 || !tintTypedArrayObtainStyledAttributes3.hasValue(C0269R.styleable.TextAppearance_textAllCaps)) {
                z11 = false;
                z12 = false;
            } else {
                z11 = tintTypedArrayObtainStyledAttributes3.getBoolean(C0269R.styleable.TextAppearance_textAllCaps, false);
                z12 = true;
            }
            updateTypefaceAndStyle(context, tintTypedArrayObtainStyledAttributes3);
            int i15 = Build.VERSION.SDK_INT;
            if (i15 < 23) {
                colorStateList2 = tintTypedArrayObtainStyledAttributes3.hasValue(C0269R.styleable.TextAppearance_android_textColor) ? tintTypedArrayObtainStyledAttributes3.getColorStateList(C0269R.styleable.TextAppearance_android_textColor) : null;
                colorStateList3 = tintTypedArrayObtainStyledAttributes3.hasValue(C0269R.styleable.TextAppearance_android_textColorHint) ? tintTypedArrayObtainStyledAttributes3.getColorStateList(C0269R.styleable.TextAppearance_android_textColorHint) : null;
                colorStateList = tintTypedArrayObtainStyledAttributes3.hasValue(C0269R.styleable.TextAppearance_android_textColorLink) ? tintTypedArrayObtainStyledAttributes3.getColorStateList(C0269R.styleable.TextAppearance_android_textColorLink) : null;
            } else {
                colorStateList = null;
                colorStateList2 = null;
                colorStateList3 = null;
            }
            string = tintTypedArrayObtainStyledAttributes3.hasValue(C0269R.styleable.TextAppearance_textLocale) ? tintTypedArrayObtainStyledAttributes3.getString(C0269R.styleable.TextAppearance_textLocale) : null;
            string2 = (i15 < 26 || !tintTypedArrayObtainStyledAttributes3.hasValue(C0269R.styleable.TextAppearance_fontVariationSettings)) ? null : tintTypedArrayObtainStyledAttributes3.getString(C0269R.styleable.TextAppearance_fontVariationSettings);
            tintTypedArrayObtainStyledAttributes3.recycle();
        } else {
            string = null;
            colorStateList = null;
            colorStateList2 = null;
            colorStateList3 = null;
            z11 = false;
            z12 = false;
            string2 = null;
        }
        TintTypedArray tintTypedArrayObtainStyledAttributes4 = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0269R.styleable.TextAppearance, i11, 0);
        if (!z15 && tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_textAllCaps)) {
            z11 = tintTypedArrayObtainStyledAttributes4.getBoolean(C0269R.styleable.TextAppearance_textAllCaps, false);
            z12 = true;
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 23) {
            if (tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_android_textColor)) {
                colorStateList2 = tintTypedArrayObtainStyledAttributes4.getColorStateList(C0269R.styleable.TextAppearance_android_textColor);
            }
            if (tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_android_textColorHint)) {
                colorStateList3 = tintTypedArrayObtainStyledAttributes4.getColorStateList(C0269R.styleable.TextAppearance_android_textColorHint);
            }
            if (tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_android_textColorLink)) {
                colorStateList = tintTypedArrayObtainStyledAttributes4.getColorStateList(C0269R.styleable.TextAppearance_android_textColorLink);
            }
        }
        if (tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_textLocale)) {
            string = tintTypedArrayObtainStyledAttributes4.getString(C0269R.styleable.TextAppearance_textLocale);
        }
        if (i16 >= 26 && tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_fontVariationSettings)) {
            string2 = tintTypedArrayObtainStyledAttributes4.getString(C0269R.styleable.TextAppearance_fontVariationSettings);
        }
        if (i16 < 28 || !tintTypedArrayObtainStyledAttributes4.hasValue(C0269R.styleable.TextAppearance_android_textSize)) {
            z13 = z15;
        } else {
            z13 = z15;
            if (tintTypedArrayObtainStyledAttributes4.getDimensionPixelSize(C0269R.styleable.TextAppearance_android_textSize, -1) == 0) {
                z14 = z12;
                this.mView.setTextSize(0, 0.0f);
            }
            updateTypefaceAndStyle(context, tintTypedArrayObtainStyledAttributes4);
            tintTypedArrayObtainStyledAttributes4.recycle();
            if (colorStateList2 != null) {
                this.mView.setTextColor(colorStateList2);
            }
            if (colorStateList3 != null) {
                this.mView.setHintTextColor(colorStateList3);
            }
            if (colorStateList != null) {
                this.mView.setLinkTextColor(colorStateList);
            }
            if (!z13 && z14) {
                setAllCaps(z11);
            }
            typeface = this.mFontTypeface;
            if (typeface != null) {
                if (this.mFontWeight == -1) {
                    this.mView.setTypeface(typeface, this.mStyle);
                } else {
                    this.mView.setTypeface(typeface);
                }
            }
            if (string2 != null) {
                Api26Impl.setFontVariationSettings(this.mView, string2);
            }
            if (string != null) {
                if (i16 >= 24) {
                    Api24Impl.setTextLocales(this.mView, Api24Impl.forLanguageTags(string));
                } else {
                    this.mView.setTextLocale(Api21Impl.forLanguageTag(string.split(",")[0]));
                }
            }
            this.mAutoSizeTextHelper.loadFromAttributes(attributeSet, i11);
            if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE && this.mAutoSizeTextHelper.getAutoSizeTextType() != 0) {
                autoSizeTextAvailableSizes = this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
                if (autoSizeTextAvailableSizes.length > 0) {
                    if (Api26Impl.getAutoSizeStepGranularity(this.mView) != -1.0f) {
                        Api26Impl.setAutoSizeTextTypeUniformWithConfiguration(this.mView, this.mAutoSizeTextHelper.getAutoSizeMinTextSize(), this.mAutoSizeTextHelper.getAutoSizeMaxTextSize(), this.mAutoSizeTextHelper.getAutoSizeStepGranularity(), 0);
                    } else {
                        Api26Impl.setAutoSizeTextTypeUniformWithPresetSizes(this.mView, autoSizeTextAvailableSizes, 0);
                    }
                }
            }
            tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0269R.styleable.AppCompatTextView);
            int resourceId3 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableLeftCompat, -1);
            Drawable drawable6 = resourceId3 == -1 ? appCompatDrawableManager.getDrawable(context, resourceId3) : null;
            int resourceId4 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableTopCompat, -1);
            Drawable drawable7 = resourceId4 == -1 ? appCompatDrawableManager.getDrawable(context, resourceId4) : null;
            int resourceId5 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableRightCompat, -1);
            Drawable drawable8 = resourceId5 == -1 ? appCompatDrawableManager.getDrawable(context, resourceId5) : null;
            int resourceId6 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableBottomCompat, -1);
            Drawable drawable9 = resourceId6 == -1 ? appCompatDrawableManager.getDrawable(context, resourceId6) : null;
            int resourceId7 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableStartCompat, -1);
            Drawable drawable10 = resourceId7 == -1 ? appCompatDrawableManager.getDrawable(context, resourceId7) : null;
            resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableEndCompat, -1);
            if (resourceId == -1) {
                Drawable drawable11 = drawable10;
                drawable5 = appCompatDrawableManager.getDrawable(context, resourceId);
                drawable = drawable7;
                drawable2 = drawable8;
                drawable3 = drawable9;
                drawable4 = drawable11;
            } else {
                drawable = drawable7;
                drawable2 = drawable8;
                drawable3 = drawable9;
                drawable4 = drawable10;
                drawable5 = null;
            }
            setCompoundDrawables(drawable6, drawable, drawable2, drawable3, drawable4, drawable5);
            if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.AppCompatTextView_drawableTint)) {
                TextViewCompat.setCompoundDrawableTintList(this.mView, tintTypedArrayObtainStyledAttributes.getColorStateList(C0269R.styleable.AppCompatTextView_drawableTint));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.AppCompatTextView_drawableTintMode)) {
                i12 = -1;
            } else {
                i12 = -1;
                TextViewCompat.setCompoundDrawableTintMode(this.mView, DrawableUtils.parseTintMode(tintTypedArrayObtainStyledAttributes.getInt(C0269R.styleable.AppCompatTextView_drawableTintMode, -1), null));
            }
            dimensionPixelSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.AppCompatTextView_firstBaselineToTopHeight, i12);
            dimensionPixelSize2 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.AppCompatTextView_lastBaselineToBottomHeight, i12);
            if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.AppCompatTextView_lineHeight)) {
                i13 = -1;
                dimensionPixelSize3 = -1.0f;
            } else {
                TypedValue typedValuePeekValue = tintTypedArrayObtainStyledAttributes.peekValue(C0269R.styleable.AppCompatTextView_lineHeight);
                if (typedValuePeekValue != null && typedValuePeekValue.type == 5) {
                    int unitFromComplexDimension = TypedValueCompat.getUnitFromComplexDimension(typedValuePeekValue.data);
                    dimensionPixelSize3 = TypedValue.complexToFloat(typedValuePeekValue.data);
                    i14 = unitFromComplexDimension;
                    i13 = -1;
                    tintTypedArrayObtainStyledAttributes.recycle();
                    if (dimensionPixelSize != i13) {
                        TextViewCompat.setFirstBaselineToTopHeight(this.mView, dimensionPixelSize);
                    }
                    if (dimensionPixelSize2 != i13) {
                        TextViewCompat.setLastBaselineToBottomHeight(this.mView, dimensionPixelSize2);
                    }
                    if (dimensionPixelSize3 != -1.0f) {
                        if (i14 == i13) {
                            TextViewCompat.setLineHeight(this.mView, (int) dimensionPixelSize3);
                            return;
                        } else {
                            TextViewCompat.setLineHeight(this.mView, i14, dimensionPixelSize3);
                            return;
                        }
                    }
                    return;
                }
                i13 = -1;
                dimensionPixelSize3 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.AppCompatTextView_lineHeight, -1);
            }
            i14 = -1;
            tintTypedArrayObtainStyledAttributes.recycle();
            if (dimensionPixelSize != i13) {
            }
            if (dimensionPixelSize2 != i13) {
            }
            if (dimensionPixelSize3 != -1.0f) {
            }
        }
        z14 = z12;
        updateTypefaceAndStyle(context, tintTypedArrayObtainStyledAttributes4);
        tintTypedArrayObtainStyledAttributes4.recycle();
        if (colorStateList2 != null) {
        }
        if (colorStateList3 != null) {
        }
        if (colorStateList != null) {
        }
        if (!z13) {
            setAllCaps(z11);
        }
        typeface = this.mFontTypeface;
        if (typeface != null) {
        }
        if (string2 != null) {
        }
        if (string != null) {
        }
        this.mAutoSizeTextHelper.loadFromAttributes(attributeSet, i11);
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE) {
            autoSizeTextAvailableSizes = this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
            if (autoSizeTextAvailableSizes.length > 0) {
            }
        }
        tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0269R.styleable.AppCompatTextView);
        int resourceId32 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        if (resourceId32 == -1) {
        }
        int resourceId42 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableTopCompat, -1);
        if (resourceId42 == -1) {
        }
        int resourceId52 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableRightCompat, -1);
        if (resourceId52 == -1) {
        }
        int resourceId62 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        if (resourceId62 == -1) {
        }
        int resourceId72 = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableStartCompat, -1);
        if (resourceId72 == -1) {
        }
        resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(C0269R.styleable.AppCompatTextView_drawableEndCompat, -1);
        if (resourceId == -1) {
        }
        setCompoundDrawables(drawable6, drawable, drawable2, drawable3, drawable4, drawable5);
        if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.AppCompatTextView_drawableTint)) {
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.AppCompatTextView_drawableTintMode)) {
        }
        dimensionPixelSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.AppCompatTextView_firstBaselineToTopHeight, i12);
        dimensionPixelSize2 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.AppCompatTextView_lastBaselineToBottomHeight, i12);
        if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.AppCompatTextView_lineHeight)) {
        }
        i14 = -1;
        tintTypedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelSize != i13) {
        }
        if (dimensionPixelSize2 != i13) {
        }
        if (dimensionPixelSize3 != -1.0f) {
        }
    }

    public void onAsyncTypefaceReceived(WeakReference<TextView> weakReference, final Typeface typeface) {
        if (this.mAsyncFontPending) {
            this.mFontTypeface = typeface;
            final TextView textView = weakReference.get();
            if (textView != null) {
                if (!textView.isAttachedToWindow()) {
                    textView.setTypeface(typeface, this.mStyle);
                } else {
                    final int i11 = this.mStyle;
                    textView.post(new Runnable() { // from class: androidx.appcompat.widget.AppCompatTextHelper.2
                        @Override // java.lang.Runnable
                        public void run() {
                            textView.setTypeface(typeface, i11);
                        }
                    });
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE) {
            return;
        }
        autoSizeText();
    }

    public void onSetTextAppearance(Context context, int i11) {
        String string;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, i11, C0269R.styleable.TextAppearance);
        if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.TextAppearance_textAllCaps)) {
            setAllCaps(tintTypedArrayObtainStyledAttributes.getBoolean(C0269R.styleable.TextAppearance_textAllCaps, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 23) {
            if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.TextAppearance_android_textColor) && (colorStateList3 = tintTypedArrayObtainStyledAttributes.getColorStateList(C0269R.styleable.TextAppearance_android_textColor)) != null) {
                this.mView.setTextColor(colorStateList3);
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.TextAppearance_android_textColorLink) && (colorStateList2 = tintTypedArrayObtainStyledAttributes.getColorStateList(C0269R.styleable.TextAppearance_android_textColorLink)) != null) {
                this.mView.setLinkTextColor(colorStateList2);
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.TextAppearance_android_textColorHint) && (colorStateList = tintTypedArrayObtainStyledAttributes.getColorStateList(C0269R.styleable.TextAppearance_android_textColorHint)) != null) {
                this.mView.setHintTextColor(colorStateList);
            }
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.TextAppearance_android_textSize) && tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(C0269R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        updateTypefaceAndStyle(context, tintTypedArrayObtainStyledAttributes);
        if (i12 >= 26 && tintTypedArrayObtainStyledAttributes.hasValue(C0269R.styleable.TextAppearance_fontVariationSettings) && (string = tintTypedArrayObtainStyledAttributes.getString(C0269R.styleable.TextAppearance_fontVariationSettings)) != null) {
            Api26Impl.setFontVariationSettings(this.mView, string);
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            this.mView.setTypeface(typeface, this.mStyle);
        }
    }

    public void populateSurroundingTextIfNeeded(@NonNull TextView textView, @Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        EditorInfoCompat.setInitialSurroundingText(editorInfo, textView.getText());
    }

    public void setAllCaps(boolean z11) {
        this.mView.setAllCaps(z11);
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i11) throws IllegalArgumentException {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
    }

    public void setAutoSizeTextTypeWithDefaults(int i11) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeWithDefaults(i11);
    }

    public void setCompoundDrawableTintList(@Nullable ColorStateList colorStateList) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new TintInfo();
        }
        TintInfo tintInfo = this.mDrawableTint;
        tintInfo.mTintList = colorStateList;
        tintInfo.mHasTintList = colorStateList != null;
        setCompoundTints();
    }

    public void setCompoundDrawableTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new TintInfo();
        }
        TintInfo tintInfo = this.mDrawableTint;
        tintInfo.mTintMode = mode;
        tintInfo.mHasTintMode = mode != null;
        setCompoundTints();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setTextSize(int i11, float f11) {
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE || isAutoSizeEnabled()) {
            return;
        }
        setTextSizeInternal(i11, f11);
    }

    public AppCompatTextHelper(@NonNull TextView textView) {
        this.mView = textView;
        this.mAutoSizeTextHelper = new AppCompatTextViewAutoSizeHelper(textView);
    }

    private static TintInfo createTintInfo(Context context, AppCompatDrawableManager appCompatDrawableManager, int i11) {
        ColorStateList tintList = appCompatDrawableManager.getTintList(context, i11);
        if (tintList != null) {
            TintInfo tintInfo = new TintInfo();
            tintInfo.mHasTintList = true;
            tintInfo.mTintList = tintList;
            return tintInfo;
        }
        return null;
    }

    public void onSetCompoundDrawables() {
        applyCompoundDrawablesTints();
    }
}
