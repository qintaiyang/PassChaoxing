package io.noties.markwon.ext.latex;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import io.noties.markwon.image.AbstractC34305i;
import io.noties.markwon.image.C34297a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34204b extends AbstractC34305i {

    /* renamed from: a */
    public final boolean f129631a;

    public C34204b(boolean z11) {
        this.f129631a = z11;
    }

    @Override // io.noties.markwon.image.AbstractC34305i
    @NonNull
    /* renamed from: a */
    public Rect mo137507a(@NonNull C34297a c34297a) {
        Rect bounds = c34297a.m137725g().getBounds();
        int iM137724f = c34297a.m137724f();
        if (this.f129631a) {
            int iWidth = bounds.width();
            if (iWidth < iM137724f) {
                return new Rect(0, 0, iM137724f, bounds.height());
            }
            if (iWidth > iM137724f) {
                return new Rect(0, 0, iM137724f, (int) ((iM137724f / (iWidth / bounds.height())) + 0.5f));
            }
        }
        return bounds;
    }
}
