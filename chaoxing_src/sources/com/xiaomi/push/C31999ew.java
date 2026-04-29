package com.xiaomi.push;

import com.taobao.accs.utl.BaseMonitor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ew */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31999ew {

    /* renamed from: a */
    private XmlPullParser f122663a;

    /* renamed from: a */
    public AbstractC32018fo m129615a(byte[] bArr, AbstractC32004fa abstractC32004fa) throws XmlPullParserException, C32012fi, IOException {
        this.f122663a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f122663a.next();
        int eventType = this.f122663a.getEventType();
        String name = this.f122663a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name.equals("message")) {
            return C32026fw.m129774a(this.f122663a);
        }
        if (name.equals("iq")) {
            return C32026fw.m129773a(this.f122663a, abstractC32004fa);
        }
        if (name.equals("presence")) {
            return C32026fw.m129775a(this.f122663a);
        }
        if (this.f122663a.getName().equals("stream")) {
            return null;
        }
        if (this.f122663a.getName().equals("error")) {
            throw new C32012fi(C32026fw.m129776a(this.f122663a));
        }
        if (!this.f122663a.getName().equals("warning")) {
            this.f122663a.getName().equals(BaseMonitor.ALARM_POINT_BIND);
            return null;
        }
        this.f122663a.next();
        this.f122663a.getName().equals("multi-login");
        return null;
    }

    public C31999ew() throws XmlPullParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.f122663a = xmlPullParserNewPullParser;
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }
}
