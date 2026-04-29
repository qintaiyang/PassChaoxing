package com.fanzhou.scholarship.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.ListView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.widget.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26050g extends BaseAdapter {

    /* renamed from: a */
    public String[] f100058a;

    /* renamed from: b */
    public int f100059b = C25727R.layout.checked_text_view;

    /* renamed from: c */
    public int f100060c = C25727R.id.text1;

    /* renamed from: d */
    public LayoutInflater f100061d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.g$a */
    public class a {

        /* renamed from: a */
        public CheckedTextView f100062a;

        public a() {
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f100058a.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f100058a[position];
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
            viewInflate = this.f100061d.inflate(this.f100059b, (ViewGroup) null);
            aVar.f100062a = (CheckedTextView) viewInflate.findViewById(this.f100060c);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        aVar.f100062a.setText(this.f100058a[position]);
        if (((ListView) parent).getCheckedItemPositions().get(position)) {
            aVar.f100062a.setChecked(true);
            return viewInflate;
        }
        aVar.f100062a.setChecked(false);
        return viewInflate;
    }

    public C26050g(Context context, String[] datas) {
        this.f100058a = datas;
        this.f100061d = LayoutInflater.from(context);
    }
}
