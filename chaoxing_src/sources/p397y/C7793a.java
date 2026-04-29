package p397y;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7793a extends Paint {
    public C7793a() {
    }

    public C7793a(int i9) {
        super(i9);
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i9) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(C6005i.m20229d(i9, 0, 255));
        } else {
            setColor((C6005i.m20229d(i9, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        }
    }

    public C7793a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C7793a(int i9, PorterDuff.Mode mode) {
        super(i9);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }
}
