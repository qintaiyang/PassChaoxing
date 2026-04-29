package com.chaoxing.reader;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.reader.util.C23894s;
import com.fanzhou.C25727R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23725m extends BaseAdapter {

    /* renamed from: a */
    public LayoutInflater f88448a;

    /* renamed from: d */
    public Context f88451d;

    /* renamed from: c */
    public int f88450c = -1;

    /* renamed from: e */
    public int f88452e = 0;

    /* renamed from: f */
    public int f88453f = 0;

    /* renamed from: g */
    public int f88454g = 0;

    /* renamed from: b */
    public List<C23724l> f88449b = C23894s.m97231a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.m$a */
    public static class a {

        /* renamed from: a */
        public TextView f88455a;

        /* renamed from: b */
        public ImageView f88456b;

        /* renamed from: c */
        public ImageView f88457c;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    /* renamed from: b */
    public C23724l m95873b(int position) {
        if (position >= this.f88449b.size()) {
            return null;
        }
        return this.f88449b.get(position);
    }

    /* renamed from: c */
    public void m95874c(int readMode) {
        this.f88452e = readMode;
        if (readMode == 1) {
            this.f88453f = this.f88451d.getResources().getColor(C25727R.color.night_mode_text_color);
            this.f88454g = C25727R.drawable.pm_sel_night;
        } else {
            this.f88453f = this.f88451d.getResources().getColor(C25727R.color.read_set_text_color);
            this.f88454g = C25727R.drawable.pm_sel;
        }
    }

    /* renamed from: d */
    public void m95875d(int selectedItem) {
        this.f88450c = selectedItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f88449b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = this.f88448a.inflate(C25727R.layout.page_mode_list_item, (ViewGroup) null);
            aVar = new a();
            aVar.f88455a = (TextView) convertView.findViewById(C25727R.id.text);
            aVar.f88456b = (ImageView) convertView.findViewById(C25727R.id.iv_icon);
            aVar.f88457c = (ImageView) convertView.findViewById(C25727R.id.iv_select);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        C23724l c23724l = this.f88449b.get(position);
        aVar.f88455a.setText(c23724l.m95866f());
        aVar.f88455a.setTextColor(this.f88453f);
        aVar.f88457c.setImageResource(C25727R.drawable.pm_sel);
        aVar.f88457c.setVisibility(4);
        if (position == this.f88450c) {
            aVar.f88457c.setVisibility(0);
            aVar.f88457c.setImageResource(this.f88454g);
        } else {
            aVar.f88457c.setVisibility(4);
        }
        aVar.f88456b.setImageResource(c23724l.m95861a());
        return convertView;
    }

    public C23725m(Context context) {
        this.f88451d = context;
        this.f88448a = LayoutInflater.from(context);
    }
}
