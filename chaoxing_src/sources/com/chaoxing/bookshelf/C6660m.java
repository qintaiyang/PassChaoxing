package com.chaoxing.bookshelf;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.bookshelf.imports.C6645c;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.task.C26058b;
import java.io.File;
import java.io.IOException;
import java.util.List;
import org.xml.sax.SAXException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6660m {

    /* renamed from: b */
    public static C6660m f20700b;

    /* renamed from: a */
    public InterfaceC6659l f20701a;

    /* renamed from: m */
    public static C6660m m24253m() {
        if (f20700b == null) {
            f20700b = new C6660m();
        }
        return f20700b;
    }

    /* renamed from: A */
    public void m24254A(Context context, Book book, C26058b asyncTaskListenerImpl) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24247u(context, book, asyncTaskListenerImpl);
        }
    }

    /* renamed from: B */
    public void m24255B(Context context, String bookProtocol) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24238l(context, bookProtocol);
        }
    }

    /* renamed from: C */
    public void m24256C(Context context, Intent intent) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24245s(context, intent);
        }
    }

    /* renamed from: D */
    public void m24257D(Context context, Book book) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24242p(context, book);
        }
    }

    /* renamed from: E */
    public void m24258E(Context context, Book book) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24230d(context, book);
        }
    }

    /* renamed from: F */
    public void m24259F(Activity activity, String title, String url) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24234h(activity, title, url);
        }
    }

    /* renamed from: G */
    public void m24260G(Context context, Intent intent, int requestCode) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24244r(context, intent, requestCode);
        }
    }

    /* renamed from: H */
    public void m24261H(InterfaceC6659l callBack) {
        this.f20701a = callBack;
    }

    /* renamed from: I */
    public void m24262I(Activity activity, int requestCode) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24236j(activity, requestCode);
        }
    }

    /* renamed from: a */
    public void m24263a(Context context, Resource resource) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24252z(context, resource);
        }
    }

    /* renamed from: b */
    public Resource m24264b(Book book) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.mo24228b(book);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m24265c(Context context, int requetCode) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.mo24233g(context, requetCode);
        }
        return false;
    }

    /* renamed from: d */
    public void m24266d(List<Book> book) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24239m(book);
        }
    }

    /* renamed from: e */
    public void m24267e(Context context, Book book) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24250x(context, book);
        }
    }

    /* renamed from: f */
    public void m24268f(Context context, Book book) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24237k(context, book);
        }
    }

    /* renamed from: g */
    public void m24269g(Context context, String sid, String name, String type) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24225B(context, sid, name, type);
        }
    }

    /* renamed from: h */
    public File m24270h() {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.mo24235i();
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC6664q m24271i() {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.mo24249w();
        }
        return null;
    }

    /* renamed from: j */
    public InterfaceC6659l m24272j() {
        return this.f20701a;
    }

    /* renamed from: k */
    public Activity m24273k() {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.getCurrentActivity();
        }
        return null;
    }

    /* renamed from: l */
    public String m24274l(Context context) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        return interfaceC6659l != null ? interfaceC6659l.mo24227a(context) : "";
    }

    /* renamed from: n */
    public String m24275n(Context context) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        return interfaceC6659l != null ? interfaceC6659l.mo24240n(context) : "";
    }

    /* renamed from: o */
    public int m24276o(Context context) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.mo24224A(context);
        }
        return 0;
    }

    /* renamed from: p */
    public String m24277p(Context context) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        return interfaceC6659l != null ? interfaceC6659l.mo24226C(context) : "";
    }

    /* renamed from: q */
    public int m24278q() {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            return interfaceC6659l.mo24251y();
        }
        return 0;
    }

    /* renamed from: r */
    public String m24279r(Context context) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        return interfaceC6659l != null ? interfaceC6659l.mo24248v(context) : "";
    }

    /* renamed from: s */
    public void m24280s(Context context, int bookRawId) throws SAXException, IOException {
        new C6645c(context).m24105g(bookRawId);
    }

    /* renamed from: t */
    public void m24281t(Context context, int schoolId, String dxid, String ssid, String d11) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24241o(context, schoolId, dxid, ssid, d11);
        }
    }

    /* renamed from: u */
    public boolean m24282u(Context context) {
        return this.f20701a.mo24231e(context);
    }

    /* renamed from: v */
    public void m24283v(Activity activity, int requestCode, int resultCode, Intent data) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.onActivityResult(activity, requestCode, resultCode, data);
        }
    }

    /* renamed from: w */
    public void m24284w(Context context) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24246t(context);
        }
    }

    /* renamed from: x */
    public void m24285x(String ssid) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24243q(ssid);
        }
    }

    /* renamed from: y */
    public void m24286y(Context context, String isbn) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24232f(context, isbn);
        }
    }

    /* renamed from: z */
    public void m24287z(Context context, Book book, Throwable error) {
        InterfaceC6659l interfaceC6659l = this.f20701a;
        if (interfaceC6659l != null) {
            interfaceC6659l.mo24229c(context, book, error);
        }
    }
}
