package com.chaoxing.reader.epub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.DashAdapter;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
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
public class DashView extends LinearLayout {

    /* renamed from: a */
    public DashAdapter f87650a;

    /* renamed from: b */
    public SwipeRecyclerView f87651b;

    /* renamed from: c */
    public TextView f87652c;

    /* renamed from: d */
    public final List<PageMark> f87653d;

    /* renamed from: e */
    public InterfaceC23563e f87654e;

    /* renamed from: f */
    public final InterfaceC37623e f87655f;

    /* renamed from: g */
    public final InterfaceC37626h f87656g;

    /* renamed from: h */
    public final InterfaceC23686u1 f87657h;

    /* renamed from: i */
    public final DashAdapter.InterfaceC23558d f87658i;

    /* renamed from: j */
    public final InterfaceC23641h f87659j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashView$a */
    public class C23559a implements InterfaceC37623e {
        public C23559a() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (DashView.this.f87654e == null) {
                return;
            }
            PageMark pageMarkM94980q = DashView.this.f87650a.m94980q(position);
            menuBridge.m154649a();
            if (DashView.this.f87654e.mo95013f(pageMarkM94980q) > 0) {
                DashView.this.f87653d.remove(position);
                DashView.this.f87650a.notifyDataSetChanged();
                DashView.this.m95005h();
                C6518a.m23606k(DashView.this.getContext(), DashView.this.getContext().getString(C23502R.string.lib_reader_delete_success)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashView$b */
    public class C23560b implements InterfaceC23686u1 {
        public C23560b() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23686u1
        /* renamed from: a */
        public void mo94894a(C23612a2 newSettings) {
            if (DashView.this.f87651b.isComputingLayout()) {
                DashView.this.post(new Runnable() { // from class: com.chaoxing.reader.epub.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        DashView.this.f87650a.notifyDataSetChanged();
                    }
                });
            } else {
                DashView.this.f87650a.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashView$c */
    public class C23561c implements DashAdapter.InterfaceC23558d {
        public C23561c() {
        }

        @Override // com.chaoxing.reader.epub.DashAdapter.InterfaceC23558d
        /* renamed from: a */
        public C23669p mo94993a() {
            return DashView.this.f87654e.mo95008a();
        }

        @Override // com.chaoxing.reader.epub.DashAdapter.InterfaceC23558d
        /* renamed from: b */
        public Catalog mo94994b(BookMarks marks) {
            C23669p c23669pMo95008a;
            Bookmark bookmarkM95566c;
            Bookmark bookmark = new Bookmark();
            bookmark.fileId = marks.getFileId();
            bookmark.contentId = marks.getContentId();
            bookmark.offset = marks.getOffset();
            if (DashView.this.f87654e.mo95011d(bookmark) <= 0 || (bookmarkM95566c = (c23669pMo95008a = DashView.this.f87654e.mo95008a()).m95566c(bookmark)) == null) {
                return null;
            }
            return c23669pMo95008a.m95570g(bookmarkM95566c);
        }

        @Override // com.chaoxing.reader.epub.DashAdapter.InterfaceC23558d
        /* renamed from: c */
        public void mo94995c(PageMark mark) {
            DashView.this.f87654e.mo95010c(mark);
        }

        @Override // com.chaoxing.reader.epub.DashAdapter.InterfaceC23558d
        /* renamed from: d */
        public void mo94996d(BookMarks marks) {
            Bookmark bookmark = new Bookmark();
            bookmark.fileId = marks.getFileId();
            bookmark.contentId = marks.getContentId();
            bookmark.offset = marks.getOffset();
            DashView.this.f87654e.mo95009b(bookmark);
        }

        @Override // com.chaoxing.reader.epub.DashAdapter.InterfaceC23558d
        /* renamed from: e */
        public int mo94997e(BookMarks marks) {
            Bookmark bookmark = new Bookmark();
            bookmark.fileId = marks.getFileId();
            bookmark.contentId = marks.getContentId();
            bookmark.offset = marks.getOffset();
            int iMo95011d = DashView.this.f87654e.mo95011d(bookmark);
            if (iMo95011d <= 0) {
                DashView.this.f87654e.mo95012e(bookmark);
            }
            return iMo95011d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashView$d */
    public class C23562d implements InterfaceC23641h {
        public C23562d() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23641h
        /* renamed from: a */
        public void mo94896a(Bookmark bookmark) {
            if (DashView.this.f87651b.isComputingLayout()) {
                DashView.this.post(new Runnable() { // from class: com.chaoxing.reader.epub.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        DashView.this.f87650a.notifyDataSetChanged();
                    }
                });
            } else {
                DashView.this.f87650a.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23641h
        /* renamed from: b */
        public void mo94897b(Bookmark bookmark) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.DashView$e */
    public interface InterfaceC23563e {
        /* renamed from: a */
        C23669p mo95008a();

        /* renamed from: b */
        void mo95009b(Bookmark mark);

        /* renamed from: c */
        void mo95010c(PageMark pageMark);

        /* renamed from: d */
        int mo95011d(Bookmark bookmark);

        /* renamed from: e */
        void mo95012e(Bookmark bookmark);

        /* renamed from: f */
        int mo95013f(PageMark pageMark);
    }

    public DashView(@NonNull Context context) {
        this(context, null);
    }

    public DashView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public void m95003f(C37624f menu) {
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
        return this.f87659j;
    }

    public InterfaceC23686u1 getOnSettingsChangedListener() {
        return this.f87657h;
    }

    /* renamed from: h */
    public void m95005h() {
        if (C23893r.m97227e(this.f87653d)) {
            this.f87651b.setVisibility(8);
            this.f87652c.setVisibility(0);
        } else {
            this.f87651b.setVisibility(0);
            this.f87652c.setVisibility(8);
        }
    }

    public void setOnDashViewCallBack(InterfaceC23563e dashViewCallBack) {
        this.f87654e = dashViewCallBack;
    }

    public void setPageMarkList(List<PageMark> list) {
        this.f87653d.clear();
        if (!C23893r.m97227e(list)) {
            for (PageMark pageMark : list) {
                if (pageMark.getPuid().equalsIgnoreCase(CReader.get().getUserPuid())) {
                    this.f87653d.add(pageMark);
                }
            }
        }
        this.f87650a.notifyDataSetChanged();
        m95005h();
    }

    public DashView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f87653d = new ArrayList();
        this.f87655f = new C23559a();
        this.f87656g = new InterfaceC37626h() { // from class: com.chaoxing.reader.epub.l
            @Override // m30.InterfaceC37626h
            /* renamed from: a */
            public final void mo23860a(C37624f c37624f, C37624f c37624f2, int i11) {
                this.f88055a.m95003f(c37624f2);
            }
        };
        this.f87657h = new C23560b();
        this.f87658i = new C23561c();
        this.f87659j = new C23562d();
        m95004g();
    }

    /* renamed from: g */
    public void m95004g() {
        View.inflate(getContext(), C23502R.layout.lib_reader_epub_dash_list, this);
        this.f87651b = (SwipeRecyclerView) findViewById(C23502R.id.recyclerView);
        this.f87652c = (TextView) findViewById(C23502R.id.tv_message);
        this.f87650a = new DashAdapter(this.f87653d);
        this.f87651b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f87651b.setOnItemMenuClickListener(this.f87655f);
        this.f87651b.setSwipeMenuCreator(this.f87656g);
        this.f87651b.setAdapter(this.f87650a);
        this.f87650a.m94981r(this.f87658i);
        m95005h();
    }
}
