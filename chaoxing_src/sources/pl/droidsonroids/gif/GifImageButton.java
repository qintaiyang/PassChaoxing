package pl.droidsonroids.gif;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.RequiresApi;
import pl.droidsonroids.gif.C39099k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GifImageButton extends ImageButton {

    /* renamed from: a */
    public boolean f142145a;

    public GifImageButton(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        if (C39099k.m159222e(this, false, i11)) {
            return;
        }
        super.setBackgroundResource(i11);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        if (C39099k.m159222e(this, true, i11)) {
            return;
        }
        super.setImageResource(i11);
    }

    public GifImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m159058a(C39099k.m159220c(this, attributeSet, 0, 0));
    }

    /* renamed from: a */
    public final void m159058a(C39099k.a aVar) {
        this.f142145a = aVar.f142194a;
        int i11 = aVar.f142192c;
        if (i11 > 0) {
            super.setImageResource(i11);
        }
        int i12 = aVar.f142193d;
        if (i12 > 0) {
            super.setBackgroundResource(i12);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        gifViewSavedState.restoreState(getDrawable(), 0);
        gifViewSavedState.restoreState(getBackground(), 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new GifViewSavedState(super.onSaveInstanceState(), this.f142145a ? getDrawable() : null, this.f142145a ? getBackground() : null);
    }

    public void setFreezesAnimation(boolean z11) {
        this.f142145a = z11;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (!C39099k.m159221d(this, uri)) {
            super.setImageURI(uri);
        }
    }

    public GifImageButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m159058a(C39099k.m159220c(this, attributeSet, i11, 0));
    }

    @RequiresApi(21)
    public GifImageButton(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        m159058a(C39099k.m159220c(this, attributeSet, i11, i12));
    }
}
