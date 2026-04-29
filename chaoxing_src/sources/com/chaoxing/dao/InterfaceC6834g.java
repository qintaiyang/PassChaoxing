package com.chaoxing.dao;

import android.content.Context;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.document.Book;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.dao.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6834g {
    void changeClassify(String oldClassify, String newClassify);

    boolean delete(String ssid);

    boolean delete(String ssid, Context context);

    boolean deleteAllShelfBooks();

    Book get(String ssid, InterfaceC6764d<Book> mapper);

    List<Book> getAllshelfbooks();

    List<Book> getBooksByClassify(String uuid, InterfaceC6764d<Book> mapper);

    List<Book> getBooksInClassifies(String[] uuids, InterfaceC6764d<Book> mapper);

    boolean insert(Book book);

    boolean insert(Book book, Context context);

    boolean insertShelfAddBook(Book book);

    boolean isExist(String ssid);

    boolean isExist(String ssid, Context context);

    boolean updateBookProtocol(String ssid, String bookProtocol);

    void updateClassify(String ssid, String uuid);

    void updateCompletedFlag(String ssid);

    void updateCompletedFlag(String ssid, int flag);

    void updateCompletedFlag(String ssid, long downloadTime);

    void updateLastestTime(String ssid);

    void updateOrder(String ssid, int orderNo);
}
