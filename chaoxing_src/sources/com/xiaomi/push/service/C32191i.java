package com.xiaomi.push.service;

import com.xiaomi.push.C32015fl;
import com.xiaomi.push.C32025fv;
import com.xiaomi.push.C32027fx;
import com.xiaomi.push.InterfaceC32024fu;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32191i implements InterfaceC32024fu {
    /* renamed from: a */
    public void m130998a() {
        C32025fv.m129766a().m129771a("all", "xm:chat", this);
    }

    /* renamed from: a */
    public static C32015fl m130997a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArr;
        String[] strArr2;
        String strTrim;
        ArrayList arrayList;
        if (xmlPullParser.getEventType() != 2) {
            return null;
        }
        String name = xmlPullParser.getName();
        String namespace = xmlPullParser.getNamespace();
        if (xmlPullParser.getAttributeCount() > 0) {
            String[] strArr3 = new String[xmlPullParser.getAttributeCount()];
            String[] strArr4 = new String[xmlPullParser.getAttributeCount()];
            for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
                strArr3[i11] = xmlPullParser.getAttributeName(i11);
                strArr4[i11] = C32027fx.m129785b(xmlPullParser.getAttributeValue(i11));
            }
            strArr = strArr3;
            strTrim = null;
            arrayList = null;
            strArr2 = strArr4;
        } else {
            strArr = null;
            strArr2 = null;
            strTrim = null;
            arrayList = null;
        }
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3) {
                return new C32015fl(name, namespace, strArr, strArr2, strTrim, arrayList);
            }
            if (next == 4) {
                strTrim = xmlPullParser.getText().trim();
            } else if (next == 2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C32015fl c32015flM130997a = m130997a(xmlPullParser);
                if (c32015flM130997a != null) {
                    arrayList.add(c32015flM130997a);
                }
            }
        }
    }

    /* renamed from: b */
    public C32015fl m130999b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1 && eventType != 2) {
            eventType = xmlPullParser.next();
        }
        if (eventType == 2) {
            return m130997a(xmlPullParser);
        }
        return null;
    }
}
