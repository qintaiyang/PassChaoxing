package com.chaoxing.mobile.live;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.C16605b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16599a extends BaseAdapter {

    /* renamed from: a */
    public Context f59292a;

    /* renamed from: b */
    public List<C16605b.b> f59293b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.a$a */
    public static class a {

        /* renamed from: a */
        public ImageView f59294a;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16605b.b getItem(int position) {
        return this.f59293b.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f59293b.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f59292a).inflate(C8207R.layout.row_chaoxing_big_emoji, (ViewGroup) null);
            aVar = new a();
            aVar.f59294a = (ImageView) convertView.findViewById(C8207R.id.iv_expression);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        aVar.f59294a.setBackgroundResource(getItem(position).m64569a());
        return convertView;
    }

    public C16599a(Context context, List<C16605b.b> datas) {
        this.f59292a = context;
        this.f59293b = datas;
    }
}
