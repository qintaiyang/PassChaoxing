package com.chaoxing.bookshelf;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.bookshelf.view.RoundProgressBar;
import com.chaoxing.document.Book;
import com.chaoxing.download.entity.DownloadFileInfo;
import com.chaoxing.reader.ReadingRecordLoader;
import com.chaoxing.reader.ReadingRecordLoaderCallback;
import com.chaoxing.reader.p262db.ReadingRecord;
import com.chaoxing.router.reader.bean.CBook;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p584ft.C33161u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookAdapter2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final String f20135g = "1111";

    /* renamed from: b */
    public ReadingRecordLoader f20137b;

    /* renamed from: c */
    public HandlerC6537b f20138c;

    /* renamed from: e */
    public InterfaceC6539d f20140e;

    /* renamed from: a */
    public Map<String, ReadingRecord> f20136a = new HashMap();

    /* renamed from: d */
    public List<Book> f20139d = new ArrayList();

    /* renamed from: f */
    public ReadingRecordLoaderCallback f20141f = new C6536a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookAdapter2$a */
    public class C6536a implements ReadingRecordLoaderCallback {
        public C6536a() {
        }

        @Override // com.chaoxing.reader.ReadingRecordLoaderCallback
        public void onComplete(String userId, CBook cBook, ReadingRecord record) {
            BookAdapter2.this.f20136a.put(cBook.getSsid(), record);
            BookAdapter2.this.f20138c.sendEmptyMessage(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookAdapter2$b */
    public class HandlerC6537b extends Handler {
        static final int REFRESH_ADAPTER = 1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        WeakReference<Context> reference;

        public HandlerC6537b(Context context) {
            this.reference = new WeakReference<>(context);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.reference.get() != null && msg.what == 1) {
                BookAdapter2.this.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookAdapter2$c */
    public static class C6538c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public BookAdapter2 f20143a;

        /* renamed from: b */
        public Book f20144b;

        /* renamed from: c */
        public BookDownloadListener f20145c;

        /* renamed from: d */
        public ImageView f20146d;

        /* renamed from: e */
        public ImageView f20147e;

        /* renamed from: f */
        public RoundProgressBar f20148f;

        /* renamed from: g */
        public TextView f20149g;

        /* renamed from: h */
        public TextView f20150h;

        /* renamed from: i */
        public TextView f20151i;

        /* renamed from: j */
        public View f20152j;

        /* renamed from: k */
        public TextView f20153k;

        /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m23722j() {
            DownloadFileInfo downloadFileInfoM23748u;
            int iM23750w;
            int i11;
            BookDownloadListener bookDownloadListener = this.f20145c;
            if (bookDownloadListener != null) {
                iM23750w = bookDownloadListener.m23750w();
                downloadFileInfoM23748u = this.f20145c.m23748u();
            } else {
                downloadFileInfoM23748u = null;
                iM23750w = 0;
            }
            if (downloadFileInfoM23748u != null) {
                long existLen = downloadFileInfoM23748u.getExistLen();
                long totalLen = downloadFileInfoM23748u.getTotalLen();
                i11 = totalLen > 0 ? (int) ((existLen * 100.0d) / totalLen) : 0;
            }
            this.f20148f.setProgress(i11);
            this.f20149g.setText(String.format("%d%%", Integer.valueOf(i11)));
            if (this.f20144b.getCompleted() == 1) {
                this.f20147e.setVisibility(8);
                this.f20148f.setVisibility(8);
                this.f20149g.setVisibility(8);
                return;
            }
            if (iM23750w == 1) {
                this.f20147e.setVisibility(8);
                this.f20148f.setVisibility(0);
                this.f20149g.setVisibility(0);
                return;
            }
            if (iM23750w == 2) {
                this.f20149g.setText(C25727R.string.bookshelf_download_wait);
                this.f20147e.setVisibility(8);
                this.f20148f.setVisibility(0);
                this.f20149g.setVisibility(0);
                return;
            }
            if (iM23750w != 3) {
                this.f20147e.setVisibility(0);
                this.f20148f.setVisibility(0);
                this.f20149g.setVisibility(8);
            } else {
                this.f20149g.setText(C25727R.string.bookshelf_download_error);
                this.f20147e.setVisibility(8);
                this.f20148f.setVisibility(0);
                this.f20149g.setVisibility(0);
            }
        }

        /* renamed from: k */
        public void m23723k(InterfaceC6539d fragmentCallback, Book book, BookAdapter2 adapter) {
            this.f20143a = adapter;
            this.f20144b = book;
            if (book.getCompleted() != 1 || this.f20145c != null) {
                this.f20145c = fragmentCallback.mo23724a(book);
            }
            BookDownloadListener bookDownloadListener = this.f20145c;
            if (bookDownloadListener != null) {
                bookDownloadListener.m23751x(book);
                this.f20145c.m23752y(this);
            }
        }

        public C6538c(@NonNull View itemView) {
            super(itemView);
            this.f20146d = (ImageView) itemView.findViewById(C25727R.id.iv_icon);
            this.f20147e = (ImageView) itemView.findViewById(C25727R.id.iv_download_status);
            this.f20148f = (RoundProgressBar) itemView.findViewById(C25727R.id.download_progressbar);
            this.f20149g = (TextView) itemView.findViewById(C25727R.id.tv_download_progress);
            this.f20150h = (TextView) itemView.findViewById(C25727R.id.tv_name);
            this.f20151i = (TextView) itemView.findViewById(C25727R.id.tv_author);
            this.f20152j = itemView.findViewById(C25727R.id.split_view);
            this.f20153k = (TextView) itemView.findViewById(C25727R.id.tv_read_progress);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookAdapter2$d */
    public interface InterfaceC6539d {
        /* renamed from: a */
        BookDownloadListener mo23724a(Book book);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f20139d.size();
    }

    /* renamed from: p */
    public void m23715p() {
        this.f20136a.clear();
    }

    /* renamed from: q */
    public Book m23716q(int position) {
        return this.f20139d.get(position);
    }

    /* renamed from: s */
    public final void m23718s(C6538c holder, Book book) {
        File fileM134744y;
        Context context = holder.itemView.getContext();
        String cover = book.getCover();
        if (C33960f.m137127c(cover) && (fileM134744y = C33161u.m134744y(holder.itemView.getContext(), book)) != null && fileM134744y.exists()) {
            cover = Uri.fromFile(fileM134744y).toString();
        }
        C26119y.m106942q(context, cover, holder.f20146d, C25727R.drawable.ic_book_cover_40dp);
    }

    /* renamed from: t */
    public void m23719t(InterfaceC6539d fragmentCallback) {
        this.f20140e = fragmentCallback;
    }

    /* renamed from: u */
    public void m23720u(List<Book> bookList) {
        this.f20139d.clear();
        this.f20139d.addAll(bookList);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m23721v(C6538c holder, Book book) {
        int pageCount;
        float pageNumber;
        float f11;
        String string;
        CBook cBookM134732m = C33161u.m134732m(holder.itemView.getContext(), book);
        float f12 = 100.0f;
        if (cBookM134732m == null || cBookM134732m.getFormat().isPdz() || cBookM134732m.getFormat().isPdg() || cBookM134732m.getFormat().isPdf()) {
            int i11 = book.startPage;
            pageCount = book.pageNum;
            if (pageCount > 0) {
                pageNumber = i11;
                f11 = (pageNumber / pageCount) * 100.0f;
            }
            f11 = 0.0f;
        } else {
            if (this.f20136a.containsKey(cBookM134732m.getSsid())) {
                ReadingRecord readingRecord = this.f20136a.get(cBookM134732m.getSsid());
                if (readingRecord != null && readingRecord.getPageCount() > 0) {
                    pageNumber = readingRecord.getPageNumber();
                    pageCount = readingRecord.getPageCount();
                    f11 = (pageNumber / pageCount) * 100.0f;
                }
            } else {
                this.f20136a.put(cBookM134732m.getSsid(), null);
                this.f20137b.loadReadingRecord(C6660m.m24253m().m24275n(holder.itemView.getContext()), cBookM134732m, this.f20141f);
            }
            f11 = 0.0f;
        }
        if (f11 <= 100.0f) {
            if (f11 > 0.0f) {
                f12 = 1.0f;
                if (f11 >= 1.0f) {
                    f12 = f11;
                }
            }
        }
        if (f12 == 0.0f) {
            string = holder.itemView.getContext().getString(C25727R.string.not_read);
        } else {
            string = "已读" + ((int) f12) + C34306j.f129810a;
        }
        holder.f20153k.setText(string);
    }

    public BookAdapter2(Context context) {
        this.f20137b = new ReadingRecordLoader(context);
        this.f20138c = new HandlerC6537b(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C6538c c6538c = (C6538c) viewHolder;
        Book bookM23716q = m23716q(position);
        c6538c.m23723k(this.f20140e, bookM23716q, this);
        c6538c.m23722j();
        m23718s(c6538c, bookM23716q);
        c6538c.f20150h.setText(bookM23716q.getTitle());
        m23717r(c6538c, bookM23716q);
        m23721v(c6538c, bookM23716q);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int position) {
        return new C6538c(LayoutInflater.from(viewGroup.getContext()).inflate(C25727R.layout.item_book, viewGroup, false));
    }

    /* renamed from: r */
    public final void m23717r(C6538c holder, Book book) {
        String author = book.getAuthor();
        holder.f20151i.setText(author);
        if (C33960f.m137127c(author)) {
            holder.f20151i.setVisibility(8);
            holder.f20152j.setVisibility(8);
        } else {
            holder.f20151i.setVisibility(0);
            holder.f20152j.setVisibility(0);
        }
    }
}
