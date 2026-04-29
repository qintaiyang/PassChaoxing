package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DefaultItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: d */
    public static final /* synthetic */ boolean f124479d = false;

    /* renamed from: a */
    public final int f124480a;

    /* renamed from: b */
    public final int f124481b;

    /* renamed from: c */
    public final C32264b f124482c;

    public DefaultItemDecoration(@ColorInt int i11) {
        this(i11, 4, 4);
    }

    /* renamed from: a */
    public final void m131479a(Canvas canvas, View view, int i11, int i12, int i13) {
        boolean zM131484f = m131484f(0, i11, i12, i13);
        boolean zM131486h = m131486h(0, i11, i12, i13);
        boolean zM131483e = m131483e(0, i11, i12, i13);
        boolean zM131485g = m131485g(0, i11, i12, i13);
        if (i12 == 1) {
            if (zM131484f && zM131485g) {
                return;
            }
            if (zM131483e) {
                this.f124482c.m131517c(view, canvas);
                return;
            } else if (zM131485g) {
                this.f124482c.m131516b(view, canvas);
                return;
            } else {
                this.f124482c.m131516b(view, canvas);
                this.f124482c.m131517c(view, canvas);
                return;
            }
        }
        if (zM131483e && zM131484f) {
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
            return;
        }
        if (zM131483e && zM131486h) {
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
            return;
        }
        if (zM131485g && zM131484f) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131515a(view, canvas);
            return;
        }
        if (zM131485g && zM131486h) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            return;
        }
        if (zM131483e) {
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
            return;
        }
        if (zM131485g) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131515a(view, canvas);
        } else if (zM131484f) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
        } else if (zM131486h) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
        } else {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
        }
    }

    /* renamed from: b */
    public final void m131480b(Canvas canvas, View view, int i11, int i12, int i13) {
        boolean zM131484f = m131484f(1, i11, i12, i13);
        boolean zM131486h = m131486h(1, i11, i12, i13);
        boolean zM131483e = m131483e(1, i11, i12, i13);
        boolean zM131485g = m131485g(1, i11, i12, i13);
        if (i12 == 1) {
            if (zM131484f && zM131486h) {
                return;
            }
            if (zM131484f) {
                this.f124482c.m131515a(view, canvas);
                return;
            } else if (zM131486h) {
                this.f124482c.m131518d(view, canvas);
                return;
            } else {
                this.f124482c.m131518d(view, canvas);
                this.f124482c.m131515a(view, canvas);
                return;
            }
        }
        if (zM131484f && zM131483e) {
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
            return;
        }
        if (zM131484f && zM131485g) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131515a(view, canvas);
            return;
        }
        if (zM131486h && zM131483e) {
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
            return;
        }
        if (zM131486h && zM131485g) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            return;
        }
        if (zM131484f) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
            return;
        }
        if (zM131486h) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
        } else if (zM131483e) {
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
        } else if (zM131485g) {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131515a(view, canvas);
        } else {
            this.f124482c.m131516b(view, canvas);
            this.f124482c.m131518d(view, canvas);
            this.f124482c.m131517c(view, canvas);
            this.f124482c.m131515a(view, canvas);
        }
    }

    /* renamed from: e */
    public final boolean m131483e(int i11, int i12, int i13, int i14) {
        return i11 == 1 ? i13 == 1 || i12 % i13 == 0 : i12 < i13;
    }

    /* renamed from: f */
    public final boolean m131484f(int i11, int i12, int i13, int i14) {
        return i11 == 1 ? i12 < i13 : i13 == 1 || i12 % i13 == 0;
    }

    /* renamed from: g */
    public final boolean m131485g(int i11, int i12, int i13, int i14) {
        if (i11 == 1) {
            return i13 == 1 || (i12 + 1) % i13 == 0;
        }
        if (i13 == 1) {
            return i12 + 1 == i14;
        }
        int i15 = i14 % i13;
        int i16 = ((i14 - i15) / i13) + (i15 > 0 ? 1 : 0);
        int i17 = i12 + 1;
        int i18 = i17 % i13;
        return i18 == 0 ? i16 == i17 / i13 : i16 == ((i17 - i18) / i13) + 1;
    }

    /* renamed from: h */
    public final boolean m131486h(int i11, int i12, int i13, int i14) {
        if (i11 != 1) {
            return i13 == 1 || (i12 + 1) % i13 == 0;
        }
        if (i13 == 1) {
            return i12 + 1 == i14;
        }
        int i15 = i14 % i13;
        int i16 = ((i14 - i15) / i13) + (i15 > 0 ? 1 : 0);
        int i17 = i12 + 1;
        int i18 = i17 % i13;
        return i18 == 0 ? i16 == i17 / i13 : i16 == ((i17 - i18) / i13) + 1;
    }

    /* renamed from: i */
    public final void m131487i(Rect rect, int i11, int i12, int i13) {
        boolean zM131484f = m131484f(0, i11, i12, i13);
        boolean zM131486h = m131486h(0, i11, i12, i13);
        boolean zM131483e = m131483e(0, i11, i12, i13);
        boolean zM131485g = m131485g(0, i11, i12, i13);
        if (i12 == 1) {
            if (zM131483e && zM131485g) {
                rect.set(0, 0, 0, 0);
                return;
            }
            if (zM131483e) {
                rect.set(0, 0, this.f124480a, 0);
                return;
            } else if (zM131485g) {
                rect.set(this.f124480a, 0, 0, 0);
                return;
            } else {
                int i14 = this.f124480a;
                rect.set(i14, 0, i14, 0);
                return;
            }
        }
        if (zM131483e && zM131484f) {
            rect.set(0, 0, this.f124480a, this.f124481b);
            return;
        }
        if (zM131483e && zM131486h) {
            rect.set(0, this.f124481b, this.f124480a, 0);
            return;
        }
        if (zM131485g && zM131484f) {
            rect.set(this.f124480a, 0, 0, this.f124481b);
            return;
        }
        if (zM131485g && zM131486h) {
            rect.set(this.f124480a, this.f124481b, 0, 0);
            return;
        }
        if (zM131483e) {
            int i15 = this.f124481b;
            rect.set(0, i15, this.f124480a, i15);
            return;
        }
        if (zM131485g) {
            int i16 = this.f124480a;
            int i17 = this.f124481b;
            rect.set(i16, i17, 0, i17);
        } else if (zM131484f) {
            int i18 = this.f124480a;
            rect.set(i18, 0, i18, this.f124481b);
        } else if (zM131486h) {
            int i19 = this.f124480a;
            rect.set(i19, this.f124481b, i19, 0);
        } else {
            int i21 = this.f124480a;
            int i22 = this.f124481b;
            rect.set(i21, i22, i21, i22);
        }
    }

    /* renamed from: j */
    public final void m131488j(Rect rect, int i11, int i12, int i13) {
        boolean zM131484f = m131484f(1, i11, i12, i13);
        boolean zM131486h = m131486h(1, i11, i12, i13);
        boolean zM131483e = m131483e(1, i11, i12, i13);
        boolean zM131485g = m131485g(1, i11, i12, i13);
        if (i12 == 1) {
            if (zM131484f && zM131486h) {
                rect.set(0, 0, 0, 0);
                return;
            }
            if (zM131484f) {
                rect.set(0, 0, 0, this.f124481b);
                return;
            } else if (zM131486h) {
                rect.set(0, this.f124481b, 0, 0);
                return;
            } else {
                int i14 = this.f124481b;
                rect.set(0, i14, 0, i14);
                return;
            }
        }
        if (zM131484f && zM131483e) {
            rect.set(0, 0, this.f124480a, this.f124481b);
            return;
        }
        if (zM131484f && zM131485g) {
            rect.set(this.f124480a, 0, 0, this.f124481b);
            return;
        }
        if (zM131486h && zM131483e) {
            rect.set(0, this.f124481b, this.f124480a, 0);
            return;
        }
        if (zM131486h && zM131485g) {
            rect.set(this.f124480a, this.f124481b, 0, 0);
            return;
        }
        if (zM131484f) {
            int i15 = this.f124480a;
            rect.set(i15, 0, i15, this.f124481b);
            return;
        }
        if (zM131486h) {
            int i16 = this.f124480a;
            rect.set(i16, this.f124481b, i16, 0);
            return;
        }
        if (zM131483e) {
            int i17 = this.f124481b;
            rect.set(0, i17, this.f124480a, i17);
        } else if (zM131485g) {
            int i18 = this.f124480a;
            int i19 = this.f124481b;
            rect.set(i18, i19, 0, i19);
        } else {
            int i21 = this.f124480a;
            int i22 = this.f124481b;
            rect.set(i21, i22, i21, i22);
        }
    }

    public DefaultItemDecoration(@ColorInt int i11, int i12, int i13) {
        int iRound = Math.round(i12 / 2.0f);
        this.f124480a = iRound;
        int iRound2 = Math.round(i13 / 2.0f);
        this.f124481b = iRound2;
        this.f124482c = new C32263a(i11, iRound, iRound2);
    }

    /* renamed from: c */
    public final int m131481c(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getOrientation();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getOrientation();
        }
        return 1;
    }

    /* renamed from: d */
    public final int m131482d(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iM131481c = m131481c(layoutManager);
            int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
            int iM131482d = m131482d(layoutManager);
            int itemCount = layoutManager.getItemCount();
            if (iM131481c == 1) {
                m131488j(rect, childLayoutPosition, iM131482d, itemCount);
                return;
            } else {
                m131487i(rect, childLayoutPosition, iM131482d, itemCount);
                return;
            }
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int i11 = this.f124480a;
            int i12 = this.f124481b;
            rect.set(i11, i12, i11, i12);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iM131481c = m131481c(layoutManager);
        int iM131482d = m131482d(layoutManager);
        int childCount = layoutManager.getChildCount();
        if (layoutManager instanceof LinearLayoutManager) {
            canvas.save();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = layoutManager.getChildAt(i11);
                int childLayoutPosition = recyclerView.getChildLayoutPosition(childAt);
                if (iM131481c == 1) {
                    m131480b(canvas, childAt, childLayoutPosition, iM131482d, childCount);
                } else {
                    m131479a(canvas, childAt, childLayoutPosition, iM131482d, childCount);
                }
            }
            canvas.restore();
            return;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            canvas.save();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = layoutManager.getChildAt(i12);
                this.f124482c.m131516b(childAt2, canvas);
                this.f124482c.m131518d(childAt2, canvas);
                this.f124482c.m131517c(childAt2, canvas);
                this.f124482c.m131515a(childAt2, canvas);
            }
            canvas.restore();
        }
    }
}
