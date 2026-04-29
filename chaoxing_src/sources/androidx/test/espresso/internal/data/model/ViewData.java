package androidx.test.espresso.internal.data.model;

import android.graphics.Rect;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewData {
    private final String desc;
    private final Rect viewBox;
    private final Rect visibleViewBox;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewData)) {
            return false;
        }
        ViewData viewData = (ViewData) obj;
        return C35645f0.m144267g(this.desc, viewData.desc) && C35645f0.m144267g(this.viewBox, viewData.viewBox) && C35645f0.m144267g(this.visibleViewBox, viewData.visibleViewBox);
    }

    public ViewData(String desc, Rect viewBox, Rect visibleViewBox) {
        C35645f0.m144276p(desc, "desc");
        C35645f0.m144276p(viewBox, "viewBox");
        C35645f0.m144276p(visibleViewBox, "visibleViewBox");
        this.desc = desc;
        this.viewBox = viewBox;
        this.visibleViewBox = visibleViewBox;
    }

    public static /* synthetic */ ViewData copy$default(ViewData viewData, String str, Rect rect, Rect rect2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = viewData.desc;
        }
        if ((i11 & 2) != 0) {
            rect = viewData.viewBox;
        }
        if ((i11 & 4) != 0) {
            rect2 = viewData.visibleViewBox;
        }
        return viewData.copy(str, rect, rect2);
    }

    public final String component1() {
        return this.desc;
    }

    public final Rect component2() {
        return this.viewBox;
    }

    public final Rect component3() {
        return this.visibleViewBox;
    }

    public final ViewData copy(String desc, Rect viewBox, Rect visibleViewBox) {
        C35645f0.m144276p(desc, "desc");
        C35645f0.m144276p(viewBox, "viewBox");
        C35645f0.m144276p(visibleViewBox, "visibleViewBox");
        return new ViewData(desc, viewBox, visibleViewBox);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Rect getViewBox() {
        return this.viewBox;
    }

    public final Rect getVisibleViewBox() {
        return this.visibleViewBox;
    }

    public int hashCode() {
        return (((this.desc.hashCode() * 31) + this.viewBox.hashCode()) * 31) + this.visibleViewBox.hashCode();
    }

    public String toString() {
        return "ViewData(desc=" + this.desc + ", viewBox=" + this.viewBox + ", visibleViewBox=" + this.visibleViewBox + ")";
    }
}
