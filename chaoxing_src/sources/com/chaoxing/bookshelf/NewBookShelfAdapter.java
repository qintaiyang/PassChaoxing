package com.chaoxing.bookshelf;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.bookshelf.view.RoundProgressBar;
import com.chaoxing.document.Book;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33161u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewBookShelfAdapter extends RecyclerView.Adapter<BookViewHolder> {

    /* renamed from: a */
    public final LayoutInflater f20383a;

    /* renamed from: b */
    public Context f20384b;

    /* renamed from: c */
    public List<Book> f20385c;

    /* renamed from: d */
    public InterfaceC6586c f20386d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BookViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final CircleImageView f20387a;

        /* renamed from: b */
        public final TextView f20388b;

        /* renamed from: c */
        public final TextView f20389c;

        /* renamed from: d */
        public final View f20390d;

        /* renamed from: e */
        public final TextView f20391e;

        /* renamed from: f */
        public final TextView f20392f;

        /* renamed from: g */
        public final View f20393g;

        /* renamed from: h */
        public final RoundProgressBar f20394h;

        /* renamed from: i */
        public final ImageView f20395i;

        /* renamed from: j */
        public final CheckBox f20396j;

        /* renamed from: k */
        public final View f20397k;

        public BookViewHolder(View itemView) {
            super(itemView);
            this.f20387a = (CircleImageView) itemView.findViewById(C25727R.id.book_cover);
            this.f20388b = (TextView) itemView.findViewById(C25727R.id.book_name);
            this.f20389c = (TextView) itemView.findViewById(C25727R.id.tv_author);
            this.f20390d = itemView.findViewById(C25727R.id.split_line);
            this.f20391e = (TextView) itemView.findViewById(C25727R.id.book_read_progress);
            this.f20392f = (TextView) itemView.findViewById(C25727R.id.load_size);
            this.f20393g = itemView.findViewById(C25727R.id.load_state);
            this.f20394h = (RoundProgressBar) itemView.findViewById(C25727R.id.book_progressbar);
            this.f20395i = (ImageView) itemView.findViewById(C25727R.id.iv_sort);
            this.f20396j = (CheckBox) itemView.findViewById(C25727R.id.cbSelect);
            this.f20397k = itemView.findViewById(C25727R.id.bookViewLayout);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SubjectViewHolder extends RecyclerView.ViewHolder {
        public SubjectViewHolder(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfAdapter$a */
    public class ViewOnTouchListenerC6584a implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ BookViewHolder f20400a;

        public ViewOnTouchListenerC6584a(final BookViewHolder val$holder) {
            this.f20400a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (NewBookShelfAdapter.this.f20386d == null) {
                return false;
            }
            NewBookShelfAdapter.this.f20386d.mo23955d(this.f20400a);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfAdapter$b */
    public class ViewOnClickListenerC6585b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Book f20402a;

        /* renamed from: b */
        public final /* synthetic */ BookViewHolder f20403b;

        public ViewOnClickListenerC6585b(final Book val$book, final BookViewHolder val$holder) {
            this.f20402a = val$book;
            this.f20403b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NewBookShelfAdapter.this.f20386d != null) {
                NewBookShelfAdapter.this.f20386d.mo23956e(this.f20402a);
                this.f20403b.f20396j.setChecked(NewBookShelfAdapter.this.f20386d.mo23952a(this.f20402a));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.NewBookShelfAdapter$c */
    public interface InterfaceC6586c {
        /* renamed from: a */
        boolean mo23952a(Book book);

        /* renamed from: b */
        Book mo23953b(Book book);

        /* renamed from: c */
        float mo23954c(Book book);

        /* renamed from: d */
        void mo23955d(BookViewHolder holder);

        /* renamed from: e */
        void mo23956e(Book book);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f20385c.size();
    }

    /* renamed from: o */
    public void m23947o(@NonNull BookViewHolder holder, int position) {
        Book book = this.f20385c.get(position);
        holder.f20388b.setText(book.author);
        int i11 = book.book_source;
        if (i11 == 13) {
            holder.f20391e.setText("下载章节");
            holder.f20388b.setText(book.title);
        } else if (i11 == 12) {
            holder.f20391e.setText(book.author);
            holder.f20388b.setText(book.title);
        } else {
            holder.f20388b.setText(book.getTitleWithoutExt());
            m23951s(holder.f20391e, book);
        }
        String author = book.getAuthor();
        holder.f20389c.setText(author);
        if (C33960f.m137127c(author)) {
            holder.f20389c.setVisibility(8);
            holder.f20390d.setVisibility(8);
        } else {
            holder.f20389c.setVisibility(0);
            holder.f20390d.setVisibility(0);
        }
        m23949q(book, holder);
        holder.f20395i.setOnTouchListener(new ViewOnTouchListenerC6584a(holder));
        InterfaceC6586c interfaceC6586c = this.f20386d;
        if (interfaceC6586c != null) {
            holder.f20396j.setChecked(interfaceC6586c.mo23952a(book));
        }
        holder.f20397k.setOnClickListener(new ViewOnClickListenerC6585b(book, holder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new BookViewHolder(this.f20383a.inflate(C25727R.layout.item_new_book, (ViewGroup) null));
    }

    /* renamed from: q */
    public final void m23949q(Book book, BookViewHolder holder) {
        File fileM134744y;
        Context context = holder.itemView.getContext();
        String cover = book.getCover();
        if (C33960f.m137127c(cover) && (fileM134744y = C33161u.m134744y(context, book)) != null && fileM134744y.exists()) {
            cover = Uri.fromFile(fileM134744y).toString();
        }
        C26119y.m106942q(context, cover, holder.f20387a, C25727R.drawable.ic_book_cover_40dp);
    }

    /* renamed from: r */
    public void m23950r(InterfaceC6586c bookShelfBookListener) {
        this.f20386d = bookShelfBookListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m23951s(TextView book_read_progress, Book book) {
        InterfaceC6586c interfaceC6586c;
        String string;
        if (book.ssid.equals(BookShelfFragment.f20179q) || (interfaceC6586c = this.f20386d) == null) {
            return;
        }
        float fMo23954c = interfaceC6586c.mo23954c(book);
        float f11 = 100.0f;
        if (fMo23954c < 0.0f && this.f20386d.mo23953b(book) != null) {
            int i11 = book.startPage;
            int i12 = book.pageNum;
            if (i12 > 0) {
                fMo23954c = (i11 / i12) * 100.0f;
            }
        }
        if (fMo23954c <= 100.0f) {
            if (fMo23954c > 0.0f) {
                f11 = 1.0f;
                if (fMo23954c >= 1.0f) {
                    f11 = fMo23954c < 0.0f ? 0.0f : fMo23954c;
                }
            }
        }
        if (f11 == 0.0f) {
            string = book_read_progress.getContext().getString(C25727R.string.not_read);
        } else {
            string = "已读" + ((int) f11) + C34306j.f129810a;
        }
        book_read_progress.setText(string);
    }

    public NewBookShelfAdapter(Context context, List<Book> mBookList) {
        this.f20384b = context;
        this.f20383a = LayoutInflater.from(context);
        this.f20385c = mBookList;
        if (mBookList == null) {
            new ArrayList();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m23947o((BookViewHolder) holder, position);
    }
}
