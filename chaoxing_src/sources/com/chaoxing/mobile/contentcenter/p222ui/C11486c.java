package com.chaoxing.mobile.contentcenter.p222ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.fanzhou.C25727R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.contentcenter.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11486c extends BaseAdapter {

    /* renamed from: a */
    public List<RssCataInfo> f39369a;

    /* renamed from: b */
    public int f39370b;

    /* renamed from: c */
    public Context f39371c;

    /* renamed from: d */
    public int f39372d;

    /* renamed from: e */
    public int f39373e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.c$b */
    public class b {

        /* renamed from: a */
        public ImageView f39374a;

        /* renamed from: b */
        public TextView f39375b;

        /* renamed from: c */
        public TextView f39376c;

        public b() {
        }
    }

    public C11486c(Context context, List<RssCataInfo> cataList) {
        this(context, cataList, C25727R.layout.rss_cata_list_item);
    }

    public C11486c(Context context, List<RssCataInfo> cataList, int layoutId) {
        this.f39372d = 5;
        this.f39373e = -1;
        this.f39371c = context;
        this.f39369a = cataList;
        this.f39370b = layoutId;
    }

    /* renamed from: a */
    public void m44123a(RssCataInfo cataInfo) {
        this.f39369a.add(cataInfo);
    }

    /* renamed from: b */
    public void m44124b() {
        this.f39369a.clear();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public RssCataInfo getItem(int position) {
        return this.f39369a.get(position);
    }

    /* renamed from: d */
    public int m44126d() {
        return this.f39372d;
    }

    /* renamed from: e */
    public void m44127e(int selectedItem) {
        this.f39373e = selectedItem;
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void m44128f(int type) {
        this.f39372d = type;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f39369a.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        b bVar;
        if (convertView == null) {
            bVar = new b();
            viewInflate = LayoutInflater.from(this.f39371c).inflate(this.f39370b, (ViewGroup) null);
            bVar.f39375b = (TextView) viewInflate.findViewById(C8207R.id.tvRssCataItemName);
            bVar.f39376c = (TextView) viewInflate.findViewById(C8207R.id.tvRssCataItemAbstract);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = convertView;
            bVar = (b) convertView.getTag();
        }
        RssCataInfo rssCataInfo = this.f39369a.get(position);
        int i11 = this.f39372d;
        if (i11 == 5) {
            bVar.f39375b.setText(rssCataInfo.getCataName());
            bVar.f39376c.setText(rssCataInfo.getIntro());
            return viewInflate;
        }
        if (i11 != 3 && i11 != 4) {
            return viewInflate;
        }
        bVar.f39375b.setText(rssCataInfo.getCataName());
        bVar.f39376c.setVisibility(8);
        if (position == this.f39373e) {
            bVar.f39375b.setBackgroundColor(this.f39371c.getResources().getColor(C8207R.color.light_blue));
            return viewInflate;
        }
        bVar.f39375b.setBackgroundColor(0);
        return viewInflate;
    }
}
