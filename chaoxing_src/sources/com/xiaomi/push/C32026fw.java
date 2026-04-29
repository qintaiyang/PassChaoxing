package com.xiaomi.push;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.C8560b;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32016fm;
import com.xiaomi.push.C32020fq;
import com.xiaomi.push.C32022fs;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.C32164ar;
import com.xiaomi.push.service.C32191i;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32026fw {

    /* renamed from: a */
    private static XmlPullParser f122836a;

    /* renamed from: a */
    public static AbstractC32018fo m129774a(XmlPullParser xmlPullParser) throws XmlPullParserException, C32012fi, IOException {
        String attributeValue;
        boolean z11 = false;
        String strNextText = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            C32159am.b bVarM130836a = C32159am.m130833a().m130836a(attributeValue2, attributeValue5);
            if (bVarM130836a == null) {
                bVarM130836a = C32159am.m130833a().m130836a(attributeValue2, attributeValue4);
            }
            if (bVarM130836a == null) {
                throw new C32012fi("the channel id is wrong while receiving a encrypted message");
            }
            AbstractC32018fo abstractC32018foM129774a = null;
            while (!z11) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if (!"s".equals(xmlPullParser.getName())) {
                        throw new C32012fi("error while receiving a encrypted message with wrong format");
                    }
                    if (xmlPullParser.next() != 4) {
                        throw new C32012fi("error while receiving a encrypted message with wrong format");
                    }
                    String text = xmlPullParser.getText();
                    if ("5".equals(attributeValue2) || "6".equals(attributeValue2)) {
                        C32017fn c32017fn = new C32017fn();
                        c32017fn.m129749l(attributeValue2);
                        c32017fn.m129720b(true);
                        c32017fn.m129753n(attributeValue4);
                        c32017fn.m129751m(attributeValue5);
                        c32017fn.m129747k(attributeValue3);
                        c32017fn.m129728f(attributeValue6);
                        C32015fl c32015fl = new C32015fl("s", null, null, null);
                        c32015fl.m129704a(text);
                        c32017fn.m129742a(c32015fl);
                        return c32017fn;
                    }
                    m129779a(C32164ar.m130877a(C32164ar.m130876a(bVarM130836a.f123987h, attributeValue3), text));
                    f122836a.next();
                    abstractC32018foM129774a = m129774a(f122836a);
                } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                    z11 = true;
                }
            }
            if (abstractC32018foM129774a != null) {
                return abstractC32018foM129774a;
            }
            throw new C32012fi("error while receiving a encrypted message with wrong format");
        }
        C32017fn c32017fn2 = new C32017fn();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        c32017fn2.m129747k(attributeValue7);
        c32017fn2.m129751m(xmlPullParser.getAttributeValue("", "to"));
        c32017fn2.m129753n(xmlPullParser.getAttributeValue("", "from"));
        c32017fn2.m129749l(xmlPullParser.getAttributeValue("", "chid"));
        c32017fn2.m129715a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                c32017fn2.m129719b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                c32017fn2.m129722c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                c32017fn2.m129724d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                c32017fn2.m129726e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        c32017fn2.m129717a(!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase(C40111a.f146200j));
        c32017fn2.m129728f(xmlPullParser.getAttributeValue("", "type"));
        String strM129780b = m129780b(xmlPullParser);
        if (strM129780b == null || "".equals(strM129780b.trim())) {
            AbstractC32018fo.m129736q();
        } else {
            c32017fn2.m129734j(strM129780b);
        }
        while (!z11) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    m129780b(xmlPullParser);
                    c32017fn2.m129730g(m129778a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM129778a = m129778a(xmlPullParser);
                    if (TextUtils.isEmpty(attributeValue12)) {
                        c32017fn2.m129732h(strM129778a);
                    } else {
                        c32017fn2.m129716a(strM129778a, attributeValue12);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    c32017fn2.m129743a(m129777a(xmlPullParser));
                } else {
                    c32017fn2.m129742a(m129772a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z11 = true;
            }
        }
        c32017fn2.m129733i(strNextText);
        return c32017fn2;
    }

    /* renamed from: b */
    private static String m129780b(XmlPullParser xmlPullParser) {
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i11)))) {
                return xmlPullParser.getAttributeValue(i11);
            }
        }
        return null;
    }

    /* renamed from: a */
    private static void m129779a(byte[] bArr) throws XmlPullParserException {
        if (f122836a == null) {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                f122836a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e11) {
                e11.printStackTrace();
            }
        }
        f122836a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    /* renamed from: a */
    private static String m129778a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    /* renamed from: a */
    public static C32020fq m129775a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C32020fq.b bVarValueOf = C32020fq.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = C32020fq.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type " + attributeValue);
            }
        }
        C32020fq c32020fq = new C32020fq(bVarValueOf);
        c32020fq.m129751m(xmlPullParser.getAttributeValue("", "to"));
        c32020fq.m129753n(xmlPullParser.getAttributeValue("", "from"));
        c32020fq.m129749l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        c32020fq.m129747k(attributeValue2);
        boolean z11 = false;
        while (!z11) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    c32020fq.m129760a(xmlPullParser.nextText());
                } else if (name.equals("priority")) {
                    try {
                        c32020fq.m129757a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        c32020fq.m129757a(0);
                    }
                } else if (name.equals("show")) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        c32020fq.m129758a(C32020fq.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println("Found invalid presence mode " + strNextText);
                    }
                } else if (name.equals("error")) {
                    c32020fq.m129743a(m129777a(xmlPullParser));
                } else {
                    c32020fq.m129742a(m129772a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z11 = true;
            }
        }
        return c32020fq;
    }

    /* renamed from: a */
    public static C32016fm m129773a(XmlPullParser xmlPullParser, AbstractC32004fa abstractC32004fa) throws XmlPullParserException, IOException, NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        C32016fm.a aVarM129714a = C32016fm.a.m129714a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        boolean z11 = false;
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        C32016fm c32016fm = null;
        C32022fs c32022fsM129777a = null;
        while (!z11) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    c32022fsM129777a = m129777a(xmlPullParser);
                } else {
                    c32016fm = new C32016fm();
                    c32016fm.m129742a(m129772a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z11 = true;
            }
        }
        if (c32016fm == null) {
            if (C32016fm.a.f122748a != aVarM129714a && C32016fm.a.f122749b != aVarM129714a) {
                c32016fm = new C32016fm() { // from class: com.xiaomi.push.fw.2
                    @Override // com.xiaomi.push.C32016fm
                    /* renamed from: b */
                    public String mo129713b() {
                        return null;
                    }
                };
            } else {
                C32016fm c32016fm2 = new C32016fm() { // from class: com.xiaomi.push.fw.1
                    @Override // com.xiaomi.push.C32016fm
                    /* renamed from: b */
                    public String mo129713b() {
                        return null;
                    }
                };
                c32016fm2.m129747k(attributeValue);
                c32016fm2.m129751m(attributeValue3);
                c32016fm2.m129753n(attributeValue2);
                c32016fm2.m129711a(C32016fm.a.f122751d);
                c32016fm2.m129749l(attributeValue4);
                c32016fm2.m129743a(new C32022fs(C32022fs.a.f122812e));
                abstractC32004fa.mo129622a(c32016fm2);
                AbstractC31818b.m128241d("iq usage error. send packet in packet parser.");
                return null;
            }
        }
        c32016fm.m129747k(attributeValue);
        c32016fm.m129751m(attributeValue2);
        c32016fm.m129749l(attributeValue4);
        c32016fm.m129753n(attributeValue3);
        c32016fm.m129711a(aVarM129714a);
        c32016fm.m129743a(c32022fsM129777a);
        c32016fm.m129712a(map);
        return c32016fm;
    }

    /* renamed from: a */
    public static C32021fr m129776a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C32021fr c32021fr = null;
        boolean z11 = false;
        while (!z11) {
            int next = xmlPullParser.next();
            if (next == 2) {
                c32021fr = new C32021fr(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z11 = true;
            }
        }
        return c32021fr;
    }

    /* renamed from: a */
    public static C32022fs m129777a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, NumberFormatException {
        ArrayList arrayList = new ArrayList();
        String attributeValue = "-1";
        String str = null;
        boolean z11 = false;
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            if (xmlPullParser.getAttributeName(i11).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i11).equals("type")) {
                attributeValue2 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i11).equals(C8560b.f28065B)) {
                attributeValue3 = xmlPullParser.getAttributeValue("", C8560b.f28065B);
            }
        }
        String str2 = attributeValue3;
        String strNextText = null;
        while (!z11) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(m129772a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z11 = true;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        if (attributeValue2 == null) {
            attributeValue2 = "cancel";
        }
        return new C32022fs(Integer.parseInt(attributeValue), attributeValue2, str2, str, strNextText, arrayList);
    }

    /* renamed from: a */
    public static C32015fl m129772a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM129769a = C32025fv.m129766a().m129769a("all", "xm:chat");
        if (objM129769a == null || !(objM129769a instanceof C32191i)) {
            return null;
        }
        return ((C32191i) objM129769a).m130999b(xmlPullParser);
    }
}
