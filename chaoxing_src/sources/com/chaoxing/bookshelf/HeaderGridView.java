package com.chaoxing.bookshelf;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HeaderGridView extends android.widget.GridView {

    /* renamed from: f */
    public static final String f20366f = "HeaderGridView";

    /* renamed from: a */
    public ArrayList<C6582a> f20367a;

    /* renamed from: b */
    public int f20368b;

    /* renamed from: c */
    public int f20369c;

    /* renamed from: d */
    public boolean f20370d;

    /* renamed from: e */
    public int f20371e;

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
    /* renamed from: com.chaoxing.bookshelf.HeaderGridView$a */
    public static class C6582a {

        /* renamed from: a */
        public View f20373a;

        /* renamed from: b */
        public ViewGroup f20374b;

        /* renamed from: c */
        public Object f20375c;

        /* renamed from: d */
        public boolean f20376d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.HeaderGridView$b */
    public static class C6583b implements WrapperListAdapter, Filterable {

        /* renamed from: b */
        public final ListAdapter f20378b;

        /* renamed from: d */
        public ArrayList<C6582a> f20380d;

        /* renamed from: e */
        public boolean f20381e;

        /* renamed from: f */
        public final boolean f20382f;

        /* renamed from: a */
        public final DataSetObservable f20377a = new DataSetObservable();

        /* renamed from: c */
        public int f20379c = 1;

        /* renamed from: d */
        public boolean m23942d(View v11) {
            for (int i11 = 0; i11 < this.f20380d.size(); i11++) {
                if (this.f20380d.get(i11).f20373a == v11) {
                    this.f20380d.remove(i11);
                    this.f20381e = m23939a(this.f20380d);
                    this.f20377a.notifyChanged();
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m23943e(int numColumns) {
            if (numColumns < 1) {
                throw new IllegalArgumentException("Number of columns must be 1 or more");
            }
            if (this.f20379c != numColumns) {
                this.f20379c = numColumns;
                m23941c();
            }
        }

        /* renamed from: a */
        public final boolean m23939a(ArrayList<C6582a> infos) {
            if (infos == null) {
                return true;
            }
            Iterator<C6582a> it = infos.iterator();
            while (it.hasNext()) {
                if (!it.next().f20376d) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null) {
                return this.f20381e && listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        /* renamed from: b */
        public int m23940b() {
            return this.f20380d.size();
        }

        /* renamed from: c */
        public void m23941c() {
            this.f20377a.notifyChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f20378b != null ? (m23940b() * this.f20379c) + this.f20378b.getCount() : m23940b() * this.f20379c;
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            if (this.f20382f) {
                return ((Filterable) this.f20378b).getFilter();
            }
            return null;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null) {
                return listAdapter.getViewTypeCount() + 1;
            }
            return 2;
        }

        @Override // android.widget.WrapperListAdapter
        public ListAdapter getWrappedAdapter() {
            return this.f20378b;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null) {
                return listAdapter.hasStableIds();
            }
            return false;
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            ListAdapter listAdapter = this.f20378b;
            return (listAdapter == null || listAdapter.isEmpty()) && m23940b() == 0;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver observer) {
            this.f20377a.registerObserver(observer);
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null) {
                listAdapter.registerDataSetObserver(observer);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver observer) {
            this.f20377a.unregisterObserver(observer);
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null) {
                listAdapter.unregisterDataSetObserver(observer);
            }
        }

        public C6583b(ArrayList<C6582a> headerViewInfos, ListAdapter adapter) {
            this.f20378b = adapter;
            this.f20382f = adapter instanceof Filterable;
            if (headerViewInfos != null) {
                this.f20380d = headerViewInfos;
                this.f20381e = m23939a(headerViewInfos);
                return;
            }
            throw new IllegalArgumentException("headerViewInfos cannot be null");
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            int iM23940b = m23940b();
            int i11 = this.f20379c;
            int i12 = iM23940b * i11;
            if (position < i12) {
                if (position % i11 == 0) {
                    return this.f20380d.get(position / i11).f20375c;
                }
                return null;
            }
            int i13 = position - i12;
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null && i13 < listAdapter.getCount()) {
                return this.f20378b.getItem(i13);
            }
            throw new ArrayIndexOutOfBoundsException(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            int i11;
            int iM23940b = m23940b() * this.f20379c;
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null && position >= iM23940b && (i11 = position - iM23940b) < listAdapter.getCount()) {
                return this.f20378b.getItemId(i11);
            }
            return -1L;
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int position) {
            int i11;
            int iM23940b = m23940b();
            int i12 = this.f20379c;
            int i13 = iM23940b * i12;
            if (position < i13 && position % i12 != 0) {
                ListAdapter listAdapter = this.f20378b;
                if (listAdapter != null) {
                    return listAdapter.getViewTypeCount();
                }
                return 1;
            }
            ListAdapter listAdapter2 = this.f20378b;
            if (listAdapter2 != null && position >= i13 && (i11 = position - i13) < listAdapter2.getCount()) {
                return this.f20378b.getItemViewType(i11);
            }
            return -2;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            int iM23940b = m23940b();
            int i11 = this.f20379c;
            int i12 = iM23940b * i11;
            if (position < i12) {
                ViewGroup viewGroup = this.f20380d.get(position / i11).f20374b;
                if (position % this.f20379c == 0) {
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
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null && i13 < listAdapter.getCount()) {
                return this.f20378b.getView(i13, convertView, parent);
            }
            throw new ArrayIndexOutOfBoundsException(position);
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int position) {
            int iM23940b = m23940b();
            int i11 = this.f20379c;
            int i12 = iM23940b * i11;
            if (position < i12) {
                if (position % i11 == 0 && this.f20380d.get(position / i11).f20376d) {
                    return true;
                }
                return false;
            }
            int i13 = position - i12;
            ListAdapter listAdapter = this.f20378b;
            if (listAdapter != null && i13 < listAdapter.getCount()) {
                return this.f20378b.isEnabled(i13);
            }
            throw new ArrayIndexOutOfBoundsException(position);
        }
    }

    public HeaderGridView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m23934a(View v11) {
        m23935b(v11, null, true);
    }

    /* renamed from: d */
    public final void m23936d(Context context, AttributeSet attrs, int defStyle) {
        super.setClipChildren(false);
        if (this.f20370d) {
            return;
        }
        this.f20368b = -1;
    }

    public HeaderGridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public C6583b mo23926c(ListAdapter adapter) {
        return new C6583b(this.f20367a, adapter);
    }

    /* renamed from: f */
    public boolean m23938f(View v11) {
        boolean z11 = false;
        if (this.f20367a.size() > 0) {
            ListAdapter adapter = getAdapter();
            if (adapter != null && ((C6583b) adapter).m23942d(v11)) {
                z11 = true;
            }
            m23937e(v11, this.f20367a);
        }
        return z11;
    }

    public int getHeaderViewCount() {
        return this.f20367a.size();
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        if (this.f20368b == -1) {
            if (this.f20369c > 0) {
                int iMax = Math.max((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 0);
                int i12 = iMax / this.f20369c;
                i11 = 1;
                if (i12 > 0) {
                    while (i12 != 1 && (this.f20369c * i12) + ((i12 - 1) * this.f20371e) > iMax) {
                        i12--;
                    }
                    i11 = i12;
                }
            } else {
                i11 = 2;
            }
            this.f20368b = i11;
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        ListAdapter adapter = getAdapter();
        if (adapter == null || !(adapter instanceof C6583b)) {
            return;
        }
        ((C6583b) adapter).m23943e(getNumColumns());
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        C6583b c6583bMo23926c = mo23926c(adapter);
        int numColumns = getNumColumns();
        if (numColumns > 1) {
            c6583bMo23926c.m23943e(numColumns);
        }
        super.setAdapter((ListAdapter) c6583bMo23926c);
    }

    public HeaderGridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f20367a = new ArrayList<>();
        m23936d(context, attrs, defStyle);
    }

    /* renamed from: b */
    public void m23935b(View v11, Object data, boolean isSelectable) {
        ListAdapter adapter = getAdapter();
        if (adapter != null && !(adapter instanceof C6583b)) {
            throw new IllegalStateException("Cannot add header view to grid -- setAdapter has already been called.");
        }
        C6582a c6582a = new C6582a();
        FullWidthFixedViewLayout fullWidthFixedViewLayout = new FullWidthFixedViewLayout(getContext());
        fullWidthFixedViewLayout.addView(v11);
        c6582a.f20373a = v11;
        c6582a.f20374b = fullWidthFixedViewLayout;
        c6582a.f20375c = data;
        c6582a.f20376d = isSelectable;
        this.f20367a.add(c6582a);
        if (adapter != null) {
            ((C6583b) adapter).m23941c();
        }
    }

    /* renamed from: e */
    public final void m23937e(View v11, ArrayList<C6582a> where) {
        int size = where.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (where.get(i11).f20373a == v11) {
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
        this.f20369c = columnWidth;
    }

    @Override // android.widget.GridView
    public void setHorizontalSpacing(int horizontalSpacing) {
        super.setHorizontalSpacing(horizontalSpacing);
        this.f20371e = horizontalSpacing;
    }

    @Override // android.widget.GridView
    public void setNumColumns(int numColumns) {
        super.setNumColumns(numColumns);
        this.f20370d = true;
        this.f20368b = numColumns;
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean clipChildren) {
    }
}
