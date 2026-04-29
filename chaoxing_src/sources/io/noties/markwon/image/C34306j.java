package io.noties.markwon.image;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.image.C34304h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.image.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34306j extends AbstractC34305i {

    /* renamed from: a */
    public static final String f129810a = "%";

    /* renamed from: b */
    public static final String f129811b = "em";

    /* renamed from: b */
    public int m137744b(@NonNull C34304h.a aVar, int i11, float f11) {
        return (int) ((f129811b.equals(aVar.f129809b) ? aVar.f129808a * f11 : aVar.f129808a) + 0.5f);
    }

    @NonNull
    /* renamed from: c */
    public Rect m137745c(@Nullable C34304h c34304h, @NonNull Rect rect, int i11, float f11) {
        if (c34304h == null) {
            int iWidth = rect.width();
            if (iWidth > i11) {
                return new Rect(0, 0, i11, (int) ((rect.height() / (iWidth / i11)) + 0.5f));
            }
            return rect;
        }
        C34304h.a aVar = c34304h.f129806a;
        C34304h.a aVar2 = c34304h.f129807b;
        int iWidth2 = rect.width();
        int iHeight = rect.height();
        float f12 = iWidth2 / iHeight;
        if (aVar != null) {
            int iM137744b = f129810a.equals(aVar.f129809b) ? (int) ((i11 * (aVar.f129808a / 100.0f)) + 0.5f) : m137744b(aVar, iWidth2, f11);
            return new Rect(0, 0, iM137744b, (aVar2 == null || f129810a.equals(aVar2.f129809b)) ? (int) ((iM137744b / f12) + 0.5f) : m137744b(aVar2, iHeight, f11));
        }
        if (aVar2 == null || f129810a.equals(aVar2.f129809b)) {
            return rect;
        }
        int iM137744b2 = m137744b(aVar2, iHeight, f11);
        return new Rect(0, 0, (int) ((iM137744b2 * f12) + 0.5f), iM137744b2);
    }

    @Override // io.noties.markwon.image.AbstractC34305i
    @NonNull
    /* renamed from: a */
    public Rect mo137507a(@NonNull C34297a c34297a) {
        return m137745c(c34297a.m137721c(), c34297a.m137725g().getBounds(), c34297a.m137724f(), c34297a.m137723e());
    }
}
