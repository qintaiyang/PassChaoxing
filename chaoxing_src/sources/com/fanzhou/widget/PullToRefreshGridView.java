package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.view.View;
import android.widget.GridView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PullToRefreshGridView extends PullToRefreshAdapterViewBase<GridView> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshGridView$a */
    public class C26149a extends GridView implements InterfaceC26165a {
        public C26149a(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.widget.AdapterView, com.fanzhou.widget.InterfaceC26165a
        public void setEmptyView(View emptyView) {
            PullToRefreshGridView.this.setEmptyView(emptyView);
        }

        @Override // android.widget.AbsListView, android.view.View
        public ContextMenu.ContextMenuInfo getContextMenuInfo() {
            return super.getContextMenuInfo();
        }

        @Override // com.fanzhou.widget.InterfaceC26165a
        public void setEmptyViewInternal(View emptyView) {
            super.setEmptyView(emptyView);
        }
    }

    public PullToRefreshGridView(Context context) {
        super(context);
    }

    public PullToRefreshGridView(Context context, int mode) {
        super(context, mode);
    }

    @Override // com.fanzhou.widget.PullToRefreshBase
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final GridView mo107076b(Context context, AttributeSet attrs) {
        C26149a c26149a = new C26149a(context, attrs);
        c26149a.setId(C25727R.id.gridview);
        return c26149a;
    }

    public PullToRefreshGridView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fanzhou.widget.PullToRefreshAdapterViewBase, android.view.View
    public ContextMenu.ContextMenuInfo getContextMenuInfo() {
        return ((C26149a) getRefreshableView()).getContextMenuInfo();
    }
}
