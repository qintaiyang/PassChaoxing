package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.JourCatalogInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26019j extends BaseAdapter {

    /* renamed from: a */
    public List<JourCatalogInfo> f99792a;

    /* renamed from: b */
    public LayoutInflater f99793b;

    /* renamed from: c */
    public int f99794c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.j$a */
    public final class a {

        /* renamed from: a */
        public Button f99795a;

        /* renamed from: b */
        public TextView f99796b;

        /* renamed from: c */
        public TextView f99797c;

        public a() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public List<JourCatalogInfo> m106241a() {
        return this.f99792a;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99792a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f99792a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f99793b.inflate(this.f99794c, (ViewGroup) null);
            aVar.f99795a = (Button) viewInflate.findViewById(C25727R.id.ivHotBookCover);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f99795a.setText(this.f99792a.get(position).getName());
        return viewInflate;
    }

    public C26019j(Context context, List<JourCatalogInfo> list, int layoutRes) {
        this.f99792a = list;
        this.f99793b = LayoutInflater.from(context);
        this.f99794c = layoutRes;
    }
}
