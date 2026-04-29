package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8623i;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15849b2 extends BaseAdapter {

    /* renamed from: a */
    public Context f55749a;

    /* renamed from: b */
    public List<C8623i> f55750b;

    /* renamed from: c */
    public LayoutInflater f55751c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.b2$a */
    public class a {

        /* renamed from: a */
        public TextView f55752a;

        /* renamed from: b */
        public ImageView f55753b;

        public a() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f55750b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f55750b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = this.f55751c.inflate(C8207R.layout.topic_panel_item, (ViewGroup) null);
            aVar = new a();
            aVar.f55753b = (ImageView) convertView.findViewById(C8207R.id.btn_image);
            aVar.f55752a = (TextView) convertView.findViewById(C8207R.id.tv_operation);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        C8623i c8623i = this.f55750b.get(position);
        aVar.f55753b.setImageResource(c8623i.m32542a());
        aVar.f55752a.setText(c8623i.m32543b());
        return convertView;
    }

    public C15849b2(Context context, List<C8623i> reslist) {
        this.f55749a = context;
        this.f55750b = reslist;
        this.f55751c = LayoutInflater.from(context);
    }
}
