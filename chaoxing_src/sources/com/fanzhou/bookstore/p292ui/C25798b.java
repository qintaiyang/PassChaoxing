package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.bookstore.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25798b extends BaseAdapter {

    /* renamed from: a */
    public List<BookInfo> f98742a;

    /* renamed from: b */
    public InterfaceC6834g f98743b;

    /* renamed from: c */
    public C25836a f98744c = C25836a.m105597h();

    /* renamed from: d */
    public LayoutInflater f98745d;

    /* renamed from: e */
    public b f98746e;

    /* renamed from: f */
    public Context f98747f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.bookstore.ui.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ BookInfo f98748a;

        public a(final BookInfo val$bookInfo) {
            this.f98748a = val$bookInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C25798b.this.f98746e.mo105167Z6(this.f98748a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.b$b */
    public interface b {
        /* renamed from: Z6 */
        void mo105167Z6(BookInfo bookInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.b$c */
    public class c {

        /* renamed from: a */
        public ImageView f98750a;

        /* renamed from: b */
        public TextView f98751b;

        /* renamed from: c */
        public TextView f98752c;

        /* renamed from: d */
        public ImageView f98753d;

        /* renamed from: e */
        public ProgressBar f98754e;

        public c() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int arg0) {
        return arg0;
    }

    @Override // android.widget.Adapter
    public View getView(int arg0, View arg1, ViewGroup arg2) {
        View viewInflate;
        c cVar;
        if (arg1 == null) {
            cVar = new c();
            viewInflate = this.f98745d.inflate(C25727R.layout.book_store_catagory_item, (ViewGroup) null);
            cVar.f98751b = (TextView) viewInflate.findViewById(C25727R.id.tvTitle);
            cVar.f98752c = (TextView) viewInflate.findViewById(C25727R.id.tvAutor);
            cVar.f98750a = (ImageView) viewInflate.findViewById(C25727R.id.book_cover);
            cVar.f98753d = (ImageView) viewInflate.findViewById(C25727R.id.ivDownloadState);
            cVar.f98754e = (ProgressBar) viewInflate.findViewById(C25727R.id.pbDownload);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = arg1;
            cVar = (c) arg1.getTag();
        }
        BookInfo bookInfo = this.f98742a.get(arg0);
        if (bookInfo != null) {
            cVar.f98751b.setText(bookInfo.getTitle());
            cVar.f98752c.setText("作者:" + bookInfo.getAuthor());
            String bookCover = bookInfo.getBookCover();
            if (bookCover != null) {
                Bitmap bitmapM105614s = this.f98744c.m105614s(C3030c.m4699h(String.valueOf(C26104j.m106658d(bookCover))), new C41778e((int) C6514d.m23592a(this.f98747f, 62.0f), (int) C6514d.m23592a(this.f98747f, 86.0f)));
                if (bitmapM105614s != null) {
                    cVar.f98750a.setImageBitmap(bitmapM105614s);
                } else {
                    cVar.f98750a.setImageBitmap(null);
                }
            }
            cVar.f98754e.setVisibility(4);
            if (TextUtils.isEmpty(bookInfo.getSsnum()) && TextUtils.isEmpty(bookInfo.getDxid())) {
                cVar.f98753d.setVisibility(4);
            } else {
                cVar.f98753d.setVisibility(0);
                Book bookM105341b = m105341b(bookInfo.getSsnum(), bookInfo.getDxid());
                if (bookM105341b != null) {
                    cVar.f98753d.setEnabled(false);
                    if (bookM105341b.getCompleted() == 1) {
                        cVar.f98753d.setImageResource(C25727R.drawable.opds_downloaded);
                    } else {
                        cVar.f98753d.setImageResource(C25727R.drawable.book_offline_downloading);
                    }
                } else if (bookInfo.getState() == 1) {
                    cVar.f98753d.setVisibility(4);
                    cVar.f98754e.setVisibility(0);
                } else {
                    cVar.f98753d.setImageResource(C25727R.drawable.opds_download);
                    cVar.f98753d.setEnabled(true);
                }
            }
            cVar.f98753d.setOnClickListener(new a(bookInfo));
        }
        return viewInflate;
    }

    /* renamed from: b */
    public final Book m105341b(String ssid, String dxid) {
        InterfaceC6834g interfaceC6834g = this.f98743b;
        if (interfaceC6834g == null) {
            return null;
        }
        if (dxid != null && interfaceC6834g.isExist(dxid)) {
            return this.f98743b.get(dxid, SqliteShelfDao.BOOK_INFO_MAPPER);
        }
        if (C6782k.m24737l(ssid) || !this.f98743b.isExist(ssid)) {
            return null;
        }
        return this.f98743b.get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
    }

    /* renamed from: c */
    public void m105342c(b addToBookShelfListener) {
        this.f98746e = addToBookShelfListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f98742a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int arg0) {
        return this.f98742a.get(arg0);
    }

    public C25798b(Context context, List<BookInfo> bookInfoList, InterfaceC6834g shelfDao) {
        this.f98742a = bookInfoList;
        this.f98747f = context;
        this.f98743b = shelfDao;
        this.f98745d = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
