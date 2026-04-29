package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.JourCategoryInfo;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26018i extends BaseAdapter {

    /* renamed from: a */
    public List<Map<String, Object>> f99785a;

    /* renamed from: b */
    public LayoutInflater f99786b;

    /* renamed from: c */
    public int f99787c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.i$a */
    public final class a {

        /* renamed from: a */
        public TextView f99788a;

        /* renamed from: b */
        public ImageView f99789b;

        /* renamed from: c */
        public ImageView f99790c;

        public a() {
        }
    }

    public C26018i(Context context, List<Map<String, Object>> list) {
        this.f99785a = list;
        this.f99786b = LayoutInflater.from(context);
        this.f99787c = C25727R.layout.list_item_only_text;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99785a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f99785a.get(position);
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
            viewInflate = this.f99786b.inflate(this.f99787c, (ViewGroup) null);
            aVar.f99790c = (ImageView) viewInflate.findViewById(C25727R.id.ivCateImg);
            aVar.f99788a = (TextView) viewInflate.findViewById(C25727R.id.tvName);
            aVar.f99789b = (ImageView) viewInflate.findViewById(C25727R.id.ivRight);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f99790c.setVisibility(0);
        aVar.f99789b.setVisibility(8);
        aVar.f99788a.setText(((JourCategoryInfo) this.f99785a.get(position).get("categoryInfo")).getMagname());
        return viewInflate;
    }

    public C26018i(Context context, List<Map<String, Object>> list, int layoutRes) {
        this.f99785a = list;
        this.f99786b = LayoutInflater.from(context);
        this.f99787c = layoutRes;
    }
}
