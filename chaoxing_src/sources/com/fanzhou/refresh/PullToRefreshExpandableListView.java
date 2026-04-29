package com.fanzhou.refresh;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListView;
import aw.InterfaceC2812a;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.widget.SlideExpandableListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshExpandableListView extends PullToRefreshAdapterViewBase<ExpandableListView> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    public class InternalExpandableListViewSDK9 extends C25861a {
        public InternalExpandableListViewSDK9(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.view.View
        public boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
            boolean zOverScrollBy = super.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            C25875d.m105692d(PullToRefreshExpandableListView.this, deltaX, scrollX, deltaY, scrollY, isTouchEvent);
            return zOverScrollBy;
        }

        @Override // com.fanzhou.refresh.PullToRefreshExpandableListView.C25861a, android.widget.AdapterView, aw.InterfaceC2812a
        public /* bridge */ /* synthetic */ void setEmptyView(View emptyView) {
            super.setEmptyView(emptyView);
        }

        @Override // com.fanzhou.refresh.PullToRefreshExpandableListView.C25861a, aw.InterfaceC2812a
        public /* bridge */ /* synthetic */ void setEmptyViewInternal(View emptyView) {
            super.setEmptyViewInternal(emptyView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshExpandableListView$a */
    public class C25861a extends ExpandableListView implements InterfaceC2812a {
        public C25861a(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.widget.AdapterView, aw.InterfaceC2812a
        public void setEmptyView(View emptyView) {
            PullToRefreshExpandableListView.this.setEmptyView(emptyView);
        }

        public void setEmptyViewInternal(View emptyView) {
            super.setEmptyView(emptyView);
        }
    }

    public PullToRefreshExpandableListView(Context context) {
        super(context);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public ExpandableListView mo105666r(Context context, AttributeSet attrs, int viewType) {
        ExpandableListView slideExpandableListView = viewType == 1 ? new SlideExpandableListView(context, attrs) : new InternalExpandableListViewSDK9(context, attrs);
        slideExpandableListView.setId(R.id.list);
        return slideExpandableListView;
    }

    public PullToRefreshExpandableListView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    public PullToRefreshExpandableListView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    public PullToRefreshExpandableListView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle style) {
        super(context, mode, style);
    }
}
