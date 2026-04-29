package p1014vb;

import com.fanzhou.util.C26117w;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40704d implements InterfaceC40711k {
    @Override // p1014vb.InterfaceC40711k
    /* renamed from: a */
    public C40712l mo165542a(String fileName, InputStream is2) throws IOException {
        boolean z11;
        int i11;
        C40712l c40712l = new C40712l();
        C40701a c40701a = new C40701a();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is2));
        c40712l.f148332e = fileName;
        String line = bufferedReader.readLine();
        if (line == null) {
            return c40712l;
        }
        String strReplace = line.replace("\ufeff", "");
        int i12 = 1;
        int i13 = 0;
        while (strReplace != null && i12 <= 100000) {
            try {
                try {
                    strReplace = strReplace.trim();
                    int i14 = i13 + 1;
                    if (!strReplace.isEmpty()) {
                        try {
                            i11 = Integer.parseInt(strReplace);
                        } catch (Exception unused) {
                            c40712l.f148337j += i12 + " expected at line " + i14;
                            c40712l.f148337j += "\n skipping to next line\n\n";
                            z11 = false;
                        }
                        if (i11 == i12) {
                            i12++;
                        } else if (i11 > i12) {
                            i12++;
                            i13 = i14;
                        }
                        z11 = true;
                        if (z11) {
                            i14 = i13 + 2;
                            try {
                                strReplace = bufferedReader.readLine().trim();
                                String strSubstring = strReplace.substring(0, 12);
                                String strSubstring2 = strReplace.substring(strReplace.length() - 12, strReplace.length());
                                c40701a.f148309c = new C40710j("hh:mm:ss,ms", strSubstring);
                                c40701a.f148310d = new C40710j("hh:mm:ss,ms", strSubstring2);
                            } catch (Exception unused2) {
                                c40712l.f148337j += "incorrect time format at line " + i14;
                                z11 = false;
                            }
                        }
                        if (z11) {
                            i14++;
                            strReplace = bufferedReader.readLine().trim();
                            String strSubstring3 = "";
                            while (!strReplace.isEmpty()) {
                                if (!C26117w.m106865q(strReplace)) {
                                    strSubstring3 = strSubstring3 + strReplace + "<br>";
                                }
                                strReplace = bufferedReader.readLine().trim();
                                i14++;
                            }
                            int iLastIndexOf = strSubstring3.lastIndexOf("<br>");
                            if (iLastIndexOf != -1 && iLastIndexOf + 4 == strSubstring3.length()) {
                                strSubstring3 = strSubstring3.substring(0, iLastIndexOf);
                            }
                            c40701a.f148311e = strSubstring3;
                            int i15 = c40701a.f148309c.f148327a;
                            while (c40712l.f148336i.containsKey(Integer.valueOf(i15))) {
                                i15++;
                            }
                            if (i15 != c40701a.f148309c.f148327a) {
                                c40712l.f148337j += "caption with same start time found...\n\n";
                            }
                            c40712l.f148336i.put(Integer.valueOf(i15), c40701a);
                        }
                        while (!strReplace.isEmpty()) {
                            strReplace = bufferedReader.readLine().trim();
                            i14++;
                        }
                        c40701a = new C40701a();
                    }
                    i13 = i14;
                    strReplace = bufferedReader.readLine();
                } finally {
                    is2.close();
                }
            } catch (Exception unused3) {
                c40712l.f148337j += "unexpected end of file, maybe last caption is not complete.\n\n";
            }
        }
        c40712l.f148340m = true;
        return c40712l;
    }

    /* renamed from: c */
    public final String[] m165557c(C40701a current) {
        String[] strArrSplit = current.f148311e.split("<br />");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            strArrSplit[i11] = strArrSplit[i11].replaceAll("\\<.*?\\>", "");
        }
        return strArrSplit;
    }

    @Override // p1014vb.InterfaceC40711k
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String[] mo165543b(C40712l tto) {
        if (!tto.f148340m) {
            return null;
        }
        ArrayList arrayList = new ArrayList(tto.f148336i.size() * 5);
        int i11 = 1;
        int i12 = 0;
        for (C40701a c40701a : tto.f148336i.values()) {
            int i13 = i12 + 1;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            int i14 = i11 + 1;
            sb2.append(i11);
            arrayList.add(i12, sb2.toString());
            int i15 = tto.f148339l;
            if (i15 != 0) {
                c40701a.f148309c.f148327a += i15;
                c40701a.f148310d.f148327a += i15;
            }
            int i16 = i12 + 2;
            arrayList.add(i13, c40701a.f148309c.m165568a("hh:mm:ss,ms") + " --> " + c40701a.f148310d.m165568a("hh:mm:ss,ms"));
            int i17 = tto.f148339l;
            if (i17 != 0) {
                c40701a.f148309c.f148327a -= i17;
                c40701a.f148310d.f148327a -= i17;
            }
            String[] strArrM165557c = m165557c(c40701a);
            for (String str : strArrM165557c) {
                arrayList.add(i16, "" + str);
                i16++;
            }
            arrayList.add(i16, "");
            i12 = i16 + 1;
            i11 = i14;
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i18 = 0; i18 < size; i18++) {
            strArr[i18] = (String) arrayList.get(i18);
        }
        return strArr;
    }
}
