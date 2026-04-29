package gr;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBook;
import ie.C33960f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33381a {

    /* renamed from: a */
    public static final String[] f127976a = {"未知页", "封面页", "书名页", "版权页", "前言页", "正文页", "插页", "附录页", "封底页"};

    /* renamed from: b */
    public static final String[] f127977b = {BookFormat.FORMAT_PDZ, BookFormat.FORMAT_EPUB, BookFormat.FORMAT_PDF, BookFormat.FORMAT_PDG, BookFormat.FORMAT_TXT, BookFormat.FORMAT_PDZX, ".doc", ".xls", ".ppt", ".docx", ".xlsx", ".pptx", BookFormat.FORMAT_PDF, BookFormat.FORMAT_TXT, ".wps", ".mp4"};

    /* renamed from: f */
    public static String m135250f(File bookfile) throws NoSuchAlgorithmException, IOException {
        int length;
        byte[] bArr;
        try {
            FileInputStream fileInputStream = new FileInputStream(bookfile);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (bookfile.length() > 1024) {
                length = 1024;
                bArr = new byte[1024];
            } else {
                length = (int) bookfile.length();
                bArr = new byte[length];
            }
            fileInputStream.read(bArr, 0, length);
            messageDigest.update(bArr, 0, length);
            fileInputStream.close();
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static int m135245a(C39599g bookStorage) {
        if (bookStorage == null) {
            return 2;
        }
        if (bookStorage.m160741w()) {
            return 1;
        }
        return bookStorage.m160721c().getReadFrom() == 0 ? 0 : 2;
    }

    /* renamed from: b */
    public static File m135246b(File homeFolder, String ssid) {
        return new File(homeFolder, ssid);
    }

    /* renamed from: c */
    public static String m135247c(int bookType) {
        String[] strArr = f127977b;
        return (bookType < 0 || bookType >= strArr.length) ? strArr[0] : strArr[bookType];
    }

    /* renamed from: e */
    public static File m135249e(File homeFolder, String ssid, String extType) {
        return new File(m135246b(homeFolder, ssid), ssid + extType);
    }

    /* renamed from: g */
    public static int m135251g(CBook cBook) {
        int iLastIndexOf;
        if (cBook == null) {
            return -1;
        }
        if (cBook.getFormat() != null) {
            if (cBook.getFormat().isPdf()) {
                return 2;
            }
            if (cBook.getFormat().isPdg()) {
                return 3;
            }
            return cBook.getFormat().isPdz() ? 0 : -1;
        }
        if (C33960f.m137127c(cBook.getPath()) || (iLastIndexOf = cBook.getPath().lastIndexOf(C3734b.f7400h)) < 0) {
            return -1;
        }
        cBook.setFormat(BookFormat.get(cBook.getPath().substring(iLastIndexOf)));
        return m135251g(cBook);
    }

    /* renamed from: d */
    public static File m135248d(File homeFolder, Book book) {
        if (TextUtils.isEmpty(book.getBookPath())) {
            return m135249e(homeFolder, book.getSsId(), m135247c(book.getBookType()));
        }
        return new File(book.getBookPath());
    }

    /* renamed from: h */
    public static String m135252h(int pt2) {
        switch (pt2) {
            case 1:
                return "封面页";
            case 2:
                return "书名页";
            case 3:
                return "版权页";
            case 4:
                return "前言页";
            case 5:
                return "目录页";
            case 6:
                return "正文页";
            case 7:
                return "插页";
            case 8:
                return "附录页";
            case 9:
                return "封底页";
            default:
                return "未知页";
        }
    }

    /* renamed from: i */
    public static String m135253i(int pt2) {
        String string = C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_unk_page);
        switch (pt2) {
            case 1:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_cov_page);
            case 2:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_bok_page);
            case 3:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_leg_page);
            case 4:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_fow_page);
            case 5:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_cat_page);
            case 6:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_txt_page);
            case 7:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_insert_page);
            case 8:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_att_page);
            case 9:
                return C8104e.m30969l().m30979m().getString(C23502R.string.lib_reader_bac_page);
            default:
                return string;
        }
    }

    /* renamed from: j */
    public static String m135254j(int id2) {
        return C8104e.m30969l().m30979m().getString(id2);
    }

    /* renamed from: k */
    public static boolean m135255k(String bookPath) {
        int iLastIndexOf;
        BookFormat bookFormat;
        if (TextUtils.isEmpty(bookPath) || (iLastIndexOf = bookPath.lastIndexOf(C3734b.f7400h)) < 0 || (bookFormat = BookFormat.get(bookPath.substring(iLastIndexOf))) == null || (!bookFormat.isPdz() && !bookFormat.isPdg() && !bookFormat.isPdf())) {
            return false;
        }
        return true;
    }
}
