package com.chaoxing.reader.epub;

import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23691w0 {

    /* renamed from: a */
    public List<PageMark> f88190a;

    /* renamed from: b */
    public List<BookMarks> f88191b;

    /* renamed from: a */
    public List<BookMarks> m95651a() {
        if (this.f88191b == null) {
            this.f88191b = new ArrayList();
        }
        return this.f88191b;
    }

    /* renamed from: b */
    public List<PageMark> m95652b() {
        if (this.f88190a == null) {
            this.f88190a = new ArrayList();
        }
        return this.f88190a;
    }

    /* renamed from: c */
    public void m95653c(List<BookMarks> bookMarkList) {
        this.f88191b = bookMarkList;
    }

    /* renamed from: d */
    public void m95654d(List<PageMark> markList) {
        this.f88190a = markList;
    }
}
