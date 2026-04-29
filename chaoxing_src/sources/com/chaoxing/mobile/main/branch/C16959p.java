package com.chaoxing.mobile.main.branch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.branch.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16959p extends ArrayAdapter<String> {

    /* renamed from: a */
    public List<String> f60290a;

    /* renamed from: b */
    public Map<String, Integer> f60291b;

    /* renamed from: c */
    public LayoutInflater f60292c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.p$a */
    public static class a {

        /* renamed from: a */
        public ImageView f60293a;

        /* renamed from: b */
        public TextView f60294b;
    }

    public C16959p(Context context, List<String> optionKeys, Map<String, Integer> options) {
        super(context, C8207R.layout.item_resource_selector_option, optionKeys);
        this.f60290a = optionKeys;
        this.f60291b = options;
        this.f60292c = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public final void m65650a(a holder, String option) {
        holder.f60293a.setImageResource(this.f60291b.get(option).intValue());
        holder.f60294b.setText(option);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = this.f60292c.inflate(C8207R.layout.item_resource_selector_option, (ViewGroup) null);
            aVar = new a();
            aVar.f60293a = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            aVar.f60294b = (TextView) convertView.findViewById(C8207R.id.tv_option);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        m65650a(aVar, (String) getItem(position));
        return convertView;
    }
}
