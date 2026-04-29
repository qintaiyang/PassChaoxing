package vg;

import android.content.Context;
import android.os.Environment;
import androidx.annotation.NonNull;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6663p;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import ie.C33960f;
import java.io.File;
import p010a9.C0112b;
import p878q9.C39261d;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40735b extends AbstractC40513g {

    /* renamed from: e */
    public static final int f148381e = 1;

    /* renamed from: c */
    public InterfaceC6831d f148382c;

    /* renamed from: d */
    public C6663p f148383d;

    public C40735b(@NonNull Context context) {
        super(context, 1);
        this.f148382c = new SqliteBookDao(context);
        this.f148383d = new C6663p(context);
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        m165586e();
        m165585d();
        helper.m164909f(m164904b(), 1);
    }

    /* renamed from: d */
    public final void m165585d() {
        String str;
        File file;
        if (C0112b.m561b()) {
            str = "chaoxingmobile_inhouse";
        } else {
            str = "chaoxingmobile";
        }
        File file2 = new File(Environment.getExternalStorageDirectory(), "chaoxing/" + str);
        File directory = C6606a.m24016a(m164904b()).getDirectory();
        for (Book book : this.f148383d.m24300a()) {
            String bookPath = book.getBookPath();
            if (!C33960f.m137127c(bookPath)) {
                if (!bookPath.startsWith(directory.getAbsolutePath())) {
                    try {
                        File file3 = new File(bookPath);
                        File file4 = new File(directory.getAbsolutePath(), file3.getName());
                        C39261d.m159727d(file3, file4);
                        book.setBookPath(file4.getAbsolutePath());
                        this.f148382c.update(book);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    file = new File(file2, book.getSsid());
                    File file5 = new File(directory, book.getSsid());
                    if (!file.exists()) {
                    }
                }
            } else {
                try {
                    file = new File(file2, book.getSsid());
                    File file52 = new File(directory, book.getSsid());
                    if (!file.exists() && !file52.exists()) {
                        C39261d.m159727d(file, file52);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    /* renamed from: e */
    public final void m165586e() {
        String str;
        if (C0112b.m561b()) {
            str = "chaoxingmobile_inhouse";
        } else {
            str = "chaoxingmobile";
        }
        File file = new File(new File(Environment.getExternalStorageDirectory(), "chaoxing/" + str), C6606a.f20460b);
        File directory = C6606a.m24017b(m164904b(), C6606a.f20460b).getDirectory();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                File file3 = new File(directory, file2.getName());
                if (!file3.exists()) {
                    try {
                        C39261d.m159727d(file2, file3);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }
}
