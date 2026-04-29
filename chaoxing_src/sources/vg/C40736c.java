package vg;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6663p;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import ie.C33960f;
import java.io.File;
import p878q9.C39258a;
import p878q9.C39261d;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40736c extends AbstractC40513g {

    /* renamed from: e */
    public static final int f148384e = 2;

    /* renamed from: c */
    public InterfaceC6831d f148385c;

    /* renamed from: d */
    public C6663p f148386d;

    public C40736c(@NonNull Context context) {
        super(context, 2);
        this.f148385c = new SqliteBookDao(context);
        this.f148386d = new C6663p(context);
    }

    /* renamed from: d */
    private void m165587d() {
        File file;
        File directory = C39258a.m159706h(m164904b()).getDirectory();
        File directory2 = C6606a.m24016a(m164904b()).getDirectory();
        for (Book book : this.f148386d.m24300a()) {
            String bookPath = book.getBookPath();
            if (!C33960f.m137127c(bookPath)) {
                if (!bookPath.startsWith(directory2.getAbsolutePath())) {
                    try {
                        File file2 = new File(bookPath);
                        File file3 = new File(directory2.getAbsolutePath(), file2.getName());
                        C39261d.m159727d(file2, file3);
                        book.setBookPath(file3.getAbsolutePath());
                        this.f148385c.update(book);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    file = new File(directory, book.getSsid());
                    File file4 = new File(directory2, book.getSsid());
                    if (!file.exists()) {
                    }
                }
            } else {
                try {
                    file = new File(directory, book.getSsid());
                    File file42 = new File(directory2, book.getSsid());
                    if (!file.exists() && !file42.exists()) {
                        C39261d.m159727d(file, file42);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    /* renamed from: e */
    private void m165588e() {
        File directory = C39258a.m159707i(m164904b(), C6606a.f20460b, new String[0]).getDirectory();
        File directory2 = C6606a.m24017b(m164904b(), C6606a.f20460b).getDirectory();
        File[] fileArrListFiles = directory.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                File file2 = new File(directory2, file.getName());
                if (!file2.exists()) {
                    try {
                        C39261d.m159727d(file, file2);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        m165588e();
        m165587d();
        helper.m164909f(m164904b(), 2);
    }
}
