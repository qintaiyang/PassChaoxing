package p996uq;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import br.C3013a;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.reader.pdz.document.BookMeta;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBookOnline;
import cr.C32295d;
import cr.C32296e;
import gr.C33381a;
import gr.C33386f;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import org.xml.sax.SAXException;
import p1024vq.C40785a;
import p1024vq.C40786b;
import p1024vq.C40788d;
import p1024vq.C40789e;
import p1024vq.C40790f;
import p1024vq.C40791g;
import p1024vq.C40792h;
import p929rq.C39597e;
import p929rq.C39599g;
import p929rq.C39600h;
import p929rq.C39601i;
import p949sq.AbstractC40082a;
import p949sq.AbstractC40083b;
import p949sq.C40084c;
import p949sq.C40085d;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40554b extends AbstractC40082a {

    /* renamed from: e */
    public int f147942e;

    /* renamed from: f */
    public List<C40086e<C39597e>> f147943f;

    /* renamed from: g */
    public InterfaceC40555c f147944g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uq.b$a */
    public class a extends C40084c.e<C40086e<?>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f147945a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f147946b;

        public a(final boolean val$openByURI, final MutableLiveData val$liveData) {
            this.f147945a = val$openByURI;
            this.f147946b = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f147946b.setValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40086e<?> mo96465a() throws Exception {
            if (!TextUtils.isEmpty(C40554b.this.f146078a.m160728j())) {
                CReader.get().getCallback().closeCReaderUserDB();
            }
            CReader.get().getCallback().setCReaderUserName(C40554b.this.f146078a.m160728j());
            if (this.f147945a) {
                C40554b.this.m164984r();
            } else {
                C40554b.this.m164983q();
            }
            C40554b c40554b = C40554b.this;
            AbstractC40083b abstractC40083bM164977k = c40554b.m164977k(c40554b.f146078a);
            if (abstractC40083bM164977k == null) {
                return C40086e.m162957c("打开失败!");
            }
            C40086e<?> c40086eMo162942h = abstractC40083bM164977k.mo162942h();
            if (c40086eMo162942h.m162969o()) {
                C40554b.this.m164981o();
                C40554b.this.f147944g = abstractC40083bM164977k.mo162939e();
            }
            return c40086eMo162942h;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(C40086e<?> bookResource) {
            this.f147946b.setValue(bookResource);
        }
    }

    /* renamed from: l */
    public int m164978l() {
        return this.f147942e;
    }

    /* renamed from: m */
    public InterfaceC40555c m164979m() {
        return this.f147944g;
    }

    /* renamed from: n */
    public LiveData<C40086e<?>> m164980n(boolean openByURI) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new a(openByURI, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: o */
    public final void m164981o() {
        CBookOnline cBookOnlineM160725g;
        if (this.f146078a.m160741w() && (cBookOnlineM160725g = this.f146078a.m160725g()) != null && ((cBookOnlineM160725g.isCourseChapterBook() || cBookOnlineM160725g.isReadChapter()) && cBookOnlineM160725g.getPages() <= this.f146078a.m160733o())) {
            m164982p();
            return;
        }
        List<C39600h> listM160734p = this.f146078a.m160734p();
        int iM160737s = this.f146078a.m160737s();
        if (listM160734p == null || listM160734p.size() <= 0) {
            return;
        }
        int i11 = 0;
        boolean z11 = false;
        for (int i12 = 0; i12 < listM160734p.size(); i12++) {
            C39600h c39600h = listM160734p.get(i12);
            if (c39600h.m160746b() > 0) {
                for (int iM160748d = c39600h.m160748d(); iM160748d <= c39600h.m160746b(); iM160748d++) {
                    if (c39600h.m160747c() == 6) {
                        if (iM160748d == iM160737s) {
                            z11 = true;
                        }
                        i11++;
                    }
                    if (!z11) {
                        this.f147942e++;
                    }
                    C39597e c39597e = new C39597e();
                    if (!this.f146078a.m160741w()) {
                        c39597e.m160683p(this.f146078a.m160721c().getBookPath());
                    }
                    c39597e.m160687t(iM160748d);
                    c39597e.m160688u(c39600h.m160747c());
                    c39597e.m160671d().set(C39601i.m160753b().m160763j(), C39601i.m160753b().m160762h() - C39601i.m160753b().m160760f());
                    this.f147943f.add(C40086e.m162958d(c39597e));
                }
            }
        }
        this.f146078a.m160712L(i11);
    }

    /* renamed from: p */
    public final void m164982p() {
        List<C39600h> listM160734p = this.f146078a.m160734p();
        if (listM160734p == null || listM160734p.size() <= 0) {
            return;
        }
        int pages = this.f146078a.m160725g().getPages();
        int i11 = 0;
        while (true) {
            if (i11 >= listM160734p.size()) {
                break;
            }
            C39600h c39600h = listM160734p.get(i11);
            if (c39600h.m160747c() == 6) {
                if (pages <= 0) {
                    pages = c39600h.m160746b();
                }
                for (int iM160748d = c39600h.m160748d(); iM160748d <= pages; iM160748d++) {
                    C39597e c39597e = new C39597e();
                    c39597e.m160687t(iM160748d);
                    c39597e.m160688u(c39600h.m160747c());
                    c39597e.m160671d().set(C39601i.m160753b().m160763j(), C39601i.m160753b().m160762h() - C39601i.m160753b().m160760f());
                    this.f147943f.add(C40086e.m162958d(c39597e));
                }
            } else {
                i11++;
            }
        }
        this.f146078a.m160712L(pages);
    }

    /* renamed from: q */
    public final void m164983q() throws Throwable {
        if (!this.f146078a.m160741w()) {
            Book bookM160721c = this.f146078a.m160721c();
            Book bookM4575a = C3013a.m4574b().m4575a(this.f146078a.m160721c().getSsId());
            if (bookM4575a != null) {
                C3013a.m4574b().m4578e(bookM160721c, bookM4575a);
            }
            bookM160721c.setBookPath(C33381a.m135248d(this.f146078a.m160729k(), bookM160721c).getAbsolutePath());
            this.f146078a.m160744z(new File(bookM160721c.getBookPath()).getParent());
            return;
        }
        C39599g c39599g = this.f146078a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f146078a.m160729k().getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("online_cache");
        sb2.append(str);
        sb2.append(this.f146078a.m160725g().getSsId());
        c39599g.m160744z(sb2.toString());
    }

    /* renamed from: r */
    public final void m164984r() throws NoSuchAlgorithmException, SAXException, IOException {
        Book bookM160721c = this.f146078a.m160721c();
        this.f146078a.m160744z(new File(bookM160721c.getBookPath()).getParent());
        if (bookM160721c.getBookPath().toLowerCase().endsWith(BookFormat.FORMAT_PDF)) {
            bookM160721c.setBookType(2);
            C3013a.m4574b().m4576c(this.f146078a);
            return;
        }
        bookM160721c.setBookType(0);
        BookMeta bookMetaM162953e = C40085d.m162949a().m162953e(bookM160721c.getBookPath());
        if (bookMetaM162953e != null) {
            bookM160721c.setSsId(bookMetaM162953e.getSsid());
            bookM160721c.setTitle(bookMetaM162953e.getTitle());
            C3013a.m4574b().m4576c(this.f146078a);
        }
    }

    /* renamed from: s */
    public C40554b m164985s(List<C40086e<C39597e>> list) {
        this.f147943f = list;
        return this;
    }

    public C40554b(C39599g bookStorage) {
        super(bookStorage);
    }

    /* renamed from: k */
    public AbstractC40083b m164977k(C39599g bookStorage) {
        if (bookStorage.m160741w()) {
            C40785a c40785a = new C40785a(bookStorage);
            this.f146078a.m160702B(3);
            return c40785a;
        }
        if (bookStorage.m160721c().getBookType() == 2) {
            C40786b c40786b = new C40786b(bookStorage);
            this.f146078a.m160702B(2);
            return c40786b;
        }
        if (bookStorage.m160721c().getBookType() == 3) {
            this.f146078a.m160702B(3);
            int iM135289c = C33386f.m135289c(bookStorage.m160721c().getBookPath());
            this.f146078a.m160701A(iM135289c);
            if (iM135289c == 50) {
                return new C40788d(bookStorage);
            }
            if (iM135289c == 51) {
                return new C40789e(bookStorage);
            }
            return null;
        }
        if (C33960f.m137137m(this.f146078a.m160721c().getBookPath()) && new File(this.f146078a.m160721c().getBookPath()).exists()) {
            this.f146078a.m160702B(3);
            int bookType = C40085d.m162949a().m162952d().getBookType(this.f146078a.m160721c().getBookPath());
            this.f146078a.m160701A(bookType);
            if (bookType == 4) {
                return new C40791g(this.f146078a);
            }
            if (bookType == 1) {
                return new C40790f(this.f146078a);
            }
            if (bookType == 2) {
                return new C40792h(this.f146078a);
            }
            if (bookType == 50) {
                return new C40788d(this.f146078a);
            }
            if (bookType == 51) {
                return new C40789e(this.f146078a);
            }
            return null;
        }
        return null;
    }

    /* renamed from: t */
    public void m164986t(C39599g bookStorage) {
        if (bookStorage.m160736r() != null) {
            try {
                C32296e c32296e = new C32296e();
                if (!TextUtils.isEmpty(bookStorage.m160736r()) && c32296e.m131640a(bookStorage.m160736r())) {
                    new C32295d().m131639b(bookStorage);
                }
                if (this.f146078a.m160726h() != null) {
                    C3013a.m4574b().m4579f(this.f146078a);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
