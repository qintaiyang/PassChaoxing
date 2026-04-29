package com.chaoxing.reader.epub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.BookmarkAdapter;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23893r;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookmarkView extends FrameLayout {

    /* renamed from: a */
    public SwipeRecyclerView f87568a;

    /* renamed from: b */
    public BookmarkAdapter f87569b;

    /* renamed from: c */
    public TextView f87570c;

    /* renamed from: d */
    public final List<BookMarks> f87571d;

    /* renamed from: e */
    public InterfaceC23543f f87572e;

    /* renamed from: f */
    public final InterfaceC37626h f87573f;

    /* renamed from: g */
    public final InterfaceC37623e f87574g;

    /* renamed from: h */
    public final InterfaceC23686u1 f87575h;

    /* renamed from: i */
    public final BookmarkAdapter.InterfaceC23536a f87576i;

    /* renamed from: j */
    public final InterfaceC23641h f87577j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkView$a */
    public class C23538a implements InterfaceC37626h {
        public C23538a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            BookmarkView.this.m94890f(swipeRightMenu);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkView$b */
    public class C23539b implements InterfaceC37623e {
        public C23539b() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (BookmarkView.this.f87572e == null) {
                return;
            }
            menuBridge.m154649a();
            if (BookmarkView.this.f87572e.mo94902f(BookmarkView.this.f87569b.m94879o(position)) > 0) {
                BookmarkView.this.f87571d.remove(position);
                BookmarkView.this.f87569b.notifyDataSetChanged();
                BookmarkView.this.m94892h();
                C6518a.m23606k(BookmarkView.this.getContext(), BookmarkView.this.getContext().getString(C23502R.string.lib_reader_delete_success)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkView$c */
    public class C23540c implements InterfaceC23686u1 {
        public C23540c() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23686u1
        /* renamed from: a */
        public void mo94894a(C23612a2 newSettings) {
            if (BookmarkView.this.f87568a.isComputingLayout()) {
                BookmarkView.this.post(new Runnable() { // from class: com.chaoxing.reader.epub.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        BookmarkView.this.f87569b.notifyDataSetChanged();
                    }
                });
            } else {
                BookmarkView.this.f87569b.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkView$d */
    public class C23541d implements BookmarkAdapter.InterfaceC23536a {
        public C23541d() {
        }

        @Override // com.chaoxing.reader.epub.BookmarkAdapter.InterfaceC23536a
        /* renamed from: a */
        public C23669p mo94881a() {
            return BookmarkView.this.f87572e.mo94898a();
        }

        @Override // com.chaoxing.reader.epub.BookmarkAdapter.InterfaceC23536a
        /* renamed from: b */
        public Catalog mo94882b(BookMarks marks) {
            C23669p c23669pMo94898a;
            Bookmark bookmarkM95566c;
            Bookmark bookmark = new Bookmark();
            bookmark.fileId = marks.getFileId();
            bookmark.contentId = marks.getContentId();
            bookmark.offset = marks.getOffset();
            if (BookmarkView.this.f87572e.mo94900d(bookmark) <= 0 || (bookmarkM95566c = (c23669pMo94898a = BookmarkView.this.f87572e.mo94898a()).m95566c(bookmark)) == null) {
                return null;
            }
            return c23669pMo94898a.m95570g(bookmarkM95566c);
        }

        @Override // com.chaoxing.reader.epub.BookmarkAdapter.InterfaceC23536a
        /* renamed from: d */
        public void mo94883d(BookMarks marks) {
            Bookmark bookmark = new Bookmark();
            bookmark.fileId = marks.getFileId();
            bookmark.contentId = marks.getContentId();
            bookmark.offset = marks.getOffset();
            BookmarkView.this.f87572e.mo94899b(bookmark);
        }

        @Override // com.chaoxing.reader.epub.BookmarkAdapter.InterfaceC23536a
        /* renamed from: e */
        public int mo94884e(BookMarks marks) {
            Bookmark bookmark = new Bookmark();
            bookmark.fileId = marks.getFileId();
            bookmark.contentId = marks.getContentId();
            bookmark.offset = marks.getOffset();
            int iMo94900d = BookmarkView.this.f87572e.mo94900d(bookmark);
            if (iMo94900d <= 0) {
                BookmarkView.this.f87572e.mo94901e(bookmark);
            }
            return iMo94900d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkView$e */
    public class C23542e implements InterfaceC23641h {
        public C23542e() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23641h
        /* renamed from: a */
        public void mo94896a(Bookmark bookmark) {
            if (BookmarkView.this.f87568a.isComputingLayout()) {
                BookmarkView.this.post(new Runnable() { // from class: com.chaoxing.reader.epub.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        BookmarkView.this.f87569b.notifyDataSetChanged();
                    }
                });
            } else {
                BookmarkView.this.f87569b.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23641h
        /* renamed from: b */
        public void mo94897b(Bookmark bookmark) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BookmarkView$f */
    public interface InterfaceC23543f {
        /* renamed from: a */
        C23669p mo94898a();

        /* renamed from: b */
        void mo94899b(Bookmark mark);

        /* renamed from: d */
        int mo94900d(Bookmark bookmark);

        /* renamed from: e */
        void mo94901e(Bookmark bookmark);

        /* renamed from: f */
        int mo94902f(BookMarks bookMarks);
    }

    public BookmarkView(@NonNull Context context) {
        this(context, null);
    }

    public BookmarkView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public void m94890f(C37624f menu) {
        C37627i c37627i = new C37627i(getContext());
        c37627i.m154664m(getContext().getResources().getColor(C23502R.color.lib_reader_delete_color));
        c37627i.m154677z(C23881f.m97044c(getContext(), 70));
        c37627i.m154666o(-1);
        c37627i.m154674w(18);
        c37627i.m154666o(-1);
        c37627i.m154672u(-1);
        c37627i.m154670s(getContext().getString(C23502R.string.lib_reader_delete));
        menu.m154641a(c37627i);
    }

    public InterfaceC23641h getCalcPageNumberCallback() {
        return this.f87577j;
    }

    public List<BookMarks> getMarkList() {
        return this.f87571d;
    }

    public InterfaceC23686u1 getOnSettingsChangedListener() {
        return this.f87575h;
    }

    /* renamed from: h */
    public final void m94892h() {
        if (C23893r.m97227e(this.f87571d)) {
            this.f87568a.setVisibility(8);
            this.f87570c.setVisibility(0);
        } else {
            this.f87568a.setVisibility(0);
            this.f87570c.setVisibility(8);
        }
    }

    public void setBookmarkViewCallback(InterfaceC23543f bookmarkViewCallback) {
        this.f87572e = bookmarkViewCallback;
    }

    public void setMarkList(List<BookMarks> list) {
        this.f87571d.clear();
        if (!C23893r.m97227e(list)) {
            this.f87571d.addAll(list);
        }
        this.f87569b.notifyDataSetChanged();
        m94892h();
    }

    public BookmarkView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f87571d = new ArrayList();
        this.f87573f = new C23538a();
        this.f87574g = new C23539b();
        this.f87575h = new C23540c();
        this.f87576i = new C23541d();
        this.f87577j = new C23542e();
        m94891g();
    }

    /* renamed from: g */
    public void m94891g() {
        LayoutInflater.from(getContext()).inflate(C23502R.layout.lib_reader_bookmark_view, this);
        this.f87568a = (SwipeRecyclerView) findViewById(C23502R.id.rv_bookmark);
        this.f87570c = (TextView) findViewById(C23502R.id.tv_message);
        this.f87568a.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f87568a.setSwipeMenuCreator(this.f87573f);
        this.f87568a.setOnItemMenuClickListener(this.f87574g);
        this.f87568a.setHasFixedSize(true);
        BookmarkAdapter bookmarkAdapter = new BookmarkAdapter(this.f87571d);
        this.f87569b = bookmarkAdapter;
        this.f87568a.setAdapter(bookmarkAdapter);
        this.f87569b.m94880p(this.f87576i);
        m94892h();
    }
}
