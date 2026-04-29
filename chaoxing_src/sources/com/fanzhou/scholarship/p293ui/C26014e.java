package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.CateInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26014e extends BaseAdapter {

    /* renamed from: a */
    public List<CateInfo> f99772a;

    /* renamed from: b */
    public LayoutInflater f99773b;

    /* renamed from: c */
    public int f99774c = C25727R.layout.list_item_only_text;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.e$a */
    public final class a {

        /* renamed from: a */
        public TextView f99775a;

        public a() {
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99772a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f99772a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f99773b.inflate(this.f99774c, (ViewGroup) null);
            aVar.f99775a = (TextView) viewInflate.findViewById(C25727R.id.tvName);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f99775a.setText(this.f99772a.get(position).getName());
        return viewInflate;
    }

    public C26014e(Context context, List<CateInfo> list) {
        this.f99772a = list;
        this.f99773b = LayoutInflater.from(context);
    }
}
