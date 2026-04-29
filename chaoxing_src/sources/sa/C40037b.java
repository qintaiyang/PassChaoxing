package sa;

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
/* renamed from: sa.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40037b {

    /* renamed from: a */
    public final String f145953a = "System.out";

    /* renamed from: b */
    public HashMap<String, Properties> f145954b = new HashMap<>();

    /* renamed from: c */
    public transient String f145955c;

    /* renamed from: d */
    public transient Properties f145956d;

    /* renamed from: a */
    public int m162744a() {
        return this.f145954b.size();
    }

    /* renamed from: b */
    public Set<String> m162745b() {
        return this.f145954b.keySet();
    }

    /* renamed from: c */
    public String m162746c(String section, String name) {
        Properties properties = this.f145954b.get(section);
        if (properties == null) {
            return null;
        }
        return properties.getProperty(name);
    }

    public C40037b(String filename) throws IOException {
        File file = new File(filename);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charset.forName("gb2312")));
        m162748e(bufferedReader);
        bufferedReader.close();
    }

    /* renamed from: d */
    public void m162747d(String line) {
        String strTrim = line.trim();
        if (strTrim.matches("\\[.*\\]")) {
            this.f145955c = strTrim.replaceFirst("\\[(.*)\\]", "$1");
            Properties properties = new Properties();
            this.f145956d = properties;
            this.f145954b.put(this.f145955c, properties);
            return;
        }
        if (strTrim.matches(".*=.*") && this.f145956d != null) {
            int iIndexOf = strTrim.indexOf(61);
            this.f145956d.setProperty(strTrim.substring(0, iIndexOf), strTrim.substring(iIndexOf + 1));
        }
    }

    /* renamed from: e */
    public void m162748e(BufferedReader reader) throws IOException {
        while (true) {
            String line = reader.readLine();
            if (line != null) {
                C6335d.m22919d().mo22909i("System.out", line);
                m162747d(line);
            } else {
                return;
            }
        }
    }
}
