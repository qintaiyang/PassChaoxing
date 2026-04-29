package com.chaoxing.reader.epub.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.InterfaceC23711x1;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.PageInfo;
import com.chaoxing.reader.epub.nativeapi.PageTextInfo;
import com.chaoxing.reader.epub.nativeapi.ParagrahFlagInfo;
import com.chaoxing.reader.epub.nativeapi.TextLineInfo;
import com.chaoxing.reader.epub.nativeapi.WordInfo;
import com.chaoxing.reader.util.C23893r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p824oq.C38280k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageView extends AppCompatImageView {

    /* renamed from: k */
    public static final String f88249k = "PageView";

    /* renamed from: a */
    public EpubPage f88250a;

    /* renamed from: b */
    public C38280k f88251b;

    /* renamed from: c */
    public List<PageMark> f88252c;

    /* renamed from: d */
    public final List<PageMark> f88253d;

    /* renamed from: e */
    public PageMark f88254e;

    /* renamed from: f */
    public boolean f88255f;

    /* renamed from: g */
    public int f88256g;

    /* renamed from: h */
    public final List<PageMark> f88257h;

    /* renamed from: i */
    public InterfaceC23711x1 f88258i;

    /* renamed from: j */
    public GestureDetector f88259j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.PageView$a */
    public final class C23699a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public PageView f88260a;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            return true;
        }

        public C23699a(PageView pageView) {
            this.f88260a = pageView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            if (PageView.this.f88258i == null) {
                return false;
            }
            PageView.this.f88258i.mo95162f(this.f88260a, e11);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            if (PageView.this.f88258i != null) {
                PageView.this.f88258i.mo95163g(this.f88260a, e11);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            if (PageView.this.f88258i == null) {
                return false;
            }
            PageView.this.f88258i.mo95164h(this.f88260a, e11);
            return true;
        }
    }

    public PageView(Context context) {
        this(context, null);
    }

    public PageView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    private void m95710c(Canvas canvas) {
        PageMark pageMark;
        EpubPage epubPage = this.f88250a;
        if (epubPage == null || epubPage.m95181a() == null || this.f88250a.m95181a().isRecycled() || this.f88251b == null) {
            return;
        }
        if (!C23893r.m97227e(this.f88252c)) {
            Iterator<PageMark> it = this.f88252c.iterator();
            while (it.hasNext()) {
                this.f88251b.mo158003a(this, canvas, it.next());
            }
        }
        if (!C23893r.m97227e(this.f88257h)) {
            Iterator<PageMark> it2 = this.f88257h.iterator();
            while (it2.hasNext()) {
                this.f88251b.mo158003a(this, canvas, it2.next());
            }
        }
        if (!m95719j() || (pageMark = this.f88254e) == null) {
            return;
        }
        this.f88251b.mo158003a(this, canvas, pageMark);
    }

    /* renamed from: k */
    private void m95711k(MotionEvent e11) {
        InterfaceC23711x1 interfaceC23711x1 = this.f88258i;
        if (interfaceC23711x1 != null) {
            interfaceC23711x1.mo95161e(this, e11);
        }
    }

    /* renamed from: m */
    private void m95713m(MotionEvent event) {
        InterfaceC23711x1 interfaceC23711x1 = this.f88258i;
        if (interfaceC23711x1 != null) {
            interfaceC23711x1.mo95157a(this, event);
        }
    }

    @MainThread
    /* renamed from: b */
    public void m95714b(PageMark mark) {
        this.f88252c.add(mark);
    }

    /* renamed from: f */
    public final Bookmark[] m95715f(PageInfo pageInfo) {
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

    @MainThread
    public PageMark getEditMark() {
        return this.f88254e;
    }

    public EpubPage getEpubPage() {
        return this.f88250a;
    }

    @MainThread
    public int getMarkCount() {
        return this.f88252c.size();
    }

    public List<PageMark> getMarkList() {
        return this.f88252c;
    }

    public List<PageMark> getOpenedShareNoteList() {
        return this.f88257h;
    }

    public int getStyle() {
        return this.f88256g;
    }

    /* renamed from: h */
    public void m95717h() {
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f88251b = new C38280k();
        this.f88259j = new GestureDetector(getContext(), new C23699a(this));
    }

    /* renamed from: j */
    public boolean m95719j() {
        return this.f88255f;
    }

    @MainThread
    /* renamed from: n */
    public void m95720n(int index) {
        if (index < 0 || index >= this.f88252c.size()) {
            return;
        }
        this.f88252c.remove(index);
    }

    @MainThread
    /* renamed from: o */
    public void m95721o(PageMark mark) {
        this.f88252c.remove(mark);
    }

    @MainThread
    /* renamed from: p */
    public void m95722p(int index, PageMark mark) {
        if (index < 0 || index >= this.f88252c.size()) {
            return;
        }
        this.f88252c.set(index, mark);
    }

    @MainThread
    public void setEditMark(PageMark editMark) {
        this.f88254e = editMark;
    }

    public void setEpubPage(EpubPage epubPage) {
        this.f88250a = epubPage;
    }

    public void setMarkList(List<PageMark> markList) {
        this.f88252c.clear();
        if (C23893r.m97227e(markList)) {
            return;
        }
        this.f88252c.addAll(markList);
    }

    public void setMarking(boolean marking) {
        this.f88255f = marking;
    }

    public void setPageListener(InterfaceC23711x1 pageListener) {
        this.f88258i = pageListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType != scaleType2) {
            scaleType = scaleType2;
        }
        super.setScaleType(scaleType);
    }

    public void setStyle(int style) {
        this.f88256g = style;
    }

    public PageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f88252c = new ArrayList();
        this.f88253d = new ArrayList();
        this.f88257h = new ArrayList();
        m95717h();
    }

    /* renamed from: l */
    private void m95712l(MotionEvent event) {
        InterfaceC23711x1 interfaceC23711x1;
        if (m95719j() && (interfaceC23711x1 = this.f88258i) != null) {
            interfaceC23711x1.mo95160d(this, event);
        }
    }

    /* renamed from: g */
    public final WordInfo m95716g(int fileId, int offset, int contentId, EpubPage epubPage) {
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

    /* renamed from: i */
    public final boolean m95718i(PageMark pageMark, Bookmark startMark, Bookmark endMark) {
        if (pageMark.getContentId2() >= startMark.contentId && pageMark.getOffset2() >= startMark.offset && pageMark.getOffset2() <= endMark.offset && pageMark.getContentId2() <= endMark.contentId) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            m95710c(canvas);
        } catch (Exception e11) {
            Log.e(f88249k, Log.getStackTraceString(e11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0014  */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    m95712l(event);
                }
            } else {
                m95713m(event);
            }
        } else {
            m95711k(event);
        }
        return this.f88259j.onTouchEvent(event);
    }

    public void setFileIdMarkList(List<PageMark> markList) {
        Bookmark[] bookmarkArrM95715f;
        ParagrahFlagInfo[] paragrahFlagInfoArrNativeGetParagrahByBookmark;
        if (CReader.get().isShowNote()) {
            try {
                this.f88253d.clear();
                if (!C23893r.m97227e(markList)) {
                    this.f88253d.addAll(markList);
                }
                this.f88257h.clear();
                Activity activity = (Activity) getContext();
                if (this.f88250a != null && !C23893r.m97227e(this.f88253d) && !activity.isFinishing() && (bookmarkArrM95715f = m95715f(this.f88250a.m95183c())) != null && bookmarkArrM95715f.length > 0 && (paragrahFlagInfoArrNativeGetParagrahByBookmark = EpubDocument.get().nativeGetParagrahByBookmark(bookmarkArrM95715f[0], bookmarkArrM95715f[1])) != null && paragrahFlagInfoArrNativeGetParagrahByBookmark.length > 0) {
                    for (ParagrahFlagInfo paragrahFlagInfo : paragrahFlagInfoArrNativeGetParagrahByBookmark) {
                        Bookmark paragrahStart = paragrahFlagInfo.getParagrahStart();
                        Bookmark paragrahEnd = paragrahFlagInfo.getParagrahEnd();
                        WordInfo wordInfoM95716g = m95716g(paragrahEnd.fileId, paragrahEnd.offset, paragrahEnd.contentId, this.f88250a);
                        if (wordInfoM95716g != null) {
                            Log.i(f88249k, "paragrahEndWordInfo= " + wordInfoM95716g.toWord());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        int i11 = 0;
                        int i12 = 0;
                        for (int i13 = 0; i13 < markList.size(); i13++) {
                            PageMark pageMark = markList.get(i13);
                            if (m95718i(pageMark, paragrahStart, paragrahEnd) && !TextUtils.isEmpty(pageMark.getNoteCid())) {
                                i11++;
                                sb2.append(pageMark.getNoteCid());
                                if (i13 != markList.size() - 1) {
                                    sb2.append(",");
                                }
                                if (pageMark.getPuid().equalsIgnoreCase(CReader.get().getUserPuid())) {
                                    i12 = 1;
                                }
                            }
                        }
                        if (wordInfoM95716g != null && i11 > 0) {
                            PageMark pageMark2 = new PageMark();
                            pageMark2.setCount(i11);
                            pageMark2.setNoteCids(sb2.toString());
                            pageMark2.setContainSelf(i12);
                            pageMark2.setFileId(paragrahEnd.fileId);
                            pageMark2.setOffset(paragrahEnd.offset);
                            pageMark2.setContentId(paragrahEnd.contentId);
                            this.f88257h.add(pageMark2);
                        }
                    }
                }
            } catch (Exception e11) {
                Log.e(f88249k, Log.getStackTraceString(e11));
            }
        }
    }
}
