package p584ft;

import com.chaoxing.android.log.C6335d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Properties;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33152l {

    /* renamed from: a */
    public final String f127468a = "System.out";

    /* renamed from: b */
    public HashMap<String, Properties> f127469b = new HashMap<>();

    /* renamed from: c */
    public transient String f127470c;

    /* renamed from: d */
    public transient Properties f127471d;

    /* renamed from: a */
    public int m134629a() {
        return this.f127469b.size();
    }

    /* renamed from: b */
    public Set<String> m134630b() {
        return this.f127469b.keySet();
    }

    /* renamed from: c */
    public String m134631c(String section, String name) {
        Properties properties = this.f127469b.get(section);
        if (properties == null) {
            return null;
        }
        return properties.getProperty(name);
    }

    public C33152l(String filename) throws IOException {
        File file = new File(filename);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charset.forName("gb2312")));
        m134633e(bufferedReader);
        bufferedReader.close();
    }

    /* renamed from: d */
    public void m134632d(String line) {
        String strTrim = line.trim();
        if (strTrim.matches("\\[.*\\]")) {
            this.f127470c = strTrim.replaceFirst("\\[(.*)\\]", "$1");
            Properties properties = new Properties();
            this.f127471d = properties;
            this.f127469b.put(this.f127470c, properties);
            return;
        }
        if (strTrim.matches(".*=.*") && this.f127471d != null) {
            int iIndexOf = strTrim.indexOf(61);
            this.f127471d.setProperty(strTrim.substring(0, iIndexOf), strTrim.substring(iIndexOf + 1));
        }
    }

    /* renamed from: e */
    public void m134633e(BufferedReader reader) throws IOException {
        while (true) {
            String line = reader.readLine();
            if (line != null) {
                C6335d.m22919d().mo22909i("System.out", line);
                m134632d(line);
            } else {
                return;
            }
        }
    }
}
