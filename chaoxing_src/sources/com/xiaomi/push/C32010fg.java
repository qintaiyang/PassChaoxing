package com.xiaomi.push;

import com.vivo.push.PushClientConstants;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Vector;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import xcrash.C41378l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32010fg {

    /* renamed from: a */
    private static int f122714a = 5000;

    /* renamed from: a */
    private static Vector<String> f122715a = new Vector<>();

    /* renamed from: b */
    private static int f122716b = 330000;

    /* renamed from: c */
    private static int f122717c = 600000;

    /* renamed from: d */
    private static int f122718d = 330000;

    /* renamed from: a */
    public static String m129679a() {
        return C41378l.f150515a;
    }

    static {
        try {
            for (ClassLoader classLoader : m129681a()) {
                Enumeration<URL> resources = classLoader.getResources("META-INF/smack-config.xml");
                while (resources.hasMoreElements()) {
                    InputStream inputStreamOpenStream = null;
                    try {
                        try {
                            inputStreamOpenStream = resources.nextElement().openStream();
                            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                            xmlPullParserNewPullParser.setInput(inputStreamOpenStream, "UTF-8");
                            int eventType = xmlPullParserNewPullParser.getEventType();
                            do {
                                if (eventType == 2) {
                                    if (xmlPullParserNewPullParser.getName().equals(PushClientConstants.TAG_CLASS_NAME)) {
                                        m129680a(xmlPullParserNewPullParser);
                                    } else if (xmlPullParserNewPullParser.getName().equals("packetReplyTimeout")) {
                                        f122714a = m129678a(xmlPullParserNewPullParser, f122714a);
                                    } else if (xmlPullParserNewPullParser.getName().equals("keepAliveInterval")) {
                                        f122716b = m129678a(xmlPullParserNewPullParser, f122716b);
                                    } else if (xmlPullParserNewPullParser.getName().equals("mechName")) {
                                        f122715a.add(xmlPullParserNewPullParser.nextText());
                                    }
                                }
                                eventType = xmlPullParserNewPullParser.next();
                            } while (eventType != 1);
                        } catch (Throwable th2) {
                            try {
                                inputStreamOpenStream.close();
                            } catch (Exception unused) {
                            }
                            throw th2;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    try {
                        inputStreamOpenStream.close();
                    } catch (Exception unused2) {
                    }
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: a */
    public static int m129677a() {
        return f122716b;
    }

    /* renamed from: b */
    public static int m129682b() {
        return f122717c;
    }

    private C32010fg() {
    }

    /* renamed from: a */
    private static void m129680a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, ClassNotFoundException {
        String strNextText = xmlPullParser.nextText();
        try {
            Class.forName(strNextText);
        } catch (ClassNotFoundException unused) {
            System.err.println("Error! A startup class specified in smack-config.xml could not be loaded: " + strNextText);
        }
    }

    /* renamed from: a */
    private static int m129678a(XmlPullParser xmlPullParser, int i11) {
        try {
            return Integer.parseInt(xmlPullParser.nextText());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            return i11;
        }
    }

    /* renamed from: a */
    private static ClassLoader[] m129681a() {
        ClassLoader[] classLoaderArr = {C32010fg.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 2; i11++) {
            ClassLoader classLoader = classLoaderArr[i11];
            if (classLoader != null) {
                arrayList.add(classLoader);
            }
        }
        return (ClassLoader[]) arrayList.toArray(new ClassLoader[arrayList.size()]);
    }
}
