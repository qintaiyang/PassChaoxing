package com.chaoxing.reader.pdz.bookcatalog;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p929rq.C39594b;
import p929rq.C39595c;
import p929rq.C39599g;
import p929rq.C39600h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.bookcatalog.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23804c {

    /* renamed from: a */
    public C39599g f89151a;

    /* renamed from: a */
    public C39595c m96475a() {
        if (TextUtils.isEmpty(this.f89151a.m160722d())) {
            return null;
        }
        File file = new File(this.f89151a.m160722d(), this.f89151a.m160736r() + "_cat.xml");
        if (file.exists() && !file.isDirectory()) {
            try {
                return m96476b(file);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    public C23804c(C39599g bookStorage) {
        this.f89151a = bookStorage;
    }

    /* renamed from: b */
    public final C39595c m96476b(File file) throws XmlPullParserException, IOException {
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new FileInputStream(file), "UTF-8");
        C39595c c39595c = new C39595c();
        c39595c.m160651a();
        int i11 = 0;
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        while (true) {
            String strValueOf = "00";
            if (xmlPullParserNewPullParser.getEventType() == 1) {
                break;
            }
            if (xmlPullParserNewPullParser.getEventType() == 2) {
                String name = xmlPullParserNewPullParser.getName();
                if (name.equals("tree")) {
                    String attributeValue = xmlPullParserNewPullParser.getAttributeValue(1);
                    int iIntValue = Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(2)).intValue();
                    int iIntValue2 = Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(4)).intValue();
                    C39594b c39594b = new C39594b();
                    c39594b.m160644p(String.valueOf(i11));
                    c39594b.m160646r(attributeValue);
                    c39594b.m160643o(false);
                    c39594b.m160642n(false);
                    c39594b.m160648t("00");
                    c39594b.m160645q(0);
                    c39594b.m160647s(iIntValue);
                    c39594b.m160650v(iIntValue2);
                    c39594b.m160641m(false);
                    c39595c.f143699a.add(c39594b);
                    c39595c.f143700b.add(c39594b);
                    i13 = i11;
                    z11 = true;
                } else if (name.equals("node")) {
                    String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(1);
                    int iIntValue3 = Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(2)).intValue();
                    int iIntValue4 = Integer.valueOf(xmlPullParserNewPullParser.getAttributeValue(4)).intValue();
                    C39594b c39594b2 = new C39594b();
                    c39594b2.m160644p(String.valueOf(i11));
                    c39594b2.m160646r(attributeValue2);
                    c39594b2.m160643o(z11);
                    c39594b2.m160642n(false);
                    if (z11) {
                        strValueOf = String.valueOf(i13);
                    }
                    c39594b2.m160648t(strValueOf);
                    c39594b2.m160645q(z11 ? 1 : 0);
                    c39594b2.m160647s(iIntValue3);
                    c39594b2.m160650v(iIntValue4);
                    c39594b2.m160641m(false);
                    if (!z11) {
                        c39595c.f143699a.add(c39594b2);
                    }
                    c39595c.f143700b.add(c39594b2);
                    i12++;
                }
            } else if (xmlPullParserNewPullParser.getEventType() == 3 && xmlPullParserNewPullParser.getName().equals("tree") && i12 > 0) {
                List<C39594b> list = c39595c.f143699a;
                list.get(list.size() - 1).m160642n(true);
                i12 = 0;
            }
            xmlPullParserNewPullParser.next();
            i11++;
        }
        List<C39600h> listM160734p = this.f89151a.m160734p();
        if (listM160734p != null && !listM160734p.isEmpty()) {
            int i14 = 0;
            int i15 = 0;
            for (C39600h c39600h : listM160734p) {
                if (i14 > 6) {
                    break;
                }
                if (c39600h.m160746b() > 0) {
                    C39594b c39594b3 = new C39594b();
                    c39594b3.m160644p("-1");
                    c39594b3.m160646r(c39600h.m160745a());
                    c39594b3.m160643o(false);
                    c39594b3.m160642n(false);
                    c39594b3.m160648t("00");
                    c39594b3.m160645q(0);
                    c39594b3.m160647s(1);
                    c39594b3.m160650v(c39600h.m160747c());
                    c39594b3.m160641m(false);
                    if (i11 <= 0 || !"正文页".equalsIgnoreCase(c39600h.m160745a())) {
                        if ("附录页".equalsIgnoreCase(c39600h.m160745a())) {
                            List<C39594b> list2 = c39595c.f143699a;
                            list2.add(list2.size(), c39594b3);
                            List<C39594b> list3 = c39595c.f143700b;
                            list3.add(list3.size(), c39594b3);
                        } else {
                            c39595c.f143699a.add(i15, c39594b3);
                            c39595c.f143700b.add(i15, c39594b3);
                        }
                    }
                    i15++;
                }
                i14++;
            }
        }
        return c39595c;
    }
}
