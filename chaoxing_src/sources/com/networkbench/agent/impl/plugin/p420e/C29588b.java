package com.networkbench.agent.impl.plugin.p420e;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.p391d.C29244g;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.p419d.C29581a;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.com.google.gson.JsonArray;
import io.noties.markwon.image.C34306j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29588b {

    /* renamed from: a */
    protected static final InterfaceC29242e f111725a = new C29244g("PingManager");

    /* renamed from: e */
    private static final String f111726e = "\\d+ bytes from (\\d+\\.\\d+.\\d+.\\d+):.*";

    /* renamed from: f */
    private static final String f111727f = ".*\\((\\d+\\.\\d+\\.\\d+\\.\\d+).*";

    /* renamed from: b */
    List<String> f111728b;

    /* renamed from: c */
    List<String> f111729c;

    /* renamed from: d */
    protected int f111730d;

    /* renamed from: a */
    private void m119001a(List<String> list) {
    }

    /* renamed from: b */
    public String m119012b() {
        String str;
        List<String> list = this.f111728b;
        if (list != null && list.size() > 0 && (str = this.f111728b.get(0)) != null && str.toLowerCase().startsWith("ping")) {
            Matcher matcher = Pattern.compile(f111727f).matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                return TextUtils.isEmpty(strGroup) ? "" : strGroup;
            }
        }
        return "";
    }

    /* renamed from: c */
    public int m119013c() throws Throwable {
        return this.f111730d;
    }

    /* renamed from: d */
    public int m119014d() throws Throwable {
        return Integer.valueOf(m119003b(1)).intValue();
    }

    /* renamed from: e */
    public String m119015e() throws Throwable {
        return m119003b(2).replace(C34306j.f129810a, "");
    }

    /* renamed from: c */
    private String m119005c(int i11) {
        return this.f111728b.get(i11);
    }

    /* renamed from: n */
    private JsonArray m119006n() {
        JsonArray jsonArray = new JsonArray();
        int i11 = 0;
        while (i11 < this.f111730d) {
            i11++;
            jsonArray.add(m118998a(i11).asJsonArray());
        }
        return jsonArray;
    }

    /* renamed from: o */
    private String[] m119007o() {
        return m119005c(this.f111728b.size() - 2).split(",");
    }

    /* renamed from: p */
    private boolean m119008p() {
        String strM119005c = m119005c(this.f111728b.size() - 2);
        return strM119005c.contains("packets transmitted") && strM119005c.contains("received");
    }

    /* renamed from: q */
    private boolean m119009q() {
        if (this.f111728b.size() == 0) {
            return false;
        }
        List<String> list = this.f111728b;
        return list.get(list.size() - 1).contains("min/avg/max/");
    }

    /* renamed from: a */
    public void m119011a(String str, Map<String, String> map, int i11) throws IOException {
        try {
            this.f111730d = i11;
            Process processStart = new ProcessBuilder(m119000a(str, map)).start();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processStart.getErrorStream()));
            try {
                this.f111728b = m118999a(bufferedReader);
                this.f111729c = m118999a(bufferedReader2);
                bufferedReader.close();
                bufferedReader2.close();
                C29245h.m117489p("doPingCommand normalInfo " + this.f111728b.size());
                C29245h.m117489p("doPingCommand errorInfo " + this.f111729c.size());
                try {
                    processStart.destroy();
                } catch (Throwable th2) {
                    C29245h.m117484k("doPingCommand " + th2.getMessage());
                    C29245h.m117489p("doPingCommand " + th2.getMessage());
                }
            } catch (Throwable th3) {
                bufferedReader.close();
                bufferedReader2.close();
                throw th3;
            }
        } catch (Throwable th4) {
            C29245h.m117489p("doPingCommand " + th4.getMessage());
        }
    }

    /* renamed from: f */
    public double[] m119016f() throws Throwable {
        if (this.f111728b.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f111728b) {
            if (m119002a(str) && str != null && !str.equals("")) {
                arrayList.add(Double.valueOf(str.split("time=")[1].replace(NBSSpanMetricUnit.Millisecond, "").trim()));
            }
        }
        double[] dArr = new double[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            dArr[i11] = ((Double) it.next()).doubleValue();
            i11++;
        }
        return dArr;
    }

    /* renamed from: g */
    public JsonArray m119017g() throws Throwable {
        JsonArray jsonArray = new JsonArray();
        List<String> list = this.f111728b;
        if (list == null || list.size() <= 0) {
            return m119006n();
        }
        int i11 = 0;
        for (String str : this.f111728b) {
            if (m119002a(str) && str != null && !str.equals("")) {
                C29587a c29587a = new C29587a();
                c29587a.f111721a = Integer.valueOf(str.split(" ")[0].trim()).intValue();
                int iIntValue = Integer.valueOf(str.split("icmp_seq=")[1].split(" ")[0]).intValue();
                c29587a.f111722b = iIntValue;
                int i12 = iIntValue - i11;
                for (int i13 = 1; i13 < i12; i13++) {
                    jsonArray.add(m118998a(i11 + i13).asJsonArray());
                }
                i11 = c29587a.f111722b;
                c29587a.f111723c = Integer.valueOf(str.split("ttl=")[1].split(" ")[0]).intValue();
                c29587a.f111724d = Float.valueOf(str.split("time=")[1].replace(NBSSpanMetricUnit.Millisecond, " ").trim()).floatValue();
                c29587a.m118997a();
                jsonArray.add(c29587a.asJsonArray());
            }
        }
        for (int i14 = i11 + 1; i14 < m119013c() + 1; i14++) {
            jsonArray.add(m118998a(i14).asJsonArray());
        }
        return jsonArray;
    }

    /* renamed from: i */
    public String m119019i() throws Throwable {
        if (this.f111728b.size() <= 0) {
            return "";
        }
        String str = "";
        for (String str2 : this.f111728b) {
            if (m119002a(str2)) {
                str = str2;
            }
        }
        return (str == null || str.equals("")) ? "" : str.split("time=")[1].replace(NBSSpanMetricUnit.Millisecond, "").trim();
    }

    /* renamed from: h */
    public float m119018h() throws Throwable {
        float f11 = 0.0f;
        for (double d11 : m119016f()) {
            f11 = (float) (f11 + d11);
        }
        return f11;
    }

    /* renamed from: j */
    public String m119020j() throws Throwable {
        if (!m119009q()) {
            return "0.0";
        }
        return m119004b(m119005c(this.f111728b.size() - 1))[1];
    }

    /* renamed from: k */
    public String m119021k() {
        if (!m119009q()) {
            return "0.0";
        }
        return m119004b(m119005c(this.f111728b.size() - 1))[0].trim();
    }

    /* renamed from: l */
    public String m119022l() {
        if (!m119009q()) {
            return "0.0";
        }
        return m119004b(m119005c(this.f111728b.size() - 1))[2];
    }

    /* renamed from: m */
    public String m119023m() throws Throwable {
        double[] dArrM119016f = m119016f();
        if (dArrM119016f != null && dArrM119016f.length > 0) {
            return new C29581a().m118971d(dArrM119016f) + "";
        }
        return "0.0";
    }

    /* renamed from: b */
    private String m119003b(int i11) throws C29693d {
        if (this.f111728b.size() != 0) {
            if (m119008p()) {
                return m119007o()[i11].trim().split(" ")[0];
            }
            throw new C29693d("warning not find packet num");
        }
        throw new C29693d("no normal ping info");
    }

    /* renamed from: b */
    private String[] m119004b(String str) {
        return str.split("=")[1].split("/");
    }

    /* renamed from: a */
    public String m119010a() throws Throwable {
        List<String> list = this.f111729c;
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
        }
        List<String> list2 = this.f111729c;
        return (((list2 == null || list2.size() == 0) && m119013c() > 0 && m119014d() == 0) || m119013c() != m119014d()) ? "timeout" : "";
    }

    /* renamed from: a */
    private List<String> m118999a(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return arrayList;
            }
            arrayList.add(line);
        }
    }

    /* renamed from: a */
    private List<String> m119000a(String str, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ping");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(entry.getKey().toString());
            arrayList.add(entry.getValue().toString());
            C29245h.m117489p("combineArgs  combineArgs : ping  " + entry.getKey().toString() + " " + entry.getValue().toString());
        }
        arrayList.add(str);
        return arrayList;
    }

    /* renamed from: a */
    private C29587a m118998a(int i11) {
        C29587a c29587a = new C29587a();
        c29587a.f111722b = i11;
        return c29587a;
    }

    /* renamed from: a */
    private boolean m119002a(String str) {
        return !TextUtils.isEmpty(str) && str.contains("bytes from") && str.contains("icmp_seq=") && str.contains("ttl=") && str.contains("time=");
    }
}
