package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.PageInfo;
import com.chaoxing.reader.epub.nativeapi.PageTextInfo;
import com.chaoxing.reader.epub.nativeapi.ParagrahFlagInfo;
import com.chaoxing.reader.epub.nativeapi.TextLineInfo;
import com.chaoxing.reader.epub.nativeapi.WordInfo;
import com.chaoxing.reader.epub.widget.BookPageView;
import com.chaoxing.reader.util.C23893r;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p824oq.C38279j;
import p863pq.C39126b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.reader.epub.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23618b {

    /* renamed from: u */
    public static final String f87943u = "b";

    /* renamed from: v */
    public static final int f87944v = 12;

    /* renamed from: w */
    public static final int f87945w = 13;

    /* renamed from: x */
    public static final int f87946x = 20;

    /* renamed from: y */
    public static final int f87947y = 10;

    /* renamed from: a */
    public InterfaceC23711x1 f87948a;

    /* renamed from: b */
    public List<C23717z1<EpubPage>> f87949b;

    /* renamed from: c */
    public List<BookMarks> f87950c;

    /* renamed from: d */
    public List<PageMark> f87951d;

    /* renamed from: e */
    public List<PageMark> f87952e;

    /* renamed from: f */
    public final List<PageMark> f87953f;

    /* renamed from: g */
    public int f87954g;

    /* renamed from: h */
    public BookPageView f87955h;

    /* renamed from: i */
    public C23717z1<EpubPage> f87956i;

    /* renamed from: j */
    public C23717z1<EpubPage> f87957j;

    /* renamed from: k */
    public EpubViewModel f87958k;

    /* renamed from: l */
    public Context f87959l;

    /* renamed from: m */
    public Rect f87960m;

    /* renamed from: n */
    public float f87961n;

    /* renamed from: o */
    public C38279j f87962o;

    /* renamed from: p */
    public Bitmap f87963p;

    /* renamed from: q */
    public boolean f87964q;

    /* renamed from: r */
    public View f87965r;

    /* renamed from: s */
    public int f87966s;

    /* renamed from: t */
    public c f87967t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.b$b */
    public static class b {

        /* renamed from: a */
        public EpubViewModel f87968a;

        /* renamed from: b */
        public Context f87969b;

        /* renamed from: c */
        public int f87970c;

        /* renamed from: d */
        public InterfaceC23711x1 f87971d;

        /* renamed from: e */
        public BookPageView f87972e;

        /* renamed from: f */
        public List<C23717z1<EpubPage>> f87973f;

        /* renamed from: g */
        public List<PageMark> f87974g;

        /* renamed from: h */
        public List<PageMark> f87975h;

        /* renamed from: i */
        public List<BookMarks> f87976i;

        /* renamed from: j */
        public C23618b m95458j() {
            return new C23618b(this);
        }

        /* renamed from: k */
        public b m95459k(List<BookMarks> bookMarkList) {
            this.f87976i = bookMarkList;
            return this;
        }

        /* renamed from: l */
        public b m95460l(Context context) {
            this.f87969b = context;
            return this;
        }

        /* renamed from: m */
        public b m95461m(int position) {
            this.f87970c = position;
            return this;
        }

        /* renamed from: n */
        public b m95462n(List<PageMark> fileIdMarkList) {
            this.f87975h = fileIdMarkList;
            return this;
        }

        /* renamed from: o */
        public b m95463o(List<C23717z1<EpubPage>> list) {
            this.f87973f = list;
            return this;
        }

        /* renamed from: p */
        public b m95464p(InterfaceC23711x1 pageListener) {
            this.f87971d = pageListener;
            return this;
        }

        /* renamed from: q */
        public b m95465q(List<PageMark> pageMarkList) {
            this.f87974g = pageMarkList;
            return this;
        }

        /* renamed from: r */
        public b m95466r(BookPageView pageView) {
            this.f87972e = pageView;
            return this;
        }

        /* renamed from: s */
        public b m95467s(EpubViewModel viewModel) {
            this.f87968a = viewModel;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.b$c */
    public interface c {
        /* renamed from: J3 */
        void mo95099J3(int position);
    }

    public C23618b(b builder) {
        this.f87953f = new ArrayList();
        if (builder != null) {
            this.f87948a = builder.f87971d;
            this.f87955h = builder.f87972e;
            this.f87958k = builder.f87968a;
            this.f87954g = builder.f87970c;
            this.f87959l = builder.f87969b;
            this.f87949b = builder.f87973f;
            this.f87951d = builder.f87974g;
            this.f87952e = builder.f87975h;
            this.f87950c = builder.f87976i;
            C23612a2 c23612a2M95578o = this.f87958k.m95276u().m95578o();
            if (c23612a2M95578o != null) {
                this.f87960m = c23612a2M95578o.m95351d();
                this.f87966s = c23612a2M95578o.m95357k();
            }
            C23717z1<EpubPage> c23717z1M95438p = m95438p(this.f87954g);
            this.f87957j = c23717z1M95438p;
            if (c23717z1M95438p != null) {
                this.f87955h.setEpubPage(c23717z1M95438p.m95812b());
            }
            this.f87961n = this.f87959l.getResources().getDisplayMetrics().density;
            this.f87955h.setMarkList(this.f87951d);
            this.f87962o = new C38279j();
            this.f87963p = NBSBitmapFactoryInstrumentation.decodeResource(this.f87959l.getResources(), C23502R.drawable.lib_reader_epub_page_bookmark_added);
            this.f87955h.setPageListener(this.f87948a);
            m95416O();
        }
    }

    /* renamed from: C */
    public void m95404C() {
        if (C23893r.m97227e(this.f87949b)) {
            return;
        }
        for (int i11 = 0; i11 < this.f87949b.size(); i11++) {
            EpubPage epubPageM95812b = m95438p(i11).m95812b();
            if (!C23893r.m97228f(epubPageM95812b)) {
                Bitmap bitmapM95181a = epubPageM95812b.m95181a();
                epubPageM95812b.m95189i(null);
                if (bitmapM95181a != null && !bitmapM95181a.isRecycled()) {
                    bitmapM95181a.recycle();
                }
            }
        }
        m95409H();
    }

    /* renamed from: D */
    public void m95405D() {
        C23717z1<EpubPage> c23717z1 = this.f87956i;
        if (c23717z1 != null) {
            this.f87957j = c23717z1;
            if (this.f87964q) {
                this.f87954g--;
            } else {
                this.f87954g++;
            }
            this.f87955h.setEpubPage(c23717z1.m95812b());
            this.f87967t.mo95099J3(this.f87954g);
        }
    }

    /* renamed from: G */
    public void m95408G() {
        C23717z1<EpubPage> c23717z1M95438p = m95438p(this.f87954g);
        this.f87957j = c23717z1M95438p;
        if (c23717z1M95438p != null) {
            EpubPage epubPageM95812b = c23717z1M95438p.m95812b();
            this.f87955h.setEpubPage(this.f87957j.m95812b());
            this.f87948a.mo95169m(this.f87957j.m95812b());
            if (epubPageM95812b == null || epubPageM95812b.m95181a() == null) {
                return;
            }
            this.f87955h.m95686n(epubPageM95812b.m95181a(), m95433k(this.f87957j.m95812b()));
        }
    }

    /* renamed from: H */
    public final void m95409H() {
        C23717z1<EpubPage> c23717z1M95438p = m95438p(this.f87954g);
        this.f87957j = c23717z1M95438p;
        if (c23717z1M95438p != null) {
            EpubPage epubPageM95812b = c23717z1M95438p.m95812b();
            this.f87955h.setEpubPage(this.f87957j.m95812b());
            this.f87948a.mo95169m(this.f87957j.m95812b());
            if (epubPageM95812b != null) {
                this.f87955h.m95686n(epubPageM95812b.m95181a(), m95433k(this.f87957j.m95812b()));
            }
        }
        m95406E();
    }

    /* renamed from: I */
    public final void m95410I(C23717z1<EpubPage> page) {
        InterfaceC23711x1 interfaceC23711x1 = this.f87948a;
        if (interfaceC23711x1 == null || page == null) {
            return;
        }
        interfaceC23711x1.mo95165i(page.m95812b());
    }

    /* renamed from: J */
    public void m95411J(int position) {
        this.f87954g = position;
        C23717z1<EpubPage> c23717z1M95438p = m95438p(position);
        this.f87957j = c23717z1M95438p;
        if (c23717z1M95438p != null) {
            this.f87955h.setEpubPage(c23717z1M95438p.m95812b());
            this.f87948a.mo95169m(this.f87957j.m95812b());
            this.f87967t.mo95099J3(this.f87954g);
            if (this.f87957j.m95812b() != null) {
                EpubPage epubPageM95812b = this.f87957j.m95812b();
                if (epubPageM95812b != null) {
                    this.f87955h.m95686n(epubPageM95812b.m95181a(), m95433k(this.f87957j.m95812b()));
                }
                this.f87958k.m95266o0(1);
            }
        }
    }

    @Deprecated
    /* renamed from: K */
    public void m95412K(int position) {
        if (position > 0) {
            this.f87954g = position - 1;
            this.f87955h.m95683k();
        }
    }

    /* renamed from: L */
    public void m95413L(List<BookMarks> bookMarkList) {
        this.f87950c = bookMarkList;
    }

    /* renamed from: N */
    public void m95415N(View view) {
        this.f87965r = view;
    }

    /* renamed from: O */
    public final void m95416O() {
        Bookmark[] bookmarkArrM95443u;
        ParagrahFlagInfo[] paragrahFlagInfoArrNativeGetParagrahByBookmark;
        try {
            this.f87953f.clear();
            if (this.f87955h.getEpubPage() != null && (bookmarkArrM95443u = m95443u(this.f87955h.getEpubPage().m95183c())) != null && bookmarkArrM95443u.length > 0 && (paragrahFlagInfoArrNativeGetParagrahByBookmark = EpubDocument.get().nativeGetParagrahByBookmark(bookmarkArrM95443u[0], bookmarkArrM95443u[1])) != null && paragrahFlagInfoArrNativeGetParagrahByBookmark.length > 0) {
                for (ParagrahFlagInfo paragrahFlagInfo : paragrahFlagInfoArrNativeGetParagrahByBookmark) {
                    Bookmark paragrahStart = paragrahFlagInfo.getParagrahStart();
                    Bookmark paragrahEnd = paragrahFlagInfo.getParagrahEnd();
                    WordInfo wordInfoM95444v = m95444v(paragrahEnd.fileId, paragrahEnd.offset, paragrahEnd.contentId, this.f87955h.getEpubPage());
                    if (wordInfoM95444v != null) {
                        Log.i(f87943u, "paragrahEndWordInfo= " + wordInfoM95444v.toWord());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    int i11 = 0;
                    int i12 = 0;
                    for (int i13 = 0; i13 < this.f87952e.size(); i13++) {
                        PageMark pageMark = this.f87952e.get(i13);
                        if (m95402A(pageMark, paragrahStart, paragrahEnd) && !TextUtils.isEmpty(pageMark.getNoteCid())) {
                            i11++;
                            sb2.append(pageMark.getNoteCid());
                            if (i13 != this.f87952e.size() - 1) {
                                sb2.append(",");
                            }
                            if (pageMark.getPuid().equalsIgnoreCase(CReader.get().getUserPuid())) {
                                i12 = 1;
                            }
                        }
                    }
                    if (wordInfoM95444v != null && i11 > 0) {
                        PageMark pageMark2 = new PageMark();
                        pageMark2.setCount(i11);
                        pageMark2.setNoteCids(sb2.toString());
                        pageMark2.setContainSelf(i12);
                        pageMark2.setFileId(paragrahEnd.fileId);
                        pageMark2.setOffset(paragrahEnd.offset);
                        pageMark2.setContentId(paragrahEnd.contentId);
                        this.f87953f.add(pageMark2);
                    }
                }
            }
            this.f87955h.setOpenedShareNoteList(this.f87953f);
        } catch (Exception e11) {
            Log.e(f87943u, Log.getStackTraceString(e11));
        }
    }

    /* renamed from: P */
    public void m95417P(c onPageChangeListener) {
        this.f87967t = onPageChangeListener;
    }

    /* renamed from: Q */
    public void m95418Q(List<PageMark> pageMarkList) {
        this.f87951d.clear();
        if (!C23893r.m97227e(pageMarkList)) {
            this.f87951d.addAll(pageMarkList);
        }
        this.f87955h.setMarkList(this.f87951d);
    }

    /* renamed from: R */
    public void m95419R() {
        if (this.f87957j == null || this.f87955h.m95694w()) {
            return;
        }
        this.f87965r.setVisibility(8);
        C23717z1<EpubPage> c23717z1M95438p = m95438p(this.f87954g);
        this.f87957j = c23717z1M95438p;
        if (c23717z1M95438p != null) {
            this.f87955h.setEpubPage(c23717z1M95438p.m95812b());
            EpubPage epubPageM95812b = this.f87957j.m95812b();
            if (this.f87957j.m95817h()) {
                this.f87965r.setVisibility(0);
            } else if (this.f87957j.m95815f()) {
                this.f87965r.setVisibility(8);
            } else if (epubPageM95812b != null) {
                this.f87955h.m95686n(epubPageM95812b.m95181a(), m95433k(this.f87957j.m95812b()));
            }
        }
    }

    /* renamed from: S */
    public final void m95420S(int position, C23717z1<EpubPage> newItem) {
        if (C23893r.m97227e(this.f87949b) || position < 0 || position >= this.f87949b.size()) {
            return;
        }
        this.f87949b.set(position, newItem);
    }

    /* renamed from: T */
    public void m95421T(List<C23717z1<EpubPage>> mPageList, int position, C23717z1<EpubPage> epubPageResource) {
        this.f87949b = mPageList;
        m95420S(position, epubPageResource);
        if (this.f87954g == position) {
            this.f87955h.setEpubPage(epubPageResource.m95812b());
            m95419R();
            m95410I(epubPageResource);
        }
    }

    /* renamed from: U */
    public void m95422U(List<C23717z1<EpubPage>> mPageList, int position) {
        this.f87954g = position;
        this.f87949b = mPageList;
    }

    /* renamed from: a */
    public final Paint m95423a() {
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        return paint;
    }

    /* renamed from: c */
    public final void m95425c(Bitmap bitmap) {
        new Canvas(bitmap).drawColor(this.f87958k.m95276u().m95578o().m95350b());
    }

    /* renamed from: d */
    public void m95426d(boolean showBookMarkIcon) {
        EpubPage epubPageM95812b;
        C23717z1<EpubPage> c23717z1 = this.f87957j;
        if (c23717z1 == null || (epubPageM95812b = c23717z1.m95812b()) == null) {
            return;
        }
        this.f87955h.m95686n(epubPageM95812b.m95181a(), showBookMarkIcon);
    }

    /* renamed from: e */
    public final void m95427e(Bitmap bitmap, Bitmap contentBitmap) {
        Canvas canvas = new Canvas(bitmap);
        Paint paintM95423a = m95423a();
        if (contentBitmap == null || contentBitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(contentBitmap, 0.0f, 0.0f, paintM95423a);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: f */
    public final void m95428f(Bitmap bitmap) {
        String str;
        if (bitmap != null) {
            Canvas canvas = new Canvas(bitmap);
            Paint paintM95423a = m95423a();
            if (this.f87958k.m95276u().m95578o().m95359m() == 3) {
                paintM95423a.setColor(this.f87959l.getResources().getColor(C23502R.color.lib_reader_paging_night));
            } else {
                paintM95423a.setColor(this.f87959l.getResources().getColor(C23502R.color.lib_reader_paging));
            }
            paintM95423a.setTextSize(this.f87961n * 13.0f);
            InterfaceC23711x1 interfaceC23711x1 = this.f87948a;
            if (interfaceC23711x1 == null) {
                str = "";
            } else if (!interfaceC23711x1.mo95166j() || C23893r.m97227e(this.f87949b)) {
                str = this.f87948a.mo95159c() >= 100.0f ? "100%" : String.format("分页中%.0f%s", Float.valueOf(this.f87948a.mo95159c()), C34306j.f129810a);
            } else if (this.f87954g + 1 > this.f87949b.size()) {
                str = this.f87949b.size() + "/" + this.f87949b.size();
            } else {
                str = (this.f87954g + 1) + "/" + this.f87949b.size();
            }
            float fMeasureText = paintM95423a.measureText(str);
            Rect rect = this.f87960m;
            int i11 = rect.right;
            canvas.drawText(str, (((i11 - r3) - fMeasureText) / 2.0f) + rect.left, this.f87966s - (this.f87961n * 20.0f), paintM95423a);
        }
    }

    /* renamed from: g */
    public final void m95429g(Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        if (this.f87962o != null) {
            if (!C23893r.m97227e(this.f87951d)) {
                Iterator<PageMark> it = this.f87951d.iterator();
                while (it.hasNext()) {
                    this.f87962o.mo158003a(this.f87955h, canvas, it.next());
                }
            }
            if (C23893r.m97227e(this.f87953f) || !CReader.get().isShowNote()) {
                return;
            }
            Iterator<PageMark> it2 = this.f87953f.iterator();
            while (it2.hasNext()) {
                this.f87962o.mo158003a(this.f87955h, canvas, it2.next());
            }
        }
    }

    /* renamed from: i */
    public final void m95431i(Bitmap bitmap, boolean showBookMarkIcon) {
        Canvas canvas = new Canvas(bitmap);
        if (showBookMarkIcon) {
            canvas.drawBitmap(this.f87963p, ((this.f87960m.right - (this.f87961n * 10.0f)) - (this.f87963p.getWidth() / 2.0f)) + 0.5f, 0.0f, m95423a());
        }
    }

    /* renamed from: j */
    public final void m95432j(Bitmap bitmap) {
        if (bitmap != null) {
            Canvas canvas = new Canvas(bitmap);
            Paint paintM95423a = m95423a();
            if (this.f87958k.m95276u().m95578o().m95359m() == 3) {
                paintM95423a.setColor(this.f87959l.getResources().getColor(C23502R.color.lib_reader_chapter_night));
            } else {
                paintM95423a.setColor(this.f87959l.getResources().getColor(C23502R.color.lib_reader_chapter));
            }
            paintM95423a.setTextSize(this.f87961n * 12.0f);
            if (TextUtils.isEmpty(m95434l())) {
                return;
            }
            String strM95434l = m95434l();
            Rect rect = this.f87960m;
            canvas.drawText(strM95434l, rect.left, rect.top - (this.f87961n * 20.0f), paintM95423a);
        }
    }

    /* renamed from: l */
    public final String m95434l() {
        C23669p c23669pM95276u = this.f87958k.m95276u();
        Catalog catalogM95569f = c23669pM95276u.m95569f(this.f87957j.m95812b());
        String str = catalogM95569f != null ? catalogM95569f.title : null;
        return str == null ? c23669pM95276u.m95567d().getTitle() : str;
    }

    /* renamed from: m */
    public C23717z1<EpubPage> m95435m() {
        return this.f87957j;
    }

    /* renamed from: n */
    public int m95436n() {
        return this.f87954g;
    }

    /* renamed from: o */
    public final C23717z1<EpubPage> m95437o() {
        int i11 = this.f87954g;
        int i12 = i11 + 1;
        this.f87954g = i12;
        if (i11 + 2 > this.f87949b.size() || C23893r.m97227e(this.f87949b)) {
            return null;
        }
        return this.f87949b.get(i12);
    }

    /* renamed from: p */
    public C23717z1<EpubPage> m95438p(int position) {
        if (C23893r.m97227e(this.f87949b) || position < 0 || position > this.f87949b.size() - 1) {
            return null;
        }
        return this.f87949b.get(position);
    }

    /* renamed from: q */
    public int m95439q() {
        if (C23893r.m97227e(this.f87949b)) {
            return 0;
        }
        return this.f87949b.size();
    }

    /* renamed from: r */
    public List<C23717z1<EpubPage>> m95440r() {
        return this.f87949b;
    }

    /* renamed from: s */
    public int m95441s() {
        return this.f87954g + 1;
    }

    /* renamed from: t */
    public final C23717z1<EpubPage> m95442t() {
        int i11 = this.f87954g - 1;
        this.f87954g = i11;
        if (i11 < 0 || C23893r.m97227e(this.f87949b)) {
            return null;
        }
        return this.f87949b.get(i11);
    }

    /* renamed from: u */
    public final Bookmark[] m95443u(PageInfo pageInfo) {
        PageTextInfo pageTextInfo;
        if (pageInfo == null || (pageTextInfo = pageInfo.textInfo) == null) {
            return null;
        }
        TextLineInfo[] textLineInfoArr = pageTextInfo.lineArr;
        if (textLineInfoArr.length <= 0) {
            return null;
        }
        WordInfo wordInfoFirstWordInfo = textLineInfoArr[0].firstWordInfo();
        TextLineInfo[] textLineInfoArr2 = pageInfo.textInfo.lineArr;
        WordInfo wordInfoLastWordInfo = textLineInfoArr2[textLineInfoArr2.length - 1].lastWordInfo();
        Bookmark bookmark = new Bookmark();
        bookmark.contentId = wordInfoFirstWordInfo.contentId;
        bookmark.offset = wordInfoFirstWordInfo.offset;
        bookmark.fileId = pageInfo.textInfo.fileId;
        Bookmark bookmark2 = new Bookmark();
        bookmark2.contentId = wordInfoLastWordInfo.contentId;
        bookmark2.offset = wordInfoLastWordInfo.offset;
        bookmark2.fileId = pageInfo.textInfo.fileId;
        return new Bookmark[]{bookmark, bookmark2};
    }

    /* renamed from: w */
    public void m95445w(int position) {
        if (position > this.f87954g) {
            this.f87955h.m95683k();
        } else {
            this.f87955h.m95684l();
        }
    }

    /* renamed from: x */
    public boolean m95446x() {
        return !C23893r.m97227e(this.f87949b) && this.f87954g + 1 < this.f87949b.size();
    }

    /* renamed from: y */
    public boolean m95447y() {
        return this.f87954g - 1 >= 0;
    }

    /* renamed from: z */
    public void m95448z() {
        this.f87965r.setVisibility(0);
        C23717z1<EpubPage> c23717z1 = this.f87957j;
        if (c23717z1 != null) {
            EpubPage epubPageM95812b = c23717z1.m95812b();
            if (this.f87957j.m95817h()) {
                this.f87965r.setVisibility(0);
                return;
            }
            if (this.f87957j.m95815f()) {
                this.f87965r.setVisibility(8);
            } else if (epubPageM95812b != null) {
                this.f87965r.setVisibility(8);
                this.f87955h.m95686n(epubPageM95812b.m95181a(), m95433k(this.f87957j.m95812b()));
            }
        }
    }

    /* renamed from: A */
    public final boolean m95402A(PageMark pageMark, Bookmark startMark, Bookmark endMark) {
        if (pageMark.getContentId2() >= startMark.contentId && pageMark.getOffset2() >= startMark.offset && pageMark.getOffset2() <= endMark.offset && pageMark.getContentId2() <= endMark.contentId) {
            return true;
        }
        return false;
    }

    /* renamed from: B */
    public boolean m95403B() {
        if (!m95446x() || this.f87965r.getVisibility() == 0) {
            return false;
        }
        C23717z1<EpubPage> c23717z1M95437o = m95437o();
        if (c23717z1M95437o != null) {
            this.f87964q = true;
            this.f87956i = this.f87957j;
            this.f87957j = c23717z1M95437o;
            InterfaceC23711x1 interfaceC23711x1 = this.f87948a;
            if (interfaceC23711x1 != null) {
                interfaceC23711x1.mo95169m(c23717z1M95437o.m95812b());
            }
            this.f87967t.mo95099J3(this.f87954g);
            this.f87955h.setEpubPage(this.f87957j.m95812b());
            this.f87965r.setVisibility(8);
            EpubPage epubPageM95812b = this.f87957j.m95812b();
            if (epubPageM95812b != null) {
                this.f87965r.setVisibility(8);
                this.f87955h.m95687o(epubPageM95812b.m95181a());
            }
        }
        return true;
    }

    /* renamed from: E */
    public void m95406E() {
        boolean zM95424b;
        int i11;
        EpubPage epubPageM95812b;
        EpubPage epubPageM95812b2;
        int iM95436n = m95436n();
        if (iM95436n != -1 && iM95436n < m95439q()) {
            C23717z1<EpubPage> c23717z1M95438p = m95438p(iM95436n);
            if (c23717z1M95438p != null && c23717z1M95438p.m95812b() != null) {
                zM95424b = m95424b(c23717z1M95438p.m95812b());
            } else {
                zM95424b = false;
            }
            if (!zM95424b) {
                int i12 = iM95436n + 1;
                if ((i12 >= m95439q() || (epubPageM95812b2 = m95438p(i12).m95812b()) == null || !m95424b(epubPageM95812b2)) && iM95436n - 1 >= 0 && i11 < m95439q() && (epubPageM95812b = m95438p(i11).m95812b()) != null) {
                    m95424b(epubPageM95812b);
                }
            }
        }
    }

    /* renamed from: F */
    public boolean m95407F() {
        if (!m95447y() || this.f87965r.getVisibility() == 0) {
            return false;
        }
        C23717z1<EpubPage> c23717z1M95442t = m95442t();
        if (c23717z1M95442t != null) {
            this.f87964q = false;
            this.f87956i = this.f87957j;
            this.f87957j = c23717z1M95442t;
            InterfaceC23711x1 interfaceC23711x1 = this.f87948a;
            if (interfaceC23711x1 != null) {
                interfaceC23711x1.mo95169m(c23717z1M95442t.m95812b());
            }
            this.f87967t.mo95099J3(this.f87954g);
            this.f87955h.setEpubPage(this.f87957j.m95812b());
            this.f87965r.setVisibility(8);
            EpubPage epubPageM95812b = this.f87957j.m95812b();
            if (epubPageM95812b != null) {
                this.f87965r.setVisibility(8);
                this.f87955h.m95687o(epubPageM95812b.m95181a());
                return true;
            }
            return true;
        }
        return true;
    }

    /* renamed from: M */
    public void m95414M(List<PageMark> markList) {
        Bookmark[] bookmarkArrM95443u;
        ParagrahFlagInfo[] paragrahFlagInfoArrNativeGetParagrahByBookmark;
        if (!CReader.get().isShowNote()) {
            return;
        }
        try {
            this.f87952e.clear();
            if (!C23893r.m97227e(markList)) {
                this.f87952e.addAll(markList);
            }
            this.f87953f.clear();
            if (this.f87955h.getEpubPage() != null && (bookmarkArrM95443u = m95443u(this.f87955h.getEpubPage().m95183c())) != null && bookmarkArrM95443u.length > 0 && (paragrahFlagInfoArrNativeGetParagrahByBookmark = EpubDocument.get().nativeGetParagrahByBookmark(bookmarkArrM95443u[0], bookmarkArrM95443u[1])) != null && paragrahFlagInfoArrNativeGetParagrahByBookmark.length > 0) {
                for (ParagrahFlagInfo paragrahFlagInfo : paragrahFlagInfoArrNativeGetParagrahByBookmark) {
                    Bookmark paragrahStart = paragrahFlagInfo.getParagrahStart();
                    Bookmark paragrahEnd = paragrahFlagInfo.getParagrahEnd();
                    WordInfo wordInfoM95444v = m95444v(paragrahEnd.fileId, paragrahEnd.offset, paragrahEnd.contentId, this.f87955h.getEpubPage());
                    if (wordInfoM95444v != null) {
                        Log.i(f87943u, "paragrahEndWordInfo= " + wordInfoM95444v.toWord());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    int i11 = 0;
                    int i12 = 0;
                    for (int i13 = 0; i13 < this.f87952e.size(); i13++) {
                        PageMark pageMark = this.f87952e.get(i13);
                        if (m95402A(pageMark, paragrahStart, paragrahEnd) && !TextUtils.isEmpty(pageMark.getNoteCid())) {
                            i11++;
                            sb2.append(pageMark.getNoteCid());
                            if (i13 != this.f87952e.size() - 1) {
                                sb2.append(",");
                            }
                            if (pageMark.getPuid().equalsIgnoreCase(CReader.get().getUserPuid())) {
                                i12 = 1;
                            }
                        }
                    }
                    if (wordInfoM95444v != null && i11 > 0) {
                        PageMark pageMark2 = new PageMark();
                        pageMark2.setCount(i11);
                        pageMark2.setNoteCids(sb2.toString());
                        pageMark2.setContainSelf(i12);
                        pageMark2.setFileId(paragrahEnd.fileId);
                        pageMark2.setOffset(paragrahEnd.offset);
                        pageMark2.setContentId(paragrahEnd.contentId);
                        this.f87953f.add(pageMark2);
                    }
                }
            }
            this.f87955h.setOpenedShareNoteList(this.f87953f);
            this.f87955h.invalidate();
        } catch (Exception e11) {
            Log.e(f87943u, Log.getStackTraceString(e11));
        }
    }

    /* renamed from: b */
    public final boolean m95424b(EpubPage page) {
        if (page.m95185e() == EpubPage.PageType.FILE) {
            this.f87958k.m95250W(page.m95182b());
            return true;
        }
        if (page.m95181a() != null && !page.m95181a().isRecycled()) {
            return false;
        }
        this.f87958k.m95249V(page);
        return true;
    }

    /* renamed from: h */
    public void m95430h(Bitmap bitmap, Bitmap contentBitmap, boolean showBookMarkIcon) {
        m95425c(bitmap);
        m95427e(bitmap, contentBitmap);
        m95432j(bitmap);
        m95429g(bitmap);
        m95431i(bitmap, showBookMarkIcon);
        m95428f(bitmap);
        this.f87955h.invalidate();
    }

    /* renamed from: k */
    public boolean m95433k(EpubPage page) {
        if (C39126b.m159289b().m159290a(page, this.f87950c) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public final WordInfo m95444v(int fileId, int offset, int contentId, EpubPage epubPage) {
        PageTextInfo pageTextInfo;
        PageInfo pageInfoM95183c = epubPage.m95183c();
        WordInfo wordInfo = null;
        if (pageInfoM95183c != null && (pageTextInfo = pageInfoM95183c.textInfo) != null) {
            TextLineInfo[] textLineInfoArr = pageTextInfo.lineArr;
            if (textLineInfoArr.length > 0) {
                for (TextLineInfo textLineInfo : textLineInfoArr) {
                    WordInfo[] wordInfoArr = textLineInfo.wordArr;
                    int length = wordInfoArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            WordInfo wordInfo2 = wordInfoArr[i11];
                            if (fileId == pageInfoM95183c.textInfo.fileId && wordInfo2.offset == offset && wordInfo2.contentId == contentId) {
                                wordInfo = wordInfo2;
                                break;
                            }
                            i11++;
                        }
                    }
                }
            }
        }
        return wordInfo;
    }
}
