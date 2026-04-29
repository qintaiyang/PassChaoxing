package com.chaoxing.mobile.scan;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.image.loader.C25836a;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.scan.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C21893a extends BaseAdapter {

    /* renamed from: a */
    public ArrayList<Map<String, Object>> f80827a;

    /* renamed from: b */
    public LayoutInflater f80828b;

    /* renamed from: c */
    public int f80829c;

    /* renamed from: d */
    public boolean f80830d = false;

    /* renamed from: e */
    public C25836a f80831e = C25836a.m105597h();

    /* renamed from: f */
    public TreeSet<Integer> f80832f = new TreeSet<>();

    /* renamed from: g */
    public b f80833g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.a$a */
    public final class a {

        /* renamed from: a */
        public ImageView f80834a;

        /* renamed from: b */
        public TextView f80835b;

        /* renamed from: c */
        public TextView f80836c;

        /* renamed from: d */
        public TextView f80837d;

        /* renamed from: e */
        public CheckBox f80838e;

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.scan.a$b */
    public interface b {
        void onDelete(int position);
    }

    /* renamed from: a */
    public void m87392a() {
        if (this.f80832f.isEmpty()) {
            return;
        }
        while (!this.f80832f.isEmpty()) {
            Integer numLast = this.f80832f.last();
            int iIntValue = numLast.intValue();
            b bVar = this.f80833g;
            if (bVar != null) {
                bVar.onDelete(iIntValue);
            }
            this.f80832f.remove(numLast);
        }
    }

    /* renamed from: b */
    public boolean m87393b() {
        return this.f80830d;
    }

    /* renamed from: c */
    public boolean m87394c() {
        return this.f80832f.isEmpty();
    }

    /* renamed from: d */
    public void m87395d(int position) {
        if (this.f80832f.contains(Integer.valueOf(position))) {
            this.f80832f.remove(Integer.valueOf(position));
        } else {
            this.f80832f.add(Integer.valueOf(position));
        }
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public void m87396e(boolean isEdit) {
        this.f80830d = isEdit;
        if (isEdit) {
            return;
        }
        this.f80832f.clear();
    }

    /* renamed from: f */
    public void m87397f(b onDeleteListener) {
        this.f80833g = onDeleteListener;
    }

    /* renamed from: g */
    public final void m87398g(a listItemView, int position) {
        if (this.f80827a.size() > 0) {
            SearchResultInfo searchResultInfo = (SearchResultInfo) this.f80827a.get(position).get("resultInfo");
            listItemView.f80835b.setText(searchResultInfo.getTitle());
            listItemView.f80836c.setText("作者：" + searchResultInfo.getAuthor());
            listItemView.f80837d.setText("ISBN：" + searchResultInfo.getIsbn());
            Bitmap bitmapM105612q = this.f80831e.m105612q(C3030c.m4701j(searchResultInfo.getDxid()));
            if (bitmapM105612q != null) {
                listItemView.f80834a.setImageBitmap(bitmapM105612q);
                listItemView.f80834a.setBackgroundResource(C25727R.drawable.book_cover_bg);
            } else {
                listItemView.f80834a.setBackgroundResource(C25727R.drawable.book_loading_cover);
                listItemView.f80834a.setImageDrawable(null);
            }
            if (!m87393b()) {
                listItemView.f80838e.setVisibility(4);
                return;
            }
            listItemView.f80838e.setVisibility(0);
            if (this.f80832f.contains(Integer.valueOf(position))) {
                listItemView.f80838e.setChecked(true);
            } else {
                listItemView.f80838e.setChecked(false);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f80827a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int arg0) {
        return this.f80827a.get(arg0);
    }

    @Override // android.widget.Adapter
    public long getItemId(int arg0) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertview, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertview == null) {
            aVar = new a();
            viewInflate = this.f80828b.inflate(this.f80829c, (ViewGroup) null);
            aVar.f80834a = (ImageView) viewInflate.findViewById(C8207R.id.ivCover);
            aVar.f80835b = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
            aVar.f80836c = (TextView) viewInflate.findViewById(C8207R.id.tvAuthor);
            aVar.f80837d = (TextView) viewInflate.findViewById(C8207R.id.tvYear);
            aVar.f80838e = (CheckBox) viewInflate.findViewById(C8207R.id.cbSelector);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertview;
            aVar = (a) convertview.getTag();
        }
        m87398g(aVar, position);
        return viewInflate;
    }

    public C21893a(Context context, ArrayList<Map<String, Object>> list, int layout) {
        this.f80828b = LayoutInflater.from(context);
        this.f80827a = list;
        this.f80829c = layout;
    }
}
