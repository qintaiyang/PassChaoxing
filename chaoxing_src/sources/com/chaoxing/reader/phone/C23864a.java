package com.chaoxing.reader.phone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.document.Book;
import com.chaoxing.document.bookCert;
import com.chaoxing.reader.C23726n;
import com.chaoxing.reader.util.C23875a0;
import com.chaoxing.widget.Login;
import java.io.ByteArrayInputStream;
import java.io.File;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import p584ft.C33157q;
import p584ft.C33163w;
import p994uo.C40550a;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.phone.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23864a {
    /* renamed from: b */
    public static String m96772b(Context context, C23726n pdzReader, String bookPath, String ssid, int type, String uniqueId) {
        int[] iArr;
        int[] iArr2;
        String cert;
        String str = bookPath;
        int[] iArr3 = {0};
        int[] iArr4 = {0};
        if (type == 1 || type == 5) {
            iArr = iArr4;
            iArr2 = iArr3;
            cert = pdzReader.m95878c().getCert(str, "0", uniqueId);
        } else if (type == 2) {
            cert = pdzReader.m95879d().getCert(str, "", "0", uniqueId);
            iArr = iArr4;
            iArr2 = iArr3;
            pdzReader.m95879d().StartPdf(bookPath, "", "", iArr2, iArr, "");
            str = bookPath;
        } else {
            iArr = iArr4;
            iArr2 = iArr3;
            cert = null;
        }
        if (cert == null || cert.length() <= 0) {
            return null;
        }
        if (cert.indexOf("ver=") == 0) {
            C33157q c33157q = new C33157q();
            c33157q.m134697b(cert);
            String strM134696a = c33157q.m134696a("un");
            String strM134696a2 = c33157q.m134696a("type");
            if ((strM134696a2 != null ? Integer.parseInt(strM134696a2) : -1) == 3) {
                String strM96872o = C23875a0.m96872o(strM134696a, uniqueId);
                if (strM96872o == null) {
                    Intent intent = new Intent();
                    intent.setClass(context, Login.class);
                    intent.putExtra(C40550a.f147934l, 1);
                    intent.putExtra(C41199a.f149530c, strM134696a);
                    intent.putExtra("fromType", 0);
                    intent.putExtra("ssid", Integer.parseInt(ssid));
                    if (!Activity.class.isInstance(context)) {
                        intent.addFlags(268435456);
                    }
                    context.startActivity(intent);
                    return cert;
                }
                if (type == 1) {
                    return pdzReader.m95878c().getCert(str, strM96872o, uniqueId);
                }
                if (type == 2) {
                    String cert2 = pdzReader.m95879d().getCert(str, "", strM96872o, uniqueId);
                    pdzReader.m95879d().StartPdf(str, "", "", iArr2, iArr, "");
                    return cert2;
                }
            }
        }
        return cert;
    }

    /* renamed from: c */
    public static boolean m96773c(Context context, File pdzx, File output, String uniqueId) throws Exception {
        C23726n c23726n = new C23726n();
        Book bookM95877b = c23726n.m95877b(pdzx.getAbsolutePath());
        String ssid = bookM95877b != null ? bookM95877b.getSsid() : null;
        if (C6782k.m24737l(ssid)) {
            return false;
        }
        Book book = new Book();
        book.setBookType(5);
        book.setSsid(ssid);
        book.setTitle(bookM95877b.getTitle());
        book.setBookPath(pdzx.getAbsolutePath());
        bookCert bookcertM96771a = m96771a(context, c23726n, book.getBookPath(), ssid, 5, uniqueId);
        if (bookcertM96771a == null) {
            throw new Exception("证书不存在");
        }
        if (output.exists()) {
            output.delete();
        }
        c23726n.m95878c().getOutputFile(pdzx.getAbsolutePath(), output.getAbsolutePath(), bookcertM96771a.getBookKey());
        return true;
    }

    /* renamed from: a */
    public static bookCert m96771a(Context context, C23726n pdzReader, String bookPath, String ssid, int type, String uniqueId) throws Exception {
        String strM96772b = m96772b(context, pdzReader, bookPath, ssid, type, uniqueId);
        if (strM96772b != null) {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33163w c33163w = new C33163w();
            xMLReader.setContentHandler(c33163w);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(strM96772b.getBytes())));
            new bookCert();
            bookCert bookcertM134759a = c33163w.m134759a();
            if (!C6782k.m24737l(bookcertM134759a.getBookKey())) {
                return bookcertM134759a;
            }
            throw new Exception("证书错误");
        }
        throw new Exception("证书不存在");
    }
}
