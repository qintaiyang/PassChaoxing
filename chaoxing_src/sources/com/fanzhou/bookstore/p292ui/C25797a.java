package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.bookshelf.dao.BookSync;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.bookstore.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25797a {

    /* renamed from: a */
    public static C25797a f98741a;

    /* renamed from: a */
    public BookSync m105339a(Context context, BookInfo bookInfo) {
        if (context == null || bookInfo == null || !C6660m.m24253m().m24282u(context) || C26117w.m106865q(bookInfo.getBookCls())) {
            return null;
        }
        BookSync bookSync = new BookSync();
        bookSync.setUid(C6660m.m24253m().m24277p(context));
        if ("1".equals(bookInfo.getBookCls())) {
            bookSync.setSource(7);
        } else {
            if (!"2".equals(bookInfo.getBookCls())) {
                if ("3".equals(bookInfo.getBookCls())) {
                    bookSync.setSource(8);
                }
                return null;
            }
            bookSync.setSource(6);
        }
        bookSync.setOperate(1);
        bookSync.setKey(bookInfo.getSsnum());
        bookSync.setContent(bookInfo.getJson());
        return bookSync;
    }

    /* renamed from: b */
    public static final C25797a m105338b() {
        if (f98741a == null) {
            synchronized (C25797a.class) {
                try {
                    if (f98741a == null) {
                        f98741a = new C25797a();
                    }
                } finally {
                }
            }
        }
        return f98741a;
    }
}
