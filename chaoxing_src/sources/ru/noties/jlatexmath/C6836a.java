package ru.noties.jlatexmath;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.scilab.forge.jlatexmath.TeXFormula;
import org.scilab.forge.jlatexmath.TeXFormula.TeXIconBuilder;
import org.scilab.forge.jlatexmath.TeXIcon;
import w80.C7706a;
import w80.C7708c;
import w80.C7715j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ru.noties.jlatexmath.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6836a extends Drawable {

    /* renamed from: g */
    public static final int f20588g = 0;

    /* renamed from: h */
    public static final int f20589h = 1;

    /* renamed from: i */
    public static final int f20590i = 2;

    /* renamed from: a */
    public final TeXIcon f20591a;

    /* renamed from: b */
    public final int f20592b;

    /* renamed from: c */
    public final Drawable f20593c;

    /* renamed from: d */
    public final C7706a f20594d;

    /* renamed from: e */
    public final int f20595e;

    /* renamed from: f */
    public final int f20596f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.CLASS)
    /* renamed from: ru.noties.jlatexmath.a$a */
    public @interface a {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ru.noties.jlatexmath.a$b */
    public static class b {

        /* renamed from: a */
        public final String f20597a;

        /* renamed from: b */
        public float f20598b;

        /* renamed from: c */
        public int f20599c = -16777216;

        /* renamed from: d */
        public int f20600d;

        /* renamed from: e */
        public Drawable f20601e;

        /* renamed from: f */
        public C7715j f20602f;

        @NonNull
        /* renamed from: g */
        public b m22401g(@a int i9) {
            this.f20600d = i9;
            return this;
        }

        @NonNull
        /* renamed from: h */
        public b m22402h(@ColorInt int i9) {
            this.f20601e = new ColorDrawable(i9);
            return this;
        }

        @NonNull
        /* renamed from: i */
        public b m22403i(@Nullable Drawable drawable) {
            this.f20601e = drawable;
            return this;
        }

        @NonNull
        /* renamed from: j */
        public C6836a m22404j() {
            return new C6836a(this);
        }

        @NonNull
        /* renamed from: k */
        public b m22405k(@ColorInt int i9) {
            this.f20599c = i9;
            return this;
        }

        @NonNull
        /* renamed from: m */
        public b m22407m(@Px int i9) {
            this.f20602f = new C7715j(i9, i9, i9, i9);
            return this;
        }

        @NonNull
        /* renamed from: n */
        public b m22408n(@Px int i9, @Px int i10, @Px int i11, @Px int i12) {
            this.f20602f = new C7715j(i10, i9, i12, i11);
            return this;
        }

        @NonNull
        /* renamed from: o */
        public b m22409o(@Px float f10) {
            this.f20598b = f10;
            return this;
        }

        public b(@NonNull String str) {
            this.f20597a = str;
        }

        @NonNull
        @Deprecated
        /* renamed from: l */
        public b m22406l(boolean z9) {
            return this;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @NonNull
    /* renamed from: a */
    public static b m22393a(@NonNull String str) {
        return new b(str);
    }

    @NonNull
    /* renamed from: b */
    public TeXIcon m22394b() {
        return this.f20591a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f20596f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f20595e;
    }

    public C6836a(@NonNull b bVar) {
        TeXIcon teXIconBuild = new TeXFormula(bVar.f20597a).new TeXIconBuilder().setFGColor(new C7708c(bVar.f20599c)).setSize(bVar.f20598b).setStyle(0).build();
        this.f20591a = teXIconBuild;
        if (bVar.f20602f != null) {
            teXIconBuild.setInsets(bVar.f20602f);
        }
        this.f20592b = bVar.f20600d;
        this.f20593c = bVar.f20601e;
        this.f20594d = new C7706a();
        int iconWidth = teXIconBuild.getIconWidth();
        this.f20595e = iconWidth;
        int iconHeight = teXIconBuild.getIconHeight();
        this.f20596f = iconHeight;
        setBounds(0, 0, iconWidth, iconHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float fMin;
        int i9;
        Rect bounds = getBounds();
        int iSave = canvas.save();
        try {
            Drawable drawable = this.f20593c;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            int i10 = this.f20595e;
            if (i10 <= iWidth && this.f20596f <= iHeight) {
                fMin = 1.0f;
            } else {
                fMin = Math.min(iWidth / i10, iHeight / this.f20596f);
            }
            int i11 = (int) ((this.f20595e * fMin) + 0.5f);
            int i12 = (iHeight - ((int) ((this.f20596f * fMin) + 0.5f))) / 2;
            int i13 = this.f20592b;
            if (i13 == 1) {
                i9 = (iWidth - i11) / 2;
            } else if (i13 == 2) {
                i9 = iWidth - i11;
            } else {
                i9 = 0;
            }
            if (i12 != 0 || i9 != 0) {
                canvas.translate(i9, i12);
            }
            if (Float.compare(fMin, 1.0f) != 0) {
                canvas.scale(fMin, fMin);
            }
            this.f20594d.m25234y(canvas);
            this.f20591a.paintIcon(null, this.f20594d, 0, 0);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.f20593c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
