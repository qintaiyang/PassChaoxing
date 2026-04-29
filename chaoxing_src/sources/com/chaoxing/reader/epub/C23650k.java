package com.chaoxing.reader.epub;

import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Bookmark;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23650k {

    /* renamed from: a */
    public int f88041a;

    /* renamed from: b */
    public int f88042b;

    /* renamed from: c */
    public String f88043c;

    /* renamed from: d */
    public Bookmark f88044d;

    /* renamed from: e */
    public PageMark f88045e;

    /* renamed from: f */
    public int f88046f;

    /* renamed from: g */
    public int f88047g;

    /* renamed from: a */
    public C23650k m95499a() {
        C23650k c23650k = new C23650k();
        c23650k.f88041a = this.f88041a;
        c23650k.f88042b = this.f88042b;
        c23650k.f88043c = this.f88043c;
        Bookmark bookmark = this.f88044d;
        if (bookmark != null) {
            c23650k.f88044d = bookmark.copy();
        }
        return c23650k;
    }
}
