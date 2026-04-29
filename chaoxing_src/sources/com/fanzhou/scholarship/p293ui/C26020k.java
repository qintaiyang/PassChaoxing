package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.scholarship.document.BookInfo;
import com.fanzhou.util.C26117w;
import java.io.File;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26020k extends BaseAdapter {

    /* renamed from: a */
    public List<Map<String, Object>> f99799a;

    /* renamed from: b */
    public LayoutInflater f99800b;

    /* renamed from: c */
    public int f99801c;

    /* renamed from: d */
    public int f99802d;

    /* renamed from: e */
    public a f99803e;

    /* renamed from: f */
    public C25836a f99804f;

    /* renamed from: g */
    public Context f99805g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.k$a */
    public interface a {
        /* renamed from: a */
        void m106248a(String pdfUrl);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.k$b */
    public final class b {

        /* renamed from: a */
        public ImageView f99806a;

        /* renamed from: b */
        public TextView f99807b;

        /* renamed from: c */
        public TextView f99808c;

        /* renamed from: d */
        public TextView f99809d;

        /* renamed from: e */
        public Button f99810e;

        public b() {
        }
    }

    public C26020k(Context context, List<Map<String, Object>> list) {
        this.f99802d = 0;
        this.f99804f = C25836a.m105597h();
        this.f99805g = context;
        this.f99800b = LayoutInflater.from(context);
        this.f99799a = list;
        this.f99801c = C25727R.layout.resources_channel_list_item;
    }

    /* renamed from: a */
    public a m106242a() {
        return this.f99803e;
    }

    /* renamed from: b */
    public int m106243b() {
        return this.f99802d;
    }

    /* renamed from: c */
    public void m106244c(a bookDownloadHandler) {
        this.f99803e = bookDownloadHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m106245d(BookInfo bookInfo, final b listItemView, int type) {
        Bitmap bitmapM105608m;
        String strM4701j = type == ResourceChannelActivity.f99466R ? C3030c.m4701j(bookInfo.getDxid()) : type == ResourceChannelActivity.f99468T ? C3030c.m4701j(bookInfo.getMagid()) : type == ResourceChannelActivity.f99469U ? C3030c.m4701j(bookInfo.getNpid()) : null;
        if (!C26117w.m106865q(strM4701j)) {
            File file = new File(strM4701j);
            bitmapM105608m = file.exists() ? this.f99804f.m105608m(Uri.fromFile(file).toString()) : null;
        }
        if (bitmapM105608m != null) {
            listItemView.f99806a.setImageBitmap(bitmapM105608m);
            listItemView.f99806a.setBackgroundResource(C25727R.drawable.book_cover_bg);
        } else {
            listItemView.f99806a.setBackgroundResource(C25727R.drawable.book_loading_cover);
            listItemView.f99806a.setImageDrawable(null);
        }
    }

    /* renamed from: e */
    public void m106246e(int type) {
        this.f99802d = type;
    }

    /* renamed from: f */
    public final void m106247f(b listItemView, final int position) {
        BookInfo bookInfo;
        List<Map<String, Object>> list = this.f99799a;
        if (list == null || (bookInfo = (BookInfo) list.get(position).get("hotBook")) == null) {
            return;
        }
        if (m106243b() == ResourceChannelActivity.f99466R) {
            listItemView.f99807b.setText(bookInfo.getTitle());
            listItemView.f99808c.setText("作者：" + bookInfo.getAuthor());
            if (bookInfo.getIsbn() == null || bookInfo.getIsbn().equals("")) {
                listItemView.f99809d.setVisibility(8);
            } else {
                listItemView.f99809d.setVisibility(0);
                listItemView.f99809d.setText("ISBN：" + bookInfo.getIsbn());
            }
            m106245d(bookInfo, listItemView, m106243b());
            return;
        }
        if (m106243b() == ResourceChannelActivity.f99468T) {
            listItemView.f99807b.setText(bookInfo.getTitle());
            listItemView.f99808c.setText("ISSN：" + bookInfo.getIssn());
            if (C6782k.m24737l(bookInfo.getPeriod())) {
                listItemView.f99809d.setVisibility(8);
            } else {
                listItemView.f99809d.setText("出版周期：" + bookInfo.getPeriod());
                listItemView.f99809d.setVisibility(0);
            }
            listItemView.f99810e.setVisibility(8);
            m106245d(bookInfo, listItemView, m106243b());
            return;
        }
        if (m106243b() == ResourceChannelActivity.f99469U) {
            listItemView.f99807b.setText(bookInfo.getTitle());
            listItemView.f99808c.setText("ISSN：" + bookInfo.getIssn());
            if (C6782k.m24737l(bookInfo.getPeriod())) {
                listItemView.f99809d.setVisibility(8);
            } else {
                listItemView.f99809d.setText("出版周期：" + bookInfo.getPeriod());
                listItemView.f99809d.setVisibility(0);
            }
            listItemView.f99810e.setVisibility(8);
            m106245d(bookInfo, listItemView, m106243b());
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f99799a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int arg0) {
        return this.f99799a.get(arg0);
    }

    @Override // android.widget.Adapter
    public long getItemId(int arg0) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertview, ViewGroup parent) {
        View viewInflate;
        b bVar;
        if (convertview == null) {
            bVar = new b();
            viewInflate = this.f99800b.inflate(this.f99801c, (ViewGroup) null);
            bVar.f99806a = (ImageView) viewInflate.findViewById(C25727R.id.ivCover);
            bVar.f99807b = (TextView) viewInflate.findViewById(C25727R.id.tvTitle);
            bVar.f99808c = (TextView) viewInflate.findViewById(C25727R.id.tvAuthor);
            bVar.f99809d = (TextView) viewInflate.findViewById(C25727R.id.tvYear);
            bVar.f99810e = (Button) viewInflate.findViewById(C25727R.id.btnAddToShelf);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = convertview;
            bVar = (b) convertview.getTag();
        }
        m106247f(bVar, position);
        return viewInflate;
    }

    public C26020k(Context context, List<Map<String, Object>> list, int layout) {
        this.f99802d = 0;
        this.f99804f = C25836a.m105597h();
        this.f99805g = context;
        this.f99800b = LayoutInflater.from(context);
        this.f99799a = list;
        this.f99801c = layout;
    }
}
