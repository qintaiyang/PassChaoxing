package com.chaoxing.mobile.widget;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HeaderGridView extends GridView {

    /* renamed from: f */
    public static final String f86330f = "HeaderGridView";

    /* renamed from: a */
    public ArrayList<C23385a> f86331a;

    /* renamed from: b */
    public int f86332b;

    /* renamed from: c */
    public int f86333c;

    /* renamed from: d */
    public boolean f86334d;

    /* renamed from: e */
    public int f86335e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FullWidthFixedViewLayout extends FrameLayout {
        public FullWidthFixedViewLayout(Context context) {
            super(context);
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((HeaderGridView.this.getMeasuredWidth() - HeaderGridView.this.getPaddingLeft()) - HeaderGridView.this.getPaddingRight(), View.MeasureSpec.getMode(widthMeasureSpec)), heightMeasureSpec);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.HeaderGridView$a */
    public static class C23385a {

        /* renamed from: a */
        public View f86337a;

        /* renamed from: b */
        public ViewGroup f86338b;

        /* renamed from: c */
        public Object f86339c;

        /* renamed from: d */
        public boolean f86340d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.HeaderGridView$b */
    public static class C23386b implements WrapperListAdapter, Filterable {

        /* renamed from: b */
        public final ListAdapter f86342b;

        /* renamed from: d */
        public ArrayList<C23385a> f86344d;

        /* renamed from: e */
        public boolean f86345e;

        /* renamed from: f */
        public final boolean f86346f;

        /* renamed from: a */
        public final DataSetObservable f86341a = new DataSetObservable();

        /* renamed from: c */
        public int f86343c = 1;

        /* renamed from: d */
        public boolean m93771d(View v11) {
            for (int i11 = 0; i11 < this.f86344d.size(); i11++) {
                if (this.f86344d.get(i11).f86337a == v11) {
                    this.f86344d.remove(i11);
                    this.f86345e = m93768a(this.f86344d);
                    this.f86341a.notifyChanged();
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m93772e(int numColumns) {
            if (numColumns < 1) {
                throw new IllegalArgumentException("Number of columns must be 1 or more");
            }
            if (this.f86343c != numColumns) {
                this.f86343c = numColumns;
                m93770c();
            }
        }

        /* renamed from: a */
        public final boolean m93768a(ArrayList<C23385a> infos) {
            if (infos == null) {
                return true;
            }
            Iterator<C23385a> it = infos.iterator();
            while (it.hasNext()) {
                if (!it.next().f86340d) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null) {
                return this.f86345e && listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        /* renamed from: b */
        public int m93769b() {
            return this.f86344d.size();
        }

        /* renamed from: c */
        public void m93770c() {
            this.f86341a.notifyChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f86342b != null ? (m93769b() * this.f86343c) + this.f86342b.getCount() : m93769b() * this.f86343c;
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            if (this.f86346f) {
                return ((Filterable) this.f86342b).getFilter();
            }
            return null;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null) {
                return listAdapter.getViewTypeCount() + 1;
            }
            return 2;
        }

        @Override // android.widget.WrapperListAdapter
        public ListAdapter getWrappedAdapter() {
            return this.f86342b;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null) {
                return listAdapter.hasStableIds();
            }
            return false;
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            ListAdapter listAdapter = this.f86342b;
            return (listAdapter == null || listAdapter.isEmpty()) && m93769b() == 0;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver observer) {
            this.f86341a.registerObserver(observer);
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null) {
                listAdapter.registerDataSetObserver(observer);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver observer) {
            this.f86341a.unregisterObserver(observer);
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null) {
                listAdapter.unregisterDataSetObserver(observer);
            }
        }

        public C23386b(ArrayList<C23385a> headerViewInfos, ListAdapter adapter) {
            this.f86342b = adapter;
            this.f86346f = adapter instanceof Filterable;
            if (headerViewInfos != null) {
                this.f86344d = headerViewInfos;
                this.f86345e = m93768a(headerViewInfos);
                return;
            }
            throw new IllegalArgumentException("headerViewInfos cannot be null");
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            int iM93769b = m93769b();
            int i11 = this.f86343c;
            int i12 = iM93769b * i11;
            if (position < i12) {
                if (position % i11 == 0) {
                    return this.f86344d.get(position / i11).f86339c;
                }
                return null;
            }
            int i13 = position - i12;
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null && i13 < listAdapter.getCount()) {
                return this.f86342b.getItem(i13);
            }
            throw new ArrayIndexOutOfBoundsException(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            int i11;
            int iM93769b = m93769b() * this.f86343c;
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null && position >= iM93769b && (i11 = position - iM93769b) < listAdapter.getCount()) {
                return this.f86342b.getItemId(i11);
            }
            return -1L;
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int position) {
            int i11;
            int iM93769b = m93769b();
            int i12 = this.f86343c;
            int i13 = iM93769b * i12;
            if (position < i13 && position % i12 != 0) {
                ListAdapter listAdapter = this.f86342b;
                if (listAdapter != null) {
                    return listAdapter.getViewTypeCount();
                }
                return 1;
            }
            ListAdapter listAdapter2 = this.f86342b;
            if (listAdapter2 != null && position >= i13 && (i11 = position - i13) < listAdapter2.getCount()) {
                return this.f86342b.getItemViewType(i11);
            }
            return -2;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            int iM93769b = m93769b();
            int i11 = this.f86343c;
            int i12 = iM93769b * i11;
            if (position < i12) {
                ViewGroup viewGroup = this.f86344d.get(position / i11).f86338b;
                if (position % this.f86343c == 0) {
                    return viewGroup;
                }
                if (convertView == null) {
                    convertView = new View(parent.getContext());
                }
                convertView.setVisibility(4);
                convertView.setMinimumHeight(viewGroup.getHeight());
                return convertView;
            }
            int i13 = position - i12;
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null && i13 < listAdapter.getCount()) {
                return this.f86342b.getView(i13, convertView, parent);
            }
            throw new ArrayIndexOutOfBoundsException(position);
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int position) {
            int iM93769b = m93769b();
            int i11 = this.f86343c;
            int i12 = iM93769b * i11;
            if (position < i12) {
                if (position % i11 == 0 && this.f86344d.get(position / i11).f86340d) {
                    return true;
                }
                return false;
            }
            int i13 = position - i12;
            ListAdapter listAdapter = this.f86342b;
            if (listAdapter != null && i13 < listAdapter.getCount()) {
                return this.f86342b.isEnabled(i13);
            }
            throw new ArrayIndexOutOfBoundsException(position);
        }
    }

    public HeaderGridView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m93763a(View v11) {
        m93764b(v11, null, true);
    }

    /* renamed from: d */
    public final void m93765d(Context context, AttributeSet attrs, int defStyle) {
        super.setClipChildren(false);
        if (this.f86334d) {
            return;
        }
        this.f86332b = -1;
    }

    public HeaderGridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public C23386b mo93727c(ListAdapter adapter) {
        return new C23386b(this.f86331a, adapter);
    }

    /* renamed from: f */
    public boolean m93767f(View v11) {
        boolean z11 = false;
        if (this.f86331a.size() > 0) {
            ListAdapter adapter = getAdapter();
            if (adapter != null && ((C23386b) adapter).m93771d(v11)) {
                z11 = true;
            }
            m93766e(v11, this.f86331a);
        }
        return z11;
    }

    public int getHeaderViewCount() {
        return this.f86331a.size();
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        if (this.f86332b == -1) {
            if (this.f86333c > 0) {
                int iMax = Math.max((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 0);
                int i12 = iMax / this.f86333c;
                i11 = 1;
                if (i12 > 0) {
                    while (i12 != 1 && (this.f86333c * i12) + ((i12 - 1) * this.f86335e) > iMax) {
                        i12--;
                    }
                    i11 = i12;
                }
            } else {
                i11 = 2;
            }
            this.f86332b = i11;
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        ListAdapter adapter = getAdapter();
        if (adapter == null || !(adapter instanceof C23386b)) {
            return;
        }
        ((C23386b) adapter).m93772e(getNumColumns());
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        C23386b c23386bMo93727c = mo93727c(adapter);
        int numColumns = getNumColumns();
        if (numColumns > 1) {
            c23386bMo93727c.m93772e(numColumns);
        }
        super.setAdapter((ListAdapter) c23386bMo93727c);
    }

    public HeaderGridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f86331a = new ArrayList<>();
        m93765d(context, attrs, defStyle);
    }

    /* renamed from: b */
    public void m93764b(View v11, Object data, boolean isSelectable) {
        ListAdapter adapter = getAdapter();
        if (adapter != null && !(adapter instanceof C23386b)) {
            throw new IllegalStateException("Cannot add header view to grid -- setAdapter has already been called.");
        }
        C23385a c23385a = new C23385a();
        FullWidthFixedViewLayout fullWidthFixedViewLayout = new FullWidthFixedViewLayout(getContext());
        fullWidthFixedViewLayout.addView(v11);
        c23385a.f86337a = v11;
        c23385a.f86338b = fullWidthFixedViewLayout;
        c23385a.f86339c = data;
        c23385a.f86340d = isSelectable;
        this.f86331a.add(c23385a);
        if (adapter != null) {
            ((C23386b) adapter).m93770c();
        }
    }

    /* renamed from: e */
    public final void m93766e(View v11, ArrayList<C23385a> where) {
        int size = where.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (where.get(i11).f86337a == v11) {
                where.remove(i11);
                return;
            }
        }
    }

    @Override // android.widget.GridView
    public int getNumColumns() {
        return super.getNumColumns();
    }

    @Override // android.widget.GridView
    public void setColumnWidth(int columnWidth) {
        super.setColumnWidth(columnWidth);
        this.f86333c = columnWidth;
    }

    @Override // android.widget.GridView
    public void setHorizontalSpacing(int horizontalSpacing) {
        super.setHorizontalSpacing(horizontalSpacing);
        this.f86335e = horizontalSpacing;
    }

    @Override // android.widget.GridView
    public void setNumColumns(int numColumns) {
        super.setNumColumns(numColumns);
        this.f86334d = true;
        this.f86332b = numColumns;
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean clipChildren) {
    }
}
