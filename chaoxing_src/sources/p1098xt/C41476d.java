package p1098xt;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41476d implements InterfaceC41482j {
    @Override // p1098xt.InterfaceC41482j
    /* renamed from: a */
    public C41483k mo167865a(String fileName, InputStream is2) throws IOException {
        boolean z11;
        int i11;
        C41483k c41483k = new C41483k();
        C41473a c41473a = new C41473a();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is2));
        c41483k.f150811e = fileName;
        String line = bufferedReader.readLine();
        if (line == null) {
            return c41483k;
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
                            c41483k.f150816j += i12 + " expected at line " + i14;
                            c41483k.f150816j += "\n skipping to next line\n\n";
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
                                c41473a.f150793c = new C41481i("hh:mm:ss,ms", strSubstring);
                                c41473a.f150794d = new C41481i("hh:mm:ss,ms", strSubstring2);
                            } catch (Exception unused2) {
                                c41483k.f150816j += "incorrect time format at line " + i14;
                                z11 = false;
                            }
                        }
                        if (z11) {
                            i14++;
                            strReplace = bufferedReader.readLine().trim();
                            String strSubstring3 = "";
                            while (!strReplace.isEmpty()) {
                                if (!TextUtils.isEmpty(strReplace)) {
                                    strSubstring3 = strSubstring3 + strReplace + "<br>";
                                }
                                strReplace = bufferedReader.readLine().trim();
                                i14++;
                            }
                            int iLastIndexOf = strSubstring3.lastIndexOf("<br>");
                            if (iLastIndexOf != -1 && iLastIndexOf + 4 == strSubstring3.length()) {
                                strSubstring3 = strSubstring3.substring(0, iLastIndexOf);
                            }
                            c41473a.f150795e = strSubstring3;
                            int i15 = c41473a.f150793c.f150806a;
                            while (c41483k.f150815i.containsKey(Integer.valueOf(i15))) {
                                i15++;
                            }
                            if (i15 != c41473a.f150793c.f150806a) {
                                c41483k.f150816j += "caption with same start time found...\n\n";
                            }
                            c41483k.f150815i.put(Integer.valueOf(i15), c41473a);
                        }
                        while (!strReplace.isEmpty()) {
                            strReplace = bufferedReader.readLine().trim();
                            i14++;
                        }
                        c41473a = new C41473a();
                    }
                    i13 = i14;
                    strReplace = bufferedReader.readLine();
                } finally {
                    is2.close();
                }
            } catch (Exception unused3) {
                c41483k.f150816j += "unexpected end of file, maybe last caption is not complete.\n\n";
            }
        }
        c41483k.f150819m = true;
        return c41483k;
    }

    /* renamed from: c */
    public final String[] m167880c(C41473a current) {
        String[] strArrSplit = current.f150795e.split("<br />");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            strArrSplit[i11] = strArrSplit[i11].replaceAll("\\<.*?\\>", "");
        }
        return strArrSplit;
    }

    @Override // p1098xt.InterfaceC41482j
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String[] mo167866b(C41483k tto) {
        if (!tto.f150819m) {
            return null;
        }
        ArrayList arrayList = new ArrayList(tto.f150815i.size() * 5);
        int i11 = 1;
        int i12 = 0;
        for (C41473a c41473a : tto.f150815i.values()) {
            int i13 = i12 + 1;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            int i14 = i11 + 1;
            sb2.append(i11);
            arrayList.add(i12, sb2.toString());
            int i15 = tto.f150818l;
            if (i15 != 0) {
                c41473a.f150793c.f150806a += i15;
                c41473a.f150794d.f150806a += i15;
            }
            int i16 = i12 + 2;
            arrayList.add(i13, c41473a.f150793c.m167890a("hh:mm:ss,ms") + " --> " + c41473a.f150794d.m167890a("hh:mm:ss,ms"));
            int i17 = tto.f150818l;
            if (i17 != 0) {
                c41473a.f150793c.f150806a -= i17;
                c41473a.f150794d.f150806a -= i17;
            }
            String[] strArrM167880c = m167880c(c41473a);
            for (String str : strArrM167880c) {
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
