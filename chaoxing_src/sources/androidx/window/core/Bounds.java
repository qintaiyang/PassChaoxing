package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Bounds {
    private final int bottom;
    private final int left;
    private final int right;

    /* renamed from: top, reason: collision with root package name */
    private final int f152653top;

    public Bounds(int i11, int i12, int i13, int i14) {
        this.left = i11;
        this.f152653top = i12;
        this.right = i13;
        this.bottom = i14;
        if (i11 > i13) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i11 + ", right: " + i13).toString());
        }
        if (i12 <= i14) {
            return;
        }
        throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i12 + ", bottom: " + i14).toString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C35645f0.m144267g(Bounds.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        Bounds bounds = (Bounds) obj;
        return this.left == bounds.left && this.f152653top == bounds.f152653top && this.right == bounds.right && this.bottom == bounds.bottom;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getHeight() {
        return this.bottom - this.f152653top;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.f152653top;
    }

    public final int getWidth() {
        return this.right - this.left;
    }

    public int hashCode() {
        return (((((this.left * 31) + this.f152653top) * 31) + this.right) * 31) + this.bottom;
    }

    @NotNull
    public final Rect toRect() {
        return new Rect(this.left, this.f152653top, this.right, this.bottom);
    }

    @NotNull
    public String toString() {
        return Bounds.class.getSimpleName() + " { [" + this.left + ',' + this.f152653top + ',' + this.right + ',' + this.bottom + "] }";
    }

    public final boolean isEmpty() {
        if (getHeight() != 0 && getWidth() != 0) {
            return false;
        }
        return true;
    }

    public final boolean isZero() {
        if (getHeight() == 0 && getWidth() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bounds(@NotNull Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        C35645f0.m144276p(rect, "rect");
    }
}
