package sa;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import com.artifex.mupdf.MuPDFCore;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.document.Book;
import com.chaoxing.document.bookCert;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.util.EpubParser;
import com.chaoxing.util.PdgParserEx;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import io.noties.markwon.image.C34306j;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.xml.parsers.SAXParserFactory;
import org.json.JSONObject;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p584ft.C33161u;
import p584ft.C33163w;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sa.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C40040e extends C6783l {

    /* renamed from: c */
    public static final String f145961c = "Util";

    /* renamed from: d */
    public static final String f145962d = "!@#$%^&*()_+\\-}{/.,?><~、】【‘；’、。，￥……）（|:\"\\[\\]\\\\";

    /* renamed from: n */
    public static String m162760n(File bookfile) {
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

    /* renamed from: t */
    public static boolean m162766t(Context context, String className) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        if (context != null) {
            try {
                if (!C26117w.m106867s(className) && (runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1)) != null && runningTasks.size() > 0) {
                    if (className.equals(runningTasks.get(0).topActivity.getClassName())) {
                        return true;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: m */
    public static String m162759m(PdgParserEx parser, String bookPath, String uniqueId) {
        String cert = parser.getCert(bookPath, "0", uniqueId);
        if (cert == null || cert.length() <= 0) {
            return null;
        }
        return cert;
    }

    /* renamed from: o */
    public static void m162761o(Context context, String epubPath, EpubParser epubParser, String ssid) {
        byte[] bArr;
        if (epubPath != null) {
            Book bookInfo = epubParser.getBookInfo(epubPath, "com/chaoxing/document/Book");
            Bitmap bitmapM162735a = (bookInfo == null || (bArr = bookInfo.coverData) == null) ? null : C40036a.m162735a(bArr);
            if (bitmapM162735a != null) {
                C40036a.m162737c(C33161u.m134736q(context, ssid), "Cover.jpg", bitmapM162735a);
            }
            File file = new File(epubPath);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: p */
    public static void m162762p(File bookFile, String ssid, Context mContext) {
        Bitmap bitmapCreateBitmap;
        int i11;
        try {
            PageInfo pageInfo = new PageInfo();
            pageInfo.pageNo = 1;
            pageInfo.pageType = 6;
            MuPDFCore muPDFCore = new MuPDFCore(bookFile.getAbsolutePath());
            muPDFCore.countPages();
            PointF pageSize = muPDFCore.getPageSize(pageInfo.pageNo - 1);
            float fMin = Math.min((mContext.getResources().getDimensionPixelSize(C25727R.dimen.grid_item_width) - 2) / pageSize.x, (mContext.getResources().getDimensionPixelSize(C25727R.dimen.grid_item_height) - 2) / pageSize.y);
            Point point = new Point((int) (pageSize.x * fMin), (int) (pageSize.y * fMin));
            int i12 = point.x;
            if (i12 <= 0 || (i11 = point.y) <= 0) {
                bitmapCreateBitmap = null;
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(i12, i11, Bitmap.Config.ARGB_8888);
                int i13 = pageInfo.pageNo - 1;
                int i14 = point.x;
                int i15 = point.y;
                muPDFCore.drawPage(i13, bitmapCreateBitmap, i14, i15, 0, 0, i14, i15);
            }
            if (bitmapCreateBitmap != null) {
                C40036a.m162737c(C33161u.m134736q(mContext, ssid), "Cover.jpg", bitmapCreateBitmap);
            }
            muPDFCore.onDestroy();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public static String m162765s(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: u */
    public static boolean m162767u(Context var0) throws SecurityException {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) var0.getSystemService("activity")).getRunningTasks(1);
            if (runningTasks == null || runningTasks.size() < 1) {
                return false;
            }
            return var0.getPackageName().equalsIgnoreCase(runningTasks.get(0).baseActivity.getPackageName());
        } catch (SecurityException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: w */
    public static String m162769w(String kw2) {
        String strReplaceAll = kw2.replaceAll("[!@#$%^&*()_+\\-}{/.,?><~、】【‘；’、。，￥……）（|:\"\\[\\]\\\\]", " ").trim().replaceAll("\\s+", C34306j.f129810a);
        if (C6782k.m24737l(strReplaceAll)) {
            return null;
        }
        return C34306j.f129810a + strReplaceAll + C34306j.f129810a;
    }

    /* renamed from: l */
    public static bookCert m162758l(PdgParserEx parser, String bookPath, String uniqueId) throws SAXException, IOException {
        bookCert bookcertM134759a;
        String strM162759m = m162759m(parser, bookPath, uniqueId);
        if (strM162759m == null) {
            return null;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33163w c33163w = new C33163w();
            xMLReader.setContentHandler(c33163w);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(strM162759m.getBytes())));
            new bookCert();
            bookcertM134759a = c33163w.m134759a();
        } catch (Exception unused) {
        }
        if (bookcertM134759a == null || C6782k.m24737l(bookcertM134759a.getBookKey())) {
            return null;
        }
        return bookcertM134759a;
    }

    /* renamed from: q */
    public static String m162763q(Context context, PdgParserEx parser, String bookPath, String uniqueId) {
        bookCert bookcertM162758l = m162758l(parser, bookPath, uniqueId);
        if (bookcertM162758l != null) {
            String bookKey = bookcertM162758l.getBookKey();
            String absolutePath = new File(C39258a.m159705g(context, C39258a.f142641e, new String[0]).getDirectory(), "pdzx_temp.epub").getAbsolutePath();
            File file = new File(absolutePath);
            if (file.exists()) {
                file.delete();
            }
            parser.getOutputFile(bookPath, absolutePath, bookKey);
            return absolutePath;
        }
        return null;
    }

    /* renamed from: r */
    public static String m162764r(String json) {
        if (C26117w.m106867s(json)) {
            return "";
        }
        try {
            return m162765s(new JSONObject(json).getString("key"));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: v */
    public static Book m162768v(String value) {
        if (C26117w.m106867s(value)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            String string = jSONObject.getString("downUrl");
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            String string2 = jSONObject2.getString("logopath");
            String string3 = jSONObject2.getString("appname");
            String string4 = jSONObject2.getJSONObject("otherConfig").getString("author");
            String strM106658d = C26104j.m106658d(string);
            Book book = new Book();
            book.author = string4;
            book.ssid = strM106658d;
            book.bookProtocol = string;
            book.cover = string2;
            book.title = string3;
            book.subject = value;
            return book;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
