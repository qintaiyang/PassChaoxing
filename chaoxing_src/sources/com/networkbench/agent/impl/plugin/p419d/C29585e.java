package com.networkbench.agent.impl.plugin.p419d;

import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29244g;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.p419d.C29583c;
import com.networkbench.agent.impl.plugin.p420e.C29588b;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.android.agoo.message.MessageService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29585e {

    /* renamed from: a */
    public static int f111701a = 10;

    /* renamed from: b */
    protected static final InterfaceC29242e f111702b = new C29244g(C29585e.class.getSimpleName());

    /* renamed from: c */
    private static final String f111703c = "ping -c %d -s %d %s";

    /* renamed from: d */
    private static final String f111704d = "ping -c 1 -t %d -s %d %s";

    /* renamed from: e */
    private static final String f111705e = "(\\d+) packets transmitted, (\\d+) received[^\\n]*";

    /* renamed from: f */
    private static final String f111706f = "[fF]rom (.*\\(.*\\)|.*): .*";

    /* renamed from: g */
    private static final String f111707g = ".*\\((\\d+\\.\\d+\\.\\d+\\.\\d+).*";

    /* renamed from: h */
    private static final String f111708h = "\\d+ bytes from (\\d+\\.\\d+.\\d+.\\d+):.*";

    /* renamed from: i */
    private static final int f111709i = 30;

    /* renamed from: j */
    private static final int f111710j = 56;

    /* renamed from: k */
    private static final int f111711k = 3;

    /* renamed from: l */
    private static final String f111712l = "e";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.d.e$a */
    public interface a {
        /* renamed from: a */
        void mo118983a(C29583c c29583c, String str);

        /* renamed from: a */
        boolean mo118984a(C29583c c29583c);

        /* renamed from: b */
        void mo118985b(C29583c c29583c);
    }

    /* renamed from: a */
    public static void m118996a(List<String> list, C29583c c29583c, a aVar) {
        if (list == null) {
            return;
        }
        if (C29688c.m119731c()) {
            f111702b.mo117460d("MTRPlugin NBSThreadExecutor.isExecutorServiceStop()");
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                m118995a(it.next(), 56, c29583c, aVar);
                if (aVar != null) {
                    aVar.mo118985b(c29583c);
                }
            } catch (IOException e11) {
                f111702b.mo117454a("error trace:" + e11.getMessage());
                if (aVar != null) {
                    aVar.mo118983a(c29583c, e11.getMessage());
                }
            }
        }
    }

    private C29585e() {
    }

    /* renamed from: a */
    private static void m118995a(String str, int i11, C29583c c29583c, a aVar) throws IOException {
        C29583c.b bVar = new C29583c.b();
        c29583c.f111686a.add(bVar);
        bVar.f111697b = str;
        int i12 = 1;
        do {
            C29583c.a aVarM118991a = m118991a(str, i12, i11, bVar, true);
            f111702b.mo117454a("result ip:" + aVarM118991a.f111688b + ", url：" + str);
            if (i12 == 1 && !TextUtils.isEmpty(bVar.f111696a)) {
                str = bVar.f111696a;
            }
            bVar.f111698c.add(aVarM118991a);
            if (aVar != null && !TextUtils.isEmpty(bVar.f111700e)) {
                aVar.mo118983a(c29583c, bVar.f111700e);
            } else if (aVar != null && aVar.mo118984a(c29583c)) {
                return;
            }
            String str2 = aVarM118991a.f111688b;
            if (str2 != null && str2.equals(bVar.f111696a)) {
                bVar.f111699d = true;
                return;
            }
            i12++;
        } while (i12 <= 30);
        bVar.f111699d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ac A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C29583c.a m118991a(String str, int i11, int i12, C29583c.b bVar, boolean z11) throws IOException {
        String line;
        String str2;
        InterfaceC29242e interfaceC29242e = f111702b;
        interfaceC29242e.mo117454a("traceOneStep begin********************** : ");
        C29583c.a aVar = new C29583c.a();
        String str3 = String.format(f111704d, Integer.valueOf(i11), Integer.valueOf(i12), str);
        interfaceC29242e.mo117454a("command: " + str3);
        Process processExec = Runtime.getRuntime().exec(str3);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
        try {
            bVar.f111700e = m118992a(m118993a(new BufferedReader(new InputStreamReader(processExec.getErrorStream()))));
            interfaceC29242e.mo117454a("get errorDesc in traceOneStep: " + bVar.f111700e);
        } finally {
            try {
                String strGroup = null;
                String str4 = null;
                while (true) {
                    line = bufferedReader.readLine();
                    if (line == null) {
                    }
                }
            } finally {
            }
        }
        String strGroup2 = null;
        String str42 = null;
        while (true) {
            line = bufferedReader.readLine();
            if (line == null) {
                InterfaceC29242e interfaceC29242e2 = f111702b;
                interfaceC29242e2.mo117454a("trace find line : " + line);
                if (i11 == 1 && line.toLowerCase().startsWith("ping")) {
                    Matcher matcher = Pattern.compile(f111707g).matcher(line);
                    if (matcher.find()) {
                        String strGroup3 = matcher.group(1);
                        if (!TextUtils.isEmpty(strGroup3)) {
                            bVar.f111696a = strGroup3;
                            interfaceC29242e2.mo117454a("trace find target ip : " + strGroup3);
                        } else {
                            throw new IOException("can't find target ip");
                        }
                    }
                }
                if (line.matches(f111706f)) {
                    Matcher matcher2 = Pattern.compile(f111706f).matcher(line);
                    if (matcher2.find()) {
                        String strGroup4 = matcher2.group(1);
                        if (!TextUtils.isEmpty(strGroup4)) {
                            int iIndexOf = strGroup4.indexOf(40);
                            if (iIndexOf != -1) {
                                String strSubstring = strGroup4.substring(iIndexOf + 1, strGroup4.length() - 1);
                                String strSubstring2 = strGroup4.substring(0, iIndexOf);
                                strGroup4 = strSubstring;
                                str42 = strSubstring2;
                            }
                            interfaceC29242e2.mo117454a("trace find router ip : " + aVar.f111688b + " host: " + aVar.f111687a);
                            strGroup2 = strGroup4;
                        }
                    }
                } else if (line.matches(f111708h)) {
                    Matcher matcher3 = Pattern.compile(f111708h).matcher(line);
                    if (matcher3.find()) {
                        strGroup2 = matcher3.group(1);
                        if (!TextUtils.isEmpty(strGroup2)) {
                            interfaceC29242e2.mo117454a("trace find target ip: " + strGroup2);
                        } else {
                            throw new IOException("can't find target ip");
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            } else {
                m118994a(processExec);
                aVar.f111688b = strGroup2;
                aVar.f111687a = str42;
                f111702b.mo117454a("router ip:" + aVar.f111688b);
                if (z11 && (str2 = aVar.f111688b) != null && !str2.equals("")) {
                    try {
                        C29588b c29588b = new C29588b();
                        HashMap map = new HashMap();
                        map.put("-c", f111701a + "");
                        c29588b.m119011a(aVar.f111688b, map, f111701a);
                        aVar.f111693g = c29588b.m119021k();
                        aVar.f111692f = c29588b.m119020j();
                        aVar.f111691e = c29588b.m119019i();
                        aVar.f111689c = c29588b.m119015e();
                        aVar.f111690d = f111701a + "";
                        aVar.f111695i = c29588b.m119023m();
                        aVar.f111694h = c29588b.m119022l();
                        bVar.f111700e = c29588b.m119010a();
                    } catch (Throwable th2) {
                        f111702b.mo117456a("PingManager in mtr error:", th2);
                    }
                } else {
                    aVar.f111689c = MessageService.MSG_DB_COMPLETE;
                    aVar.f111690d = f111701a + "";
                }
                f111702b.mo117454a("traceOneStep end********************** : ");
                return aVar;
            }
        }
    }

    /* renamed from: a */
    private static List<String> m118993a(BufferedReader bufferedReader) throws IOException {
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
    private static String m118992a(List<String> list) throws Throwable {
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
            return "";
        }
        return "";
    }

    /* renamed from: a */
    private static void m118994a(Process process) {
        try {
            process.destroy();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
