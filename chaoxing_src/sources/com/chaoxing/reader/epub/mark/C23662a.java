package com.chaoxing.reader.epub.mark;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.C23721i;
import com.chaoxing.reader.C23908y;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.DialogC23718f;
import com.chaoxing.reader.epub.C23685u0;
import com.chaoxing.reader.epub.EpubViewModel;
import com.chaoxing.reader.epub.InterfaceC23677r1;
import com.chaoxing.reader.epub.InterfaceC23711x1;
import com.chaoxing.reader.epub.MarkNote;
import com.chaoxing.reader.epub.mark.C23662a;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.PageInfo;
import com.chaoxing.reader.epub.nativeapi.PageMediaInfo;
import com.chaoxing.reader.epub.nativeapi.TextLineInfo;
import com.chaoxing.reader.epub.nativeapi.WordInfo;
import com.chaoxing.reader.epub.util.ColorHelper;
import com.chaoxing.reader.epub.widget.BookPageView;
import com.chaoxing.reader.epub.widget.EpubColorSelectorView;
import com.chaoxing.reader.epub.widget.PageView;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23883h;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.C23900y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p789nq.C37993e;
import p824oq.InterfaceC38270a;
import p824oq.InterfaceC38277h;
import p863pq.C39127c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.reader.epub.mark.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23662a implements InterfaceC38277h {

    /* renamed from: b */
    public C23685u0 f88068b;

    /* renamed from: c */
    public C39127c f88069c;

    /* renamed from: d */
    public final EpubViewModel f88070d;

    /* renamed from: e */
    public WordInfo f88071e;

    /* renamed from: f */
    public WordInfo f88072f;

    /* renamed from: h */
    public ImageView f88074h;

    /* renamed from: i */
    public DialogC23718f f88075i;

    /* renamed from: j */
    public PageMark f88076j;

    /* renamed from: k */
    public boolean f88077k;

    /* renamed from: l */
    public boolean f88078l;

    /* renamed from: m */
    public boolean f88079m;

    /* renamed from: p */
    public float f88082p;

    /* renamed from: q */
    public float f88083q;

    /* renamed from: r */
    public int f88084r;

    /* renamed from: s */
    public int f88085s;

    /* renamed from: t */
    public int f88086t;

    /* renamed from: u */
    public int f88087u;

    /* renamed from: v */
    public C37993e f88088v;

    /* renamed from: w */
    public InterfaceC23711x1 f88089w;

    /* renamed from: a */
    public final ArrayList<InterfaceC38270a> f88067a = new ArrayList<>();

    /* renamed from: n */
    public int f88080n = 0;

    /* renamed from: o */
    public int f88081o = 0;

    /* renamed from: g */
    public final b f88073g = new b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.mark.a$a */
    public class a implements InterfaceC23677r1 {

        /* renamed from: a */
        public final /* synthetic */ View f88090a;

        public a(final View val$view) {
            this.f88090a = val$view;
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23677r1
        /* renamed from: a */
        public void mo94982a(MarkNote note) {
            if (note == null || TextUtils.isEmpty(note.getId())) {
                C6518a.m23605j(this.f88090a.getContext(), C23502R.string.lib_reader_sync_to_local_and_edit).m23618n(17, 0, 0).m23623s();
            } else {
                CReader.get().editNote((Activity) this.f88090a.getContext(), C23662a.this.f88070d.m95276u().m95567d(), C23662a.this.f88076j, 3);
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23677r1
        /* renamed from: b */
        public void mo94983b(List<MarkNote> noteList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.mark.a$b */
    public static class b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final WeakReference<C23662a> weakReference;

        public b(C23662a eventHandler) {
            this.weakReference = new WeakReference<>(eventHandler);
        }

        /* renamed from: a */
        public static /* synthetic */ void m95544a(Message message, PageMark pageMark, C23662a c23662a) {
            if (message.arg1 == 0) {
                int operation = pageMark.getOperation();
                PageMark.OPERATION operation2 = PageMark.OPERATION.DELETE;
                if (operation == operation2.ordinal()) {
                    pageMark.setOperation(operation2.ordinal());
                } else {
                    pageMark.setOperation(PageMark.OPERATION.MODIFY.ordinal());
                }
                c23662a.f88088v.m156494r(pageMark);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(final Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            final C23662a c23662a = this.weakReference.get();
            if (c23662a != null) {
                Object obj = msg.obj;
                if (obj instanceof PageMark) {
                    final PageMark pageMark = (PageMark) obj;
                    C33968n.m137221b(new InterfaceC33958d() { // from class: oq.g
                        @Override // ie.InterfaceC33958d
                        public final void run() {
                            C23662a.b.m95544a(msg, pageMark, c23662a);
                        }
                    });
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: s */
    public final int m95536s(PageMark pageMark) {
        if (pageMark == null) {
            return 0;
        }
        try {
            return new JSONObject(pageMark.getMark()).getInt(ColorHelper.f88171a);
        } catch (JSONException e11) {
            Log.e("EPUB_READER", Log.getStackTraceString(e11));
            return 0;
        }
    }

    /* renamed from: t */
    public final Bitmap m95537t(View view, float x11, float y11) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (this.f88080n + x11 > drawingCache.getWidth()) {
            x11 = drawingCache.getWidth() - this.f88080n;
        }
        if (this.f88081o + y11 > drawingCache.getHeight()) {
            y11 = drawingCache.getHeight() - this.f88081o;
        }
        if (x11 <= 0.0f) {
            x11 = 0.0f;
        }
        if (y11 <= 0.0f) {
            y11 = 0.0f;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, (int) x11, (int) y11, this.f88080n, this.f88081o);
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* renamed from: c */
    public static /* synthetic */ void m95514c(C23662a c23662a, Context context) {
        if (!TextUtils.isEmpty(c23662a.f88076j.getNoteCid())) {
            CReader.get().deleteNote((Activity) context, c23662a.f88070d.m95276u().m95567d(), c23662a.f88076j);
        }
        c23662a.f88076j.setOperation(PageMark.OPERATION.DELETE.ordinal());
        c23662a.f88076j.setModifyTime(System.currentTimeMillis());
        c23662a.f88088v.m156494r(c23662a.f88076j);
        if (C23883h.m97090k()) {
            C23908y.m97416v(c23662a.f88070d.getApplication().getBaseContext()).m97421E(c23662a.f88076j, c23662a.f88073g);
        }
        c23662a.f88070d.m95251X();
    }

    /* renamed from: i */
    public static /* synthetic */ void m95515i(C23662a c23662a, View view, int i11) {
        c23662a.m95542y(c23662a.f88076j, i11);
        c23662a.f88076j.setModifyTime(System.currentTimeMillis());
        c23662a.f88088v.m156494r(c23662a.f88076j);
        if (C23883h.m97090k()) {
            C23908y.m97416v(c23662a.f88070d.getApplication().getBaseContext()).m97421E(c23662a.f88076j, c23662a.f88073g);
        }
        c23662a.f88070d.m95251X();
        view.postInvalidate();
    }

    /* renamed from: k */
    public static /* synthetic */ void m95517k(C23662a c23662a) {
        if (C23893r.m97225c(c23662a.f88076j.getUuid())) {
            c23662a.f88076j.setUuid(C23900y.m97276a());
        }
        c23662a.f88088v.m156492p(c23662a.f88076j);
        if (C23883h.m97090k()) {
            C23908y.m97416v(c23662a.f88070d.getApplication().getBaseContext()).m97421E(c23662a.f88076j, c23662a.f88073g);
        }
        c23662a.f88070d.m95251X();
    }

    /* renamed from: A */
    public final void m95521A() {
        Iterator<InterfaceC38270a> it = this.f88067a.iterator();
        while (it.hasNext()) {
            it.next().mo95174b();
        }
    }

    /* renamed from: B */
    public void m95522B(InterfaceC23711x1 pageListener) {
        this.f88089w = pageListener;
    }

    /* renamed from: C */
    public final void m95523C(View view, MotionEvent event) {
        int i11;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) view.getContext()).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f88086t = displayMetrics.heightPixels;
        int x11 = (int) event.getX();
        int y11 = (int) event.getY();
        int iM97050i = C23881f.m97050i(view.getContext());
        int i12 = this.f88081o;
        int i13 = (i12 / 2) + i12 + 2;
        int i14 = this.f88080n;
        if (x11 - (i14 / 2) <= 0) {
            i11 = 0;
        } else {
            int i15 = (i14 / 2) + x11;
            int i16 = this.f88085s;
            i11 = i15 >= i16 ? i16 - i14 : x11 - (i14 / 2);
        }
        int i17 = y11 - i13;
        if (i17 <= 0) {
            int i18 = this.f88084r;
            if (y11 <= i18) {
                y11 = i18;
            }
            i17 = y11 + (i12 / 2);
        } else {
            int i19 = this.f88086t;
            int i21 = this.f88087u;
            if (y11 >= (i19 - i21) - iM97050i) {
                i17 = ((i19 - i21) - iM97050i) - i13;
            }
        }
        this.f88074h.setX(i11);
        this.f88074h.setY(i17);
        try {
            Bitmap bitmapM95535r = m95535r(m95537t(view.getRootView(), event.getX() - (this.f88080n / 2.0f), event.getY() - (this.f88081o / 2.0f)), view);
            if (bitmapM95535r != null) {
                this.f88074h.setImageBitmap(bitmapM95535r);
            }
        } catch (Exception e11) {
            Log.e("PageMarkUtils", Log.getStackTraceString(e11));
        }
    }

    /* renamed from: D */
    public final void m95524D(final View view, final boolean clickInLineArea) {
        if (this.f88068b == null) {
            this.f88068b = new C23685u0(view.getContext());
        }
        this.f88068b.setOutsideTouchable(true);
        this.f88068b.setFocusable(false);
        this.f88068b.m95625m(clickInLineArea);
        boolean zIsShowNote = CReader.get().isShowNote();
        this.f88068b.m95624l(zIsShowNote && !TextUtils.isEmpty(this.f88070d.m95276u().m95567d().getDownloadUrl()));
        this.f88068b.m95619g(zIsShowNote && !TextUtils.isEmpty(this.f88076j.getNoteCid()));
        this.f88068b.setBackgroundDrawable(new ColorDrawable(0));
        this.f88068b.m95613a().setThemeColor(this.f88070d.m95276u().m95578o().m95359m());
        this.f88068b.m95623k(clickInLineArea);
        this.f88068b.m95622j(C23883h.m97085f());
        if (clickInLineArea) {
            this.f88068b.m95613a().setSelectColor(m95536s(this.f88076j));
        }
        this.f88068b.m95613a().setOnColorSelectChangeListener(new EpubColorSelectorView.InterfaceC23698a() { // from class: oq.e
            @Override // com.chaoxing.reader.epub.widget.EpubColorSelectorView.InterfaceC23698a
            /* renamed from: a */
            public final void mo95702a(int i11) {
                C23662a.m95515i(this.f141198a, view, i11);
            }
        });
        this.f88068b.m95620h(new View.OnClickListener() { // from class: oq.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C23662a.m95513b(this.f141200a, clickInLineArea, view, view2);
            }
        });
        int[] iArrM159330o = this.f88069c.m159330o();
        int iM95614b = this.f88068b.m95614b();
        PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : view instanceof BookPageView ? ((BookPageView) view).getEpubPage().m95183c() : null;
        if (iArrM159330o == null || iArrM159330o.length <= 0 || pageInfoM95183c == null) {
            return;
        }
        if (iArrM159330o[1] - iArrM159330o[0] >= 5) {
            this.f88068b.m95618f(false);
            int[] iArrM159326k = this.f88069c.m159326k(pageInfoM95183c);
            this.f88068b.m95617e(iArrM159326k);
            this.f88068b.showAtLocation(view, 0, iArrM159326k[0], iArrM159326k[1]);
            return;
        }
        int[] iArrM159331p = this.f88069c.m159331p(pageInfoM95183c);
        if (iArrM159331p[1] - iM95614b > 0) {
            this.f88068b.m95618f(false);
            this.f88068b.m95617e(iArrM159331p);
            this.f88068b.showAtLocation(view, 0, iArrM159331p[0], (iArrM159331p[1] - iM95614b) - 10);
        } else {
            this.f88068b.m95618f(true);
            int[] iArrM159332r = this.f88069c.m159332r(pageInfoM95183c);
            this.f88068b.m95617e(iArrM159332r);
            this.f88068b.showAtLocation(view, 0, iArrM159332r[0], iArrM159332r[1] + 10);
        }
    }

    /* renamed from: E */
    public final WordInfo m95525E(float downX, float downY, PageInfo pageInfo, boolean selectEnd) {
        for (TextLineInfo textLineInfo : pageInfo.textInfo.lineArr) {
            for (WordInfo wordInfo : textLineInfo.wordArr) {
                float fM159329n = wordInfo.f88098x * this.f88069c.m159329n();
                float fM159329n2 = (wordInfo.width * this.f88069c.m159329n()) + fM159329n;
                float fM159329n3 = wordInfo.f88099y * this.f88069c.m159329n();
                float fM159329n4 = (wordInfo.height * this.f88069c.m159329n()) + fM159329n3;
                float fM159329n5 = textLineInfo.lastWordInfo().f88098x * this.f88069c.m159329n();
                float fM159329n6 = textLineInfo.firstWordInfo().f88098x * this.f88069c.m159329n();
                if (selectEnd) {
                    if (downX >= fM159329n && downX <= fM159329n2 && downY >= fM159329n3 && downY <= (wordInfo.height * this.f88069c.m159329n()) + fM159329n4) {
                        return wordInfo;
                    }
                    if (downX >= fM159329n5 && downY >= fM159329n3 && downY <= fM159329n4) {
                        return textLineInfo.lastWordInfo();
                    }
                    if (downX <= fM159329n6 && downY >= fM159329n3 && downY <= fM159329n4) {
                        return textLineInfo.firstWordInfo();
                    }
                } else {
                    if (downX >= fM159329n && downX <= fM159329n2 && downY >= fM159329n3 - (wordInfo.height * this.f88069c.m159329n()) && downY <= fM159329n4) {
                        return wordInfo;
                    }
                    if (downX >= fM159329n5 && downY >= fM159329n3 && downY <= fM159329n4) {
                        return textLineInfo.lastWordInfo();
                    }
                    if (downX <= fM159329n6 && downY >= fM159329n3 && downY <= fM159329n4) {
                        return textLineInfo.firstWordInfo();
                    }
                }
            }
        }
        return null;
    }

    @Override // p824oq.InterfaceC38277h
    /* renamed from: a */
    public void mo95526a(View view, MotionEvent e11) {
        PageMark pageMark;
        PageMark pageMark2;
        this.f88074h.setVisibility(8);
        C39127c c39127c = this.f88069c;
        if (c39127c != null) {
            c39127c.m159311R(false);
            if (view instanceof PageView) {
                PageView pageView = (PageView) view;
                if (!pageView.m95719j() || (pageMark2 = this.f88076j) == null) {
                    return;
                }
                pageMark2.setContent(this.f88069c.m159334t(view));
                m95524D(pageView, false);
                return;
            }
            if (view instanceof BookPageView) {
                BookPageView bookPageView = (BookPageView) view;
                if (!bookPageView.m95693v() || (pageMark = this.f88076j) == null) {
                    return;
                }
                pageMark.setContent(this.f88069c.m159334t(view));
                m95524D(bookPageView, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    @Override // p824oq.InterfaceC38277h
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo95529f(View view, MotionEvent e11) throws IOException {
        PageInfo pageInfoM95183c;
        PageMark pageMarkM159303J = this.f88069c.m159303J(e11.getX(), e11.getY(), view);
        PageMark pageMarkM159298E = this.f88069c.m159298E(e11.getX(), e11.getY(), view);
        PageMediaInfo pageMediaInfo = null;
        if (pageMarkM159303J != null) {
            this.f88076j = pageMarkM159303J;
            m95524D(view, true);
        } else if (pageMarkM159298E != null) {
            CReader.get().openNote((Activity) view.getContext(), this.f88070d.m95276u().m95567d(), pageMarkM159298E, 110);
        } else if (view instanceof PageView) {
            PageView pageView = (PageView) view;
            pageInfoM95183c = (pageView.getEpubPage() == null || pageView.getEpubPage().m95183c() == null) ? null : pageView.getEpubPage().m95183c();
            if (pageInfoM95183c != null && (pageMediaInfo = pageInfoM95183c.getPageMediaInfo((int) e11.getX(), (int) e11.getY())) != null && pageMediaInfo.getType() == 1) {
                this.f88069c.m159314U(view.getContext(), pageMediaInfo.getFilePath());
            }
        } else if (view instanceof BookPageView) {
            BookPageView bookPageView = (BookPageView) view;
            if (bookPageView.getEpubPage() != null && bookPageView.getEpubPage().m95183c() != null) {
                pageInfoM95183c = bookPageView.getEpubPage().m95183c();
            }
            if (pageInfoM95183c != null) {
                this.f88069c.m159314U(view.getContext(), pageMediaInfo.getFilePath());
            }
        }
        return (pageMarkM159303J == null && pageMediaInfo == null && pageMarkM159298E == null) ? false : true;
    }

    @Override // p824oq.InterfaceC38277h
    /* renamed from: g */
    public boolean mo95530g(View view, MotionEvent motionEvent) {
        WordInfo[] wordInfoArrM159305L = null;
        PageInfo pageInfoM95183c = null;
        if (this.f88069c != null) {
            if (view instanceof PageView) {
                pageInfoM95183c = ((PageView) view).getEpubPage().m95183c();
            } else if (view instanceof BookPageView) {
                pageInfoM95183c = ((BookPageView) view).getEpubPage().m95183c();
            }
            wordInfoArrM159305L = this.f88069c.m159305L(motionEvent.getX(), motionEvent.getY(), pageInfoM95183c);
            if (wordInfoArrM159305L != null && wordInfoArrM159305L.length == 2 && !this.f88078l && !this.f88079m) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                WordInfo wordInfo = wordInfoArrM159305L[0];
                this.f88071e = wordInfo;
                WordInfo wordInfo2 = wordInfoArrM159305L[1];
                if (wordInfo2 == null) {
                    wordInfo2 = wordInfo;
                }
                this.f88072f = wordInfo2;
                if (wordInfo != null) {
                    if (view instanceof PageView) {
                        PageView pageView = (PageView) view;
                        pageView.setMarking(true);
                        PageMark pageMark = new PageMark();
                        this.f88076j = pageMark;
                        pageMark.setUuid(C23900y.m97276a());
                        this.f88076j.setBookId(this.f88070d.m95276u().m95567d().getId());
                        this.f88076j.setContentId(this.f88071e.contentId);
                        this.f88076j.setOffset(this.f88071e.offset);
                        this.f88076j.setContentId2(this.f88071e.contentId);
                        this.f88076j.setOperation(PageMark.OPERATION.DEFAULT.ordinal());
                        m95541x(this.f88076j);
                        this.f88076j.setOffset2(this.f88072f.offset);
                        this.f88076j.setMarking(true);
                        this.f88076j.setCreateTime(System.currentTimeMillis());
                        this.f88076j.setPuid(CReader.get().getUserPuid());
                        this.f88076j.setType(PageMark.TYPE.UNDERLINE.ordinal());
                        this.f88076j.setChapterTitle(this.f88069c.m159327l(this.f88070d, pageView.getEpubPage()));
                        this.f88076j.setFileId(pageView.getEpubPage().m95183c().textInfo.fileId);
                        this.f88076j.setFileId2(pageView.getEpubPage().m95183c().textInfo.fileId);
                        this.f88069c.m159313T(this.f88071e, this.f88072f);
                        this.f88069c.m159311R(true);
                        pageView.setEditMark(this.f88076j);
                        m95521A();
                    } else if (view instanceof BookPageView) {
                        BookPageView bookPageView = (BookPageView) view;
                        bookPageView.setMarking(true);
                        PageMark pageMark2 = new PageMark();
                        this.f88076j = pageMark2;
                        pageMark2.setUuid(C23900y.m97276a());
                        this.f88076j.setBookId(this.f88070d.m95276u().m95567d().getId());
                        this.f88076j.setContentId(this.f88071e.contentId);
                        this.f88076j.setOffset(this.f88071e.offset);
                        this.f88076j.setContentId2(this.f88071e.contentId);
                        this.f88076j.setChapterTitle(this.f88069c.m159327l(this.f88070d, bookPageView.getEpubPage()));
                        this.f88076j.setOperation(PageMark.OPERATION.DEFAULT.ordinal());
                        m95541x(this.f88076j);
                        this.f88076j.setOffset2(this.f88072f.offset);
                        this.f88076j.setMarking(true);
                        this.f88076j.setCreateTime(System.currentTimeMillis());
                        this.f88076j.setPuid(CReader.get().getUserPuid());
                        this.f88076j.setType(PageMark.TYPE.UNDERLINE.ordinal());
                        this.f88076j.setFileId(bookPageView.getEpubPage().m95183c().textInfo.fileId);
                        this.f88076j.setFileId2(bookPageView.getEpubPage().m95183c().textInfo.fileId);
                        this.f88069c.m159313T(this.f88071e, this.f88072f);
                        this.f88069c.m159311R(true);
                        bookPageView.setEditMark(this.f88076j);
                        m95521A();
                    }
                    this.f88077k = true;
                    view.postInvalidate();
                    m95523C(view, motionEvent);
                }
            }
        }
        return wordInfoArrM159305L != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    @Override // p824oq.InterfaceC38277h
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo95531h(View view, MotionEvent e11) {
        PageInfo pageInfoM95183c;
        PageMediaInfo pageMediaInfo;
        InterfaceC23711x1 interfaceC23711x1;
        PageMark pageMarkM159303J = this.f88069c.m159303J(e11.getX(), e11.getY(), view);
        PageMark pageMarkM159298E = this.f88069c.m159298E(e11.getX(), e11.getY(), view);
        Bookmark bookmarkM159325j = null;
        if (view instanceof BookPageView) {
            BookPageView bookPageView = (BookPageView) view;
            if (bookPageView.getEpubPage() != null) {
                pageInfoM95183c = bookPageView.getEpubPage().m95183c();
            } else if (view instanceof PageView) {
                PageView pageView = (PageView) view;
                pageInfoM95183c = pageView.getEpubPage() != null ? pageView.getEpubPage().m95183c() : null;
            }
        }
        if (pageMarkM159303J != null) {
            this.f88076j = pageMarkM159303J;
            m95524D(view, true);
        } else if (pageMarkM159298E != null) {
            CReader.get().openNote((Activity) view.getContext(), this.f88070d.m95276u().m95567d(), pageMarkM159298E, 110);
        } else if (pageInfoM95183c != null && (pageMediaInfo = pageInfoM95183c.getPageMediaInfo((int) e11.getX(), (int) e11.getY())) != null && pageMediaInfo.getType() == 2 && (bookmarkM159325j = this.f88069c.m159325j(pageMediaInfo.getFilePath())) != null && (interfaceC23711x1 = this.f88089w) != null) {
            interfaceC23711x1.mo95158b(bookmarkM159325j);
        }
        return (pageMarkM159303J == null && pageMarkM159298E == null && bookmarkM159325j == null) ? false : true;
    }

    /* renamed from: o */
    public void m95532o(InterfaceC38270a listener) {
        this.f88067a.add(listener);
    }

    /* renamed from: p */
    public final void m95533p(final Context context) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: oq.b
            @Override // ie.InterfaceC33958d
            public final void run() {
                C23662a.m95514c(this.f141193a, context);
            }
        });
    }

    /* renamed from: q */
    public final void m95534q() {
        C23685u0 c23685u0 = this.f88068b;
        if (c23685u0 == null || !c23685u0.isShowing()) {
            return;
        }
        this.f88068b.dismiss();
    }

    /* renamed from: r */
    public final Bitmap m95535r(Bitmap source, View view) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth() + 2, source.getHeight() + 2, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawCircle((source.getWidth() + 2) / 2.0f, (source.getHeight() + 2) / 2.0f, source.getHeight() / 2.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(source, 1.0f, 1.0f, paint);
        paint.setXfermode(null);
        paint.setColor(view.getContext().getResources().getColor(C23502R.color.lib_reader_page_background_night));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawCircle((source.getWidth() + 2) / 2.0f, (source.getWidth() + 2) / 2.0f, (source.getHeight() / 2.0f) + 1.0f, paint);
        return bitmapCreateBitmap;
    }

    /* renamed from: u */
    public final void m95538u(Context context) {
        if (this.f88069c == null) {
            this.f88069c = C39127c.m159293q(context);
        }
        this.f88088v = C37993e.m156477g(context);
        float f11 = 100;
        this.f88080n = (int) (this.f88069c.m159329n() * f11);
        this.f88081o = (int) (this.f88069c.m159329n() * f11);
        this.f88087u = (int) context.getResources().getDimension(C23502R.dimen.lib_reader_page_padding_bottom);
        this.f88084r = (int) context.getResources().getDimension(C23502R.dimen.lib_reader_page_padding_top);
        this.f88085s = C23881f.m97046e(context);
        this.f88086t = C23881f.m97045d(context);
    }

    /* renamed from: v */
    public void m95539v(InterfaceC38270a listener) {
        this.f88067a.remove(listener);
    }

    /* renamed from: w */
    public void m95540w(ImageView imageView) {
        this.f88074h = imageView;
    }

    /* renamed from: x */
    public final void m95541x(PageMark pageMark) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ColorHelper.f88171a, ColorHelper.COLOR.ZERO.ordinal());
            pageMark.setMark(jSONObject.toString());
        } catch (Exception e11) {
            Log.e("EPUB_READER", Log.getStackTraceString(e11));
        }
    }

    /* renamed from: y */
    public final void m95542y(PageMark pageMark, int colorIndex) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ColorHelper.f88171a, colorIndex);
            pageMark.setMark(jSONObject.toString());
        } catch (Exception e11) {
            Log.e("EPUB_READER", Log.getStackTraceString(e11));
        }
    }

    /* renamed from: z */
    public final void m95543z() {
        Iterator<InterfaceC38270a> it = this.f88067a.iterator();
        while (it.hasNext()) {
            it.next().mo95173a();
        }
    }

    public C23662a(EpubViewModel viewModel) {
        this.f88070d = viewModel;
        m95538u(viewModel.getApplication().getBaseContext());
    }

    /* renamed from: b */
    public static /* synthetic */ void m95513b(final C23662a c23662a, boolean z11, final View view, View view2) {
        PageMark pageMark;
        PageMark pageMark2;
        PageMark pageMark3;
        PageMark pageMark4;
        c23662a.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view2.getId() == C23502R.id.drawLineTv) {
            c23662a.f88068b.dismiss();
            c23662a.f88076j.setMarking(false);
            if (!z11 && (pageMark4 = c23662a.f88076j) != null) {
                pageMark4.setCreateTime(System.currentTimeMillis());
                if (view instanceof PageView) {
                    ((PageView) view).m95714b(c23662a.f88076j);
                } else if (view instanceof BookPageView) {
                    ((BookPageView) view).m95682j(c23662a.f88076j);
                }
                C33968n.m137221b(new InterfaceC33958d() { // from class: oq.c
                    @Override // ie.InterfaceC33958d
                    public final void run() {
                        C23662a.m95517k(this.f141195a);
                    }
                });
            } else {
                PageMark pageMark5 = c23662a.f88076j;
                if (pageMark5 != null && !TextUtils.isEmpty(pageMark5.getNoteCid())) {
                    c23662a.f88075i = C23721i.m95846a().m95847b(view.getContext(), new View.OnClickListener() { // from class: oq.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            C23662a.m95516j(this.f141196a, view, view3);
                        }
                    });
                } else {
                    c23662a.m95533p(view.getContext());
                }
            }
            view.invalidate();
        } else if (view2.getId() == C23502R.id.copyTv) {
            ClipboardManager clipboardManager = (ClipboardManager) view.getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
                if (z11 && (pageMark3 = c23662a.f88076j) != null) {
                    clipboardManager.setText(pageMark3.getContent());
                } else {
                    clipboardManager.setText(c23662a.f88069c.m159334t(view));
                }
                C6518a.m23606k(view.getContext(), view.getContext().getResources().getString(C23502R.string.lib_reader_copy_success)).m23623s();
            }
        } else if (view2.getId() == C23502R.id.shareTv) {
            c23662a.f88068b.dismiss();
            if (view instanceof PageView) {
                ((PageView) view).setMarking(false);
            } else if (view instanceof BookPageView) {
                ((BookPageView) view).setMarking(false);
            }
            view.postInvalidate();
            C39127c c39127c = c23662a.f88069c;
            if (c39127c != null) {
                c23662a.f88068b.m95621i(c39127c.m159334t(view), c23662a.f88070d.m95276u().m95567d());
            }
        } else if (view2.getId() == C23502R.id.writeNoteTv) {
            c23662a.f88068b.dismiss();
            if (view instanceof PageView) {
                ((PageView) view).setMarking(false);
            } else if (view instanceof BookPageView) {
                ((BookPageView) view).setMarking(false);
            }
            view.postInvalidate();
            if (c23662a.f88069c != null && (pageMark2 = c23662a.f88076j) != null) {
                if (!TextUtils.isEmpty(pageMark2.getNoteCid())) {
                    CReader.get().openNote((Activity) view.getContext(), c23662a.f88070d.m95276u().m95567d(), c23662a.f88076j, 2);
                } else {
                    c23662a.f88068b.m95626n(c23662a.f88070d.m95276u().m95567d(), c23662a.f88076j);
                }
            }
        } else if (view2.getId() == C23502R.id.editNoteTv && (pageMark = c23662a.f88076j) != null && !TextUtils.isEmpty(pageMark.getNoteCid())) {
            CReader.get().loadNote((Activity) view.getContext(), c23662a.f88070d.m95276u().m95567d(), c23662a.f88076j, c23662a.new a(view));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j */
    public static /* synthetic */ void m95516j(C23662a c23662a, View view, View view2) {
        c23662a.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c23662a.f88075i.dismiss();
        if (view2.getId() == C23502R.id.tv_confirm) {
            c23662a.m95533p(view.getContext());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // p824oq.InterfaceC38277h
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo95527d(View view, MotionEvent e11) {
        PageInfo pageInfoM95183c;
        WordInfo wordInfo;
        WordInfo wordInfo2;
        float x11 = e11.getX();
        float y11 = e11.getY();
        C39127c c39127c = this.f88069c;
        if (c39127c != null && c39127c.m159300G()) {
            float f11 = this.f88083q;
            if (y11 - f11 <= 20.0f) {
                float f12 = this.f88082p;
                if (x11 - f12 <= 20.0f) {
                    if (f11 - y11 > 20.0f || f12 - x11 > 20.0f) {
                        this.f88078l = true;
                    }
                } else {
                    this.f88079m = true;
                }
            }
        }
        if (this.f88077k && this.f88069c != null) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            this.f88074h.setVisibility(0);
            m95521A();
            boolean z11 = view instanceof BookPageView;
            if (z11) {
                ((BookPageView) view).setMarking(true);
            } else if (view instanceof PageView) {
                ((PageView) view).setMarking(true);
            }
            PageMark pageMark = this.f88076j;
            if (pageMark != null) {
                pageMark.setMarking(true);
            }
            boolean z12 = view instanceof PageView;
            if (z12) {
                pageInfoM95183c = ((PageView) view).getEpubPage().m95183c();
            } else if (z11) {
                pageInfoM95183c = ((BookPageView) view).getEpubPage().m95183c();
            } else {
                pageInfoM95183c = null;
            }
            if (this.f88078l && pageInfoM95183c != null) {
                this.f88079m = false;
                WordInfo wordInfoM95525E = m95525E(x11, y11, pageInfoM95183c, false);
                if (wordInfoM95525E != null && (wordInfo2 = this.f88072f) != null) {
                    int i11 = wordInfoM95525E.contentId;
                    int i12 = wordInfo2.contentId;
                    if (i11 <= i12 && (i11 != i12 || wordInfoM95525E.offset < wordInfo2.offset)) {
                        this.f88071e = wordInfoM95525E;
                    } else {
                        this.f88079m = true;
                        this.f88078l = false;
                        this.f88071e = wordInfo2;
                        this.f88072f = wordInfoM95525E;
                    }
                    this.f88076j.setContentId(this.f88071e.contentId);
                    this.f88076j.setOffset(this.f88071e.offset);
                    this.f88076j.setFileId(pageInfoM95183c.textInfo.fileId);
                    this.f88069c.m159312S(this.f88071e);
                }
                WordInfo wordInfo3 = this.f88072f;
                if (wordInfo3 != null) {
                    this.f88076j.setContentId2(wordInfo3.contentId);
                    this.f88076j.setOffset2(this.f88072f.offset);
                    this.f88076j.setFileId2(pageInfoM95183c.textInfo.fileId);
                    this.f88069c.m159310Q(this.f88072f);
                }
            }
            if (this.f88079m && pageInfoM95183c != null) {
                this.f88078l = false;
                WordInfo wordInfoM159315V = this.f88069c.m159315V(x11, y11, pageInfoM95183c, true);
                if (wordInfoM159315V != null && (wordInfo = this.f88071e) != null) {
                    int i13 = wordInfoM159315V.contentId;
                    int i14 = wordInfo.contentId;
                    if (i13 >= i14 && (i13 != i14 || wordInfoM159315V.offset > wordInfo.offset)) {
                        this.f88072f = wordInfoM159315V;
                    } else {
                        this.f88078l = true;
                        this.f88079m = false;
                        this.f88072f = wordInfo;
                        this.f88071e = wordInfoM159315V;
                    }
                    this.f88076j.setContentId2(this.f88072f.contentId);
                    this.f88076j.setOffset2(this.f88072f.offset);
                    this.f88076j.setFileId2(pageInfoM95183c.textInfo.fileId);
                    this.f88069c.m159310Q(this.f88072f);
                    WordInfo wordInfo4 = this.f88071e;
                    if (wordInfo4 != null) {
                        this.f88076j.setContentId(wordInfo4.contentId);
                        this.f88076j.setOffset(this.f88071e.offset);
                        this.f88069c.m159312S(this.f88071e);
                        this.f88076j.setFileId(pageInfoM95183c.textInfo.fileId);
                    }
                }
            }
            m95523C(view, e11);
            if (z12) {
                ((PageView) view).setEditMark(this.f88076j);
            } else if (z11) {
                ((BookPageView) view).setEditMark(this.f88076j);
            }
            view.invalidate();
        }
        if (this.f88079m || this.f88078l) {
            return true;
        }
        return false;
    }

    @Override // p824oq.InterfaceC38277h
    /* renamed from: e */
    public void mo95528e(View view, MotionEvent e11) {
        this.f88082p = e11.getX();
        float y11 = e11.getY();
        this.f88083q = y11;
        C39127c c39127c = this.f88069c;
        if (c39127c != null) {
            this.f88078l = c39127c.m159309P((int) this.f88082p, (int) y11);
            boolean zM159308O = this.f88069c.m159308O((int) this.f88082p, (int) this.f88083q);
            this.f88079m = zM159308O;
            if (!zM159308O && !this.f88078l) {
                if (view instanceof PageView) {
                    ((PageView) view).setMarking(false);
                } else if (view instanceof BookPageView) {
                    ((BookPageView) view).setMarking(false);
                }
                m95543z();
                this.f88076j = null;
                this.f88071e = null;
                this.f88072f = null;
                this.f88069c.m159307N();
                m95534q();
                view.postInvalidate();
            }
        }
    }
}
