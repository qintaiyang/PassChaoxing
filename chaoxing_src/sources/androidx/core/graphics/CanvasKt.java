package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35639c0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CanvasKt {
    public static final void withClip(@NotNull Canvas canvas, @NotNull Rect rect, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            matrix = new Matrix();
        }
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f11, float f12, float f13, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.rotate(f11, f12, f13);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f11, float f12, float f13, float f14, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f14 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.scale(f11, f12, f13, f14);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f11, float f12, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.skew(f11, f12);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f11, float f12, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.translate(f11, f12);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withMatrix(@NotNull Canvas canvas, @NotNull Matrix matrix, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withRotation(@NotNull Canvas canvas, float f11, float f12, float f13, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.rotate(f11, f12, f13);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withSave(@NotNull Canvas canvas, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withScale(@NotNull Canvas canvas, float f11, float f12, float f13, float f14, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.scale(f11, f12, f13, f14);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withSkew(@NotNull Canvas canvas, float f11, float f12, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.skew(f11, f12);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withTranslation(@NotNull Canvas canvas, float f11, float f12, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.translate(f11, f12);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withClip(@NotNull Canvas canvas, @NotNull RectF rectF, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withClip(@NotNull Canvas canvas, int i11, int i12, int i13, int i14, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.clipRect(i11, i12, i13, i14);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withClip(@NotNull Canvas canvas, float f11, float f12, float f13, float f14, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.clipRect(f11, f12, f13, f14);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }

    public static final void withClip(@NotNull Canvas canvas, @NotNull Path path, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            interfaceC39210l.invoke(canvas);
        } finally {
            C35639c0.m144233d(1);
            canvas.restoreToCount(iSave);
            C35639c0.m144232c(1);
        }
    }
}
