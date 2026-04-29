package com.chaoxing.mobile.coverFlow;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.AbstractC25732a;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26104j;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.coverFlow.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12028c<T> extends AbstractC12026a {

    /* renamed from: f */
    public static final int f41374f = 0;

    /* renamed from: g */
    public static final int f41375g = 1;

    /* renamed from: a */
    public List<T> f41376a;

    /* renamed from: c */
    public Context f41378c;

    /* renamed from: d */
    public int f41379d;

    /* renamed from: b */
    public C25836a f41377b = C25836a.m105597h();

    /* renamed from: e */
    public int f41380e = 0;

    @Override // android.widget.Adapter
    public long getItemId(int index) {
        return index;
    }

    @Override // com.chaoxing.mobile.coverFlow.AbstractC12026a
    /* renamed from: a */
    public View mo46354a(int i11, View view, ViewGroup viewGroup) {
        Bitmap bitmapM105612q;
        if (view == null) {
            view = LayoutInflater.from(this.f41378c).inflate(C8207R.layout.item_book_coverflow, (ViewGroup) null);
        }
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_cover);
        List<T> list = this.f41376a;
        if (list != null && list.size() > 0) {
            int size = i11 % this.f41376a.size();
            this.f41380e = size;
            if (this.f41379d == 0) {
                bitmapM105612q = this.f41377b.m105612q(C3030c.m4699h(String.valueOf(C26104j.m106658d(((AbstractC25732a) this.f41376a.get(size)).getBookCover()))));
            } else {
                bitmapM105612q = this.f41377b.m105612q(C3030c.m4694c(((RssChannelInfo) this.f41376a.get(size)).getImgUrl()));
            }
            if (bitmapM105612q != null) {
                imageView.setImageBitmap(bitmapM105612q);
                return view;
            }
            imageView.setImageResource(C25727R.drawable.default_cover_bg);
        }
        return view;
    }

    /* renamed from: b */
    public int m46362b() {
        return this.f41380e;
    }

    @Override // android.widget.Adapter
    public Object getItem(int index) {
        return this.f41376a.get(this.f41380e);
    }

    public C12028c(Context context, List<T> dataList, int type) {
        this.f41376a = dataList;
        this.f41379d = type;
        this.f41378c = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return Integer.MAX_VALUE;
    }
}
