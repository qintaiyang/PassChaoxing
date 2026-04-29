package com.chaoxing.reader.util;

import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Properties;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23884i {

    /* renamed from: b */
    public transient String f89612b;

    /* renamed from: d */
    public transient Properties f89614d;

    /* renamed from: a */
    public HashMap<String, Properties> f89611a = new HashMap<>();

    /* renamed from: c */
    public LinkedList<String> f89613c = new LinkedList<>();

    /* renamed from: a */
    public int m97094a() {
        return this.f89611a.size();
    }

    /* renamed from: b */
    public LinkedList<String> m97095b() {
        return this.f89613c;
    }

    /* renamed from: c */
    public String m97096c(String section, String name) {
        Properties properties = this.f89611a.get(section);
        if (properties == null) {
            return null;
        }
        return properties.getProperty(name);
    }

    public C23884i(Context mContext) throws IOException {
        Charset charsetForName = Charset.forName("gb2312");
        InputStream inputStreamOpen = mContext.getAssets().open("searchlinks.ini");
        if (inputStreamOpen != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, charsetForName));
            m97098e(bufferedReader);
            bufferedReader.close();
        }
    }

    /* renamed from: d */
    public void m97097d(String line) {
        String strTrim = line.trim();
        if (strTrim.matches("\\[.*\\]")) {
            this.f89612b = strTrim.replaceFirst("\\[(.*)\\]", "$1");
            Properties properties = new Properties();
            this.f89614d = properties;
            this.f89611a.put(this.f89612b, properties);
            this.f89613c.offer(this.f89612b);
            return;
        }
        if (strTrim.matches(".*=.*") && this.f89614d != null) {
            int iIndexOf = strTrim.indexOf(61);
            this.f89614d.setProperty(strTrim.substring(0, iIndexOf), strTrim.substring(iIndexOf + 1));
        }
    }

    /* renamed from: e */
    public void m97098e(BufferedReader reader) throws IOException {
        while (true) {
            String line = reader.readLine();
            if (line != null) {
                m97097d(line);
            } else {
                return;
            }
        }
    }
}
