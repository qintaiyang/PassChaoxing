package com.chaoxing.dao;

import android.content.Context;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.document.Book;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.dao.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6831d {
    boolean delete(String ssid);

    boolean deleteAllBooks();

    boolean exist(String ssid);

    boolean existMd5(String md5);

    boolean existPath(String path);

    Book get(String ssid, InterfaceC6764d<Book> mapper);

    Book getBook(String ssid);

    List<Book> getByMd5(String md5);

    boolean insertIfNotExist(Book book);

    boolean insertIfNotExist(Book book, Context context);

    boolean update(Book book);

    boolean updateBookName(String ssid, String bookName);

    boolean updateMd5(String ssid, String md5);
}
