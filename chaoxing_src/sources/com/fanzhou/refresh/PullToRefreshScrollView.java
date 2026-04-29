package com.fanzhou.refresh;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshScrollView extends PullToRefreshBase<ScrollView> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.fanzhou.refresh.PullToRefreshScrollView$a */
    public final class C25867a extends ScrollView {
        public C25867a(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        /* renamed from: a */
        public final int m105683a() {
            if (getChildCount() <= 0) {
                return 0;
            }
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }

        @Override // android.view.View
        public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
            boolean zOverScrollBy = super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            C25875d.m105691c(PullToRefreshScrollView.this, deltaX, scrollX, deltaY, scrollY, m105683a(), isTouchEvent);
            return zOverScrollBy;
        }
    }

    public PullToRefreshScrollView(Context context) {
        super(context);
    }

    public PullToRefreshScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public ScrollView mo105666r(Context context, AttributeSet attrs, int viewType) {
        C25867a c25867a = new C25867a(context, attrs);
        c25867a.setId(C25727R.id.scrollview);
        return c25867a;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: x */
    public boolean mo105632x() {
        View childAt = ((ScrollView) this.f98917j).getChildAt(0);
        return childAt != null && ((ScrollView) this.f98917j).getScrollY() >= childAt.getHeight() - getHeight();
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: y */
    public boolean mo105633y() {
        return ((ScrollView) this.f98917j).getScrollY() == 0;
    }

    public PullToRefreshScrollView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    public PullToRefreshScrollView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle style) {
        super(context, mode, style);
    }
}
