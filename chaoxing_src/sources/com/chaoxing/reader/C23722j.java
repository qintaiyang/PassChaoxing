package com.chaoxing.reader;

import android.content.Context;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.BookPagesInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23722j {

    /* renamed from: h */
    public static final int f88424h = -1;

    /* renamed from: i */
    public static final int f88425i = 0;

    /* renamed from: j */
    public static final int f88426j = 1;

    /* renamed from: k */
    public static final int f88427k = 2;

    /* renamed from: l */
    public static final int f88428l = 4;

    /* renamed from: m */
    public static final int f88429m = 7;

    /* renamed from: n */
    public static final int f88430n = 10;

    /* renamed from: o */
    public static final int f88431o = 2;

    /* renamed from: p */
    public static final int f88432p = 1;

    /* renamed from: q */
    public static final int f88433q = 0;

    /* renamed from: r */
    public static final int f88434r = -1;

    /* renamed from: a */
    public Context f88435a;

    /* renamed from: b */
    public InterfaceC23517j f88436b;

    /* renamed from: c */
    public C23512e f88437c;

    /* renamed from: d */
    public BookPagesInfo f88438d;

    /* renamed from: e */
    public final int f88439e = 6;

    /* renamed from: f */
    public final int f88440f = -5;

    /* renamed from: g */
    public int f88441g = 0;

    /* renamed from: c */
    public void m95850c() {
        this.f88438d = null;
    }

    /* renamed from: a */
    public boolean m95848a() {
        return this.f88437c.f87402S.m94678e() < 6;
    }

    /* renamed from: b */
    public boolean m95849b() {
        return this.f88437c.f87402S.m94678e() > -5;
    }

    /* renamed from: d */
    public int m95851d() {
        return this.f88437c.f87402S.m94678e();
    }

    /* renamed from: e */
    public final boolean m95852e() {
        if (this.f88438d == null && this.f88437c.f87428z.mBookPageInfo != null) {
            BookPagesInfo bookPagesInfo = new BookPagesInfo();
            this.f88438d = bookPagesInfo;
            bookPagesInfo.setRecord(this.f88437c.f87428z.mBookPageInfo.f87321b.pageWordsInfo.getFirstWordRecord());
        }
        BookPagesInfo bookPagesInfo2 = this.f88438d;
        if (bookPagesInfo2 == null) {
            return false;
        }
        this.f88437c.f87416n.m96996n1(bookPagesInfo2);
        return true;
    }

    /* renamed from: f */
    public void m95853f(int value) {
        this.f88441g = 100;
        if (m95852e()) {
            this.f88437c.f87416n.m96930O1(value);
            this.f88437c.f87402S.m94689p(value);
        } else {
            InterfaceC23517j interfaceC23517j = this.f88436b;
            if (interfaceC23517j != null) {
                interfaceC23517j.m94804d(true);
            }
            this.f88441g = 50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C23722j(Context mContext) {
        this.f88435a = mContext;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) mContext;
        this.f88436b = interfaceC23517j;
        this.f88437c = interfaceC23517j.m94802b();
    }

    /* renamed from: g */
    public void m95854g() {
        if (!m95848a()) {
            this.f88441g = 1;
            return;
        }
        this.f88441g = 100;
        if (!m95852e()) {
            this.f88436b.m94804d(true);
            this.f88441g = 50;
        } else if (this.f88437c.f87416n.m96939R1() == -1) {
            this.f88441g = 50;
        } else {
            this.f88437c.f87402S.m94695v();
        }
    }

    /* renamed from: h */
    public void m95855h(int value) {
        if (!m95848a()) {
            this.f88441g = 1;
            return;
        }
        this.f88441g = 100;
        if (!m95852e()) {
            this.f88436b.m94804d(true);
            this.f88441g = 50;
        } else if (this.f88437c.f87416n.m96939R1() == -1) {
            this.f88441g = 50;
        } else {
            this.f88437c.f87416n.m96930O1(value);
            this.f88437c.f87402S.m94696w(value);
        }
    }

    /* renamed from: i */
    public void m95856i() {
        if (!m95849b()) {
            this.f88441g = -1;
            return;
        }
        this.f88441g = -100;
        if (!m95852e()) {
            this.f88436b.m94804d(true);
            this.f88441g = -50;
        } else if (this.f88437c.f87416n.m96942S1() == -1) {
            this.f88441g = -50;
        } else {
            this.f88437c.f87402S.m94697x();
        }
    }

    /* renamed from: j */
    public void m95857j(int value) {
        if (!m95849b()) {
            this.f88441g = -1;
            return;
        }
        this.f88441g = -100;
        if (!m95852e()) {
            this.f88436b.m94804d(true);
            this.f88441g = -50;
        } else if (this.f88437c.f87416n.m96942S1() == -1) {
            this.f88441g = -50;
        } else {
            this.f88437c.f87416n.m96930O1(value);
            this.f88437c.f87402S.m94698y(value);
        }
    }
}
