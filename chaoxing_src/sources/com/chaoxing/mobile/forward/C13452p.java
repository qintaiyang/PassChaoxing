package com.chaoxing.mobile.forward;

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
/* renamed from: com.chaoxing.mobile.forward.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13452p extends ArrayAdapter<String> {

    /* renamed from: a */
    public List<String> f46235a;

    /* renamed from: b */
    public Map<String, Integer> f46236b;

    /* renamed from: c */
    public LayoutInflater f46237c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.p$a */
    public static class a {

        /* renamed from: a */
        public ImageView f46238a;

        /* renamed from: b */
        public TextView f46239b;
    }

    public C13452p(Context context, List<String> optionKeys, Map<String, Integer> options) {
        super(context, C8207R.layout.item_resource_selector_option, optionKeys);
        this.f46235a = optionKeys;
        this.f46236b = options;
        this.f46237c = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public final void m51868a(a holder, String option) {
        holder.f46238a.setImageResource(this.f46236b.get(option).intValue());
        holder.f46239b.setText(option);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = this.f46237c.inflate(C8207R.layout.item_resource_selector_option, (ViewGroup) null);
            aVar = new a();
            aVar.f46238a = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            aVar.f46239b = (TextView) convertView.findViewById(C8207R.id.tv_option);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        m51868a(aVar, (String) getItem(position));
        return convertView;
    }
}
