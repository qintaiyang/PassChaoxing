package com.chaoxing.reader.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.dao.C6826a;
import com.chaoxing.document.BookNote;
import com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i;
import com.chaoxing.reader.bookreader.C23509b;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.document.LineInfo;
import com.chaoxing.reader.document.PageWordInfo;
import com.chaoxing.reader.document.WordInfo;
import com.chaoxing.reader.note.DynamicImageView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookView extends View {

    /* renamed from: T */
    public static final String f89754T = "BookView";

    /* renamed from: U */
    public static final int f89755U = 15;

    /* renamed from: V */
    public static final int f89756V = 20;

    /* renamed from: A */
    public Bitmap f89757A;

    /* renamed from: B */
    public Bitmap f89758B;

    /* renamed from: C */
    public Rect f89759C;

    /* renamed from: D */
    public Rect f89760D;

    /* renamed from: E */
    public int f89761E;

    /* renamed from: F */
    public int f89762F;

    /* renamed from: G */
    public boolean f89763G;

    /* renamed from: H */
    public boolean f89764H;

    /* renamed from: I */
    public int f89765I;

    /* renamed from: J */
    public float f89766J;

    /* renamed from: K */
    public float f89767K;

    /* renamed from: L */
    public float f89768L;

    /* renamed from: M */
    public float f89769M;

    /* renamed from: N */
    public DynamicImageView f89770N;

    /* renamed from: O */
    public boolean f89771O;

    /* renamed from: P */
    public boolean f89772P;

    /* renamed from: Q */
    public boolean f89773Q;

    /* renamed from: R */
    public Paint f89774R;

    /* renamed from: S */
    public boolean f89775S;

    /* renamed from: a */
    public PageWordInfo f89776a;

    /* renamed from: b */
    public C23512e f89777b;

    /* renamed from: c */
    public AbstractGestureDetectorOnGestureListenerC23516i f89778c;

    /* renamed from: d */
    public int f89779d;

    /* renamed from: e */
    public int f89780e;

    /* renamed from: f */
    public C23509b f89781f;

    /* renamed from: g */
    public boolean f89782g;

    /* renamed from: h */
    public boolean f89783h;

    /* renamed from: i */
    public boolean f89784i;

    /* renamed from: j */
    public float f89785j;

    /* renamed from: k */
    public C6826a f89786k;

    /* renamed from: l */
    public List<WordInfo> f89787l;

    /* renamed from: m */
    public List<WordInfo> f89788m;

    /* renamed from: n */
    public List<BookNote> f89789n;

    /* renamed from: o */
    public int f89790o;

    /* renamed from: p */
    public List<WordInfo> f89791p;

    /* renamed from: q */
    public List<WordInfo> f89792q;

    /* renamed from: r */
    public List<WordInfo> f89793r;

    /* renamed from: s */
    public List<WordInfo> f89794s;

    /* renamed from: t */
    public WordInfo f89795t;

    /* renamed from: u */
    public WordInfo f89796u;

    /* renamed from: v */
    public int f89797v;

    /* renamed from: w */
    public InterfaceC23904b f89798w;

    /* renamed from: x */
    public Path f89799x;

    /* renamed from: y */
    public List<Path> f89800y;

    /* renamed from: z */
    public Path f89801z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MergeLine {
        Normal,
        SelectAreaContainsLine,
        LineContainsSelectArea,
        MergeFront,
        MergeBack,
        MergeFrontBack
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Mode {
        Normal,
        SelectText,
        MoveSelectBack,
        MoveSelectForward
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Thumb {
        LEFT,
        RIGHT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.view.BookView$a */
    public class C23903a extends Thread {
        public C23903a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList<BookNote> arrayListM24990g = BookView.this.f89786k.m24990g(BookView.this.f89777b.f87412j, BookView.this.f89776a.fileID);
            if (arrayListM24990g == null || arrayListM24990g.isEmpty()) {
                return;
            }
            BookView.this.setBookNotes(arrayListM24990g);
            for (int i11 = 0; i11 < arrayListM24990g.size(); i11++) {
                if (arrayListM24990g.get(i11) != null) {
                    BookView bookView = BookView.this;
                    WordInfo wordInfoM97301J = bookView.m97301J(bookView.f89776a, r2.getbOffset(), r2.getbContentId());
                    BookView bookView2 = BookView.this;
                    BookView.this.m97343o0(wordInfoM97301J, bookView2.m97301J(bookView2.f89776a, r2.geteOffset(), r2.geteContentId()));
                }
            }
            BookView.this.m97327g0(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.view.BookView$b */
    public interface InterfaceC23904b {
        /* renamed from: a */
        void m97357a(MotionEvent e11, boolean isClick, BookNote bookNote);
    }

    public BookView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89787l = new ArrayList();
        this.f89788m = new ArrayList();
        this.f89789n = new ArrayList();
        this.f89790o = MergeLine.Normal.ordinal();
        this.f89791p = new ArrayList();
        this.f89792q = new ArrayList();
        this.f89793r = new ArrayList();
        this.f89794s = new ArrayList();
        this.f89797v = Mode.Normal.ordinal();
        this.f89799x = new Path();
        this.f89800y = new ArrayList();
        this.f89801z = new Path();
        this.f89771O = false;
        this.f89772P = false;
        m97303L();
    }

    /* renamed from: G */
    public static Bitmap m97288G(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* renamed from: J */
    public final WordInfo m97301J(PageWordInfo pageWordInfo, long offset, long contentId) {
        WordInfo wordInfo = null;
        if (pageWordInfo == null) {
            return null;
        }
        for (int i11 = 0; i11 < pageWordInfo.getLines().length; i11++) {
            LineInfo lineInfo = pageWordInfo.lines[i11];
            int i12 = 0;
            while (true) {
                WordInfo[] wordInfoArr = lineInfo.words;
                if (i12 >= wordInfoArr.length) {
                    break;
                }
                WordInfo wordInfo2 = wordInfoArr[i12];
                if (wordInfo2 != null && wordInfo2.offset == offset && wordInfo2.contentID == contentId) {
                    wordInfo = wordInfo2;
                    break;
                }
                i12++;
            }
        }
        return wordInfo;
    }

    /* renamed from: X */
    public final boolean m97315X() {
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
            WordInfo wordInfo = this.f89787l.get(i11);
            WordInfo wordInfo2 = this.f89788m.get(i11);
            WordInfo wordInfo3 = this.f89795t;
            int i12 = wordInfo3.contentID;
            int i13 = wordInfo.contentID;
            z11 = i12 > i13 || (i12 == i13 && wordInfo3.offset >= wordInfo.offset);
            WordInfo wordInfo4 = this.f89796u;
            int i14 = wordInfo4.contentID;
            int i15 = wordInfo2.contentID;
            z12 = i14 < i15 || (i14 == i15 && wordInfo4.offset <= wordInfo2.offset);
            if (z11 && z12) {
                break;
            }
        }
        float f11 = this.f89795t.f87555x;
        float f12 = this.f89785j;
        boolean zM97321d0 = m97321d0(f11 * f12, r1.f87556y * f12);
        WordInfo wordInfo5 = this.f89796u;
        float f13 = wordInfo5.f87555x;
        float f14 = this.f89785j;
        return zM97321d0 && m97321d0(f13 * f14, ((float) wordInfo5.f87556y) * f14) && z11 && z12;
    }

    /* renamed from: e0 */
    public final boolean m97323e0(float x11, float y11, WordInfo mMoveFrontWordInfo, WordInfo mLastWordInfo) {
        PageWordInfo pageWordInfo;
        if (mMoveFrontWordInfo != null && mLastWordInfo != null && (pageWordInfo = this.f89776a) != null && pageWordInfo.getLines().length > 0) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[mMoveFrontWordInfo.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[mLastWordInfo.lineIndex];
            RectF rectFM97336l = m97336l(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y, lineInfo.lastWordInfo().f87555x + lineInfo.lastWordInfo().width, lineInfo.lastWordInfo().f87556y + lineInfo.lastWordInfo().height);
            RectF rectFM97336l2 = m97336l(lineInfo2.firstWordInfo().f87555x, lineInfo2.firstWordInfo().f87556y, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y + mLastWordInfo.height);
            int i11 = lineInfo2.index;
            int i12 = lineInfo.index;
            if (i11 == i12) {
                return m97336l(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y + mLastWordInfo.height).contains(x11, y11);
            }
            if (i11 - i12 == 1) {
                return rectFM97336l.contains(x11, y11) || rectFM97336l2.contains(x11, y11);
            }
            if (i11 - i12 > 1) {
                LineInfo[] lineInfoArr2 = this.f89776a.lines;
                LineInfo lineInfo3 = lineInfoArr2[mMoveFrontWordInfo.lineIndex + 1];
                LineInfo lineInfo4 = lineInfoArr2[mLastWordInfo.lineIndex - 1];
                return rectFM97336l.contains(x11, y11) || rectFM97336l2.contains(x11, y11) || m97336l(lineInfo3.firstWordInfo().f87555x, lineInfo3.firstWordInfo().f87556y, lineInfo4.lastWordInfo().f87555x + lineInfo4.lastWordInfo().width, lineInfo4.lastWordInfo().f87556y + lineInfo4.lastWordInfo().height).contains(x11, y11);
            }
        }
        return false;
    }

    public int[] getLastLinePoint() {
        RectF rectFM97336l;
        int[] iArr = new int[2];
        WordInfo wordInfo = this.f89796u;
        if (wordInfo != null) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            int i11 = wordInfo.lineIndex;
            LineInfo lineInfo = lineInfoArr[i11];
            WordInfo wordInfo2 = this.f89795t;
            if (wordInfo2.lineIndex == i11) {
                rectFM97336l = m97336l(wordInfo2.f87555x, wordInfo2.f87556y, wordInfo.f87555x + wordInfo.width, wordInfo.f87556y + wordInfo.height);
            } else {
                WordInfo wordInfoFirstWordInfo = lineInfo.firstWordInfo();
                int i12 = wordInfoFirstWordInfo.f87555x;
                int i13 = wordInfoFirstWordInfo.f87556y;
                WordInfo wordInfo3 = this.f89796u;
                rectFM97336l = m97336l(i12, i13, wordInfo3.f87555x + wordInfo3.width, wordInfo3.f87556y + wordInfo3.height);
            }
            float f11 = rectFM97336l.right;
            float f12 = rectFM97336l.left;
            iArr[0] = (int) (((f11 - f12) / 2.0f) + f12);
            WordInfo wordInfo4 = this.f89796u;
            iArr[1] = ((int) ((wordInfo4.f87556y + wordInfo4.height) * this.f89785j)) + 30;
        }
        return iArr;
    }

    /* renamed from: h */
    public final boolean m97328h(float x11, float y11, WordInfo mMoveFrontWordInfo, WordInfo mLastWordInfo) {
        PageWordInfo pageWordInfo;
        if (mMoveFrontWordInfo != null && mLastWordInfo != null && (pageWordInfo = this.f89776a) != null && pageWordInfo.getLines().length > 0) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[mMoveFrontWordInfo.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[mLastWordInfo.lineIndex];
            RectF rectFM97336l = m97336l(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y, lineInfo.lastWordInfo().f87555x + lineInfo.lastWordInfo().width, lineInfo.lastWordInfo().f87556y + lineInfo.lastWordInfo().height);
            RectF rectFM97336l2 = m97336l(lineInfo2.firstWordInfo().f87555x, lineInfo2.firstWordInfo().f87556y, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y + mLastWordInfo.height);
            int i11 = lineInfo2.index;
            int i12 = lineInfo.index;
            if (i11 == i12) {
                boolean zContains = m97336l(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y + mLastWordInfo.height).contains(x11, y11);
                if (zContains) {
                    this.f89795t = mMoveFrontWordInfo;
                    this.f89796u = mLastWordInfo;
                }
                return zContains;
            }
            if (i11 - i12 == 1) {
                z = rectFM97336l.contains(x11, y11) || rectFM97336l2.contains(x11, y11) || m97336l(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y + mMoveFrontWordInfo.height, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y).contains(x11, y11);
                if (z) {
                    this.f89795t = mMoveFrontWordInfo;
                    this.f89796u = mLastWordInfo;
                }
                return z;
            }
            if (i11 - i12 > 1) {
                LineInfo[] lineInfoArr2 = this.f89776a.lines;
                LineInfo lineInfo3 = lineInfoArr2[mMoveFrontWordInfo.lineIndex + 1];
                LineInfo lineInfo4 = lineInfoArr2[mLastWordInfo.lineIndex - 1];
                int iMax = Math.max(lineInfo3.Width, lineInfo4.Width);
                int i13 = lineInfo3.firstWordInfo().f87556y;
                int iMax2 = Math.max(lineInfo3.firstWordInfo().f87555x, lineInfo4.firstWordInfo().f87555x);
                z = rectFM97336l.contains(x11, y11) || rectFM97336l2.contains(x11, y11) || m97336l(iMax2, i13, iMax + iMax2, lineInfo4.lastWordInfo().f87556y).contains(x11, y11);
                if (z) {
                    this.f89795t = mMoveFrontWordInfo;
                    this.f89796u = mLastWordInfo;
                }
            }
        }
        return z;
    }

    /* renamed from: i */
    public final void m97330i() {
        for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
            WordInfo wordInfo = this.f89787l.get(i11);
            WordInfo wordInfo2 = this.f89788m.get(i11);
            if (m97310S(this.f89795t, wordInfo) && m97313V(this.f89796u, wordInfo2)) {
                this.f89791p.add(wordInfo);
                this.f89792q.add(wordInfo2);
            }
        }
    }

    /* renamed from: j0 */
    public void m97333j0() {
        this.f89795t = null;
        this.f89796u = null;
        this.f89801z.reset();
        this.f89787l.clear();
        this.f89788m.clear();
        m97335k0();
        this.f89800y.clear();
        this.f89773Q = false;
        this.f89759C = null;
        this.f89760D = null;
        this.f89797v = Mode.Normal.ordinal();
        this.f89790o = MergeLine.Normal.ordinal();
    }

    /* renamed from: m */
    public final RectF m97338m(int startX, int startY, int endX, int endY) {
        float f11 = this.f89785j;
        float fMax = Math.max(startY * f11, endY * f11);
        float f12 = this.f89785j;
        return new RectF(startX * f12, fMax, endX * f12, 2.0f + fMax);
    }

    /* renamed from: o */
    public void m97342o(int x11, int y11) {
        WordInfo wordInfoM97353w = m97353w(x11, y11);
        if (wordInfoM97353w != null) {
            this.f89764H = true;
            this.f89795t = wordInfoM97353w;
            this.f89796u = wordInfoM97353w;
            m97341n0();
        }
    }

    /* renamed from: q0 */
    public void m97347q0() throws NumberFormatException {
        this.f89783h = true;
        this.f89782g = false;
        this.f89797v = Mode.Normal.ordinal();
        m97304M();
        m97302K();
    }

    private BookNote getBookNote() {
        if (!m97308Q(this.f89789n) && (this.f89795t != null || this.f89796u != null)) {
            for (int i11 = 0; i11 < this.f89789n.size(); i11++) {
                BookNote bookNote = this.f89789n.get(i11);
                int i12 = bookNote.getbContentId();
                int i13 = bookNote.getbOffset();
                int i14 = bookNote.geteContentId();
                int i15 = bookNote.geteOffset();
                WordInfo wordInfo = this.f89795t;
                int i16 = wordInfo.contentID;
                boolean z11 = true;
                boolean z12 = i16 > i12 || (i16 == i12 && wordInfo.offset >= i13);
                WordInfo wordInfo2 = this.f89796u;
                int i17 = wordInfo2.contentID;
                if (i17 >= i14 && (i17 != i14 || wordInfo2.offset > i15)) {
                    z11 = false;
                }
                if (m97317Z(wordInfo, bookNote) || m97318a0(this.f89796u, bookNote) || (z12 && z11)) {
                    return bookNote;
                }
            }
        }
        return null;
    }

    private String getLineMixedType() {
        if (m97308Q(this.f89787l) && m97308Q(this.f89788m)) {
            return "-1";
        }
        m97335k0();
        if (m97319b0() != -1) {
            m97330i();
            this.f89793r.add(this.f89795t);
            this.f89794s.add(this.f89796u);
            this.f89790o = MergeLine.SelectAreaContainsLine.ordinal();
            return "-1";
        }
        if (m97315X()) {
            this.f89790o = MergeLine.LineContainsSelectArea.ordinal();
            return "-1";
        }
        m97330i();
        float f11 = this.f89795t.f87555x;
        float f12 = this.f89785j;
        int iM97298F = m97298F(f11 * f12, r0.f87556y * f12);
        float f13 = this.f89796u.f87555x;
        float f14 = this.f89785j;
        int iM97298F2 = m97298F(f13 * f14, r3.f87556y * f14);
        if (iM97298F != -1 && iM97298F2 != -1) {
            String str = iM97298F + "|" + iM97298F2;
            this.f89790o = MergeLine.MergeFrontBack.ordinal();
            return str;
        }
        if (iM97298F != -1) {
            String str2 = iM97298F + "|1";
            this.f89790o = MergeLine.MergeBack.ordinal();
            return str2;
        }
        if (iM97298F2 == -1) {
            this.f89790o = MergeLine.Normal.ordinal();
            return "-1";
        }
        String str3 = iM97298F2 + "|1";
        this.f89790o = MergeLine.MergeFront.ordinal();
        return str3;
    }

    private int getPositionInLineList() {
        if (m97308Q(this.f89787l) && m97308Q(this.f89788m)) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
            WordInfo wordInfo = this.f89787l.get(i11);
            WordInfo wordInfo2 = this.f89788m.get(i11);
            WordInfo wordInfo3 = this.f89795t;
            int i12 = wordInfo3.contentID;
            int i13 = wordInfo.contentID;
            boolean z11 = true;
            boolean z12 = i12 <= i13 && (i12 < i13 || (i12 == i13 && wordInfo3.offset <= wordInfo.offset));
            WordInfo wordInfo4 = this.f89796u;
            int i14 = wordInfo4.contentID;
            int i15 = wordInfo2.contentID;
            if (i14 < i15 || (i14 <= i15 && (i14 != i15 || wordInfo4.offset < wordInfo2.offset))) {
                z11 = false;
            }
            if (z12 && z11) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: A */
    public final String m97293A(LineInfo lineInfo, boolean firstLine, boolean lastLine, WordInfo firstWordInfo) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (firstLine && lastLine) {
            while (true) {
                WordInfo[] wordInfoArr = lineInfo.words;
                if (i11 >= wordInfoArr.length) {
                    break;
                }
                WordInfo wordInfo = wordInfoArr[i11];
                if (m97309R(wordInfo, firstWordInfo) && m97312U(wordInfo, this.f89796u)) {
                    sb2.append(wordInfo.toWord());
                }
                i11++;
            }
        } else if (firstLine) {
            while (true) {
                WordInfo[] wordInfoArr2 = lineInfo.words;
                if (i11 >= wordInfoArr2.length) {
                    break;
                }
                WordInfo wordInfo2 = wordInfoArr2[i11];
                if (m97309R(wordInfo2, firstWordInfo)) {
                    sb2.append(wordInfo2.toWord());
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: B */
    public final String m97294B(LineInfo lineInfo, boolean firstLine, boolean lastLine, WordInfo lastWordInfo) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (firstLine && lastLine) {
            while (true) {
                WordInfo[] wordInfoArr = lineInfo.words;
                if (i11 >= wordInfoArr.length) {
                    break;
                }
                WordInfo wordInfo = wordInfoArr[i11];
                if (m97311T(wordInfo, this.f89795t) && m97312U(wordInfo, lastWordInfo)) {
                    sb2.append(wordInfo.toWord());
                }
                i11++;
            }
        } else if (lastLine) {
            while (true) {
                WordInfo[] wordInfoArr2 = lineInfo.words;
                if (i11 >= wordInfoArr2.length) {
                    break;
                }
                WordInfo wordInfo2 = wordInfoArr2[i11];
                if (m97312U(wordInfo2, this.f89796u)) {
                    sb2.append(wordInfo2.toWord());
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: C */
    public final String m97295C(LineInfo lineInfo, boolean firstLine, boolean lastLine, float minLeft) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (!firstLine || !lastLine) {
            if (!firstLine) {
                if (!lastLine) {
                    WordInfo wordInfo = lineInfo.words[r6.length - 1];
                    while (true) {
                        WordInfo[] wordInfoArr = lineInfo.words;
                        if (i11 >= wordInfoArr.length) {
                            break;
                        }
                        WordInfo wordInfo2 = wordInfoArr[i11];
                        if (m97314W(wordInfo2, wordInfo)) {
                            if (i11 == 0 && wordInfo2.f87555x > minLeft) {
                                sb2.append("\n\u3000");
                            }
                            sb2.append(wordInfo2.toWord());
                        }
                        i11++;
                    }
                } else {
                    while (true) {
                        WordInfo[] wordInfoArr2 = lineInfo.words;
                        if (i11 >= wordInfoArr2.length) {
                            break;
                        }
                        WordInfo wordInfo3 = wordInfoArr2[i11];
                        if (m97314W(wordInfo3, this.f89796u)) {
                            if (i11 == 0 && wordInfo3.f87555x > minLeft) {
                                sb2.append("\n\u3000");
                            }
                            sb2.append(wordInfo3.toWord());
                        }
                        i11++;
                    }
                }
            } else {
                while (true) {
                    WordInfo[] wordInfoArr3 = lineInfo.words;
                    if (i11 >= wordInfoArr3.length) {
                        break;
                    }
                    WordInfo wordInfo4 = wordInfoArr3[i11];
                    if (m97311T(wordInfo4, this.f89795t)) {
                        if (i11 == 0 && wordInfo4.f87555x > minLeft) {
                            sb2.append("\n\u3000");
                        }
                        sb2.append(wordInfo4.toWord());
                    }
                    i11++;
                }
            }
        } else {
            while (true) {
                WordInfo[] wordInfoArr4 = lineInfo.words;
                if (i11 >= wordInfoArr4.length) {
                    break;
                }
                WordInfo wordInfo5 = wordInfoArr4[i11];
                if (m97311T(wordInfo5, this.f89795t) && m97314W(wordInfo5, this.f89796u)) {
                    if (i11 == 0 && wordInfo5.f87555x > minLeft) {
                        sb2.append("\n\u3000");
                    }
                    sb2.append(wordInfo5.toWord());
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: D */
    public final String m97296D(LineInfo lineInfo, boolean firstLine, boolean lastLine) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (!firstLine || !lastLine) {
            if (!firstLine) {
                if (!lastLine) {
                    WordInfo wordInfo = lineInfo.words[r5.length - 1];
                    while (true) {
                        WordInfo[] wordInfoArr = lineInfo.words;
                        if (i11 >= wordInfoArr.length) {
                            break;
                        }
                        WordInfo wordInfo2 = wordInfoArr[i11];
                        if (m97314W(wordInfo2, wordInfo)) {
                            sb2.append(wordInfo2.toWord());
                        }
                        i11++;
                    }
                } else {
                    while (true) {
                        WordInfo[] wordInfoArr2 = lineInfo.words;
                        if (i11 >= wordInfoArr2.length) {
                            break;
                        }
                        WordInfo wordInfo3 = wordInfoArr2[i11];
                        if (m97312U(wordInfo3, this.f89796u)) {
                            sb2.append(wordInfo3.toWord());
                        }
                        i11++;
                    }
                }
            } else {
                while (true) {
                    WordInfo[] wordInfoArr3 = lineInfo.words;
                    if (i11 >= wordInfoArr3.length) {
                        break;
                    }
                    WordInfo wordInfo4 = wordInfoArr3[i11];
                    if (m97309R(wordInfo4, this.f89795t)) {
                        sb2.append(wordInfo4.toWord());
                    }
                    i11++;
                }
            }
        } else {
            while (true) {
                WordInfo[] wordInfoArr4 = lineInfo.words;
                if (i11 >= wordInfoArr4.length) {
                    break;
                }
                WordInfo wordInfo5 = wordInfoArr4[i11];
                if (m97309R(wordInfo5, this.f89795t) && m97312U(wordInfo5, this.f89796u)) {
                    sb2.append(wordInfo5.toWord());
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: E */
    public final String m97297E(LineInfo lineInfo, boolean firstLine, boolean lastLine) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (!firstLine || !lastLine) {
            if (!firstLine) {
                if (!lastLine) {
                    WordInfo wordInfo = lineInfo.words[r5.length - 1];
                    while (true) {
                        WordInfo[] wordInfoArr = lineInfo.words;
                        if (i11 >= wordInfoArr.length) {
                            break;
                        }
                        WordInfo wordInfo2 = wordInfoArr[i11];
                        if (m97314W(wordInfo2, wordInfo)) {
                            sb2.append(wordInfo2.toWord());
                        }
                        i11++;
                    }
                } else {
                    while (true) {
                        WordInfo[] wordInfoArr2 = lineInfo.words;
                        if (i11 >= wordInfoArr2.length) {
                            break;
                        }
                        WordInfo wordInfo3 = wordInfoArr2[i11];
                        if (m97314W(wordInfo3, this.f89796u)) {
                            sb2.append(wordInfo3.toWord());
                        }
                        i11++;
                    }
                }
            } else {
                while (true) {
                    WordInfo[] wordInfoArr3 = lineInfo.words;
                    if (i11 >= wordInfoArr3.length) {
                        break;
                    }
                    WordInfo wordInfo4 = wordInfoArr3[i11];
                    if (m97311T(wordInfo4, this.f89795t)) {
                        sb2.append(wordInfo4.toWord());
                    }
                    i11++;
                }
            }
        } else {
            while (true) {
                WordInfo[] wordInfoArr4 = lineInfo.words;
                if (i11 >= wordInfoArr4.length) {
                    break;
                }
                WordInfo wordInfo5 = wordInfoArr4[i11];
                if (m97311T(wordInfo5, this.f89795t) && m97314W(wordInfo5, this.f89796u)) {
                    sb2.append(wordInfo5.toWord());
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: F */
    public final int m97298F(float x11, float y11) {
        if (!m97308Q(this.f89787l) && !m97308Q(this.f89788m)) {
            for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
                if (m97323e0(x11, y11, this.f89787l.get(i11), this.f89788m.get(i11))) {
                    return i11;
                }
            }
        }
        return -1;
    }

    /* renamed from: H */
    public String m97299H(WordInfo mMoveFrontWordInfo, WordInfo mLastWordInfo) {
        StringBuilder sb2 = new StringBuilder();
        if (mMoveFrontWordInfo != null && mLastWordInfo != null) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[mMoveFrontWordInfo.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[mLastWordInfo.lineIndex];
            if (lineInfo != null && lineInfo2 != null) {
                int i11 = lineInfo.index;
                while (true) {
                    int i12 = lineInfo2.index;
                    if (i11 > i12) {
                        break;
                    }
                    LineInfo lineInfo3 = this.f89776a.lines[i11];
                    int i13 = lineInfo.index;
                    if (i11 == i13 && i13 == i12) {
                        sb2.append(m97296D(lineInfo2, true, true));
                    } else if (i11 == i12) {
                        sb2.append(m97296D(lineInfo2, false, true));
                    } else if (i11 == i13) {
                        sb2.append(m97296D(lineInfo, true, false));
                    } else {
                        sb2.append(m97296D(lineInfo3, false, false));
                    }
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: I */
    public String m97300I(WordInfo mMoveFrontWordInfo, WordInfo mLastWordInfo) {
        StringBuilder sb2 = new StringBuilder();
        if (mMoveFrontWordInfo != null && mLastWordInfo != null) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[mMoveFrontWordInfo.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[mLastWordInfo.lineIndex];
            if (lineInfo != null && lineInfo2 != null) {
                int i11 = lineInfo.index;
                while (true) {
                    int i12 = lineInfo2.index;
                    if (i11 > i12) {
                        break;
                    }
                    LineInfo lineInfo3 = this.f89776a.lines[i11];
                    int i13 = lineInfo.index;
                    if (i11 == i13 && i13 == i12) {
                        sb2.append(m97297E(lineInfo2, true, true));
                    } else if (i11 == i12) {
                        sb2.append(m97297E(lineInfo2, false, true));
                    } else if (i11 == i13) {
                        sb2.append(m97297E(lineInfo, true, false));
                    } else {
                        sb2.append(m97297E(lineInfo3, false, false));
                    }
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: K */
    public final void m97302K() throws NumberFormatException {
        if (this.f89776a == null || !this.f89783h) {
            return;
        }
        String lineMixedType = getLineMixedType();
        int i11 = this.f89790o;
        MergeLine mergeLine = MergeLine.Normal;
        if (i11 == mergeLine.ordinal()) {
            this.f89786k.m24991h(m97332j(this.f89795t, this.f89796u));
            this.f89787l.add(this.f89795t);
            this.f89788m.add(this.f89796u);
            m97331i0();
            return;
        }
        C6335d.m22919d().mo22907e(f89754T, "合并划线类型 " + lineMixedType);
        if (this.f89790o == MergeLine.SelectAreaContainsLine.ordinal()) {
            m97340n();
            m97307P();
            m97331i0();
            return;
        }
        if (this.f89790o == MergeLine.MergeFrontBack.ordinal()) {
            int i12 = Integer.parseInt(lineMixedType.split("|")[3]);
            int i13 = Integer.parseInt(lineMixedType.split("|")[1]);
            BookNote bookNoteM97356z = m97356z(i13);
            BookNote bookNoteM97356z2 = m97356z(i12);
            WordInfo wordInfo = this.f89788m.get(i13);
            WordInfo wordInfo2 = this.f89787l.get(i12);
            BookNote bookNote = new BookNote();
            bookNote.setNote(bookNoteM97356z.getNote() + m97299H(wordInfo, wordInfo2) + bookNoteM97356z2.getNote());
            bookNote.setbOffset(bookNoteM97356z.getbOffset());
            bookNote.setbContentId(bookNoteM97356z.getbContentId());
            bookNote.seteOffset(bookNoteM97356z2.geteOffset());
            bookNote.seteContentId(bookNoteM97356z2.geteContentId());
            bookNote.setFileId(bookNoteM97356z2.getFileId());
            bookNote.setBookId(bookNoteM97356z2.getBookId());
            this.f89791p.add(m97322e(bookNoteM97356z));
            this.f89792q.add(m97324f(bookNoteM97356z));
            this.f89791p.add(m97322e(bookNoteM97356z2));
            this.f89792q.add(m97324f(bookNoteM97356z2));
            m97340n();
            m97306O(bookNote);
            m97331i0();
            return;
        }
        if (this.f89790o == MergeLine.MergeFront.ordinal()) {
            int i14 = Integer.parseInt(lineMixedType.split("|")[1]);
            BookNote bookNoteM97356z3 = m97356z(i14);
            BookNote bookNote2 = new BookNote();
            if (bookNoteM97356z3 != null) {
                bookNote2.setNote(m97355y(i14) + bookNoteM97356z3.getNote());
                bookNote2.setbOffset(this.f89795t.offset);
                bookNote2.setbContentId(this.f89795t.contentID);
                bookNote2.seteOffset(bookNoteM97356z3.geteOffset());
                bookNote2.seteContentId(bookNoteM97356z3.geteContentId());
                bookNote2.setFileId(bookNoteM97356z3.getFileId());
                bookNote2.setBookId(bookNoteM97356z3.getBookId());
                this.f89791p.add(m97322e(bookNoteM97356z3));
                this.f89792q.add(m97324f(bookNoteM97356z3));
            }
            m97340n();
            m97306O(bookNote2);
            m97331i0();
            return;
        }
        if (this.f89790o != MergeLine.MergeBack.ordinal()) {
            if (this.f89790o == MergeLine.LineContainsSelectArea.ordinal()) {
                invalidate();
                this.f89797v = Mode.Normal.ordinal();
                this.f89790o = mergeLine.ordinal();
                this.f89795t = null;
                this.f89796u = null;
                return;
            }
            return;
        }
        int i15 = Integer.parseInt(lineMixedType.split("|")[1]);
        BookNote bookNoteM97356z4 = m97356z(i15);
        BookNote bookNote3 = new BookNote();
        if (bookNoteM97356z4 != null) {
            bookNote3.setNote(bookNoteM97356z4.getNote() + m97354x(i15));
            bookNote3.setbOffset(bookNoteM97356z4.getbOffset());
            bookNote3.setbContentId(bookNoteM97356z4.getbContentId());
            bookNote3.seteOffset(this.f89796u.offset);
            bookNote3.seteContentId(this.f89796u.contentID);
            bookNote3.setFileId(bookNoteM97356z4.getFileId());
            bookNote3.setBookId(bookNoteM97356z4.getBookId());
            this.f89791p.add(m97322e(bookNoteM97356z4));
            this.f89792q.add(m97324f(bookNoteM97356z4));
        }
        m97340n();
        m97306O(bookNote3);
        m97331i0();
    }

    /* renamed from: L */
    public final void m97303L() {
        this.f89786k = new C6826a(getContext());
        this.f89757A = NBSBitmapFactoryInstrumentation.decodeResource(getContext().getResources(), C25727R.drawable.select_handle_start);
        this.f89758B = NBSBitmapFactoryInstrumentation.decodeResource(getContext().getResources(), C25727R.drawable.select_handle_end);
        this.f89785j = getContext().getResources().getDisplayMetrics().density;
    }

    /* renamed from: N */
    public void m97305N(int color) {
        if (this.f89774R == null) {
            this.f89774R = m97334k();
        }
        this.f89774R.setColor(color);
    }

    /* renamed from: O */
    public final void m97306O(BookNote bookNote) {
        this.f89786k.m24991h(bookNote);
    }

    /* renamed from: P */
    public final void m97307P() {
        if (m97308Q(this.f89793r) && m97308Q(this.f89794s)) {
            return;
        }
        for (int i11 = 0; i11 < this.f89793r.size(); i11++) {
            WordInfo wordInfo = this.f89793r.get(i11);
            WordInfo wordInfo2 = this.f89794s.get(i11);
            BookNote bookNoteM97332j = m97332j(wordInfo, this.f89796u);
            bookNoteM97332j.setNote(m97300I(wordInfo, wordInfo2));
            this.f89786k.m24991h(bookNoteM97332j);
        }
    }

    /* renamed from: Q */
    public final boolean m97308Q(Collection collections) {
        return collections == null || collections.isEmpty();
    }

    /* renamed from: R */
    public final boolean m97309R(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentID;
        int i12 = wordInfo2.contentID;
        if (i11 <= i12) {
            return i11 == i12 && wordInfo1.offset > wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: S */
    public final boolean m97310S(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentID;
        int i12 = wordInfo2.contentID;
        if (i11 >= i12) {
            return i11 == i12 && wordInfo1.offset <= wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: T */
    public final boolean m97311T(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentID;
        int i12 = wordInfo2.contentID;
        if (i11 <= i12) {
            return i11 == i12 && wordInfo1.offset >= wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: U */
    public final boolean m97312U(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentID;
        int i12 = wordInfo2.contentID;
        if (i11 >= i12) {
            return i11 == i12 && wordInfo1.offset < wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: V */
    public final boolean m97313V(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentID;
        int i12 = wordInfo2.contentID;
        if (i11 <= i12) {
            return i11 == i12 && wordInfo1.offset >= wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: W */
    public final boolean m97314W(WordInfo wordInfo1, WordInfo wordInfo2) {
        int i11 = wordInfo1.contentID;
        int i12 = wordInfo2.contentID;
        if (i11 >= i12) {
            return i11 == i12 && wordInfo1.offset <= wordInfo2.offset;
        }
        return true;
    }

    /* renamed from: Y */
    public final boolean m97316Y(float x11, float y11) {
        return Math.abs(x11 - ((float) this.f89761E)) > 15.0f || Math.abs(y11 - ((float) this.f89762F)) > 15.0f;
    }

    /* renamed from: Z */
    public final boolean m97317Z(WordInfo wordInfo1, BookNote bookNote) {
        return wordInfo1.contentID == bookNote.getbContentId() && wordInfo1.offset == bookNote.getbOffset();
    }

    /* renamed from: a0 */
    public final boolean m97318a0(WordInfo wordInfo1, BookNote bookNote) {
        return wordInfo1.contentID == bookNote.geteContentId() && wordInfo1.offset == bookNote.geteOffset();
    }

    /* renamed from: b0 */
    public final int m97319b0() {
        if (m97308Q(this.f89787l) && m97308Q(this.f89788m)) {
            return -1;
        }
        int positionInLineList = getPositionInLineList();
        float f11 = this.f89795t.f87555x;
        float f12 = this.f89785j;
        boolean zM97321d0 = m97321d0(f11 * f12, r2.f87556y * f12);
        float f13 = this.f89796u.f87555x;
        float f14 = this.f89785j;
        boolean zM97321d02 = m97321d0(f13 * f14, r3.f87556y * f14);
        if (zM97321d0 || zM97321d02) {
            return -1;
        }
        return positionInLineList;
    }

    /* renamed from: c0 */
    public final float m97320c0() {
        int length = this.f89776a.getLines().length;
        WordInfo[] wordInfoArr = new WordInfo[length];
        for (int i11 = 0; i11 < this.f89776a.getLines().length; i11++) {
            wordInfoArr[i11] = this.f89776a.lines[i11].firstWordInfo();
        }
        float f11 = wordInfoArr[0].f87555x;
        for (int i12 = 0; i12 < length; i12++) {
            float f12 = wordInfoArr[i12].f87555x;
            if (f12 < f11) {
                f11 = f12;
            }
        }
        return f11;
    }

    @Override // android.view.View
    public void computeScroll() {
        AbstractGestureDetectorOnGestureListenerC23516i abstractGestureDetectorOnGestureListenerC23516i = this.f89778c;
        if (abstractGestureDetectorOnGestureListenerC23516i != null) {
            abstractGestureDetectorOnGestureListenerC23516i.m94784e();
        }
    }

    /* renamed from: d0 */
    public final boolean m97321d0(float x11, float y11) {
        if (m97308Q(this.f89787l) || m97308Q(this.f89788m)) {
            return false;
        }
        boolean zM97323e0 = false;
        for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
            zM97323e0 = m97323e0(x11, y11, this.f89787l.get(i11), this.f89788m.get(i11));
            if (zM97323e0) {
                return zM97323e0;
            }
        }
        return zM97323e0;
    }

    /* renamed from: e */
    public final WordInfo m97322e(BookNote bookNote) {
        WordInfo wordInfo = new WordInfo();
        wordInfo.contentID = bookNote.getbContentId();
        wordInfo.offset = bookNote.getbOffset();
        return wordInfo;
    }

    /* renamed from: f */
    public final WordInfo m97324f(BookNote bookNote) {
        WordInfo wordInfo = new WordInfo();
        wordInfo.offset = bookNote.geteOffset();
        wordInfo.contentID = bookNote.geteContentId();
        return wordInfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076 A[SYNTHETIC] */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WordInfo m97325f0(float down_X2, float down_Y2) {
        float f11;
        for (LineInfo lineInfo : this.f89776a.lines) {
            for (WordInfo wordInfo : lineInfo.words) {
                float f12 = wordInfo.f87555x;
                float f13 = this.f89785j;
                float f14 = f12 * f13;
                float f15 = (wordInfo.width * f13) + f14;
                float f16 = (wordInfo.f87556y * f13) + (wordInfo.height * f13);
                if (this.f89765I != Thumb.RIGHT.ordinal()) {
                    if (down_Y2 > f16) {
                        break;
                    }
                    f11 = lineInfo.lastWordInfo().f87555x * this.f89785j;
                    float f17 = lineInfo.firstWordInfo().f87555x * this.f89785j;
                    if (down_X2 < f14) {
                    }
                    if (down_X2 >= f11) {
                    }
                } else if (this.f89775S) {
                    if (down_Y2 > f16) {
                        break;
                    }
                    f11 = lineInfo.lastWordInfo().f87555x * this.f89785j;
                    float f172 = lineInfo.firstWordInfo().f87555x * this.f89785j;
                    if (down_X2 < f14 && down_X2 <= f15) {
                        return wordInfo;
                    }
                    if (down_X2 >= f11) {
                        return lineInfo.lastWordInfo();
                    }
                    if (down_X2 <= f172) {
                        return lineInfo.firstWordInfo();
                    }
                } else {
                    if (down_Y2 > f16 + this.f89758B.getHeight() + 10.0f) {
                        break;
                    }
                    f11 = lineInfo.lastWordInfo().f87555x * this.f89785j;
                    float f1722 = lineInfo.firstWordInfo().f87555x * this.f89785j;
                    if (down_X2 < f14) {
                    }
                    if (down_X2 >= f11) {
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m97326g(float x11, float y11) {
        if (m97308Q(this.f89787l) || m97308Q(this.f89788m)) {
            return false;
        }
        boolean zM97328h = false;
        for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
            zM97328h = m97328h(x11, y11, this.f89787l.get(i11), this.f89788m.get(i11));
            if (zM97328h) {
                return zM97328h;
            }
        }
        return zM97328h;
    }

    /* renamed from: g0 */
    public void m97327g0(boolean isDrawLine) {
        this.f89783h = isDrawLine;
        this.f89797v = Mode.Normal.ordinal();
        postInvalidate();
    }

    public int[] getCenterLinePoint() {
        int i11 = this.f89796u.lineIndex;
        int i12 = this.f89795t.lineIndex;
        LineInfo lineInfo = this.f89776a.lines[(((i11 - i12) / 2) + i12) - 1];
        WordInfo wordInfoFirstWordInfo = lineInfo.firstWordInfo();
        WordInfo wordInfoLastWordInfo = lineInfo.lastWordInfo();
        RectF rectFM97336l = m97336l(wordInfoFirstWordInfo.f87555x, wordInfoFirstWordInfo.f87556y, wordInfoLastWordInfo.f87555x + wordInfoLastWordInfo.width, wordInfoLastWordInfo.f87556y + wordInfoLastWordInfo.height);
        float f11 = rectFM97336l.right;
        float f12 = rectFM97336l.left;
        return new int[]{(int) (((f11 - f12) / 2.0f) + f12), (int) (lineInfo.f87554y * this.f89785j)};
    }

    public int getCurrentMode() {
        return this.f89797v;
    }

    public int[] getFirstLastLineIndex() {
        return new int[]{this.f89795t.lineIndex, this.f89796u.lineIndex};
    }

    public int[] getFirstLinePoint() {
        WordInfo wordInfo;
        int i11;
        WordInfo wordInfo2;
        int i12;
        if (!this.f89764H && ((i11 = (wordInfo = this.f89796u).contentID) < (i12 = (wordInfo2 = this.f89795t).contentID) || (i11 == i12 && wordInfo.offset <= wordInfo2.offset))) {
            this.f89796u = wordInfo2;
        }
        LineInfo[] lineInfoArr = this.f89776a.lines;
        WordInfo wordInfo3 = this.f89795t;
        int i13 = wordInfo3.lineIndex;
        LineInfo lineInfo = lineInfoArr[i13];
        WordInfo wordInfo4 = this.f89796u;
        RectF rectFM97336l = i13 == wordInfo4.lineIndex ? m97336l(wordInfo3.f87555x, wordInfo3.f87556y, wordInfo4.f87555x + wordInfo4.width, wordInfo4.f87556y + wordInfo4.height) : m97336l(wordInfo3.f87555x, wordInfo3.f87556y, lineInfo.lastWordInfo().f87555x + lineInfo.lastWordInfo().width, lineInfo.lastWordInfo().f87556y + lineInfo.lastWordInfo().height);
        float f11 = rectFM97336l.right;
        float f12 = rectFM97336l.left;
        return new int[]{(int) (((f11 - f12) / 2.0f) + f12), (int) (this.f89795t.f87556y * this.f89785j)};
    }

    public boolean getIsLongPressState() {
        return this.f89782g;
    }

    public String getSelectText() {
        WordInfo wordInfo;
        StringBuilder sb2 = new StringBuilder();
        WordInfo wordInfo2 = this.f89795t;
        if (wordInfo2 != null && (wordInfo = this.f89796u) != null) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[wordInfo2.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[wordInfo.lineIndex];
            if (lineInfo != null && lineInfo2 != null) {
                int i11 = lineInfo.index;
                while (true) {
                    int i12 = lineInfo2.index;
                    if (i11 > i12) {
                        break;
                    }
                    LineInfo lineInfo3 = this.f89776a.lines[i11];
                    int i13 = lineInfo.index;
                    if (i11 == i13 && i13 == i12) {
                        sb2.append(m97297E(lineInfo2, true, true));
                    } else if (i11 == i12) {
                        sb2.append(m97297E(lineInfo2, false, true));
                    } else if (i11 == i13) {
                        sb2.append(m97297E(lineInfo, true, false));
                    } else {
                        sb2.append(m97297E(lineInfo3, false, false));
                    }
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    public String getSelectTextMoreLines() {
        WordInfo wordInfo;
        StringBuilder sb2 = new StringBuilder();
        float fM97320c0 = m97320c0();
        WordInfo wordInfo2 = this.f89795t;
        if (wordInfo2 != null && (wordInfo = this.f89796u) != null) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[wordInfo2.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[wordInfo.lineIndex];
            if (lineInfo != null && lineInfo2 != null) {
                int i11 = lineInfo.index;
                while (true) {
                    int i12 = lineInfo2.index;
                    if (i11 > i12) {
                        break;
                    }
                    LineInfo lineInfo3 = this.f89776a.lines[i11];
                    int i13 = lineInfo.index;
                    if (i11 == i13 && i13 == i12) {
                        sb2.append(m97295C(lineInfo2, true, true, fM97320c0));
                    } else if (i11 == i12) {
                        sb2.append(m97295C(lineInfo2, false, true, fM97320c0));
                    } else if (i11 == i13) {
                        sb2.append(m97295C(lineInfo, true, false, fM97320c0));
                    } else {
                        sb2.append(m97295C(lineInfo3, false, false, fM97320c0));
                    }
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: h0 */
    public void m97329h0() {
        this.f89781f.m94629N();
    }

    /* renamed from: j */
    public final BookNote m97332j(WordInfo firstWordInfo, WordInfo lastWordInfo) {
        BookNote bookNote = new BookNote();
        bookNote.setType(0);
        bookNote.setColor(SupportMenu.CATEGORY_MASK);
        bookNote.setNote(m97300I(firstWordInfo, lastWordInfo));
        bookNote.setbOffset(firstWordInfo.offset);
        bookNote.setbContentId(firstWordInfo.contentID);
        bookNote.seteOffset(lastWordInfo.offset);
        bookNote.seteContentId(lastWordInfo.contentID);
        bookNote.setFileId(this.f89776a.fileID);
        bookNote.setBookId(this.f89777b.f87412j);
        return bookNote;
    }

    /* renamed from: k */
    public final Paint m97334k() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(1.0f);
        paint.setDither(true);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        return paint;
    }

    /* renamed from: k0 */
    public final void m97335k0() {
        this.f89791p.clear();
        this.f89792q.clear();
        this.f89794s.clear();
        this.f89793r.clear();
    }

    /* renamed from: l */
    public final RectF m97336l(int startX, int startY, int moveX, int moveY) {
        float f11 = this.f89785j;
        return new RectF(startX * f11, startY * f11, moveX * f11, (moveY + 1) * f11);
    }

    /* renamed from: l0 */
    public final boolean m97337l0(float x11, float y11) {
        Rect rect = this.f89760D;
        if (rect == null) {
            return false;
        }
        return rect.contains((int) x11, (int) y11);
    }

    /* renamed from: m0 */
    public final boolean m97339m0(float x11, float y11) {
        Rect rect = this.f89759C;
        if (rect == null) {
            return false;
        }
        return rect.contains((int) x11, (int) y11);
    }

    /* renamed from: n */
    public final void m97340n() {
        if (m97308Q(this.f89791p) && m97308Q(this.f89792q)) {
            return;
        }
        for (int i11 = 0; i11 < this.f89791p.size(); i11++) {
            WordInfo wordInfo = this.f89791p.get(i11);
            WordInfo wordInfo2 = this.f89792q.get(i11);
            C6826a c6826a = this.f89786k;
            C23512e c23512e = this.f89777b;
            c6826a.m24987d(c23512e.f87412j, c23512e.f87428z.getBookPageInfo().m94586a().getPageWordsInfo().fileID, wordInfo, wordInfo2);
        }
    }

    /* renamed from: n0 */
    public void m97341n0() {
        PageWordInfo pageWordInfo = this.f89776a;
        this.f89782g = pageWordInfo != null && pageWordInfo.getLines().length > 0;
        this.f89797v = Mode.SelectText.ordinal();
        this.f89783h = false;
        postInvalidate();
    }

    /* renamed from: o0 */
    public void m97343o0(WordInfo firstWordInfo, WordInfo lastWordInfo) {
        PageWordInfo pageWordInfo = this.f89776a;
        if (pageWordInfo == null || pageWordInfo.getLines().length <= 0) {
            return;
        }
        if (firstWordInfo != null && lastWordInfo != null) {
            this.f89795t = firstWordInfo;
            this.f89796u = lastWordInfo;
            this.f89787l.add(firstWordInfo);
            this.f89788m.add(this.f89796u);
            return;
        }
        if (firstWordInfo != null) {
            this.f89795t = firstWordInfo;
            this.f89796u = this.f89776a.getLines()[this.f89776a.getLines().length - 1].lastWordInfo();
            this.f89787l.add(this.f89795t);
            this.f89788m.add(this.f89796u);
            return;
        }
        if (lastWordInfo != null) {
            this.f89796u = lastWordInfo;
            WordInfo wordInfoFirstWordInfo = this.f89776a.getLines()[0].firstWordInfo();
            this.f89795t = wordInfoFirstWordInfo;
            this.f89787l.add(wordInfoFirstWordInfo);
            this.f89788m.add(this.f89796u);
            return;
        }
        if (m97308Q(this.f89789n)) {
            return;
        }
        this.f89795t = this.f89776a.getLines()[0].firstWordInfo();
        this.f89796u = this.f89776a.getLines()[this.f89776a.getLines().length - 1].lastWordInfo();
        for (int i11 = 0; i11 < this.f89789n.size(); i11++) {
            BookNote bookNote = this.f89789n.get(i11);
            int i12 = bookNote.getbContentId();
            int i13 = bookNote.getbOffset();
            int i14 = bookNote.geteContentId();
            int i15 = bookNote.geteOffset();
            WordInfo wordInfo = this.f89795t;
            int i16 = wordInfo.contentID;
            boolean z11 = i16 > i12 || (i16 == i12 && wordInfo.offset >= i13);
            WordInfo wordInfo2 = this.f89796u;
            int i17 = wordInfo2.contentID;
            boolean z12 = i17 < i14 || (i17 == i14 && wordInfo2.offset <= i15);
            if (z11 && z12) {
                this.f89787l.add(wordInfo);
                this.f89788m.add(this.f89796u);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x019c A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0005, B:131:0x0298, B:133:0x029c, B:143:0x02b0, B:135:0x02a0, B:137:0x02a4, B:139:0x02a8, B:141:0x02ac, B:9:0x0013, B:11:0x002a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004a, B:25:0x004e, B:27:0x0054, B:31:0x005c, B:33:0x0061, B:35:0x0065, B:37:0x0069, B:39:0x006d, B:41:0x00a3, B:43:0x00bc, B:45:0x00dd, B:47:0x00e2, B:49:0x00eb, B:51:0x00f5, B:52:0x00fc, B:54:0x0115, B:56:0x011a, B:57:0x0121, B:59:0x012b, B:61:0x012f, B:63:0x0133, B:65:0x0144, B:67:0x0162, B:69:0x0167, B:71:0x0170, B:78:0x0192, B:80:0x019c, B:82:0x01aa, B:91:0x01d3, B:83:0x01ad, B:85:0x01b7, B:88:0x01c9, B:90:0x01d1, B:72:0x0177, B:73:0x017e, B:75:0x0187, B:77:0x018c, B:92:0x01d8, B:94:0x01ea, B:97:0x01ef, B:99:0x01f3, B:101:0x01fb, B:103:0x01ff, B:105:0x0203, B:107:0x0207, B:108:0x020e, B:117:0x0226, B:109:0x0211, B:111:0x0215, B:113:0x0219, B:115:0x021d, B:116:0x0224, B:118:0x022a, B:120:0x0276, B:123:0x0289, B:125:0x028d, B:127:0x0291, B:130:0x0296, B:122:0x0281), top: B:148:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0005, B:131:0x0298, B:133:0x029c, B:143:0x02b0, B:135:0x02a0, B:137:0x02a4, B:139:0x02a8, B:141:0x02ac, B:9:0x0013, B:11:0x002a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004a, B:25:0x004e, B:27:0x0054, B:31:0x005c, B:33:0x0061, B:35:0x0065, B:37:0x0069, B:39:0x006d, B:41:0x00a3, B:43:0x00bc, B:45:0x00dd, B:47:0x00e2, B:49:0x00eb, B:51:0x00f5, B:52:0x00fc, B:54:0x0115, B:56:0x011a, B:57:0x0121, B:59:0x012b, B:61:0x012f, B:63:0x0133, B:65:0x0144, B:67:0x0162, B:69:0x0167, B:71:0x0170, B:78:0x0192, B:80:0x019c, B:82:0x01aa, B:91:0x01d3, B:83:0x01ad, B:85:0x01b7, B:88:0x01c9, B:90:0x01d1, B:72:0x0177, B:73:0x017e, B:75:0x0187, B:77:0x018c, B:92:0x01d8, B:94:0x01ea, B:97:0x01ef, B:99:0x01f3, B:101:0x01fb, B:103:0x01ff, B:105:0x0203, B:107:0x0207, B:108:0x020e, B:117:0x0226, B:109:0x0211, B:111:0x0215, B:113:0x0219, B:115:0x021d, B:116:0x0224, B:118:0x022a, B:120:0x0276, B:123:0x0289, B:125:0x028d, B:127:0x0291, B:130:0x0296, B:122:0x0281), top: B:148:0x0005 }] */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC23904b interfaceC23904b;
        float f11;
        WordInfo wordInfo;
        WordInfo wordInfo2;
        Rect rect;
        WordInfo wordInfo3;
        try {
            int action = event.getAction();
            if (action == 0) {
                this.f89766J = event.getX();
                float y11 = event.getY();
                this.f89767K = y11;
                this.f89768L = this.f89766J;
                this.f89769M = y11;
                this.f89784i = false;
                this.f89763G = false;
                this.f89773Q = false;
                this.f89761E = (int) event.getX();
                this.f89775S = false;
                this.f89762F = (int) event.getY();
                this.f89797v = Mode.Normal.ordinal();
                this.f89771O = m97337l0(this.f89761E, this.f89762F);
                boolean zM97339m0 = m97339m0(this.f89761E, this.f89762F);
                this.f89772P = zM97339m0;
                if (this.f89771O) {
                    this.f89765I = Thumb.LEFT.ordinal();
                } else if (zM97339m0) {
                    this.f89765I = Thumb.RIGHT.ordinal();
                }
                if (!this.f89764H) {
                    this.f89782g = this.f89771O || this.f89772P;
                }
            } else if (action == 1) {
                float x11 = event.getX();
                float y12 = event.getY();
                if (this.f89797v != Mode.Normal.ordinal() || this.f89764H) {
                    InterfaceC23904b interfaceC23904b2 = this.f89798w;
                    if (interfaceC23904b2 != null && this.f89759C != null && this.f89760D != null) {
                        interfaceC23904b2.m97357a(event, false, getBookNote());
                    }
                    this.f89764H = false;
                } else if (!this.f89784i) {
                    boolean zM97326g = m97326g(x11, y12);
                    this.f89763G = zM97326g;
                    if (zM97326g && (interfaceC23904b = this.f89798w) != null && this.f89795t != null && this.f89796u != null) {
                        interfaceC23904b.m97357a(event, true, getBookNote());
                    }
                    this.f89764H = false;
                }
                invalidate();
            } else if (action == 2) {
                float x12 = event.getX();
                float y13 = event.getY();
                boolean z11 = Math.abs(x12 - ((float) this.f89761E)) > 15.0f || Math.abs(y13 - ((float) this.f89762F)) > 15.0f;
                this.f89784i = z11;
                if (!z11 || this.f89771O || this.f89772P) {
                    this.f89773Q = false;
                    if (((this.f89772P || this.f89771O) && z11) || z11) {
                        if (this.f89760D == null || this.f89759C == null || (wordInfo = this.f89795t) == null || (wordInfo2 = this.f89796u) == null) {
                            f11 = 0.0f;
                            if (this.f89765I == Thumb.LEFT.ordinal()) {
                                this.f89797v = Mode.MoveSelectForward.ordinal();
                                WordInfo wordInfoM97325f0 = m97325f0(x12, y13);
                                if (wordInfoM97325f0 != null) {
                                    this.f89795t = wordInfoM97325f0;
                                }
                            } else if (this.f89765I == Thumb.RIGHT.ordinal()) {
                                this.f89797v = Mode.MoveSelectBack.ordinal();
                                this.f89775S = y13 - ((float) this.f89761E) <= f11;
                                WordInfo wordInfoM97325f02 = m97325f0(x12, y13);
                                if (wordInfoM97325f02 != null) {
                                    this.f89796u = wordInfoM97325f02;
                                }
                            }
                            invalidate();
                        } else {
                            float f12 = wordInfo.width;
                            float f13 = this.f89785j;
                            float fMax = Math.max(f12 * f13, wordInfo2.width * f13);
                            WordInfo wordInfo4 = this.f89795t;
                            int i11 = wordInfo4.f87555x;
                            int i12 = wordInfo4.f87556y;
                            WordInfo wordInfo5 = this.f89796u;
                            RectF rectFM97336l = m97336l(i11, i12, wordInfo5.f87555x + wordInfo5.width, wordInfo5.f87556y + wordInfo5.height);
                            int i13 = (int) (rectFM97336l.right - rectFM97336l.left);
                            int i14 = this.f89765I;
                            Thumb thumb = Thumb.LEFT;
                            if (i14 != thumb.ordinal()) {
                                int i15 = this.f89765I;
                                Thumb thumb2 = Thumb.RIGHT;
                                if (i15 == thumb2.ordinal() && (rect = this.f89759C) != null && (wordInfo3 = this.f89795t) != null && rect.top <= (wordInfo3.f87556y + wordInfo3.height) * this.f89785j) {
                                    this.f89765I = thumb.ordinal();
                                    int i16 = this.f89759C.top;
                                    float f14 = i16;
                                    WordInfo wordInfo6 = this.f89795t;
                                    int i17 = wordInfo6.f87556y;
                                    int i18 = wordInfo6.height;
                                    f11 = 0.0f;
                                    float f15 = this.f89785j;
                                    if (f14 != (i17 + i18) * f15 || i13 > fMax) {
                                        if (i16 == (i17 + i18) * f15 && i13 > fMax) {
                                            this.f89765I = thumb2.ordinal();
                                        }
                                    } else if (x12 - this.f89761E < 0.0f) {
                                        this.f89765I = thumb.ordinal();
                                    } else {
                                        this.f89765I = thumb2.ordinal();
                                    }
                                }
                                if (this.f89765I == Thumb.LEFT.ordinal()) {
                                }
                                invalidate();
                            } else if (this.f89760D.top + this.f89757A.getHeight() >= this.f89796u.f87556y * this.f89785j) {
                                Thumb thumb3 = Thumb.RIGHT;
                                this.f89765I = thumb3.ordinal();
                                if (this.f89760D.top + this.f89757A.getHeight() != this.f89796u.f87556y * this.f89785j || i13 > fMax) {
                                    if (this.f89760D.top + this.f89757A.getHeight() == this.f89796u.f87556y * this.f89785j && i13 > fMax) {
                                        this.f89765I = thumb.ordinal();
                                    }
                                } else if (x12 - this.f89761E > 0.0f) {
                                    this.f89765I = thumb3.ordinal();
                                } else {
                                    this.f89765I = thumb.ordinal();
                                }
                            }
                            f11 = 0.0f;
                            if (this.f89765I == Thumb.LEFT.ordinal()) {
                            }
                            invalidate();
                        }
                    }
                } else {
                    this.f89773Q = true;
                }
            }
            if (!(this.f89784i && this.f89773Q) && (this.f89782g || this.f89763G || this.f89771O || this.f89772P)) {
                return true;
            }
            return this.f89778c.mo94765h(event);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }

    /* renamed from: p */
    public void m97344p(Canvas canvas) {
        WordInfo wordInfo;
        Paint paint = new Paint(1);
        paint.setColor(Color.argb(94, 0, 255, 255));
        WordInfo wordInfo2 = this.f89795t;
        if (wordInfo2 == null || (wordInfo = this.f89796u) == null) {
            return;
        }
        canvas.drawRect(m97336l(wordInfo2.f87555x, wordInfo2.f87556y, wordInfo.f87555x + wordInfo.width, wordInfo.f87556y + wordInfo.height), paint);
    }

    /* renamed from: p0 */
    public void m97345p0(int w11, int h11) {
        this.f89779d = w11;
        this.f89780e = h11;
        AbstractGestureDetectorOnGestureListenerC23516i abstractGestureDetectorOnGestureListenerC23516i = this.f89778c;
        if (abstractGestureDetectorOnGestureListenerC23516i != null) {
            abstractGestureDetectorOnGestureListenerC23516i.mo94777B(w11, h11);
        }
    }

    /* renamed from: q */
    public void m97346q(Canvas canvas) {
        WordInfo wordInfo;
        int i11;
        WordInfo wordInfo2;
        int i12;
        Paint paint = new Paint(1);
        if (!this.f89764H && ((i11 = (wordInfo = this.f89795t).contentID) > (i12 = (wordInfo2 = this.f89796u).contentID) || (i12 == i11 && wordInfo2.offset <= wordInfo.offset))) {
            this.f89795t = wordInfo2;
        }
        Rect rect = new Rect();
        this.f89760D = rect;
        rect.left = (int) ((this.f89795t.f87555x * this.f89785j) - this.f89757A.getWidth());
        this.f89760D.top = (int) ((this.f89795t.f87556y * this.f89785j) - this.f89757A.getHeight());
        Rect rect2 = this.f89760D;
        rect2.bottom = rect2.top + this.f89757A.getHeight() + 20;
        Rect rect3 = this.f89760D;
        rect3.right = rect3.left + this.f89757A.getWidth() + 20;
        Bitmap bitmap = this.f89757A;
        Rect rect4 = this.f89760D;
        canvas.drawBitmap(bitmap, rect4.left, rect4.top, paint);
    }

    /* renamed from: r */
    public void m97348r() {
        List<WordInfo> list = this.f89787l;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f89787l.size(); i11++) {
            m97350t(this.f89787l.get(i11), this.f89788m.get(i11));
        }
        this.f89783h = false;
    }

    /* renamed from: s */
    public void m97349s(Canvas canvas) {
        WordInfo wordInfo;
        int i11;
        WordInfo wordInfo2;
        int i12;
        Paint paint = new Paint(1);
        if (!this.f89764H && ((i11 = (wordInfo = this.f89796u).contentID) < (i12 = (wordInfo2 = this.f89795t).contentID) || (i11 == i12 && wordInfo.offset <= wordInfo2.offset))) {
            this.f89796u = wordInfo2;
        }
        Rect rect = new Rect();
        this.f89759C = rect;
        WordInfo wordInfo3 = this.f89796u;
        float f11 = wordInfo3.f87555x + wordInfo3.width;
        float f12 = this.f89785j;
        rect.left = (int) (f11 * f12);
        int i13 = (int) ((wordInfo3.f87556y + wordInfo3.height) * f12);
        rect.top = i13;
        rect.bottom = i13 + this.f89758B.getHeight() + 20;
        Rect rect2 = this.f89759C;
        rect2.right = rect2.left + this.f89758B.getWidth() + 20;
        Bitmap bitmap = this.f89758B;
        Rect rect3 = this.f89759C;
        canvas.drawBitmap(bitmap, rect3.left, rect3.top, paint);
    }

    public void setBookPageLoader(C23509b mBookPageLoader) {
        this.f89781f = mBookPageLoader;
    }

    public void setBookReaderInfo(C23512e bookReaderInfo) {
        this.f89777b = bookReaderInfo;
        this.f89776a = bookReaderInfo.f87428z.getBookPageInfo().m94586a().getPageWordsInfo();
    }

    public void setOnSelectTextChangeListener(InterfaceC23904b onSelectTextChangeListener) {
        this.f89798w = onSelectTextChangeListener;
    }

    public void setPageMode(AbstractGestureDetectorOnGestureListenerC23516i pageMode) {
        this.f89778c = pageMode;
        pageMode.mo94768v(this);
        pageMode.mo94777B(this.f89779d, this.f89780e);
        pageMode.m94795u(this.f89781f);
    }

    public void setZoomView(DynamicImageView view) {
        this.f89770N = view;
    }

    /* renamed from: t */
    public void m97350t(WordInfo mMoveFrontWordInfo, WordInfo mLastWordInfo) {
        Path path = new Path();
        if (mMoveFrontWordInfo == null || mLastWordInfo == null) {
            return;
        }
        LineInfo[] lineInfoArr = this.f89776a.lines;
        LineInfo lineInfo = lineInfoArr[mMoveFrontWordInfo.lineIndex];
        LineInfo lineInfo2 = lineInfoArr[mLastWordInfo.lineIndex];
        if (lineInfo == null || lineInfo2 == null) {
            return;
        }
        for (int i11 = lineInfo.index; i11 <= lineInfo2.index; i11++) {
            path.reset();
            WordInfo wordInfoLastWordInfo = this.f89776a.lines[i11].lastWordInfo();
            WordInfo wordInfoFirstWordInfo = this.f89776a.lines[i11].firstWordInfo();
            int i12 = lineInfo.index;
            if (i11 == i12 && i12 == lineInfo2.index) {
                path.addRect(m97338m(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y + mMoveFrontWordInfo.height, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y + mLastWordInfo.height), Path.Direction.CCW);
            } else if (i11 == lineInfo2.index) {
                path.addRect(m97338m(wordInfoFirstWordInfo.f87555x, wordInfoFirstWordInfo.f87556y + wordInfoFirstWordInfo.height, mLastWordInfo.f87555x + mLastWordInfo.width, mLastWordInfo.f87556y + mLastWordInfo.height), Path.Direction.CCW);
            } else if (i11 == i12) {
                path.addRect(m97338m(mMoveFrontWordInfo.f87555x, mMoveFrontWordInfo.f87556y + mMoveFrontWordInfo.height, wordInfoLastWordInfo.f87555x + wordInfoLastWordInfo.width, wordInfoLastWordInfo.f87556y + wordInfoLastWordInfo.height), Path.Direction.CCW);
            } else {
                path.addRect(m97338m(wordInfoFirstWordInfo.f87555x, wordInfoFirstWordInfo.f87556y + wordInfoFirstWordInfo.height, wordInfoLastWordInfo.f87555x + wordInfoLastWordInfo.width, wordInfoLastWordInfo.f87556y + wordInfoLastWordInfo.height), Path.Direction.CCW);
            }
            this.f89800y.add(path);
            this.f89778c.f87480g.f87322c.drawSelectLine(this.f89774R, path);
        }
    }

    /* renamed from: u */
    public final void m97351u(Canvas canvas) {
        WordInfo wordInfo;
        int i11;
        int i12;
        if (this.f89796u == null && this.f89795t == null) {
            return;
        }
        this.f89799x.reset();
        Paint paint = new Paint(1);
        if (this.f89777b.f87402S.m94676c() == 0) {
            paint.setColor(Color.argb(100, 0, 255, 255));
        } else {
            paint.setColor(Color.argb(100, 90, 108, 128));
        }
        WordInfo wordInfo2 = this.f89796u;
        if (wordInfo2 == null || (wordInfo = this.f89795t) == null) {
            return;
        }
        if (!this.f89764H && ((i11 = wordInfo2.contentID) < (i12 = wordInfo.contentID) || (i11 == i12 && wordInfo2.offset <= wordInfo.offset))) {
            this.f89796u = wordInfo;
        }
        LineInfo[] lineInfoArr = this.f89776a.lines;
        LineInfo lineInfo = lineInfoArr[wordInfo.lineIndex];
        LineInfo lineInfo2 = lineInfoArr[this.f89796u.lineIndex];
        int i13 = lineInfo2.index;
        int i14 = lineInfo.index;
        if (i13 >= i14) {
            while (true) {
                int i15 = lineInfo2.index;
                if (i14 > i15) {
                    break;
                }
                LineInfo lineInfo3 = this.f89776a.lines[i14];
                int i16 = lineInfo.index;
                if (i14 == i16 && i16 == i15) {
                    WordInfo wordInfo3 = this.f89795t;
                    int i17 = wordInfo3.f87555x;
                    int i18 = wordInfo3.f87556y;
                    WordInfo wordInfo4 = this.f89796u;
                    this.f89799x.addRect(m97336l(i17, i18, wordInfo4.f87555x + wordInfo4.width, wordInfo4.f87556y + wordInfo4.height), Path.Direction.CCW);
                } else if (i14 == i16) {
                    WordInfo wordInfo5 = this.f89795t;
                    this.f89799x.addRect(m97336l(wordInfo5.f87555x, wordInfo5.f87556y, lineInfo.lastWordInfo().f87555x + lineInfo.lastWordInfo().width, lineInfo.lastWordInfo().f87556y + lineInfo.lastWordInfo().height), Path.Direction.CCW);
                } else if (i14 == i15) {
                    int i19 = lineInfo3.firstWordInfo().f87555x;
                    int i21 = lineInfo3.firstWordInfo().f87556y;
                    WordInfo wordInfo6 = this.f89796u;
                    this.f89799x.addRect(m97336l(i19, i21, wordInfo6.f87555x + wordInfo6.width, wordInfo6.f87556y + wordInfo6.height), Path.Direction.CCW);
                } else {
                    this.f89799x.addRect(m97336l(lineInfo3.firstWordInfo().f87555x, lineInfo3.firstWordInfo().f87556y, lineInfo3.lastWordInfo().f87555x + lineInfo3.lastWordInfo().width, lineInfo3.lastWordInfo().f87556y + lineInfo3.lastWordInfo().height), Path.Direction.CCW);
                }
                i14++;
            }
        }
        canvas.drawPath(this.f89799x, paint);
    }

    /* renamed from: v */
    public final void m97352v(Canvas canvas) {
        if (this.f89797v == Mode.SelectText.ordinal()) {
            m97344p(canvas);
        } else if (this.f89797v == Mode.MoveSelectBack.ordinal() || this.f89797v == Mode.MoveSelectForward.ordinal()) {
            m97351u(canvas);
        }
        m97346q(canvas);
        m97349s(canvas);
    }

    /* renamed from: w */
    public final WordInfo m97353w(float down_X2, float down_Y2) {
        WordInfo wordInfo = null;
        for (LineInfo lineInfo : this.f89776a.lines) {
            WordInfo[] wordInfoArr = lineInfo.words;
            int length = wordInfoArr.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    WordInfo wordInfo2 = wordInfoArr[i11];
                    float f11 = wordInfo2.f87555x;
                    float f12 = this.f89785j;
                    float f13 = f11 * f12;
                    float f14 = (wordInfo2.width * f12) + f13;
                    float f15 = wordInfo2.f87556y * f12;
                    float f16 = (wordInfo2.height * f12) + f15;
                    if (down_X2 >= f13 && down_X2 <= f14 && down_Y2 >= f15 && down_Y2 <= f16) {
                        wordInfo = wordInfo2;
                        break;
                    }
                    i11++;
                }
            }
        }
        return wordInfo;
    }

    /* renamed from: x */
    public String m97354x(int position) {
        StringBuilder sb2 = new StringBuilder();
        if (this.f89795t != null && this.f89796u != null) {
            LineInfo lineInfo = this.f89776a.lines[this.f89788m.get(position).lineIndex];
            LineInfo lineInfo2 = this.f89776a.lines[this.f89796u.lineIndex];
            if (lineInfo != null && lineInfo2 != null) {
                for (int i11 = lineInfo.index; i11 <= lineInfo2.index; i11++) {
                    LineInfo lineInfo3 = this.f89776a.lines[i11];
                    WordInfo wordInfoLastWordInfo = lineInfo3.lastWordInfo();
                    int i12 = lineInfo.index;
                    if (i11 == i12 && i12 == lineInfo2.index) {
                        sb2.append(m97293A(lineInfo2, true, true, this.f89788m.get(position)));
                    } else if (i11 == lineInfo2.index) {
                        sb2.append(m97297E(lineInfo2, false, true));
                    } else if (i11 == i12) {
                        sb2.append(lineInfo.getLineSubString(this.f89788m.get(position).offset + 1, wordInfoLastWordInfo.offset));
                    } else {
                        sb2.append(m97297E(lineInfo3, false, false));
                    }
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: y */
    public String m97355y(int position) {
        StringBuilder sb2 = new StringBuilder();
        WordInfo wordInfo = this.f89795t;
        if (wordInfo != null && this.f89796u != null) {
            LineInfo[] lineInfoArr = this.f89776a.lines;
            LineInfo lineInfo = lineInfoArr[wordInfo.lineIndex];
            LineInfo lineInfo2 = lineInfoArr[this.f89787l.get(position).lineIndex];
            if (lineInfo != null && lineInfo2 != null) {
                int i11 = lineInfo.index;
                while (true) {
                    int i12 = lineInfo2.index;
                    if (i11 > i12) {
                        break;
                    }
                    LineInfo lineInfo3 = this.f89776a.lines[i11];
                    int i13 = lineInfo.index;
                    if (i11 == i13 && i13 == i12) {
                        sb2.append(m97294B(lineInfo2, true, true, this.f89787l.get(position)));
                    } else if (i11 == i12) {
                        sb2.append(m97294B(lineInfo2, false, true, this.f89787l.get(position)));
                    } else if (i11 == i13) {
                        sb2.append(m97297E(lineInfo, true, false));
                    } else {
                        sb2.append(m97297E(lineInfo3, false, false));
                    }
                    i11++;
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: z */
    public final BookNote m97356z(int position) {
        ArrayList<BookNote> arrayListM24990g = this.f89786k.m24990g(this.f89777b.f87412j, this.f89776a.fileID);
        if (!m97308Q(arrayListM24990g)) {
            this.f89789n.clear();
            this.f89789n.addAll(arrayListM24990g);
        }
        WordInfo wordInfo = this.f89787l.get(position);
        WordInfo wordInfo2 = this.f89788m.get(position);
        for (int i11 = 0; i11 < this.f89789n.size(); i11++) {
            BookNote bookNote = this.f89789n.get(i11);
            if (m97317Z(wordInfo, bookNote) || m97318a0(wordInfo2, bookNote)) {
                return bookNote;
            }
        }
        return null;
    }

    /* renamed from: M */
    public void m97304M() {
        this.f89774R = m97334k();
    }

    /* renamed from: i0 */
    public void m97331i0() {
        m97333j0();
        new C23903a().start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f89778c != null) {
            canvas.save();
            this.f89778c.m94786i(canvas);
            canvas.restore();
        }
        if (this.f89782g && !this.f89763G && this.f89797v != Mode.Normal.ordinal()) {
            m97352v(canvas);
        }
        if (this.f89783h) {
            m97348r();
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
    }

    public void setBookNotes(List<BookNote> bookNotes) {
        if (!m97308Q(bookNotes)) {
            this.f89789n.clear();
            this.f89789n.addAll(bookNotes);
        }
    }

    public BookView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f89787l = new ArrayList();
        this.f89788m = new ArrayList();
        this.f89789n = new ArrayList();
        this.f89790o = MergeLine.Normal.ordinal();
        this.f89791p = new ArrayList();
        this.f89792q = new ArrayList();
        this.f89793r = new ArrayList();
        this.f89794s = new ArrayList();
        this.f89797v = Mode.Normal.ordinal();
        this.f89799x = new Path();
        this.f89800y = new ArrayList();
        this.f89801z = new Path();
        this.f89771O = false;
        this.f89772P = false;
        m97303L();
    }

    public BookView(Context context) {
        super(context);
        this.f89787l = new ArrayList();
        this.f89788m = new ArrayList();
        this.f89789n = new ArrayList();
        this.f89790o = MergeLine.Normal.ordinal();
        this.f89791p = new ArrayList();
        this.f89792q = new ArrayList();
        this.f89793r = new ArrayList();
        this.f89794s = new ArrayList();
        this.f89797v = Mode.Normal.ordinal();
        this.f89799x = new Path();
        this.f89800y = new ArrayList();
        this.f89801z = new Path();
        this.f89771O = false;
        this.f89772P = false;
        m97303L();
    }
}
