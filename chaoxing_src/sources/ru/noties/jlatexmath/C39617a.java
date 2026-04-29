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
import w80.C41155a;
import w80.C41157c;
import w80.C41164j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ru.noties.jlatexmath.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39617a extends Drawable {

    /* renamed from: g */
    public static final int f143802g = 0;

    /* renamed from: h */
    public static final int f143803h = 1;

    /* renamed from: i */
    public static final int f143804i = 2;

    /* renamed from: a */
    public final TeXIcon f143805a;

    /* renamed from: b */
    public final int f143806b;

    /* renamed from: c */
    public final Drawable f143807c;

    /* renamed from: d */
    public final C41155a f143808d;

    /* renamed from: e */
    public final int f143809e;

    /* renamed from: f */
    public final int f143810f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.CLASS)
    /* renamed from: ru.noties.jlatexmath.a$a */
    public @interface a {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ru.noties.jlatexmath.a$b */
    public static class b {

        /* renamed from: a */
        public final String f143811a;

        /* renamed from: b */
        public float f143812b;

        /* renamed from: c */
        public int f143813c = -16777216;

        /* renamed from: d */
        public int f143814d;

        /* renamed from: e */
        public Drawable f143815e;

        /* renamed from: f */
        public C41164j f143816f;

        @NonNull
        /* renamed from: g */
        public b m160833g(@a int i11) {
            this.f143814d = i11;
            return this;
        }

        @NonNull
        /* renamed from: h */
        public b m160834h(@ColorInt int i11) {
            this.f143815e = new ColorDrawable(i11);
            return this;
        }

        @NonNull
        /* renamed from: i */
        public b m160835i(@Nullable Drawable drawable) {
            this.f143815e = drawable;
            return this;
        }

        @NonNull
        /* renamed from: j */
        public C39617a m160836j() {
            return new C39617a(this);
        }

        @NonNull
        /* renamed from: k */
        public b m160837k(@ColorInt int i11) {
            this.f143813c = i11;
            return this;
        }

        @NonNull
        /* renamed from: m */
        public b m160839m(@Px int i11) {
            this.f143816f = new C41164j(i11, i11, i11, i11);
            return this;
        }

        @NonNull
        /* renamed from: n */
        public b m160840n(@Px int i11, @Px int i12, @Px int i13, @Px int i14) {
            this.f143816f = new C41164j(i12, i11, i14, i13);
            return this;
        }

        @NonNull
        /* renamed from: o */
        public b m160841o(@Px float f11) {
            this.f143812b = f11;
            return this;
        }

        public b(@NonNull String str) {
            this.f143811a = str;
        }

        @NonNull
        @Deprecated
        /* renamed from: l */
        public b m160838l(boolean z11) {
            return this;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @NonNull
    /* renamed from: a */
    public static b m160825a(@NonNull String str) {
        return new b(str);
    }

    @NonNull
    /* renamed from: b */
    public TeXIcon m160826b() {
        return this.f143805a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f143810f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f143809e;
    }

    public C39617a(@NonNull b bVar) {
        TeXIcon teXIconBuild = new TeXFormula(bVar.f143811a).new TeXIconBuilder().setFGColor(new C41157c(bVar.f143813c)).setSize(bVar.f143812b).setStyle(0).build();
        this.f143805a = teXIconBuild;
        if (bVar.f143816f != null) {
            teXIconBuild.setInsets(bVar.f143816f);
        }
        this.f143806b = bVar.f143814d;
        this.f143807c = bVar.f143815e;
        this.f143808d = new C41155a();
        int iconWidth = teXIconBuild.getIconWidth();
        this.f143809e = iconWidth;
        int iconHeight = teXIconBuild.getIconHeight();
        this.f143810f = iconHeight;
        setBounds(0, 0, iconWidth, iconHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        float fMin;
        int i11;
        Rect bounds = getBounds();
        int iSave = canvas.save();
        try {
            Drawable drawable = this.f143807c;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            int i12 = this.f143809e;
            if (i12 <= iWidth && this.f143810f <= iHeight) {
                fMin = 1.0f;
            } else {
                fMin = Math.min(iWidth / i12, iHeight / this.f143810f);
            }
            int i13 = (int) ((this.f143809e * fMin) + 0.5f);
            int i14 = (iHeight - ((int) ((this.f143810f * fMin) + 0.5f))) / 2;
            int i15 = this.f143806b;
            if (i15 == 1) {
                i11 = (iWidth - i13) / 2;
            } else if (i15 == 2) {
                i11 = iWidth - i13;
            } else {
                i11 = 0;
            }
            if (i14 != 0 || i11 != 0) {
                canvas.translate(i11, i14);
            }
            if (Float.compare(fMin, 1.0f) != 0) {
                canvas.scale(fMin, fMin);
            }
            this.f143808d.m166532y(canvas);
            this.f143805a.paintIcon(null, this.f143808d, 0, 0);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            canvas.restoreToCount(iSave);
            throw th2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.f143807c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
