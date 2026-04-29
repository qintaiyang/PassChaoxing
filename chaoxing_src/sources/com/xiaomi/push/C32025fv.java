package com.xiaomi.push;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fv */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32025fv {

    /* renamed from: a */
    private static C32025fv f122833a;

    /* renamed from: a */
    private Map<String, Object> f122834a = new ConcurrentHashMap();

    /* renamed from: b */
    private Map<String, Object> f122835b = new ConcurrentHashMap();

    /* renamed from: a */
    public static synchronized C32025fv m129766a() {
        try {
            if (f122833a == null) {
                f122833a = new C32025fv();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f122833a;
    }

    private C32025fv() throws Throwable {
        m129770a();
    }

    /* renamed from: a */
    public void m129770a() throws Throwable {
        InputStream inputStreamOpenStream;
        try {
            for (ClassLoader classLoader : m129768a()) {
                Enumeration<URL> resources = classLoader.getResources("META-INF/smack.providers");
                while (resources.hasMoreElements()) {
                    try {
                        inputStreamOpenStream = resources.nextElement().openStream();
                        try {
                            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                            xmlPullParserNewPullParser.setInput(inputStreamOpenStream, "UTF-8");
                            int eventType = xmlPullParserNewPullParser.getEventType();
                            do {
                                if (eventType == 2) {
                                    if (xmlPullParserNewPullParser.getName().equals("iqProvider")) {
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText2 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText3 = xmlPullParserNewPullParser.nextText();
                                        String strM129767a = m129767a(strNextText, strNextText2);
                                        if (!this.f122835b.containsKey(strM129767a)) {
                                            try {
                                                Class<?> cls = Class.forName(strNextText3);
                                                if (InterfaceC32023ft.class.isAssignableFrom(cls)) {
                                                    this.f122835b.put(strM129767a, cls.newInstance());
                                                } else if (C32016fm.class.isAssignableFrom(cls)) {
                                                    this.f122835b.put(strM129767a, cls);
                                                }
                                            } catch (ClassNotFoundException e11) {
                                                e11.printStackTrace();
                                            }
                                        }
                                    } else if (xmlPullParserNewPullParser.getName().equals("extensionProvider")) {
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText4 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText5 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText6 = xmlPullParserNewPullParser.nextText();
                                        String strM129767a2 = m129767a(strNextText4, strNextText5);
                                        if (!this.f122834a.containsKey(strM129767a2)) {
                                            try {
                                                Class<?> cls2 = Class.forName(strNextText6);
                                                if (InterfaceC32024fu.class.isAssignableFrom(cls2)) {
                                                    this.f122834a.put(strM129767a2, cls2.newInstance());
                                                } else if (InterfaceC32019fp.class.isAssignableFrom(cls2)) {
                                                    this.f122834a.put(strM129767a2, cls2);
                                                }
                                            } catch (ClassNotFoundException e12) {
                                                e12.printStackTrace();
                                            }
                                        }
                                    }
                                }
                                eventType = xmlPullParserNewPullParser.next();
                            } while (eventType != 1);
                            inputStreamOpenStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                inputStreamOpenStream.close();
                            } catch (Exception unused) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamOpenStream = null;
                    }
                }
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: a */
    public Object m129769a(String str, String str2) {
        return this.f122834a.get(m129767a(str, str2));
    }

    /* renamed from: a */
    public void m129771a(String str, String str2, Object obj) {
        if (!(obj instanceof InterfaceC32024fu) && !(obj instanceof Class)) {
            throw new IllegalArgumentException("Provider must be a PacketExtensionProvider or a Class instance.");
        }
        this.f122834a.put(m129767a(str, str2), obj);
    }

    /* renamed from: a */
    private String m129767a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(str);
        sb2.append("/>");
        if (str != null) {
            sb2.append("<");
            sb2.append(str2);
            sb2.append("/>");
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private ClassLoader[] m129768a() {
        ClassLoader[] classLoaderArr = {C32025fv.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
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
