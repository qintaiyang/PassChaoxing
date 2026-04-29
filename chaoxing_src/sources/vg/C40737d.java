package vg;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6663p;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.reader.epub.C23710x0;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.router.reader.bean.BookFormat;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import p584ft.C33161u;
import p878q9.C39260c;
import sa.C40036a;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: vg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40737d extends AbstractC40513g {

    /* renamed from: e */
    public static final int f148387e = 3;

    /* renamed from: c */
    public InterfaceC6831d f148388c;

    /* renamed from: d */
    public C6663p f148389d;

    public C40737d(@NonNull Context context) {
        super(context, 3);
        this.f148388c = new SqliteBookDao(context);
        this.f148389d = new C6663p(context);
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        for (Book book : this.f148389d.m24300a()) {
            try {
                if (book.getBook_source() == 14 && book.getCompleted() == 1) {
                    File fileM134740u = C33161u.m134740u(C6606a.m24016a(m164904b()).getDirectory(), book);
                    BookFormat bookFormat = (fileM134740u == null || !fileM134740u.exists()) ? null : BookFormat.get(C39260c.m159709b(fileM134740u));
                    if (bookFormat != null && bookFormat.isEpub()) {
                        m165589d(m164904b(), book, fileM134740u);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        helper.m164909f(m164904b(), 3);
    }

    /* renamed from: d */
    public final boolean m165589d(Context context, Book book, File bookFile) {
        byte[] bArr;
        EpubInfo epubInfoM95803a = C23710x0.m95803a(context, bookFile, book.getSsid());
        boolean z11 = false;
        if (epubInfoM95803a == null || (epubInfoM95803a.title == null && ((bArr = epubInfoM95803a.coverData) == null || bArr.length == 0))) {
            return false;
        }
        C6335d.m22919d().m22986L().mo22952m("epubInfo: \n" + epubInfoM95803a.toString());
        try {
            if (!new File(C33161u.m134735p(context, book), "Cover.jpg").exists()) {
                byte[] bArr2 = epubInfoM95803a.coverData;
                Bitmap bitmapDecodeByteArray = (bArr2 == null || bArr2.length == 0) ? null : NBSBitmapFactoryInstrumentation.decodeByteArray(bArr2, 0, bArr2.length);
                if (bitmapDecodeByteArray != null) {
                    C40036a.m162737c(C33161u.m134735p(context, book), "Cover.jpg", bitmapDecodeByteArray);
                    bitmapDecodeByteArray.recycle();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Book book2 = this.f148388c.getBook(book.getSsid());
        if (book2 != null) {
            if (book2.getAuthor() == null) {
                book2.setAuthor(epubInfoM95803a.creator);
                book.setAuthor(epubInfoM95803a.creator);
                z11 = true;
            }
            if (book2.getPublisher() == null) {
                book2.setPublisher(epubInfoM95803a.publisher);
                book.setPublisher(epubInfoM95803a.publisher);
                z11 = true;
            }
            if (z11) {
                this.f148388c.update(book2);
            }
        }
        return true;
    }
}
