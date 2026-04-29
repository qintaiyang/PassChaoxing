package p863pq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Environment;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.C23669p;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.EpubViewModel;
import com.chaoxing.reader.epub.ShowImageActivity;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.PageInfo;
import com.chaoxing.reader.epub.nativeapi.PageTextInfo;
import com.chaoxing.reader.epub.nativeapi.TextLineInfo;
import com.chaoxing.reader.epub.nativeapi.WordInfo;
import com.chaoxing.reader.epub.util.ColorHelper;
import com.chaoxing.reader.epub.widget.BookPageView;
import com.chaoxing.reader.epub.widget.PageView;
import com.chaoxing.reader.util.C23893r;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: pq.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39127c {

    /* renamed from: n */
    public static final int f142259n = 50;

    /* renamed from: o */
    public static final int f142260o = 8;

    /* renamed from: p */
    public static final int f142261p = 16;

    /* renamed from: q */
    public static final int f142262q = 20;

    /* renamed from: r */
    public static final int f142263r = 11;

    /* renamed from: s */
    public static final int f142264s = 5;

    /* renamed from: t */
    public static C39127c f142265t;

    /* renamed from: a */
    public WordInfo f142266a;

    /* renamed from: b */
    public WordInfo f142267b;

    /* renamed from: c */
    public boolean f142268c;

    /* renamed from: d */
    public Paint f142269d;

    /* renamed from: f */
    public final float f142271f;

    /* renamed from: g */
    public final Bitmap f142272g;

    /* renamed from: h */
    public final Bitmap f142273h;

    /* renamed from: i */
    public Rect f142274i;

    /* renamed from: j */
    public Rect f142275j;

    /* renamed from: e */
    public final Path f142270e = new Path();

    /* renamed from: k */
    public float f142276k = 0.0f;

    /* renamed from: l */
    public float f142277l = 0.0f;

    /* renamed from: m */
    public float f142278m = 0.0f;

    /* renamed from: N */
    public void m159307N() {
        this.f142275j = null;
        this.f142274i = null;
    }

    /* renamed from: c */
    public final RectF m159318c(int startX, int startY, int endX, int endY) {
        float f11 = this.f142271f;
        float fMax = Math.max(startY * f11, endY * f11) + 1.0f;
        float f12 = (this.f142271f * 1.0f) + fMax + 0.5f;
        float f13 = this.f142271f;
        return new RectF(startX * f13, fMax, endX * f13, f12);
    }

    /* renamed from: r */
    public int[] m159332r(PageInfo pageInfo) {
        RectF rectFM159317b;
        int[] iArr = new int[2];
        WordInfo wordInfo = this.f142267b;
        if (wordInfo != null) {
            TextLineInfo[] textLineInfoArr = pageInfo.textInfo.lineArr;
            int i11 = wordInfo.lineIndex;
            TextLineInfo textLineInfo = textLineInfoArr[i11];
            WordInfo wordInfo2 = this.f142266a;
            if (wordInfo2.lineIndex == i11) {
                int i12 = wordInfo2.f88098x;
                int i13 = textLineInfo.f88097y;
                rectFM159317b = m159317b(i12, i13, wordInfo.f88098x + wordInfo.width, textLineInfo.height + i13);
            } else {
                WordInfo wordInfoFirstWordInfo = textLineInfo.firstWordInfo();
                int i14 = wordInfoFirstWordInfo.f88098x;
                int i15 = wordInfoFirstWordInfo.f88099y;
                WordInfo wordInfo3 = this.f142267b;
                rectFM159317b = m159317b(i14, i15, wordInfo3.f88098x + wordInfo3.width, wordInfo3.f88099y + wordInfo3.height);
            }
            float f11 = rectFM159317b.right;
            float f12 = rectFM159317b.left;
            iArr[0] = (int) (((f11 - f12) / 2.0f) + f12);
            WordInfo wordInfo4 = this.f142267b;
            iArr[1] = ((int) ((wordInfo4.f88099y + wordInfo4.height) * this.f142271f)) + 30;
        }
        return iArr;
    }

    /* renamed from: w */
    public final WordInfo[] m159337w(TextLineInfo lineInfo, WordInfo word) {
        WordInfo[] wordInfoArr = new WordInfo[2];
        String wordTextString = lineInfo.toWordTextString();
        BreakIterator wordInstance = BreakIterator.getWordInstance(Locale.getDefault());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        wordInstance.setText(wordTextString);
        int iFirst = wordInstance.first();
        int next = wordInstance.next();
        while (true) {
            int i11 = next;
            int i12 = iFirst;
            iFirst = i11;
            if (iFirst == -1) {
                break;
            }
            arrayList.add(wordTextString.substring(i12, iFirst));
            WordInfo[] wordInfoArr2 = new WordInfo[2];
            WordInfo[] wordInfoArr3 = lineInfo.wordArr;
            if (i12 <= 0) {
                i12 = 0;
            }
            wordInfoArr2[0] = wordInfoArr3[i12];
            int i13 = iFirst - 1;
            if (i13 <= wordInfoArr3.length - 1) {
                if (iFirst <= 0) {
                    i13 = iFirst;
                }
                wordInfoArr2[1] = wordInfoArr3[i13];
            }
            arrayList2.add(wordInfoArr2);
            next = wordInstance.next();
        }
        int i14 = 0;
        while (true) {
            if (i14 >= arrayList2.size()) {
                break;
            }
            WordInfo[] wordInfoArr4 = (WordInfo[]) arrayList2.get(i14);
            WordInfo wordInfo = wordInfoArr4[0];
            WordInfo wordInfo2 = wordInfoArr4[1];
            if (m159294A(word, wordInfo) && m159295B(word, wordInfo2)) {
                wordInfoArr = wordInfoArr4;
                break;
            }
            i14++;
        }
        if (wordInfoArr[0] == null && wordInfoArr[1] == null) {
            wordInfoArr[0] = word;
            wordInfoArr[1] = word;
        }
        return wordInfoArr;
    }

    /* renamed from: y */
    public final WordInfo[] m159339y(WordInfo startWord, WordInfo endWord, PageTextInfo pageTextInfo, PageMark mark) {
        WordInfo[] wordInfoArr = new WordInfo[2];
        TextLineInfo[] textLineInfoArr = pageTextInfo.lineArr;
        WordInfo wordInfoFirstWordInfo = textLineInfoArr[0].firstWordInfo();
        WordInfo wordInfoLastWordInfo = textLineInfoArr[textLineInfoArr.length - 1].lastWordInfo();
        if (startWord != null && endWord != null) {
            wordInfoArr[0] = startWord;
            wordInfoArr[1] = endWord;
            return wordInfoArr;
        }
        if (startWord == null && endWord == null) {
            boolean z11 = mark.getFileId() == pageTextInfo.fileId && (wordInfoFirstWordInfo.contentId > mark.getContentId() || (wordInfoFirstWordInfo.contentId == mark.getContentId() && wordInfoFirstWordInfo.offset >= mark.getOffset()));
            boolean z12 = mark.getFileId2() == pageTextInfo.fileId && (wordInfoLastWordInfo.contentId < mark.getContentId2() || (wordInfoLastWordInfo.contentId == mark.getContentId2() && wordInfoLastWordInfo.offset <= mark.getOffset2()));
            if (z11 && z12) {
                wordInfoArr[0] = wordInfoFirstWordInfo;
                wordInfoArr[1] = wordInfoLastWordInfo;
            }
            return wordInfoArr;
        }
        if (startWord != null) {
            wordInfoArr[0] = startWord;
            wordInfoArr[1] = wordInfoLastWordInfo;
            return wordInfoArr;
        }
        wordInfoArr[0] = wordInfoFirstWordInfo;
        wordInfoArr[1] = endWord;
        return wordInfoArr;
    }

    /* renamed from: q */
    public static C39127c m159293q(Context context) {
        if (f142265t == null) {
            f142265t = new C39127c(context.getApplicationContext());
        }
        return f142265t;
    }

    /* renamed from: A */
    public final boolean m159294A(WordInfo w12, WordInfo w22) {
        return w12.offset >= w22.offset && w12.contentId == w22.contentId;
    }

    /* renamed from: B */
    public final boolean m159295B(WordInfo w12, WordInfo w22) {
        return w12.offset <= w22.offset && w12.contentId == w22.contentId;
    }

    /* renamed from: C */
    public final boolean m159296C(float x11, float y11, View view, PageMark pageMark) {
        WordInfo wordInfoM159336v;
        PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : view instanceof BookPageView ? ((BookPageView) view).getEpubPage().m95183c() : null;
        if (pageMark == null || pageInfoM95183c == null || pageInfoM95183c.textInfo == null || (wordInfoM159336v = m159336v(pageMark.getFileId(), pageMark.getOffset(), pageMark.getContentId(), view)) == null) {
            return false;
        }
        RectF rectF = new RectF();
        int i11 = wordInfoM159336v.f88098x;
        int i12 = wordInfoM159336v.width;
        float f11 = this.f142271f;
        rectF.left = (i11 + i12) * f11;
        float f12 = (i11 + i12) * f11;
        float f13 = this.f142276k;
        rectF.right = f12 + (2.0f * f13) + 10.0f;
        rectF.top = (wordInfoM159336v.f88099y * f11) - f13;
        rectF.bottom = ((r0 + wordInfoM159336v.height) * f11) + f13;
        return rectF.contains(x11, y11);
    }

    /* renamed from: D */
    public final boolean m159297D(float x11, float y11, View view, PageMark pageMark) {
        WordInfo wordInfoM159336v;
        PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : view instanceof BookPageView ? ((BookPageView) view).getEpubPage().m95183c() : null;
        if (pageMark == null || pageInfoM95183c == null || pageInfoM95183c.textInfo == null || (wordInfoM159336v = m159336v(pageMark.getFileId(), pageMark.getOffset(), pageMark.getContentId(), view)) == null) {
            return false;
        }
        RectF rectF = new RectF();
        int i11 = wordInfoM159336v.f88098x;
        int i12 = wordInfoM159336v.width;
        float f11 = this.f142271f;
        rectF.left = (i11 + i12) * f11;
        rectF.right = ((i11 + i12) * f11) + this.f142277l + 10.0f;
        int i13 = wordInfoM159336v.f88099y;
        float f12 = this.f142278m;
        rectF.top = (i13 * f11) - (f12 / 2.0f);
        rectF.bottom = ((i13 + wordInfoM159336v.height) * f11) + (f12 / 2.0f);
        return rectF.contains(x11, y11);
    }

    /* renamed from: E */
    public PageMark m159298E(float x11, float y11, View view) {
        List<PageMark> openedShareNoteList = view instanceof PageView ? ((PageView) view).getOpenedShareNoteList() : view instanceof BookPageView ? ((BookPageView) view).getOpenedShareNoteList() : null;
        if (m159299F(openedShareNoteList)) {
            return null;
        }
        for (int i11 = 0; i11 < openedShareNoteList.size(); i11++) {
            PageMark pageMark = openedShareNoteList.get(i11);
            if (m159297D(x11, y11, view, pageMark) || m159296C(x11, y11, view, pageMark)) {
                return pageMark;
            }
        }
        return null;
    }

    /* renamed from: F */
    public final boolean m159299F(Collection collections) {
        return collections == null || collections.isEmpty();
    }

    /* renamed from: G */
    public boolean m159300G() {
        return this.f142268c;
    }

    /* renamed from: H */
    public final boolean m159301H(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentId;
        int i12 = wordInfo2.contentId;
        if (i11 <= i12) {
            return i11 == i12 && wordInfo1.offset >= wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: I */
    public final boolean m159302I(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentId;
        int i12 = wordInfo2.contentId;
        if (i11 >= i12) {
            return i11 == i12 && wordInfo1.offset <= wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: J */
    public PageMark m159303J(float x11, float y11, View view) {
        List<PageMark> markList = view instanceof PageView ? ((PageView) view).getMarkList() : view instanceof BookPageView ? ((BookPageView) view).getMarkList() : null;
        if (m159299F(markList)) {
            return null;
        }
        for (int i11 = 0; i11 < markList.size(); i11++) {
            PageMark pageMark = markList.get(i11);
            if (m159304K(x11, y11, view, pageMark)) {
                return pageMark;
            }
        }
        return null;
    }

    /* renamed from: K */
    public final boolean m159304K(float x11, float y11, View view, PageMark pageMark) {
        PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : view instanceof BookPageView ? ((BookPageView) view).getEpubPage().m95183c() : null;
        if (pageMark != null && pageInfoM95183c != null && pageInfoM95183c.textInfo != null) {
            WordInfo wordInfoM159336v = m159336v(pageMark.getFileId(), pageMark.getOffset(), pageMark.getContentId(), view);
            WordInfo wordInfoM159336v2 = m159336v(pageMark.getFileId(), pageMark.getOffset2(), pageMark.getContentId2(), view);
            PageTextInfo pageTextInfo = pageInfoM95183c.textInfo;
            TextLineInfo[] textLineInfoArr = pageTextInfo.lineArr;
            WordInfo[] wordInfoArrM159339y = m159339y(wordInfoM159336v, wordInfoM159336v2, pageTextInfo, pageMark);
            if (wordInfoArrM159339y != null) {
                wordInfoM159336v = wordInfoArrM159339y[0];
                wordInfoM159336v2 = wordInfoArrM159339y[1];
            }
            if (wordInfoM159336v != null && wordInfoM159336v2 != null) {
                TextLineInfo textLineInfo = textLineInfoArr[wordInfoM159336v.lineIndex];
                TextLineInfo textLineInfo2 = textLineInfoArr[wordInfoM159336v2.lineIndex];
                RectF rectFM159317b = m159317b(wordInfoM159336v.f88098x, wordInfoM159336v.f88099y, textLineInfo.lastWordInfo().f88098x + textLineInfo.lastWordInfo().width, textLineInfo.lastWordInfo().f88099y + textLineInfo.lastWordInfo().height);
                RectF rectFM159317b2 = m159317b(textLineInfo2.firstWordInfo().f88098x, textLineInfo2.firstWordInfo().f88099y, wordInfoM159336v2.f88098x + wordInfoM159336v2.width, wordInfoM159336v2.f88099y + wordInfoM159336v2.height);
                int i11 = textLineInfo2.index;
                int i12 = textLineInfo.index;
                if (i11 == i12) {
                    boolean zContains = m159317b(wordInfoM159336v.f88098x, wordInfoM159336v.f88099y, wordInfoM159336v2.f88098x + wordInfoM159336v2.width, wordInfoM159336v2.f88099y + wordInfoM159336v2.height).contains(x11, y11);
                    if (zContains) {
                        this.f142266a = wordInfoM159336v;
                        this.f142267b = wordInfoM159336v2;
                    }
                    return zContains;
                }
                if (i11 - i12 == 1) {
                    boolean z11 = rectFM159317b.contains(x11, y11) || rectFM159317b2.contains(x11, y11) || m159317b(wordInfoM159336v.f88098x, wordInfoM159336v.f88099y + wordInfoM159336v.height, wordInfoM159336v2.f88098x + wordInfoM159336v2.width, wordInfoM159336v2.f88099y).contains(x11, y11);
                    if (z11) {
                        this.f142266a = wordInfoM159336v;
                        this.f142267b = wordInfoM159336v2;
                    }
                    return z11;
                }
                if (i11 - i12 > 1) {
                    while (i12 <= textLineInfo2.index) {
                        TextLineInfo textLineInfo3 = textLineInfoArr[i12];
                        int i13 = textLineInfo3.firstWordInfo().f88098x;
                        int i14 = textLineInfo3.firstWordInfo().f88099y;
                        if (m159317b(i13, i14, textLineInfo3.width + i13, textLineInfo3.height + i14).contains(x11, y11)) {
                            this.f142266a = wordInfoM159336v;
                            this.f142267b = wordInfoM159336v2;
                            return true;
                        }
                        i12++;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: L */
    public WordInfo[] m159305L(float downX, float downY, PageInfo pageInfo) {
        PageTextInfo pageTextInfo;
        if (pageInfo == null || (pageTextInfo = pageInfo.textInfo) == null) {
            return null;
        }
        WordInfo[] wordInfoArrM159337w = new WordInfo[2];
        for (TextLineInfo textLineInfo : pageTextInfo.lineArr) {
            int i11 = 0;
            while (true) {
                WordInfo[] wordInfoArr = textLineInfo.wordArr;
                if (i11 < wordInfoArr.length) {
                    WordInfo wordInfo = wordInfoArr[i11];
                    float f11 = wordInfo.f88098x;
                    float f12 = this.f142271f;
                    float f13 = f11 * f12;
                    float f14 = (wordInfo.width * f12) + f13;
                    float f15 = wordInfo.f88099y * f12;
                    float f16 = (wordInfo.height * f12) + f15;
                    if (downX >= f13 && downX <= f14 && downY >= f15 && downY <= f16) {
                        wordInfoArrM159337w = m159337w(textLineInfo, wordInfo);
                        break;
                    }
                    i11++;
                }
            }
        }
        return wordInfoArrM159337w;
    }

    /* renamed from: M */
    public final float m159306M(View view) {
        PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : null;
        if (pageInfoM95183c == null) {
            return 0.0f;
        }
        TextLineInfo[] textLineInfoArr = pageInfoM95183c.textInfo.lineArr;
        if (textLineInfoArr.length <= 0) {
            return 0.0f;
        }
        int length = textLineInfoArr.length;
        WordInfo[] wordInfoArr = new WordInfo[length];
        for (int i11 = 0; i11 < textLineInfoArr.length; i11++) {
            wordInfoArr[i11] = textLineInfoArr[i11].firstWordInfo();
        }
        float f11 = wordInfoArr[0].f88098x;
        for (int i12 = 0; i12 < length; i12++) {
            float f12 = wordInfoArr[i12].f88098x;
            if (f12 < f11) {
                f11 = f12;
            }
        }
        return f11;
    }

    /* renamed from: O */
    public boolean m159308O(int x11, int y11) {
        Rect rect = this.f142275j;
        return rect != null && rect.contains(x11, y11);
    }

    /* renamed from: P */
    public boolean m159309P(int x11, int y11) {
        Rect rect = this.f142274i;
        return rect != null && rect.contains(x11, y11);
    }

    /* renamed from: Q */
    public void m159310Q(WordInfo endWord) {
        if (endWord != null) {
            this.f142267b = endWord;
        }
    }

    /* renamed from: R */
    public void m159311R(boolean firstLongSelect) {
        this.f142268c = firstLongSelect;
    }

    /* renamed from: S */
    public void m159312S(WordInfo startWord) {
        if (startWord != null) {
            this.f142266a = startWord;
        }
    }

    /* renamed from: T */
    public void m159313T(WordInfo startWord, WordInfo endWord) {
        if (startWord == null || endWord == null) {
            return;
        }
        this.f142266a = startWord;
        this.f142267b = endWord;
    }

    /* renamed from: V */
    public WordInfo m159315V(float downX, float downY, PageInfo pageInfo, boolean selectEnd) {
        for (TextLineInfo textLineInfo : pageInfo.textInfo.lineArr) {
            for (WordInfo wordInfo : textLineInfo.wordArr) {
                float f11 = wordInfo.f88098x;
                float f12 = this.f142271f;
                float f13 = f11 * f12;
                float f14 = (wordInfo.width * f12) + f13;
                float f15 = wordInfo.f88099y * f12;
                float f16 = (wordInfo.height * f12) + f15;
                float f17 = textLineInfo.lastWordInfo().f88098x * this.f142271f;
                float f18 = textLineInfo.firstWordInfo().f88098x;
                float f19 = this.f142271f;
                float f21 = f18 * f19;
                if (selectEnd) {
                    if (downX >= f13 && downX <= f14 && downY >= f15 && downY <= (wordInfo.height * f19) + f16) {
                        return wordInfo;
                    }
                    if (downX >= f17 && downY >= f15 && downY <= f16) {
                        return textLineInfo.lastWordInfo();
                    }
                    if (downX <= f21 && downY >= f15 && downY <= f16) {
                        return textLineInfo.firstWordInfo();
                    }
                } else {
                    if (downX >= f13 && downX <= f14 && downY >= f15 - (wordInfo.height * f19) && downY <= f16) {
                        return wordInfo;
                    }
                    if (downX >= f17 && downY >= f15 && downY <= f16) {
                        return textLineInfo.lastWordInfo();
                    }
                    if (downX <= f21 && downY >= f15 && downY <= f16) {
                        return textLineInfo.firstWordInfo();
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public final Paint m159316a() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(1.0f);
        paint.setDither(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setFilterBitmap(true);
        return paint;
    }

    /* renamed from: b */
    public final RectF m159317b(int startX, int startY, int endX, int endY) {
        float f11 = this.f142271f;
        return new RectF(startX * f11, startY * f11, endX * f11, (endY + 1) * f11);
    }

    /* renamed from: d */
    public void m159319d(Canvas canvas) {
        if (this.f142266a == null || this.f142267b == null) {
            return;
        }
        Paint paint = new Paint(1);
        Rect rect = new Rect();
        this.f142275j = rect;
        WordInfo wordInfo = this.f142267b;
        float f11 = wordInfo.f88098x + wordInfo.width;
        float f12 = this.f142271f;
        rect.left = (int) (f11 * f12);
        int i11 = (int) ((wordInfo.f88099y + wordInfo.height) * f12);
        rect.top = i11;
        rect.bottom = i11 + this.f142273h.getHeight() + 50;
        Rect rect2 = this.f142275j;
        rect2.right = rect2.left + this.f142273h.getWidth() + 50;
        Bitmap bitmap = this.f142273h;
        Rect rect3 = this.f142275j;
        canvas.drawBitmap(bitmap, rect3.left, rect3.top, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m159320e(View view, Canvas canvas, PageMark pageMark) throws JSONException {
        PageInfo pageInfoM95183c;
        int style;
        PageTextInfo pageTextInfo;
        if (view instanceof PageView) {
            PageView pageView = (PageView) view;
            if (pageView.getEpubPage() != null) {
                pageInfoM95183c = pageView.getEpubPage().m95183c();
                style = pageView.getStyle();
            } else if (view instanceof BookPageView) {
                BookPageView bookPageView = (BookPageView) view;
                if (bookPageView.getEpubPage() != null) {
                    pageInfoM95183c = bookPageView.getEpubPage().m95183c();
                    style = bookPageView.getStyle();
                } else {
                    pageInfoM95183c = null;
                    style = 0;
                }
            }
        }
        if (pageInfoM95183c == null || pageMark.getPuid() == null || !pageMark.getPuid().equalsIgnoreCase(CReader.get().getUserPuid()) || (pageTextInfo = pageInfoM95183c.textInfo) == null) {
            return;
        }
        TextLineInfo[] textLineInfoArr = pageTextInfo.lineArr;
        WordInfo wordInfoM159336v = m159336v(pageMark.getFileId(), pageMark.getOffset(), pageMark.getContentId(), view);
        WordInfo wordInfoM159336v2 = m159336v(pageMark.getFileId(), pageMark.getOffset2(), pageMark.getContentId2(), view);
        WordInfo[] wordInfoArrM159339y = m159339y(wordInfoM159336v, wordInfoM159336v2, pageInfoM95183c.textInfo, pageMark);
        if (wordInfoArrM159339y != null) {
            wordInfoM159336v = wordInfoArrM159339y[0];
            wordInfoM159336v2 = wordInfoArrM159339y[1];
        }
        if (wordInfoM159336v == null || wordInfoM159336v2 == null) {
            return;
        }
        TextLineInfo textLineInfo = textLineInfoArr[wordInfoM159336v.lineIndex];
        TextLineInfo textLineInfo2 = textLineInfoArr[wordInfoM159336v2.lineIndex];
        for (int i11 = textLineInfo.index; i11 <= textLineInfo2.index; i11++) {
            TextLineInfo textLineInfo3 = textLineInfoArr[i11];
            WordInfo wordInfoFirstWordInfo = textLineInfo3.firstWordInfo();
            WordInfo wordInfoLastWordInfo = textLineInfo3.lastWordInfo();
            JSONObject jSONObject = new JSONObject(pageMark.getMark());
            int iM159328m = m159328m(view.getContext(), C23502R.color.lib_reader_color_selector_light_red);
            if (jSONObject.has(ColorHelper.f88171a)) {
                iM159328m = jSONObject.getInt(ColorHelper.f88171a);
            }
            this.f142269d.setColor(m159335u(view.getContext(), style, iM159328m));
            int i12 = textLineInfo.index;
            if (i11 == i12 && i12 == textLineInfo2.index) {
                int i13 = wordInfoM159336v.f88098x;
                int i14 = textLineInfo.f88097y;
                int i15 = textLineInfo.height;
                RectF rectFM159318c = m159318c(i13, i14 + i15, wordInfoM159336v2.f88098x + wordInfoM159336v2.width, i14 + i15);
                float f11 = rectFM159318c.left;
                float f12 = rectFM159318c.top;
                canvas.drawLine(f11, f12, rectFM159318c.right, f12, this.f142269d);
            } else if (i11 == textLineInfo2.index) {
                int i16 = wordInfoFirstWordInfo.f88098x;
                int i17 = textLineInfo2.f88097y;
                int i18 = textLineInfo2.height;
                RectF rectFM159318c2 = m159318c(i16, i17 + i18, wordInfoM159336v2.f88098x + wordInfoM159336v2.width, i17 + i18);
                float f13 = rectFM159318c2.left;
                float f14 = rectFM159318c2.top;
                canvas.drawLine(f13, f14, rectFM159318c2.right, f14, this.f142269d);
            } else if (i11 == i12) {
                int i19 = wordInfoM159336v.f88098x;
                int i21 = textLineInfo.f88097y;
                int i22 = textLineInfo.height;
                RectF rectFM159318c3 = m159318c(i19, i21 + i22, wordInfoLastWordInfo.f88098x + wordInfoLastWordInfo.width, i21 + i22);
                float f15 = rectFM159318c3.left;
                float f16 = rectFM159318c3.top;
                canvas.drawLine(f15, f16, rectFM159318c3.right, f16, this.f142269d);
            } else {
                int i23 = wordInfoFirstWordInfo.f88098x;
                int i24 = textLineInfo3.f88097y;
                int i25 = textLineInfo3.height;
                RectF rectFM159318c4 = m159318c(i23, i24 + i25, wordInfoLastWordInfo.f88098x + wordInfoLastWordInfo.width, i24 + i25);
                float f17 = rectFM159318c4.left;
                float f18 = rectFM159318c4.top;
                canvas.drawLine(f17, f18, rectFM159318c4.right, f18, this.f142269d);
            }
        }
    }

    /* renamed from: f */
    public void m159321f(View view, Canvas canvas, PageMark pageMark) {
        int style;
        if (this.f142267b == null || this.f142266a == null) {
            return;
        }
        try {
            if (view instanceof PageView) {
                PageView pageView = (PageView) view;
                pageInfoM95183c = pageView.getEpubPage() != null ? pageView.getEpubPage().m95183c() : null;
                style = pageView.getStyle();
            } else if (view instanceof BookPageView) {
                BookPageView bookPageView = (BookPageView) view;
                pageInfoM95183c = bookPageView.getEpubPage() != null ? bookPageView.getEpubPage().m95183c() : null;
                style = bookPageView.getStyle();
            } else {
                style = 0;
            }
            if (pageInfoM95183c != null) {
                this.f142266a = m159336v(pageMark.getFileId(), pageMark.getOffset(), pageMark.getContentId(), view);
                this.f142267b = m159336v(pageMark.getFileId(), pageMark.getOffset2(), pageMark.getContentId2(), view);
                Paint paintM159316a = m159316a();
                if (style == 3) {
                    paintM159316a.setColor(Color.argb(100, 90, 108, 128));
                } else {
                    paintM159316a.setColor(Color.argb(100, 0, 255, 255));
                }
                this.f142270e.reset();
                TextLineInfo[] textLineInfoArr = pageInfoM95183c.textInfo.lineArr;
                TextLineInfo textLineInfo = textLineInfoArr[this.f142266a.lineIndex];
                TextLineInfo textLineInfo2 = textLineInfoArr[this.f142267b.lineIndex];
                int i11 = textLineInfo2.index;
                int i12 = textLineInfo.index;
                if (i11 >= i12) {
                    while (true) {
                        int i13 = textLineInfo2.index;
                        if (i12 > i13) {
                            break;
                        }
                        TextLineInfo textLineInfo3 = pageInfoM95183c.textInfo.lineArr[i12];
                        int i14 = textLineInfo.index;
                        if (i12 == i14 && i14 == i13) {
                            int i15 = this.f142266a.f88098x;
                            int i16 = textLineInfo.f88097y;
                            WordInfo wordInfo = this.f142267b;
                            this.f142270e.addRect(m159317b(i15, i16, wordInfo.f88098x + wordInfo.width, textLineInfo.height + i16), Path.Direction.CCW);
                        } else if (i12 == i14) {
                            this.f142270e.addRect(m159317b(this.f142266a.f88098x, textLineInfo.f88097y, textLineInfo.lastWordInfo().f88098x + textLineInfo.lastWordInfo().width, textLineInfo.f88097y + textLineInfo.height), Path.Direction.CCW);
                        } else if (i12 == i13) {
                            int i17 = textLineInfo2.firstWordInfo().f88098x;
                            int i18 = textLineInfo2.f88097y;
                            WordInfo wordInfo2 = this.f142267b;
                            this.f142270e.addRect(m159317b(i17, i18, wordInfo2.f88098x + wordInfo2.width, textLineInfo2.height + i18), Path.Direction.CCW);
                        } else {
                            this.f142270e.addRect(m159317b(textLineInfo3.firstWordInfo().f88098x, textLineInfo3.f88097y, textLineInfo3.lastWordInfo().f88098x + textLineInfo3.lastWordInfo().width, textLineInfo3.f88097y + textLineInfo3.height), Path.Direction.CCW);
                        }
                        i12++;
                    }
                }
                canvas.drawPath(this.f142270e, paintM159316a);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public final void m159323h(Canvas canvas, WordInfo wordInfo, PageMark mark) {
        if (wordInfo == null) {
            return;
        }
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        if (mark.isContainSelf() == 1) {
            paint.setColor(Color.parseColor("#83cbfa"));
        } else {
            paint.setColor(Color.parseColor("#999999"));
        }
        TextPaint textPaint = new TextPaint();
        float f11 = this.f142271f;
        this.f142276k = 8.0f * f11;
        float f12 = 11.0f * f11;
        this.f142277l = 20.0f * f11;
        this.f142278m = f11 * 16.0f;
        String strValueOf = mark.getCount() > 99 ? "99+" : String.valueOf(mark.getCount());
        float f13 = wordInfo.f88098x + wordInfo.width;
        float f14 = this.f142271f;
        float f15 = this.f142276k;
        float f16 = (f13 * f14) + f15 + 5.0f;
        float f17 = (((wordInfo.f88099y + wordInfo.height) * f14) - f15) - 5.0f;
        if (mark.getCount() < 10) {
            canvas.drawCircle(f16, f17, this.f142276k, paint);
            textPaint.setTextSize(f12);
            float fMeasureText = f16 - (textPaint.measureText(strValueOf) / 2.0f);
            float fDescent = f17 - ((textPaint.descent() + textPaint.ascent()) / 2.0f);
            textPaint.setColor(-1);
            canvas.drawText(strValueOf, fMeasureText, fDescent, textPaint);
            return;
        }
        RectF rectF = new RectF();
        float f18 = this.f142276k;
        rectF.left = f16 - f18;
        rectF.right = (f16 + this.f142277l) - f18;
        float f19 = this.f142278m;
        rectF.bottom = (f19 / 2.0f) + f17;
        rectF.top = f17 - (f19 / 2.0f);
        canvas.drawRoundRect(rectF, f19 / 2.0f, f19 / 2.0f, paint);
        if (mark.getCount() > 99) {
            f12 -= 5.0f;
        }
        textPaint.setTextSize(f12);
        float f21 = rectF.left;
        float fMeasureText2 = f21 + (((rectF.right - f21) - textPaint.measureText(strValueOf)) / 2.0f);
        float f22 = rectF.top;
        float fDescent2 = (f22 + ((rectF.bottom - f22) / 2.0f)) - ((textPaint.descent() + textPaint.ascent()) / 2.0f);
        textPaint.setColor(-1);
        canvas.drawText(strValueOf, fMeasureText2, fDescent2, textPaint);
    }

    /* renamed from: i */
    public void m159324i(Canvas canvas) {
        if (this.f142266a == null || this.f142267b == null) {
            return;
        }
        Paint paint = new Paint(1);
        Rect rect = new Rect();
        this.f142274i = rect;
        rect.left = (int) ((this.f142266a.f88098x * this.f142271f) - this.f142272g.getWidth());
        this.f142274i.top = (int) ((this.f142266a.f88099y * this.f142271f) - this.f142272g.getHeight());
        Rect rect2 = this.f142274i;
        rect2.bottom = rect2.top + this.f142272g.getHeight() + 50;
        Rect rect3 = this.f142274i;
        rect3.right = rect3.left + this.f142272g.getWidth() + 50;
        Bitmap bitmap = this.f142272g;
        Rect rect4 = this.f142274i;
        canvas.drawBitmap(bitmap, rect4.left, rect4.top, paint);
    }

    /* renamed from: k */
    public int[] m159326k(PageInfo pageInfo) {
        int i11 = this.f142267b.lineIndex;
        int i12 = this.f142266a.lineIndex;
        int i13 = (((i11 - i12) / 2) + i12) - 1;
        int i14 = ((i11 - i12) / 2) + i12;
        TextLineInfo[] textLineInfoArr = pageInfo.textInfo.lineArr;
        TextLineInfo textLineInfo = textLineInfoArr[i13];
        TextLineInfo textLineInfo2 = textLineInfoArr[i14];
        if (textLineInfo.width < textLineInfo2.width) {
            textLineInfo = textLineInfo2;
        }
        WordInfo wordInfoFirstWordInfo = textLineInfo.firstWordInfo();
        WordInfo wordInfoLastWordInfo = textLineInfo.lastWordInfo();
        RectF rectFM159317b = m159317b(wordInfoFirstWordInfo.f88098x, wordInfoFirstWordInfo.f88099y, wordInfoLastWordInfo.f88098x + wordInfoLastWordInfo.width, wordInfoLastWordInfo.f88099y + wordInfoLastWordInfo.height);
        float f11 = rectFM159317b.right;
        float f12 = rectFM159317b.left;
        return new int[]{(int) (((f11 - f12) / 2.0f) + f12), (int) (textLineInfo.f88097y * this.f142271f)};
    }

    /* renamed from: n */
    public float m159329n() {
        return this.f142271f;
    }

    /* renamed from: o */
    public int[] m159330o() {
        WordInfo wordInfo;
        WordInfo wordInfo2 = this.f142266a;
        if (wordInfo2 == null || (wordInfo = this.f142267b) == null) {
            return null;
        }
        return new int[]{wordInfo2.lineIndex, wordInfo.lineIndex};
    }

    /* renamed from: p */
    public int[] m159331p(PageInfo pageInfo) {
        RectF rectFM159317b;
        TextLineInfo[] textLineInfoArr = pageInfo.textInfo.lineArr;
        WordInfo wordInfo = this.f142266a;
        int i11 = wordInfo.lineIndex;
        TextLineInfo textLineInfo = textLineInfoArr[i11];
        WordInfo wordInfo2 = this.f142267b;
        if (i11 == wordInfo2.lineIndex) {
            int i12 = wordInfo.f88098x;
            int i13 = textLineInfo.f88097y;
            rectFM159317b = m159317b(i12, i13, wordInfo2.f88098x + wordInfo2.width, textLineInfo.height + i13);
        } else {
            rectFM159317b = m159317b(wordInfo.f88098x, textLineInfo.f88097y, textLineInfo.lastWordInfo().f88098x + textLineInfo.lastWordInfo().width, textLineInfo.f88097y + textLineInfo.height);
        }
        float f11 = rectFM159317b.right;
        float f12 = rectFM159317b.left;
        return new int[]{(int) (((f11 - f12) / 2.0f) + f12), (int) (this.f142266a.f88099y * this.f142271f)};
    }

    /* renamed from: s */
    public final String m159333s(TextLineInfo lineInfo, boolean firstLine, boolean lastLine, boolean firstLineIndent, boolean needNewLines) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (!firstLine || !lastLine) {
            if (!firstLine) {
                if (!lastLine) {
                    WordInfo wordInfo = lineInfo.wordArr[r5.length - 1];
                    while (true) {
                        WordInfo[] wordInfoArr = lineInfo.wordArr;
                        if (i11 >= wordInfoArr.length) {
                            break;
                        }
                        WordInfo wordInfo2 = wordInfoArr[i11];
                        if (m159302I(wordInfo2, wordInfo)) {
                            if (i11 == 0 && firstLineIndent) {
                                sb2.append("\n\u3000");
                            }
                            sb2.append(wordInfo2.toWord());
                        }
                        i11++;
                    }
                } else {
                    while (true) {
                        WordInfo[] wordInfoArr2 = lineInfo.wordArr;
                        if (i11 >= wordInfoArr2.length) {
                            break;
                        }
                        WordInfo wordInfo3 = wordInfoArr2[i11];
                        if (m159302I(wordInfo3, this.f142267b)) {
                            if (i11 == 0 && firstLineIndent) {
                                sb2.append("\n\u3000");
                            }
                            sb2.append(wordInfo3.toWord());
                        }
                        i11++;
                    }
                }
            } else {
                while (true) {
                    WordInfo[] wordInfoArr3 = lineInfo.wordArr;
                    if (i11 >= wordInfoArr3.length) {
                        break;
                    }
                    WordInfo wordInfo4 = wordInfoArr3[i11];
                    if (m159301H(wordInfo4, this.f142266a)) {
                        int i12 = this.f142266a.offset;
                        if (i11 == i12 && firstLineIndent && needNewLines) {
                            sb2.append("\n\u3000");
                        } else if (i11 == i12 && firstLineIndent) {
                            sb2.append("\u3000");
                        }
                        sb2.append(wordInfo4.toWord());
                    }
                    i11++;
                }
            }
        } else {
            while (true) {
                WordInfo[] wordInfoArr4 = lineInfo.wordArr;
                if (i11 >= wordInfoArr4.length) {
                    break;
                }
                WordInfo wordInfo5 = wordInfoArr4[i11];
                if (m159301H(wordInfo5, this.f142266a) && m159302I(wordInfo5, this.f142267b)) {
                    sb2.append(wordInfo5.toWord());
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: t */
    public String m159334t(View view) {
        TextLineInfo textLineInfo;
        StringBuilder sb2 = new StringBuilder();
        if (this.f142266a != null && this.f142267b != null) {
            float fM159306M = m159306M(view);
            PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : view instanceof BookPageView ? ((BookPageView) view).getEpubPage().m95183c() : null;
            if (pageInfoM95183c == null) {
                return "";
            }
            TextLineInfo[] textLineInfoArr = pageInfoM95183c.textInfo.lineArr;
            TextLineInfo textLineInfo2 = textLineInfoArr[this.f142266a.lineIndex];
            TextLineInfo textLineInfo3 = textLineInfoArr[this.f142267b.lineIndex];
            if (textLineInfo2 != null && textLineInfo3 != null) {
                int i11 = textLineInfo2.index;
                while (i11 <= textLineInfo3.index) {
                    TextLineInfo textLineInfo4 = textLineInfoArr[i11];
                    boolean z11 = ((float) textLineInfo4.firstWordInfo().f88098x) > fM159306M;
                    int i12 = textLineInfo2.index;
                    if (i11 == i12 && i12 == textLineInfo3.index) {
                        sb2.append(m159333s(textLineInfo3, true, true, z11, sb2.toString().contains("\u3000")));
                        textLineInfo = textLineInfo3;
                    } else if (i11 == textLineInfo3.index) {
                        textLineInfo = textLineInfo3;
                        sb2.append(m159333s(textLineInfo3, false, true, z11, sb2.toString().contains("\u3000")));
                    } else {
                        textLineInfo = textLineInfo3;
                        if (i11 == i12) {
                            sb2.append(m159333s(textLineInfo2, true, false, z11, sb2.toString().contains("\u3000")));
                        } else {
                            sb2.append(m159333s(textLineInfo4, false, false, z11, sb2.toString().contains("\u3000")));
                        }
                    }
                    i11++;
                    textLineInfo3 = textLineInfo;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: v */
    public final WordInfo m159336v(int fileId, int offset, int contentId, View view) {
        PageTextInfo pageTextInfo;
        WordInfo wordInfo = null;
        PageInfo pageInfoM95183c = view instanceof PageView ? ((PageView) view).getEpubPage().m95183c() : view instanceof BookPageView ? ((BookPageView) view).getEpubPage().m95183c() : null;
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

    /* renamed from: x */
    public final void m159338x(Context context, String filePath) {
        Intent intent = new Intent(context, (Class<?>) ShowImageActivity.class);
        intent.putExtra("filePath", filePath);
        intent.addFlags(268435456);
        context.startActivity(intent);
        ((Activity) context).overridePendingTransition(C23502R.anim.lib_reader_popup_alpha_in, C23502R.anim.lib_reader_popup_alpha_out);
    }

    /* renamed from: z */
    public final void m159340z() {
        if (this.f142269d == null) {
            Paint paintM159316a = m159316a();
            this.f142269d = paintM159316a;
            paintM159316a.setStrokeWidth((this.f142271f * 1.0f) + 0.5f);
        }
    }

    public C39127c(Context context) {
        this.f142271f = context.getResources().getDisplayMetrics().density;
        this.f142272g = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C23502R.mipmap.lib_reader_select_handle_start);
        this.f142273h = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C23502R.mipmap.lib_reader_select_handle_end);
        m159340z();
    }

    /* renamed from: U */
    public void m159314U(Context context, String filePath) throws IOException {
        byte[] bArrNativeGetImageByPath = EpubDocument.get().nativeGetImageByPath(filePath);
        if (bArrNativeGetImageByPath != null) {
            try {
                File file = new File(Environment.getExternalStorageDirectory(), "chaoxing/iLibrary/tempImg/tempReaderImage.bmp");
                File parentFile = file.getParentFile();
                if (!parentFile.isDirectory()) {
                    parentFile.mkdirs();
                }
                if (file.isFile()) {
                    file.delete();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(bArrNativeGetImageByPath);
                fileOutputStream.close();
                m159338x(context, file.getAbsolutePath());
            } catch (IOException e11) {
                Log.e("PageMarkUtils", Log.getStackTraceString(e11));
            }
        }
    }

    /* renamed from: g */
    public void m159322g(View view, Canvas canvas, PageMark mark) {
        m159323h(canvas, m159336v(mark.getFileId(), mark.getOffset(), mark.getContentId(), view), mark);
    }

    /* renamed from: j */
    public Bookmark m159325j(String uri) {
        if (C23893r.m97225c(uri)) {
            return null;
        }
        return EpubDocument.get().nativeGetBookmarkByLink(uri);
    }

    /* renamed from: l */
    public String m159327l(EpubViewModel viewModel, EpubPage page) {
        String str;
        C23669p c23669pM95276u = viewModel.m95276u();
        Catalog catalogM95569f = c23669pM95276u.m95569f(page);
        if (catalogM95569f != null) {
            str = catalogM95569f.title;
        } else {
            str = null;
        }
        if (str == null) {
            return c23669pM95276u.m95567d().getTitle();
        }
        return str;
    }

    /* renamed from: m */
    public final int m159328m(Context context, int resId) {
        return context.getResources().getColor(resId);
    }

    /* renamed from: u */
    public final int m159335u(Context context, int style, int colorIndex) {
        return m159328m(context.getApplicationContext(), ColorHelper.m95627a(style, colorIndex));
    }
}
