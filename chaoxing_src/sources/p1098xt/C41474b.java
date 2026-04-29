package p1098xt;

import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41474b implements InterfaceC41482j {
    @Override // p1098xt.InterfaceC41482j
    /* renamed from: a */
    public C41483k mo167865a(String fileName, InputStream is2) throws Throwable {
        boolean z11;
        C41483k c41483k = new C41483k();
        c41483k.f150811e = fileName;
        new C41473a();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is2));
        try {
            try {
                String line = bufferedReader.readLine();
                float f11 = 100.0f;
                boolean z12 = false;
                int i11 = 1;
                while (line != null) {
                    String strTrim = line.trim();
                    if (!strTrim.startsWith("[")) {
                        line = bufferedReader.readLine();
                        i11++;
                    } else if (strTrim.equalsIgnoreCase("[Script info]")) {
                        i11++;
                        line = bufferedReader.readLine().trim();
                        while (!line.startsWith("[")) {
                            if (line.startsWith("Title:")) {
                                c41483k.f150807a = line.split(Constants.COLON_SEPARATOR)[1].trim();
                            } else if (line.startsWith("Original Script:")) {
                                c41483k.f150810d = line.split(Constants.COLON_SEPARATOR)[1].trim();
                            } else if (line.startsWith("Script Type:")) {
                                if (line.split(Constants.COLON_SEPARATOR)[1].trim().equalsIgnoreCase("v4.00+")) {
                                    z12 = true;
                                } else if (!line.split(Constants.COLON_SEPARATOR)[1].trim().equalsIgnoreCase("v4.00")) {
                                    c41483k.f150816j += "Script version is older than 4.00, it may produce parsing errors.";
                                }
                            } else if (line.startsWith("Timer:")) {
                                f11 = Float.parseFloat(line.split(Constants.COLON_SEPARATOR)[1].trim().replace(',', '.'));
                            }
                            i11++;
                            line = bufferedReader.readLine().trim();
                        }
                    } else {
                        if (!strTrim.equalsIgnoreCase("[v4 Styles]")) {
                            try {
                                if (!strTrim.equalsIgnoreCase("[v4 Styles+]") && !strTrim.equalsIgnoreCase("[v4+ Styles]")) {
                                    if (strTrim.trim().equalsIgnoreCase("[Events]")) {
                                        int i12 = i11 + 1;
                                        String strTrim2 = bufferedReader.readLine().trim();
                                        c41483k.f150816j += "Only dialogue events are considered, all other events are ignored.\n\n";
                                        if (!strTrim2.startsWith("Format:")) {
                                            c41483k.f150816j += "Format: (format definition) expected at line " + strTrim2 + " for the events section\n\n";
                                            while (!strTrim2.startsWith("Format:")) {
                                                i12++;
                                                strTrim2 = bufferedReader.readLine().trim();
                                            }
                                        }
                                        String[] strArrSplit = strTrim2.split(Constants.COLON_SEPARATOR)[1].trim().split(",");
                                        i11 = i12 + 1;
                                        String strTrim3 = bufferedReader.readLine().trim();
                                        while (!strTrim3.startsWith("[")) {
                                            if (strTrim3.startsWith("Dialogue:")) {
                                                C41473a c41473aM167870f = m167870f(strTrim3.split(Constants.COLON_SEPARATOR, 2)[1].trim().split(",", 10), strArrSplit, f11, c41483k);
                                                int i13 = c41473aM167870f.f150793c.f150806a;
                                                while (c41483k.f150815i.containsKey(Integer.valueOf(i13))) {
                                                    i13++;
                                                }
                                                c41483k.f150815i.put(Integer.valueOf(i13), c41473aM167870f);
                                            }
                                            i11++;
                                            strTrim3 = bufferedReader.readLine().trim();
                                        }
                                        line = strTrim3;
                                    } else if (strTrim.trim().equalsIgnoreCase("[Fonts]") || strTrim.trim().equalsIgnoreCase("[Graphics]")) {
                                        c41483k.f150816j += "The section " + strTrim.trim() + " is not supported for conversion, all information there will be lost.\n\n";
                                        line = bufferedReader.readLine().trim();
                                    } else {
                                        c41483k.f150816j += "Unrecognized section: " + strTrim.trim() + " all information there is ignored.";
                                        line = bufferedReader.readLine().trim();
                                    }
                                }
                            } catch (NullPointerException unused) {
                                c41483k.f150816j += "unexpected end of file, maybe last caption is not complete.\n\n";
                                is2.close();
                                c41483k.f150819m = true;
                                return c41483k;
                            } catch (Throwable th2) {
                                th = th2;
                                is2.close();
                                throw th;
                            }
                        }
                        C41474b c41474b = this;
                        if (!strTrim.contains("+") || z12) {
                            z11 = z12;
                        } else {
                            c41483k.f150816j += "ScriptType should be set to v4:00+ in the [Script Info] section.\n\n";
                            z11 = true;
                        }
                        int i14 = i11 + 1;
                        String strTrim4 = bufferedReader.readLine().trim();
                        if (!strTrim4.startsWith("Format:")) {
                            c41483k.f150816j += "Format: (format definition) expected at line " + strTrim4 + " for the styles section\n\n";
                            while (!strTrim4.startsWith("Format:")) {
                                i14++;
                                strTrim4 = bufferedReader.readLine().trim();
                            }
                        }
                        String[] strArrSplit2 = strTrim4.split(Constants.COLON_SEPARATOR)[1].trim().split(",");
                        line = bufferedReader.readLine().trim();
                        int i15 = i14 + 1;
                        while (!line.startsWith("[")) {
                            if (line.startsWith("Style:")) {
                                C41480h c41480hM167871g = c41474b.m167871g(line.split(Constants.COLON_SEPARATOR)[1].trim().split(","), strArrSplit2, i15, z11, c41483k.f150816j);
                                c41483k.f150813g.put(c41480hM167871g.f150797a, c41480hM167871g);
                            }
                            i15++;
                            line = bufferedReader.readLine().trim();
                            c41474b = this;
                        }
                        i11 = i15;
                        z12 = z11;
                    }
                }
                c41483k.m167891a();
            } catch (NullPointerException unused2) {
            }
            is2.close();
            c41483k.f150819m = true;
            return c41483k;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    public final int m167867c(boolean useASSInsteadOfSSA, String align) {
        if (useASSInsteadOfSSA) {
            if ("bottom-left".equals(align)) {
                return 1;
            }
            if ("bottom-center".equals(align)) {
                return 2;
            }
            if ("bottom-right".equals(align)) {
                return 3;
            }
            if ("mid-left".equals(align)) {
                return 4;
            }
            if ("mid-center".equals(align)) {
                return 5;
            }
            if ("mid-right".equals(align)) {
                return 6;
            }
            if ("top-left".equals(align)) {
                return 7;
            }
            if ("top-center".equals(align)) {
                return 8;
            }
            return "top-right".equals(align) ? 9 : 2;
        }
        if ("bottom-left".equals(align)) {
            return 9;
        }
        if ("bottom-center".equals(align)) {
            return 10;
        }
        if ("bottom-right".equals(align)) {
            return 11;
        }
        if ("mid-left".equals(align)) {
            return 1;
        }
        if ("mid-center".equals(align)) {
            return 2;
        }
        if ("mid-right".equals(align)) {
            return 3;
        }
        if ("top-left".equals(align)) {
            return 5;
        }
        if ("top-center".equals(align)) {
            return 6;
        }
        return "top-right".equals(align) ? 7 : 10;
    }

    /* renamed from: d */
    public final String m167868d(boolean useASSInsteadOfSSA, C41480h style) {
        if (useASSInsteadOfSSA) {
            return Integer.parseInt("00" + style.f150800d.substring(4, 6) + style.f150800d.substring(2, 4) + style.f150800d.substring(0, 2), 16) + ",16777215,0," + Long.parseLong("80" + style.f150801e.substring(4, 6) + style.f150801e.substring(2, 4) + style.f150801e.substring(0, 2), 16) + ",";
        }
        return Long.parseLong(style.f150800d.substring(4, 6) + style.f150800d.substring(2, 4) + style.f150800d.substring(0, 2), 16) + ",16777215,0," + Long.parseLong(style.f150801e.substring(4, 6) + style.f150801e.substring(2, 4) + style.f150801e.substring(0, 2), 16) + ",";
    }

    /* renamed from: e */
    public final String m167869e(boolean useASSInsteadOfSSA, C41480h style) {
        String str;
        String str2;
        String str3 = style.f150804h ? "-1," : "0,";
        if (style.f150803g) {
            str = str3 + "-1,";
        } else {
            str = str3 + "0,";
        }
        if (!useASSInsteadOfSSA) {
            return str;
        }
        if (style.f150805i) {
            str2 = str + "-1,";
        } else {
            str2 = str + "0,";
        }
        return str2 + "0,100,100,0,0,";
    }

    /* renamed from: f */
    public final C41473a m167870f(String[] line, String[] dialogueFormat, float timer, C41483k tto) {
        C41473a c41473a = new C41473a();
        c41473a.f150795e = line[9].replaceAll("\\{.*?\\}", "").replace("\n", "<br />").replace("\\N", "<br />");
        for (int i11 = 0; i11 < dialogueFormat.length; i11++) {
            if (dialogueFormat[i11].trim().equalsIgnoreCase("Style")) {
                C41480h c41480h = tto.f150813g.get(line[i11].trim());
                if (c41480h != null) {
                    c41473a.f150791a = c41480h;
                } else {
                    tto.f150816j += "undefined style: " + line[i11].trim() + "\n\n";
                }
            } else if (dialogueFormat[i11].trim().equalsIgnoreCase("Start")) {
                c41473a.f150793c = new C41481i("h:mm:ss.cs", line[i11].trim());
            } else if (dialogueFormat[i11].trim().equalsIgnoreCase("End")) {
                c41473a.f150794d = new C41481i("h:mm:ss.cs", line[i11].trim());
            }
        }
        if (timer != 100.0f) {
            float f11 = timer / 100.0f;
            c41473a.f150793c.f150806a = (int) (r7.f150806a / f11);
            c41473a.f150794d.f150806a = (int) (r6.f150806a / f11);
        }
        return c41473a;
    }

    /* renamed from: g */
    public final C41480h m167871g(String[] line, String[] styleFormat, int index, boolean isASS, String warnings) throws NumberFormatException {
        String str;
        String[] strArr = line;
        String[] strArr2 = styleFormat;
        C41480h c41480h = new C41480h(C41480h.m167888a());
        if (strArr.length != strArr2.length) {
            return c41480h;
        }
        String str2 = warnings;
        int i11 = 0;
        while (i11 < strArr2.length) {
            if (strArr2[i11].trim().equalsIgnoreCase("Name")) {
                c41480h.f150797a = strArr[i11].trim();
            } else if (strArr2[i11].trim().equalsIgnoreCase("Fontname")) {
                c41480h.f150798b = strArr[i11].trim();
            } else if (strArr2[i11].trim().equalsIgnoreCase("Fontsize")) {
                c41480h.f150799c = strArr[i11].trim();
            } else if (strArr2[i11].trim().equalsIgnoreCase("PrimaryColour")) {
                String strTrim = strArr[i11].trim();
                if (isASS) {
                    if (strTrim.startsWith("&H")) {
                        c41480h.f150800d = C41480h.m167889b("&HAABBGGRR", strTrim);
                    } else {
                        c41480h.f150800d = C41480h.m167889b("decimalCodedAABBGGRR", strTrim);
                    }
                } else if (strTrim.startsWith("&H")) {
                    c41480h.f150800d = C41480h.m167889b("&HBBGGRR", strTrim);
                } else {
                    c41480h.f150800d = C41480h.m167889b("decimalCodedBBGGRR", strTrim);
                }
            } else if (strArr2[i11].trim().equalsIgnoreCase("BackColour")) {
                String strTrim2 = strArr[i11].trim();
                if (isASS) {
                    if (strTrim2.startsWith("&H")) {
                        c41480h.f150801e = C41480h.m167889b("&HAABBGGRR", strTrim2);
                    } else {
                        c41480h.f150801e = C41480h.m167889b("decimalCodedAABBGGRR", strTrim2);
                    }
                } else if (strTrim2.startsWith("&H")) {
                    c41480h.f150801e = C41480h.m167889b("&HBBGGRR", strTrim2);
                } else {
                    c41480h.f150801e = C41480h.m167889b("decimalCodedBBGGRR", strTrim2);
                }
            } else if (strArr2[i11].trim().equalsIgnoreCase("Bold")) {
                c41480h.f150804h = Boolean.parseBoolean(strArr[i11].trim());
            } else if (strArr2[i11].trim().equalsIgnoreCase("Italic")) {
                c41480h.f150803g = Boolean.parseBoolean(strArr[i11].trim());
            } else if (strArr2[i11].trim().equalsIgnoreCase("Underline")) {
                c41480h.f150805i = Boolean.parseBoolean(strArr[i11].trim());
            } else if (strArr2[i11].trim().equalsIgnoreCase("Alignment")) {
                int i12 = Integer.parseInt(strArr[i11].trim());
                if (isASS) {
                    switch (i12) {
                        case 1:
                            c41480h.f150802f = "bottom-left";
                            continue;
                        case 2:
                            c41480h.f150802f = "bottom-center";
                            continue;
                        case 3:
                            c41480h.f150802f = "bottom-right";
                            continue;
                        case 4:
                            c41480h.f150802f = "mid-left";
                            continue;
                        case 5:
                            c41480h.f150802f = "mid-center";
                            continue;
                        case 6:
                            c41480h.f150802f = "mid-right";
                            continue;
                        case 7:
                            c41480h.f150802f = "top-left";
                            continue;
                        case 8:
                            c41480h.f150802f = "top-center";
                            continue;
                        case 9:
                            c41480h.f150802f = "top-right";
                            continue;
                        default:
                            str = str2 + "undefined alignment for style at line " + index + "\n\n";
                            break;
                    }
                    str2 = str;
                } else {
                    switch (i12) {
                        case 1:
                            c41480h.f150802f = "mid-left";
                            continue;
                        case 2:
                            c41480h.f150802f = "mid-center";
                            continue;
                        case 3:
                            c41480h.f150802f = "mid-right";
                            continue;
                        case 4:
                        case 8:
                        default:
                            str = str2 + "undefined alignment for style at line " + index + "\n\n";
                            break;
                        case 5:
                            c41480h.f150802f = "top-left";
                            continue;
                        case 6:
                            c41480h.f150802f = "top-center";
                            continue;
                        case 7:
                            c41480h.f150802f = "top-right";
                            continue;
                        case 9:
                            c41480h.f150802f = "bottom-left";
                            continue;
                        case 10:
                            c41480h.f150802f = "bottom-center";
                            continue;
                        case 11:
                            c41480h.f150802f = "bottom-right";
                            continue;
                    }
                    str2 = str;
                }
            }
            i11++;
            strArr = line;
            strArr2 = styleFormat;
        }
        return c41480h;
    }

    @Override // p1098xt.InterfaceC41482j
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public String[] mo167866b(C41483k tto) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!tto.f150819m) {
            return null;
        }
        ArrayList arrayList = new ArrayList(tto.f150813g.size() + 30 + tto.f150815i.size());
        arrayList.add(0, "[Script Info]");
        String str = tto.f150807a;
        arrayList.add(1, (str == null || str.isEmpty()) ? "Title: " + tto.f150811e : "Title: " + tto.f150807a);
        String str2 = tto.f150810d;
        arrayList.add(2, (str2 == null || str2.isEmpty()) ? "Original Script: Unknown" : "Original Script: " + tto.f150810d);
        String str3 = tto.f150809c;
        if (str3 == null || str3.isEmpty()) {
            i11 = 3;
        } else {
            arrayList.add(3, "; " + tto.f150809c);
            i11 = 4;
        }
        String str4 = tto.f150808b;
        if (str4 != null && !str4.isEmpty()) {
            arrayList.add(i11, "; " + tto.f150808b);
            i11++;
        }
        int i16 = i11 + 1;
        arrayList.add(i11, "; Converted by the Online Subtitle Converter developed by J. David Requejo");
        if (tto.f150817k) {
            i12 = i11 + 2;
            arrayList.add(i16, "Script Type: V4.00+");
        } else {
            i12 = i11 + 2;
            arrayList.add(i16, "Script Type: V4.00");
        }
        arrayList.add(i12, "Collisions: Normal");
        int i17 = i12 + 2;
        arrayList.add(i12 + 1, "Timer: 100,0000");
        if (tto.f150817k) {
            arrayList.add(i17, "WrapStyle: 1");
            i17 = i12 + 3;
        }
        int i18 = i17 + 1;
        arrayList.add(i17, "");
        if (tto.f150817k) {
            i13 = i17 + 2;
            arrayList.add(i18, "[V4+ Styles]");
        } else {
            i13 = i17 + 2;
            arrayList.add(i18, "[V4 Styles]");
        }
        if (tto.f150817k) {
            i14 = i13 + 1;
            arrayList.add(i13, "Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, OutlineColour, BackColour, Bold, Italic, Underline, StrikeOut, ScaleX, ScaleY, Spacing, Angle, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, Encoding");
        } else {
            i14 = i13 + 1;
            arrayList.add(i13, "Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, TertiaryColour, BackColour, Bold, Italic, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, AlphaLevel, Encoding");
        }
        for (C41480h c41480h : tto.f150813g.values()) {
            String str5 = ((((((("Style: " + c41480h.f150797a + ",") + c41480h.f150798b + ",") + c41480h.f150799c + ",") + m167868d(tto.f150817k, c41480h)) + m167869e(tto.f150817k, c41480h)) + "1,2,2,") + m167867c(tto.f150817k, c41480h.f150802f)) + ",0,0,0,";
            if (!tto.f150817k) {
                str5 = str5 + "0,";
            }
            arrayList.add(i14, str5 + "0");
            i14++;
        }
        arrayList.add(i14, "");
        int i19 = i14 + 2;
        arrayList.add(i14 + 1, "[Events]");
        if (tto.f150817k) {
            i15 = i14 + 3;
            arrayList.add(i19, "Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        } else {
            i15 = i14 + 3;
            arrayList.add(i19, "Format: Marked, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        }
        for (C41473a c41473a : tto.f150815i.values()) {
            int i21 = tto.f150818l;
            if (i21 != 0) {
                c41473a.f150793c.f150806a += i21;
                c41473a.f150794d.f150806a += i21;
            }
            String str6 = ("Dialogue: 0," + c41473a.f150793c.m167890a("h:mm:ss.cs") + ",") + c41473a.f150794d.m167890a("h:mm:ss.cs") + ",";
            int i22 = tto.f150818l;
            if (i22 != 0) {
                c41473a.f150793c.f150806a -= i22;
                c41473a.f150794d.f150806a -= i22;
            }
            arrayList.add(i15, ((c41473a.f150791a != null ? str6 + c41473a.f150791a.f150797a : str6 + "Default") + ",,0000,0000,0000,,") + c41473a.f150795e.replaceAll("<br />", "�N").replaceAll("\\<.*?\\>", "").replace((char) 65533, '\\'));
            i15++;
        }
        arrayList.add(i15, "");
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i23 = 0; i23 < size; i23++) {
            strArr[i23] = (String) arrayList.get(i23);
        }
        return strArr;
    }
}
