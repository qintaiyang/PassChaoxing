package p584ft;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.router.reader.bean.BookFormat;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.util.Iterator;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C33162v extends C6783l {

    /* renamed from: c */
    public static final String f127501c = "v";

    /* renamed from: d */
    public static final String f127502d = "!@#$%^&*()_+\\-}{/.,?><~、】【‘；’、。，￥……）（|:\"\\[\\]\\\\";

    /* renamed from: n */
    public static File m134748n(File homeFolder, Book book) {
        return m134749o(homeFolder, book.ssid);
    }

    /* renamed from: o */
    public static File m134749o(File homeFolder, String ssid) {
        return new File(homeFolder, ssid);
    }

    /* renamed from: p */
    public static File m134750p(File homeFolder, Book book) {
        String str = book.bookPath;
        return (str == null || str.trim().equals("")) ? m134751q(homeFolder, book.ssid, book.bookType) : new File(book.bookPath);
    }

    /* renamed from: q */
    public static File m134751q(File homeFolder, String ssid, int bookType) {
        String str = bookType != 0 ? bookType != 1 ? bookType != 2 ? bookType != 3 ? bookType != 5 ? "" : BookFormat.FORMAT_PDZX : BookFormat.FORMAT_PDG : BookFormat.FORMAT_PDF : BookFormat.FORMAT_EPUB : BookFormat.FORMAT_PDZ;
        return new File(m134749o(homeFolder, ssid), ssid + str);
    }

    /* renamed from: t */
    public static File m134754t(File homeFolder, Book book) {
        return new File(m134748n(homeFolder, book), "Cover.jpg");
    }

    /* renamed from: u */
    public static File m134755u(File homeFolder, String ssid) {
        return new File(m134749o(homeFolder, ssid), "Cover.jpg");
    }

    /* renamed from: v */
    public static String m134756v(Context context, Book book) {
        return new File(C39258a.m159707i(context, "subscript", new String[0]).createDirectory("cover").getDirectory(), book.ssid + C19747o.f72588d).getAbsolutePath();
    }

    /* renamed from: w */
    public static boolean m134757w(String s11) {
        return s11 == null || s11.trim().equals("");
    }

    /* renamed from: x */
    public static String m134758x(String kw2) {
        String strReplaceAll = kw2.replaceAll("[!@#$%^&*()_+\\-}{/.,?><~、】【‘；’、。，￥……）（|:\"\\[\\]\\\\]", " ").trim().replaceAll("\\s+", C34306j.f129810a);
        if (C6782k.m24737l(strReplaceAll)) {
            return null;
        }
        return C34306j.f129810a + strReplaceAll + C34306j.f129810a;
    }

    /* renamed from: l */
    private static Intent m134746l(File f11, Context context) {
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

    /* renamed from: m */
    public static File m134747m(Context context, Book book) {
        return m134748n(C6606a.m24016a(context).getDirectory(), book);
    }

    /* renamed from: r */
    public static File m134752r(Context context, Book book) {
        return m134754t(C6606a.m24016a(context).getDirectory(), book);
    }

    /* renamed from: s */
    public static File m134753s(Context context, String ssid) {
        return m134755u(C6606a.m24016a(context).getDirectory(), ssid);
    }
}
