package com.mobeta.android.dslv;

import android.content.Context;
import android.database.Cursor;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.cursoradapter.widget.CursorAdapter;
import com.mobeta.android.dslv.DragSortListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class DragSortCursorAdapter extends CursorAdapter implements DragSortListView.InterfaceC29068g {

    /* renamed from: c */
    public static final int f109402c = -1;

    /* renamed from: a */
    public SparseIntArray f109403a;

    /* renamed from: b */
    public ArrayList<Integer> f109404b;

    public DragSortCursorAdapter(Context context, Cursor c11) {
        super(context, c11);
        this.f109403a = new SparseIntArray();
        this.f109404b = new ArrayList<>();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from != to2) {
            int i11 = this.f109403a.get(from, from);
            if (from > to2) {
                while (from > to2) {
                    SparseIntArray sparseIntArray = this.f109403a;
                    int i12 = from - 1;
                    sparseIntArray.put(from, sparseIntArray.get(i12, i12));
                    from--;
                }
            } else {
                while (from < to2) {
                    SparseIntArray sparseIntArray2 = this.f109403a;
                    int i13 = from + 1;
                    sparseIntArray2.put(from, sparseIntArray2.get(i13, i13));
                    from = i13;
                }
            }
            this.f109403a.put(to2, i11);
            m116520g();
            notifyDataSetChanged();
        }
    }

    /* renamed from: g */
    public final void m116520g() {
        ArrayList arrayList = new ArrayList();
        int size = this.f109403a.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f109403a.keyAt(i11) == this.f109403a.valueAt(i11)) {
                arrayList.add(Integer.valueOf(this.f109403a.keyAt(i11)));
            }
        }
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            this.f109403a.delete(((Integer) arrayList.get(i12)).intValue());
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return super.getDropDownView(this.f109403a.get(position, position), convertView, parent);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public Object getItem(int position) {
        return super.getItem(this.f109403a.get(position, position));
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public long getItemId(int position) {
        return super.getItemId(this.f109403a.get(position, position));
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return super.getView(this.f109403a.get(position, position), convertView, parent);
    }

    /* renamed from: n */
    public int m116521n(int position) {
        return this.f109403a.get(position, position);
    }

    /* renamed from: o */
    public ArrayList<Integer> m116522o() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < getCount(); i11++) {
            arrayList.add(Integer.valueOf(this.f109403a.get(i11, i11)));
        }
        return arrayList;
    }

    /* renamed from: p */
    public int m116523p(int cursorPosition) {
        if (this.f109404b.contains(Integer.valueOf(cursorPosition))) {
            return -1;
        }
        int iIndexOfValue = this.f109403a.indexOfValue(cursorPosition);
        return iIndexOfValue < 0 ? cursorPosition : this.f109403a.keyAt(iIndexOfValue);
    }

    /* renamed from: r */
    public final void m116525r() {
        this.f109403a.clear();
        this.f109404b.clear();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29076o
    public void remove(int which) {
        int i11 = this.f109403a.get(which, which);
        if (!this.f109404b.contains(Integer.valueOf(i11))) {
            this.f109404b.add(Integer.valueOf(i11));
        }
        int count = getCount();
        while (which < count) {
            SparseIntArray sparseIntArray = this.f109403a;
            int i12 = which + 1;
            sparseIntArray.put(which, sparseIntArray.get(i12, i12));
            which = i12;
        }
        this.f109403a.delete(count);
        m116520g();
        notifyDataSetChanged();
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public void changeCursor(Cursor cursor) {
        super.changeCursor(cursor);
        m116525r();
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public int getCount() {
        return super.getCount() - this.f109404b.size();
    }

    /* renamed from: q */
    public void m116524q() {
        m116525r();
        notifyDataSetChanged();
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public Cursor swapCursor(Cursor newCursor) {
        Cursor cursorSwapCursor = super.swapCursor(newCursor);
        m116525r();
        return cursorSwapCursor;
    }

    public DragSortCursorAdapter(Context context, Cursor c11, boolean autoRequery) {
        super(context, c11, autoRequery);
        this.f109403a = new SparseIntArray();
        this.f109404b = new ArrayList<>();
    }

    public DragSortCursorAdapter(Context context, Cursor c11, int flags) {
        super(context, c11, flags);
        this.f109403a = new SparseIntArray();
        this.f109404b = new ArrayList<>();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29065d
    /* renamed from: c */
    public void mo82265c(int from, int to2) {
    }
}
