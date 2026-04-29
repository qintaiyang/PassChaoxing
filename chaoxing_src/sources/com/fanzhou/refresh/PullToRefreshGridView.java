package com.fanzhou.refresh;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;
import aw.InterfaceC2812a;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshGridView extends PullToRefreshAdapterViewBase<GridView> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshGridView$a */
    public class C25862a extends GridView implements InterfaceC2812a {
        public C25862a(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.widget.AdapterView, aw.InterfaceC2812a
        public void setEmptyView(View emptyView) {
            PullToRefreshGridView.this.setEmptyView(emptyView);
        }

        @Override // aw.InterfaceC2812a
        public void setEmptyViewInternal(View emptyView) {
            super.setEmptyView(emptyView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.fanzhou.refresh.PullToRefreshGridView$b */
    public final class C25863b extends C25862a {
        public C25863b(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.view.View
        public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
            boolean zOverScrollBy = super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            C25875d.m105692d(PullToRefreshGridView.this, deltaX, scrollX, deltaY, scrollY, isTouchEvent);
            return zOverScrollBy;
        }
    }

    public PullToRefreshGridView(Context context) {
        super(context);
    }

    public PullToRefreshGridView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final GridView mo105666r(Context context, AttributeSet attrs, int viewType) {
        C25863b c25863b = new C25863b(context, attrs);
        c25863b.setId(C25727R.id.gridview);
        return c25863b;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    public PullToRefreshGridView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    public PullToRefreshGridView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle style) {
        super(context, mode, style);
    }
}
