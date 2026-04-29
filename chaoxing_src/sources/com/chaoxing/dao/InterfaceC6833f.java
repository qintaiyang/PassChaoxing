package com.chaoxing.dao;

import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.document.Book;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.dao.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6833f {
    /* renamed from: a */
    List<Book> mo24034a(int top2, InterfaceC6764d<Book> mapper);

    /* renamed from: b */
    List<Book> mo24035b(InterfaceC6764d<Book> mapper);

    /* renamed from: c */
    List<Book> mo24036c(InterfaceC6764d<Book> mapper);

    /* renamed from: d */
    boolean mo24037d(String ssid, int pageNum);

    boolean delete(String ssid);

    /* renamed from: e */
    boolean mo24038e(Book book);

    /* renamed from: f */
    boolean mo24039f();

    Book get(String ssid, InterfaceC6764d<Book> mapper);
}
