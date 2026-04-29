package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.document.BookReview;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26013d extends BaseAdapter {

    /* renamed from: a */
    public Context f99764a;

    /* renamed from: b */
    public List<BookReview> f99765b;

    /* renamed from: c */
    public LayoutInflater f99766c;

    /* renamed from: d */
    public int f99767d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.d$a */
    public class a {

        /* renamed from: a */
        public TextView f99768a;

        /* renamed from: b */
        public TextView f99769b;

        /* renamed from: c */
        public TextView f99770c;

        public a() {
        }
    }

    public C26013d(Context context, List<BookReview> list, int layout) {
        this.f99764a = context;
        this.f99765b = list;
        this.f99767d = layout;
        this.f99766c = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99765b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f99765b.get(position);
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
            viewInflate = this.f99766c.inflate(this.f99767d, (ViewGroup) null);
            aVar.f99768a = (TextView) viewInflate.findViewById(C25727R.id.tvTitle);
            aVar.f99769b = (TextView) viewInflate.findViewById(C25727R.id.tvDetail);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        BookReview bookReview = this.f99765b.get(position);
        if (bookReview.getUsername() == null || bookReview.getUsername().equals("")) {
            aVar.f99768a.setText(bookReview.getUserId() + "");
        } else {
            aVar.f99768a.setText(bookReview.getUsername());
        }
        if (bookReview.getDetail() != null && !bookReview.getDetail().equals("")) {
            aVar.f99769b.setText(bookReview.getDetail());
        }
        return viewInflate;
    }

    public C26013d(Context context, List<BookReview> list) {
        this(context, list, C25727R.layout.book_review_list_item);
    }
}
