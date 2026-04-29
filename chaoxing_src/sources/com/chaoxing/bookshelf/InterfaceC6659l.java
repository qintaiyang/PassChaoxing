package com.chaoxing.bookshelf;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.task.C26058b;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6659l {
    /* renamed from: A */
    int mo24224A(Context context);

    /* renamed from: B */
    void mo24225B(Context context, String sid, String name, String type);

    /* renamed from: C */
    String mo24226C(Context context);

    /* renamed from: a */
    String mo24227a(Context context);

    /* renamed from: b */
    Resource mo24228b(Book book);

    /* renamed from: c */
    void mo24229c(Context context, Book book, Throwable error);

    /* renamed from: d */
    void mo24230d(Context context, Book book);

    /* renamed from: e */
    boolean mo24231e(Context context);

    /* renamed from: f */
    void mo24232f(Context context, String isbn);

    /* renamed from: g */
    boolean mo24233g(Context context, int requetCode);

    Activity getCurrentActivity();

    /* renamed from: h */
    void mo24234h(Activity activity, String title, String url);

    /* renamed from: i */
    File mo24235i();

    /* renamed from: j */
    void mo24236j(Activity activity, int requestCode);

    /* renamed from: k */
    void mo24237k(Context context, Book book);

    /* renamed from: l */
    void mo24238l(Context context, String bookProtocol);

    /* renamed from: m */
    void mo24239m(List<Book> books);

    /* renamed from: n */
    String mo24240n(Context context);

    /* renamed from: o */
    void mo24241o(Context context, int schoolId, String dxid, String ssid, String d11);

    void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data);

    /* renamed from: p */
    void mo24242p(Context context, Book book);

    /* renamed from: q */
    void mo24243q(String ssid);

    /* renamed from: r */
    void mo24244r(Context context, Intent intent, int requestCode);

    /* renamed from: s */
    void mo24245s(Context context, Intent intent);

    /* renamed from: t */
    void mo24246t(Context context);

    /* renamed from: u */
    void mo24247u(Context context, Book book, C26058b asyncTaskListenerImpl);

    /* renamed from: v */
    String mo24248v(Context context);

    /* renamed from: w */
    InterfaceC6664q mo24249w();

    /* renamed from: x */
    void mo24250x(Context context, Book book);

    /* renamed from: y */
    int mo24251y();

    /* renamed from: z */
    void mo24252z(Context context, Resource resource);
}
