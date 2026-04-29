package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import pl.droidsonroids.gif.C39099k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GifTextView extends TextView {

    /* renamed from: a */
    public C39099k.b f142148a;

    public GifTextView(Context context) {
        super(context);
    }

    /* renamed from: d */
    public static void m159101d(Drawable[] drawableArr, boolean z11) {
        for (Drawable drawable : drawableArr) {
            if (drawable != null) {
                drawable.setVisible(z11, false);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Drawable[] drawableArr = new Drawable[7];
        if (this.f142148a.f142194a) {
            Drawable[] compoundDrawables = getCompoundDrawables();
            System.arraycopy(compoundDrawables, 0, drawableArr, 0, compoundDrawables.length);
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            drawableArr[4] = compoundDrawablesRelative[0];
            drawableArr[5] = compoundDrawablesRelative[2];
            drawableArr[6] = getBackground();
        }
        return new GifViewSavedState(super.onSaveInstanceState(), drawableArr);
    }

    public GifTextView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        m159104c(attributeSet, 0, 0);
    }

    /* renamed from: a */
    public final void m159102a() {
        if (this.f142148a.f142195b < 0) {
            return;
        }
        for (Drawable drawable : getCompoundDrawables()) {
            C39099k.m159218a(this.f142148a.f142195b, drawable);
        }
        for (Drawable drawable2 : getCompoundDrawablesRelative()) {
            C39099k.m159218a(this.f142148a.f142195b, drawable2);
        }
        C39099k.m159218a(this.f142148a.f142195b, getBackground());
    }

    /* renamed from: b */
    public final Drawable m159103b(int i11) throws Resources.NotFoundException {
        if (i11 == 0) {
            return null;
        }
        Resources resources = getResources();
        String resourceTypeName = resources.getResourceTypeName(i11);
        if (!isInEditMode() && C39099k.f142191b.contains(resourceTypeName)) {
            try {
                return new C39093e(resources, i11);
            } catch (Resources.NotFoundException | IOException unused) {
            }
        }
        return resources.getDrawable(i11, getContext().getTheme());
    }

    /* renamed from: c */
    public final void m159104c(AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        if (attributeSet != null) {
            Drawable drawableM159103b = m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "drawableLeft", 0));
            Drawable drawableM159103b2 = m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "drawableTop", 0));
            Drawable drawableM159103b3 = m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "drawableRight", 0));
            Drawable drawableM159103b4 = m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "drawableBottom", 0));
            Drawable drawableM159103b5 = m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "drawableStart", 0));
            Drawable drawableM159103b6 = m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "drawableEnd", 0));
            if (getLayoutDirection() == 0) {
                if (drawableM159103b5 != null) {
                    drawableM159103b = drawableM159103b5;
                }
                if (drawableM159103b6 == null) {
                    drawableM159103b6 = drawableM159103b3;
                }
            } else {
                if (drawableM159103b5 != null) {
                    drawableM159103b3 = drawableM159103b5;
                }
                if (drawableM159103b6 == null) {
                    drawableM159103b6 = drawableM159103b;
                }
                drawableM159103b = drawableM159103b3;
            }
            setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM159103b, drawableM159103b2, drawableM159103b6, drawableM159103b4);
            setBackground(m159103b(attributeSet.getAttributeResourceValue(C39099k.f142190a, "background", 0)));
            this.f142148a = new C39099k.b(this, attributeSet, i11, i12);
            m159102a();
        }
        this.f142148a = new C39099k.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        Drawable[] compoundDrawables = getCompoundDrawables();
        gifViewSavedState.restoreState(compoundDrawables[0], 0);
        gifViewSavedState.restoreState(compoundDrawables[1], 1);
        gifViewSavedState.restoreState(compoundDrawables[2], 2);
        gifViewSavedState.restoreState(compoundDrawables[3], 3);
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        gifViewSavedState.restoreState(compoundDrawablesRelative[0], 4);
        gifViewSavedState.restoreState(compoundDrawablesRelative[2], 5);
        gifViewSavedState.restoreState(getBackground(), 6);
    }

    public void setFreezesAnimation(boolean z11) {
        this.f142148a.f142194a = z11;
    }

    private void setCompoundDrawablesVisible(boolean z11) {
        m159101d(getCompoundDrawables(), z11);
        m159101d(getCompoundDrawablesRelative(), z11);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCompoundDrawablesVisible(true);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setCompoundDrawablesVisible(false);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        setBackground(m159103b(i11));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        setCompoundDrawablesRelativeWithIntrinsicBounds(m159103b(i11), m159103b(i12), m159103b(i13), m159103b(i14));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        setCompoundDrawablesWithIntrinsicBounds(m159103b(i11), m159103b(i12), m159103b(i13), m159103b(i14));
    }

    public GifTextView(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        m159104c(attributeSet, i11, 0);
    }

    @RequiresApi(21)
    public GifTextView(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        super(context, attributeSet, i11, i12);
        m159104c(attributeSet, i11, i12);
    }
}
