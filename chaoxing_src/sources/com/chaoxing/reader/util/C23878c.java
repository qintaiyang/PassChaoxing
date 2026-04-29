package com.chaoxing.reader.util;

import com.chaoxing.document.BookCertJC;
import com.chaoxing.reader.document.BookCertInfo;
import com.chaoxing.reader.document.BookCertParamInfo;
import com.chaoxing.util.Security;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p584ft.C33142b;
import p584ft.C33157q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23878c {

    /* renamed from: a */
    public BookCertParamInfo f89583a;

    /* renamed from: b */
    public BookCertJC f89584b;

    /* renamed from: a */
    public final int m97033a() {
        if (this.f89584b == null) {
            return -1;
        }
        StringBuilder sb2 = new StringBuilder();
        String createDate = this.f89584b.getCreateDate();
        if (createDate != null) {
            sb2.append(createDate);
        }
        String certExpdate = this.f89584b.getCertExpdate();
        if (certExpdate != null) {
            sb2.append(certExpdate);
        }
        String userName = this.f89584b.getUserName();
        if (userName != null) {
            sb2.append(userName);
        }
        String userId = this.f89584b.getUserId();
        if (userId != null) {
            sb2.append(userId);
        }
        String ssid = this.f89584b.getSsid();
        if (ssid != null) {
            sb2.append(ssid);
        }
        String bookKey = this.f89584b.getBookKey();
        if (bookKey != null) {
            sb2.append(bookKey);
        }
        String strValueOf = String.valueOf(this.f89584b.getDownloadPermission());
        if (strValueOf != null) {
            sb2.append(strValueOf);
        }
        String strValueOf2 = String.valueOf(this.f89584b.getPrintPermission());
        if (strValueOf2 != null) {
            sb2.append(strValueOf2);
        }
        String strValueOf3 = String.valueOf(this.f89584b.getCopyPermission());
        if (strValueOf3 != null) {
            sb2.append(strValueOf3);
        }
        String strValueOf4 = String.valueOf(this.f89584b.getSpreadPermission());
        if (strValueOf4 != null) {
            sb2.append(strValueOf4);
        }
        String strValueOf5 = String.valueOf(this.f89584b.getAvailableTime());
        if (strValueOf5 != null) {
            sb2.append(strValueOf5);
        }
        String strValueOf6 = String.valueOf(this.f89584b.getEncrypt());
        if (strValueOf6 != null) {
            sb2.append(strValueOf6);
        }
        String strValueOf7 = String.valueOf(this.f89584b.getBinddingType());
        if (strValueOf7 != null) {
            sb2.append(strValueOf7);
        }
        String strMakeAuthCodeV2 = new Security().MakeAuthCodeV2(sb2.toString());
        String auth = this.f89584b.getAuth();
        if (strMakeAuthCodeV2 == null || auth == null) {
            return -2;
        }
        return strMakeAuthCodeV2.compareToIgnoreCase(auth) != 0 ? -3 : 0;
    }

    /* renamed from: b */
    public BookCertJC m97034b() {
        return this.f89584b;
    }

    /* renamed from: c */
    public String m97035c() {
        BookCertJC bookCertJC = this.f89584b;
        if (bookCertJC == null) {
            return null;
        }
        return bookCertJC.getBookKey();
    }

    /* renamed from: d */
    public int m97036d(BookCertInfo bci) throws SAXException, IOException {
        String str;
        if (bci == null || (str = bci.certXml) == null || str.length() < 4) {
            return -10;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C33142b c33142b = new C33142b();
            xMLReader.setContentHandler(c33142b);
            InputSource inputSource = new InputSource(new ByteArrayInputStream(bci.certXml.getBytes()));
            inputSource.setEncoding("UTF-8");
            xMLReader.parse(inputSource);
            this.f89584b = c33142b.m134566a();
            return m97033a();
        } catch (Exception unused) {
            return -20;
        }
    }

    /* renamed from: e */
    public boolean m97037e(BookCertInfo bci) {
        String str;
        if (bci == null || (str = bci.certParam) == null || str.length() < 4) {
            return false;
        }
        if (this.f89583a == null) {
            this.f89583a = new BookCertParamInfo();
        }
        C33157q c33157q = new C33157q();
        c33157q.m134697b(bci.certParam);
        m97038f(c33157q, "ver");
        m97038f(c33157q, "un");
        m97038f(c33157q, "type");
        m97038f(c33157q, "unit");
        return true;
    }

    /* renamed from: f */
    public final void m97038f(C33157q sp2, String Key) {
        String strM134696a;
        if (this.f89583a == null || Key == null || (strM134696a = sp2.m134696a(Key)) == null) {
            return;
        }
        if (Key.equalsIgnoreCase("ver")) {
            this.f89583a.setVersion(Integer.valueOf(strM134696a).intValue());
            return;
        }
        if (Key.equalsIgnoreCase("type")) {
            this.f89583a.setType(Integer.valueOf(strM134696a).intValue());
        } else if (Key.equalsIgnoreCase("unit")) {
            this.f89583a.setUnit(Integer.valueOf(strM134696a).intValue());
        } else if (Key.equalsIgnoreCase("un")) {
            this.f89583a.setUserName(strM134696a);
        }
    }
}
