package p584ft;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33155o {

    /* renamed from: a */
    public final String f127472a = "System.out";

    /* renamed from: b */
    public BufferedReader f127473b = null;

    /* renamed from: c */
    public BufferedWriter f127474c = null;

    /* renamed from: d */
    public List<Map<String, String>> f127475d = new ArrayList();

    /* renamed from: e */
    public File f127476e;

    /* renamed from: a */
    public void m134642a() throws IOException {
        try {
            this.f127474c = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f127476e, false), "gb2312"));
            if (this.f127475d.isEmpty()) {
                return;
            }
            this.f127474c.write(this.f127475d.get(0).get("resname").trim() + "=" + this.f127475d.get(0).get("reshref").trim());
            this.f127474c.flush();
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (UnsupportedEncodingException e12) {
            e12.printStackTrace();
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m134643b() throws IOException {
        try {
            this.f127473b.close();
            this.f127474c.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public List<Map<String, String>> m134644c() {
        return this.f127475d;
    }

    /* renamed from: d */
    public void m134645d(String line) {
        HashMap map = new HashMap();
        String strTrim = line.trim();
        int iIndexOf = strTrim.indexOf("=");
        if (iIndexOf > 0) {
            String strSubstring = strTrim.substring(0, iIndexOf);
            String strSubstring2 = strTrim.substring(iIndexOf + 1);
            if (strSubstring == null || strSubstring2 == null) {
                return;
            }
            map.put("resname", strSubstring);
            map.put("reshref", strSubstring2);
            this.f127475d.add(map);
        }
    }

    /* renamed from: e */
    public void m134646e() throws IOException {
        this.f127475d.clear();
        try {
            this.f127473b = new BufferedReader(new InputStreamReader(new FileInputStream(this.f127476e), Charset.forName("gb2312")));
            while (true) {
                String line = this.f127473b.readLine();
                if (line == null) {
                    return;
                } else {
                    m134645d(line);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m134648g(List<Map<String, String>> allres) {
        this.f127475d = allres;
    }

    /* renamed from: h */
    public boolean m134649h(String name, String href) throws IOException {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(this.f127476e, true), "gb2312");
            this.f127474c = new BufferedWriter(outputStreamWriter);
            if (!this.f127475d.isEmpty()) {
                outputStreamWriter.append((CharSequence) "\r\n");
            }
            this.f127474c.append((CharSequence) (name + "=" + href));
            this.f127474c.flush();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public C33155o(String filename) {
        this.f127476e = new File(filename);
    }

    /* renamed from: f */
    public void m134647f() throws IOException {
        m134642a();
        try {
            this.f127474c = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f127476e, true), "gb2312"));
            for (int i11 = 1; i11 < this.f127475d.size(); i11++) {
                this.f127474c.append((CharSequence) "\r\n");
                String strTrim = this.f127475d.get(i11).get("resname").trim();
                String strTrim2 = this.f127475d.get(i11).get("reshref").trim();
                this.f127474c.append((CharSequence) (strTrim + "=" + strTrim2));
            }
            this.f127474c.flush();
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }
}
