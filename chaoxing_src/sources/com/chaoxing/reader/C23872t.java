package com.chaoxing.reader;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23872t extends BaseAdapter {

    /* renamed from: a */
    public LayoutInflater f89516a;

    /* renamed from: b */
    public String[] f89517b;

    /* renamed from: d */
    public Context f89519d;

    /* renamed from: c */
    public int f89518c = -1;

    /* renamed from: e */
    public int f89520e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.t$a */
    public static class a {

        /* renamed from: a */
        public TextView f89521a;

        /* renamed from: b */
        public ImageView f89522b;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    /* renamed from: b */
    public void m96830b(int readMode) {
        this.f89520e = readMode;
    }

    /* renamed from: c */
    public void m96831c(int selectedItem) {
        this.f89518c = selectedItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f89517b.length;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        a aVar;
        if (convertView == null) {
            convertView = this.f89516a.inflate(C25727R.layout.screen_close_mode_list_item, (ViewGroup) null);
            aVar = new a();
            aVar.f89521a = (TextView) convertView.findViewById(C25727R.id.text);
            aVar.f89522b = (ImageView) convertView.findViewById(C25727R.id.iv_select);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        int color = this.f89519d.getResources().getColor(C25727R.color.read_set_text_color);
        if (this.f89520e == 1) {
            color = this.f89519d.getResources().getColor(C25727R.color.night_mode_text_color);
        }
        aVar.f89521a.setTextColor(color);
        aVar.f89521a.setText(this.f89517b[position]);
        aVar.f89522b.setImageResource(C25727R.drawable.pm_sel);
        aVar.f89522b.setVisibility(4);
        if (position == this.f89518c) {
            if (this.f89520e == 1) {
                aVar.f89522b.setImageResource(C25727R.drawable.pm_sel_night);
            }
            aVar.f89522b.setVisibility(0);
        }
        return convertView;
    }

    public C23872t(Context context) {
        this.f89519d = context;
        this.f89516a = LayoutInflater.from(context);
        this.f89517b = context.getResources().getStringArray(C25727R.array.screen_close_mode);
    }
}
