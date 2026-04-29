package p584ft;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.document.Book;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.reader.CReader;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.router.reader.bean.CBookOnline;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C33161u extends C6783l {

    /* renamed from: c */
    public static final String f127499c = "u";

    /* renamed from: d */
    public static final String f127500d = "!@#$%^&*()_+\\-}{/.,?><~、】【‘；’、。，￥……）（|:\"\\[\\]\\\\";

    /* renamed from: E */
    public static File m134716E(String bookPath) {
        String strSubstring;
        if (bookPath != null && bookPath.length() > 0) {
            if (new File(bookPath).isDirectory()) {
                return m134714C(bookPath);
            }
            int iLastIndexOf = bookPath.lastIndexOf("/");
            if (iLastIndexOf > -1 && (strSubstring = bookPath.substring(0, iLastIndexOf)) != null) {
                return m134714C(strSubstring);
            }
        }
        return null;
    }

    /* renamed from: I */
    public static Intent m134720I(File homeFolder, Context context, Book book) {
        return m134721J(homeFolder, false, context, book);
    }

    /* renamed from: m */
    public static CBook m134732m(Context context, Book book) {
        return m134733n(context, book, null);
    }

    /* renamed from: x */
    public static String m134743x(File bookfile) {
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

    /* renamed from: A */
    public static File m134712A(File homeFolder, Book book) {
        return new File(m134737r(homeFolder, book), "Cover.jpg");
    }

    /* renamed from: B */
    public static File m134713B(File homeFolder, String ssid) {
        return new File(m134738s(homeFolder, ssid), "Cover.jpg");
    }

    /* renamed from: C */
    public static File m134714C(String bookPath) {
        File file = new File(bookPath, "cover.jpg");
        if (file.exists()) {
            return file;
        }
        File file2 = new File(bookPath, "Cover.jpg");
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* renamed from: D */
    public static Drawable m134715D(Drawable drawable) {
        drawable.setColorFilter(new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -50.0f, 0.0f, 1.0f, 0.0f, 0.0f, -50.0f, 0.0f, 0.0f, 1.0f, 0.0f, -50.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        return drawable;
    }

    /* renamed from: F */
    public static String m134717F(int bkType) {
        if (bkType < 0) {
            return "*/*";
        }
        String[] strArr = Book.mimeType;
        return bkType < strArr.length ? strArr[bkType] : "*/*";
    }

    /* renamed from: G */
    public static Drawable m134718G(Drawable drawable) {
        drawable.setColorFilter(new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        return drawable;
    }

    /* renamed from: J */
    public static Intent m134721J(File homeFolder, boolean quietly, Context context, Book book) {
        int i11 = book.fromType;
        if (i11 == 1) {
            Intent intent = new Intent(context, (Class<?>) PathRequestActivity.class);
            intent.putExtra("bookProtocal", book.extInfo);
            intent.putExtra("bookInfo", book);
            return intent;
        }
        if (i11 == 2) {
            if (book.extInfo == null) {
                book.extInfo = book.bookPath;
            }
            File file = new File(book.extInfo);
            if (file.exists()) {
                CBook cBookM134732m = m134732m(context, book);
                if (cBookM134732m != null) {
                    return CReader.getOpenBookIntent(context, cBookM134732m);
                }
                return null;
            }
            if (!quietly) {
                C6773b.m24664c(context, "错误", "文件不存在！");
            }
            C6335d.m22919d().mo22907e(f127499c, file.getAbsolutePath() + " is not exist.");
            return null;
        }
        File fileM134740u = m134740u(homeFolder, book);
        if (!fileM134740u.exists()) {
            if (!quietly) {
                C6773b.m24664c(context, "错误", "文件不存在！");
            }
            C6335d.m22919d().mo22907e(f127499c, fileM134740u.getAbsolutePath() + " is not exist.");
            return null;
        }
        book.statisticFrom = 3;
        CBook cBookM134732m2 = m134732m(context, book);
        if (cBookM134732m2 != null) {
            return CReader.getOpenBookIntent(context, cBookM134732m2);
        }
        int i12 = book.bookType;
        if (i12 < 6 || i12 > 11) {
            return null;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.addCategory("android.intent.category.DEFAULT");
        intent2.addFlags(268435456);
        intent2.setDataAndType(Uri.fromFile(fileM134740u), m134717F(book.bookType));
        return intent2;
    }

    /* renamed from: L */
    public static Intent m134723L(String param) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.setDataAndType(Uri.fromFile(new File(param)), "application/vnd.ms-powerpoint");
        return intent;
    }

    /* renamed from: M */
    public static Intent m134724M(String param) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(67108864);
        intent.putExtra("oneshot", 0);
        intent.putExtra("configchange", 0);
        intent.setDataAndType(Uri.fromFile(new File(param)), "video/*");
        return intent;
    }

    /* renamed from: N */
    public static Intent m134725N(String param) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.setDataAndType(Uri.fromFile(new File(param)), "application/msword");
        return intent;
    }

    /* renamed from: O */
    public static boolean m134726O(Context var0) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) var0.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = var0.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Q */
    public static void m134728Q(Context context, File file, String mimeType) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.addFlags(1);
        intent.setDataAndType(FileProvider.getUriForFile(context, C0112b.m560a() + ".appFileProvider", file), mimeType);
        context.startActivity(intent);
    }

    /* renamed from: R */
    public static CBookOnline m134729R(PathResponse pathResponse) {
        CBookOnline cBookOnline = new CBookOnline();
        cBookOnline.setBookName(pathResponse.getBookName());
        cBookOnline.setAuthor(pathResponse.getAuthor());
        cBookOnline.setSsId(pathResponse.getSSId());
        cBookOnline.setPublisher(pathResponse.getPublisher());
        cBookOnline.setPublishDate(pathResponse.getPublishDate());
        cBookOnline.setStartPage(pathResponse.getStartPage());
        cBookOnline.setPages(pathResponse.getPages());
        cBookOnline.setMediaType(pathResponse.getMediaType());
        cBookOnline.setBookAuth(pathResponse.getBookAuth());
        cBookOnline.setBookUrl(pathResponse.getBookUrl());
        cBookOnline.setServerAuth(pathResponse.getServerAuth());
        cBookOnline.setSsRand(pathResponse.getSSRand());
        cBookOnline.setUserAccount(pathResponse.getUserAccount());
        cBookOnline.setSsct(pathResponse.getSSCT());
        cBookOnline.setCertFilePath(pathResponse.getCertFilePath());
        cBookOnline.setPageInfo(pathResponse.pageInfo);
        cBookOnline.setPageType(pathResponse.pageType);
        return cBookOnline;
    }

    /* renamed from: S */
    public static String m134730S(String kw2) {
        String strReplaceAll = kw2.replaceAll("[!@#$%^&*()_+\\-}{/.,?><~、】【‘；’、。，￥……）（|:\"\\[\\]\\\\]", " ").trim().replaceAll("\\s+", C34306j.f129810a);
        if (C6782k.m24737l(strReplaceAll)) {
            return null;
        }
        return C34306j.f129810a + strReplaceAll + C34306j.f129810a;
    }

    /* renamed from: n */
    public static CBook m134733n(Context context, Book book, File bookFile) {
        String absolutePath;
        int iLastIndexOf;
        BookFormat bookFormat;
        if (bookFile == null || !bookFile.exists()) {
            bookFile = m134740u(C6606a.m24016a(context).getDirectory(), book);
        }
        CBook cBook = null;
        if (bookFile.exists() && (iLastIndexOf = (absolutePath = bookFile.getAbsolutePath()).lastIndexOf(C3734b.f7400h)) >= 0 && (bookFormat = BookFormat.get(absolutePath.substring(iLastIndexOf))) != null) {
            if (bookFormat.isEpub() || bookFormat.isTxt() || bookFormat.isPdzx()) {
                cBook = new CBook();
                cBook.setFormat(bookFormat);
                cBook.setTitle(book.getTitle());
                cBook.setPath(bookFile.getAbsolutePath());
                cBook.setSsid(book.ssid);
                cBook.setDownloadUrl(book.bookProtocol);
                cBook.setCoverUrl(book.cover);
                cBook.setPageUrl(book.pageUrl);
                cBook.setAuthor(book.author);
                cBook.setPublisher(book.publisher);
                cBook.setBookMark(book.getBookMark());
                cBook.setReadFrom(book.statisticFrom);
                cBook.setSource(book.isImport != 1 ? 1 : 2);
                cBook.setAnalysisExt(book.statisticExt);
            } else if (bookFormat.isPdz() || bookFormat.isPdg() || bookFormat.isPdf()) {
                cBook = new CBook();
                cBook.setFormat(bookFormat);
                cBook.setTitle(book.getTitle());
                cBook.setPath(bookFile.getAbsolutePath());
                cBook.setSsid(book.ssid);
                cBook.setDownloadUrl(book.bookProtocol);
                cBook.setCoverUrl(book.cover);
                cBook.setPageUrl(book.pageUrl);
                cBook.setAuthor(book.author);
                cBook.setPublisher(book.publisher);
                cBook.setBookMark(book.getBookMark());
                cBook.setReadFrom(book.statisticFrom);
                cBook.setSource(book.isImport != 1 ? 1 : 2);
                cBook.setAnalysisExt(book.statisticExt);
            }
            if (cBook != null) {
                cBook.setBookSource(book.getBook_source());
                cBook.setExtras(book.getExtras());
            }
        }
        return cBook;
    }

    /* renamed from: r */
    public static File m134737r(File homeFolder, Book book) {
        return m134738s(homeFolder, book.ssid);
    }

    /* renamed from: s */
    public static File m134738s(File homeFolder, String ssid) {
        return new File(homeFolder, ssid);
    }

    /* renamed from: u */
    public static File m134740u(File homeFolder, Book book) {
        return C6782k.m24737l(book.bookPath) ? m134742w(homeFolder, book.ssid, book.getBookExt()) : new File(book.bookPath);
    }

    /* renamed from: v */
    public static File m134741v(File homeFolder, String ssid, int bookType) {
        return new File(m134738s(homeFolder, ssid), ssid + Book.getBookExt(bookType));
    }

    /* renamed from: w */
    public static File m134742w(File homeFolder, String ssid, String extType) {
        return new File(m134738s(homeFolder, ssid), ssid + extType);
    }

    /* renamed from: H */
    public static Intent m134719H(Context context, Book book) {
        return m134720I(C6606a.m24016a(context).getDirectory(), context, book);
    }

    /* renamed from: K */
    public static Intent m134722K(boolean quietly, Context context, Book book) {
        return m134721J(C6606a.m24016a(context).getDirectory(), quietly, context, book);
    }

    /* renamed from: P */
    public static boolean m134727P(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch");
    }

    /* renamed from: l */
    public static boolean m134731l(Context context, String activityClass) {
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        if (activityManager != null) {
            Iterator<ActivityManager.RunningTaskInfo> it = activityManager.getRunningTasks(100).iterator();
            while (it.hasNext()) {
                if (it.next().topActivity.getClassName().equals(activityClass)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: o */
    public static Intent m134734o(File f11, Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("file:///" + f11.getAbsolutePath()));
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            if (it.next().activityInfo.name.equals("com.chaozh.iReader.ui.activity.WelcomeActivity")) {
                intent.setComponent(new ComponentName("com.chaozh.iReaderFree", "com.chaozh.iReader.ui.activity.WelcomeActivity"));
                return intent;
            }
        }
        return null;
    }

    /* renamed from: p */
    public static File m134735p(Context context, Book book) {
        return m134737r(C6606a.m24016a(context).getDirectory(), book);
    }

    /* renamed from: q */
    public static File m134736q(Context context, String ssid) {
        return m134738s(C6606a.m24016a(context).getDirectory(), ssid);
    }

    /* renamed from: t */
    public static File m134739t(Context context, Book book) {
        return m134740u(C6606a.m24016a(context).getDirectory(), book);
    }

    /* renamed from: y */
    public static File m134744y(Context context, Book book) {
        return m134712A(C6606a.m24016a(context).getDirectory(), book);
    }

    /* renamed from: z */
    public static File m134745z(Context context, String ssid) {
        return m134713B(C6606a.m24016a(context).getDirectory(), ssid);
    }
}
