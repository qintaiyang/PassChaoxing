package com.chaoxing.bookshelf.dao;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.dao.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6619i extends SqliteShelfDao {

    /* renamed from: b */
    public static final String f20503b = "com.chaoxing.widget.BookWidget_update";

    /* renamed from: a */
    public Context f20504a;

    @Override // com.chaoxing.dao.SqliteShelfDao, com.chaoxing.dao.InterfaceC6834g
    public boolean delete(String ssid) {
        new Book().ssid = ssid;
        Intent intent = new Intent();
        intent.setAction(f20503b);
        this.f20504a.sendBroadcast(intent);
        return super.delete(ssid);
    }

    /* renamed from: g */
    public void m24043g(Context context, String ssid, String dlPath, int completed) {
        Book book = new Book();
        book.setSsid(ssid);
        book.setBookProtocol(dlPath);
        book.setCompleted(completed);
        insert(book, context);
    }

    public C6619i(Context context) {
        super(context.getApplicationContext());
        this.f20504a = context.getApplicationContext();
    }

    /* renamed from: h */
    public void m24044h(Context context, String ssid, String dlPath, int completed) {
        update(context, ssid, dlPath, completed);
    }

    @Override // com.chaoxing.dao.SqliteShelfDao, com.chaoxing.dao.InterfaceC6834g
    public boolean delete(String ssid, Context contexts) {
        this.f20504a = contexts;
        new Book().ssid = ssid;
        Intent intent = new Intent();
        intent.setAction(f20503b);
        this.f20504a.sendBroadcast(intent);
        return super.delete(ssid, this.f20504a);
    }
}
