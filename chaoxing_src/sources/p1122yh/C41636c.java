package p1122yh;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.collection.SparseArrayCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yh.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41636c extends BaseAdapter {

    /* renamed from: a */
    public BaseAdapter f151124a;

    /* renamed from: b */
    public SparseArrayCompat<View> f151125b = new SparseArrayCompat<>();

    /* renamed from: e */
    public void m168610e(View headView) {
        for (int i11 = 0; i11 < this.f151125b.size(); i11++) {
            if (this.f151125b.get(i11).equals(headView)) {
                this.f151125b.remove(i11);
                return;
            }
        }
    }

    /* renamed from: a */
    public void m168606a(View headView) {
        SparseArrayCompat<View> sparseArrayCompat = this.f151125b;
        sparseArrayCompat.put(sparseArrayCompat.size(), headView);
    }

    /* renamed from: b */
    public int m168607b() {
        return this.f151125b.size();
    }

    /* renamed from: c */
    public int m168608c() {
        BaseAdapter baseAdapter = this.f151124a;
        if (baseAdapter == null) {
            return -1;
        }
        return baseAdapter.getCount();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f151124a != null ? m168607b() + m168608c() : m168607b();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        BaseAdapter baseAdapter = this.f151124a;
        if (baseAdapter != null) {
            return baseAdapter.getViewTypeCount();
        }
        return 1;
    }

    public C41636c(BaseAdapter adapter) {
        this.f151124a = adapter;
    }

    /* renamed from: d */
    public final boolean m168609d(int pos) {
        if (pos < m168607b()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (m168609d(position)) {
            return this.f151125b.get(position);
        }
        return this.f151124a.getItem(position - this.f151125b.size());
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        if (m168609d(position)) {
            return -1L;
        }
        return this.f151124a.getItemId(position - m168607b());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (m168609d(position)) {
            return -1;
        }
        return this.f151124a.getItemViewType(position - m168607b());
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (m168609d(position)) {
            return this.f151125b.get(position);
        }
        return this.f151124a.getView(position - this.f151125b.size(), convertView, parent);
    }
}
