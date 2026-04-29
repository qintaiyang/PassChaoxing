package io.noties.markwon.ext.latex;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import io.noties.markwon.image.C34301e;
import ru.noties.jlatexmath.C39617a;
import w30.C41116a;
import w80.C41157c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34203a extends C34301e {

    /* renamed from: h */
    public final C34214l f129628h;

    /* renamed from: i */
    public final int f129629i;

    /* renamed from: j */
    public boolean f129630j;

    public C34203a(@NonNull C41116a c41116a, @NonNull C34214l c34214l, @ColorInt int i11) {
        super(c41116a, c34214l, 2, false);
        this.f129628h = c34214l;
        this.f129629i = i11;
        this.f129630j = i11 != 0;
    }

    @ColorInt
    /* renamed from: c */
    public int m137505c() {
        return this.f129629i;
    }

    @NonNull
    /* renamed from: d */
    public C34214l m137506d() {
        return this.f129628h;
    }

    @Override // io.noties.markwon.image.C34301e, android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, @NonNull Paint paint) {
        if (!this.f129630j && this.f129628h.m137727i()) {
            Drawable drawableM137725g = this.f129628h.m137725g();
            if (drawableM137725g instanceof C39617a) {
                ((C39617a) drawableM137725g).m160826b().setForeground(new C41157c(paint.getColor()));
                this.f129630j = true;
            }
        }
        super.draw(canvas, charSequence, i11, i12, f11, i13, i14, i15, paint);
    }
}
