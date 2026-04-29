package p1014vb;

import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40702b implements InterfaceC40711k {
    @Override // p1014vb.InterfaceC40711k
    /* renamed from: a */
    public C40712l mo165542a(String fileName, InputStream is2) throws Throwable {
        boolean z11;
        C40712l c40712l = new C40712l();
        c40712l.f148332e = fileName;
        new C40701a();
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
                                c40712l.f148328a = line.split(Constants.COLON_SEPARATOR)[1].trim();
                            } else if (line.startsWith("Original Script:")) {
                                c40712l.f148331d = line.split(Constants.COLON_SEPARATOR)[1].trim();
                            } else if (line.startsWith("Script Type:")) {
                                if (line.split(Constants.COLON_SEPARATOR)[1].trim().equalsIgnoreCase("v4.00+")) {
                                    z12 = true;
                                } else if (!line.split(Constants.COLON_SEPARATOR)[1].trim().equalsIgnoreCase("v4.00")) {
                                    c40712l.f148337j += "Script version is older than 4.00, it may produce parsing errors.";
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
                                        c40712l.f148337j += "Only dialogue events are considered, all other events are ignored.\n\n";
                                        if (!strTrim2.startsWith("Format:")) {
                                            c40712l.f148337j += "Format: (format definition) expected at line " + strTrim2 + " for the events section\n\n";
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
                                                C40701a c40701aM165547f = m165547f(strTrim3.split(Constants.COLON_SEPARATOR, 2)[1].trim().split(",", 10), strArrSplit, f11, c40712l);
                                                int i13 = c40701aM165547f.f148309c.f148327a;
                                                while (c40712l.f148336i.containsKey(Integer.valueOf(i13))) {
                                                    i13++;
                                                }
                                                c40712l.f148336i.put(Integer.valueOf(i13), c40701aM165547f);
                                            }
                                            i11++;
                                            strTrim3 = bufferedReader.readLine().trim();
                                        }
                                        line = strTrim3;
                                    } else if (strTrim.trim().equalsIgnoreCase("[Fonts]") || strTrim.trim().equalsIgnoreCase("[Graphics]")) {
                                        c40712l.f148337j += "The section " + strTrim.trim() + " is not supported for conversion, all information there will be lost.\n\n";
                                        line = bufferedReader.readLine().trim();
                                    } else {
                                        c40712l.f148337j += "Unrecognized section: " + strTrim.trim() + " all information there is ignored.";
                                        line = bufferedReader.readLine().trim();
                                    }
                                }
                            } catch (NullPointerException unused) {
                                c40712l.f148337j += "unexpected end of file, maybe last caption is not complete.\n\n";
                                is2.close();
                                c40712l.f148340m = true;
                                return c40712l;
                            } catch (Throwable th2) {
                                th = th2;
                                is2.close();
                                throw th;
                            }
                        }
                        C40702b c40702b = this;
                        if (!strTrim.contains("+") || z12) {
                            z11 = z12;
                        } else {
                            c40712l.f148337j += "ScriptType should be set to v4:00+ in the [Script Info] section.\n\n";
                            z11 = true;
                        }
                        int i14 = i11 + 1;
                        String strTrim4 = bufferedReader.readLine().trim();
                        if (!strTrim4.startsWith("Format:")) {
                            c40712l.f148337j += "Format: (format definition) expected at line " + strTrim4 + " for the styles section\n\n";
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
                                C40708h c40708hM165548g = c40702b.m165548g(line.split(Constants.COLON_SEPARATOR)[1].trim().split(","), strArrSplit2, i15, z11, c40712l.f148337j);
                                c40712l.f148334g.put(c40708hM165548g.f148313a, c40708hM165548g);
                            }
                            i15++;
                            line = bufferedReader.readLine().trim();
                            c40702b = this;
                        }
                        i11 = i15;
                        z12 = z11;
                    }
                }
                c40712l.m165569a();
            } catch (NullPointerException unused2) {
            }
            is2.close();
            c40712l.f148340m = true;
            return c40712l;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    public final int m165544c(boolean useASSInsteadOfSSA, String align) {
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
    public final String m165545d(boolean useASSInsteadOfSSA, C40708h style) {
        if (useASSInsteadOfSSA) {
            return Integer.parseInt("00" + style.f148316d.substring(4, 6) + style.f148316d.substring(2, 4) + style.f148316d.substring(0, 2), 16) + ",16777215,0," + Long.parseLong("80" + style.f148317e.substring(4, 6) + style.f148317e.substring(2, 4) + style.f148317e.substring(0, 2), 16) + ",";
        }
        return Long.parseLong(style.f148316d.substring(4, 6) + style.f148316d.substring(2, 4) + style.f148316d.substring(0, 2), 16) + ",16777215,0," + Long.parseLong(style.f148317e.substring(4, 6) + style.f148317e.substring(2, 4) + style.f148317e.substring(0, 2), 16) + ",";
    }

    /* renamed from: e */
    public final String m165546e(boolean useASSInsteadOfSSA, C40708h style) {
        String str;
        String str2;
        String str3 = style.f148320h ? "-1," : "0,";
        if (style.f148319g) {
            str = str3 + "-1,";
        } else {
            str = str3 + "0,";
        }
        if (!useASSInsteadOfSSA) {
            return str;
        }
        if (style.f148321i) {
            str2 = str + "-1,";
        } else {
            str2 = str + "0,";
        }
        return str2 + "0,100,100,0,0,";
    }

    /* renamed from: f */
    public final C40701a m165547f(String[] line, String[] dialogueFormat, float timer, C40712l tto) {
        C40701a c40701a = new C40701a();
        c40701a.f148311e = line[9].replaceAll("\\{.*?\\}", "").replace("\n", "<br />").replace("\\N", "<br />");
        for (int i11 = 0; i11 < dialogueFormat.length; i11++) {
            if (dialogueFormat[i11].trim().equalsIgnoreCase("Style")) {
                C40708h c40708h = tto.f148334g.get(line[i11].trim());
                if (c40708h != null) {
                    c40701a.f148307a = c40708h;
                } else {
                    tto.f148337j += "undefined style: " + line[i11].trim() + "\n\n";
                }
            } else if (dialogueFormat[i11].trim().equalsIgnoreCase("Start")) {
                c40701a.f148309c = new C40710j("h:mm:ss.cs", line[i11].trim());
            } else if (dialogueFormat[i11].trim().equalsIgnoreCase("End")) {
                c40701a.f148310d = new C40710j("h:mm:ss.cs", line[i11].trim());
            }
        }
        if (timer != 100.0f) {
            float f11 = timer / 100.0f;
            c40701a.f148309c.f148327a = (int) (r7.f148327a / f11);
            c40701a.f148310d.f148327a = (int) (r6.f148327a / f11);
        }
        return c40701a;
    }

    /* renamed from: g */
    public final C40708h m165548g(String[] line, String[] styleFormat, int index, boolean isASS, String warnings) throws NumberFormatException {
        String str;
        String[] strArr = line;
        String[] strArr2 = styleFormat;
        C40708h c40708h = new C40708h(C40708h.m165565a());
        if (strArr.length != strArr2.length) {
            return c40708h;
        }
        String str2 = warnings;
        int i11 = 0;
        while (i11 < strArr2.length) {
            if (strArr2[i11].trim().equalsIgnoreCase("Name")) {
                c40708h.f148313a = strArr[i11].trim();
            } else if (strArr2[i11].trim().equalsIgnoreCase("Fontname")) {
                c40708h.f148314b = strArr[i11].trim();
            } else if (strArr2[i11].trim().equalsIgnoreCase("Fontsize")) {
                c40708h.f148315c = strArr[i11].trim();
            } else if (strArr2[i11].trim().equalsIgnoreCase("PrimaryColour")) {
                String strTrim = strArr[i11].trim();
                if (isASS) {
                    if (strTrim.startsWith("&H")) {
                        c40708h.f148316d = C40708h.m165566b("&HAABBGGRR", strTrim);
                    } else {
                        c40708h.f148316d = C40708h.m165566b("decimalCodedAABBGGRR", strTrim);
                    }
                } else if (strTrim.startsWith("&H")) {
                    c40708h.f148316d = C40708h.m165566b("&HBBGGRR", strTrim);
                } else {
                    c40708h.f148316d = C40708h.m165566b("decimalCodedBBGGRR", strTrim);
                }
            } else if (strArr2[i11].trim().equalsIgnoreCase("BackColour")) {
                String strTrim2 = strArr[i11].trim();
                if (isASS) {
                    if (strTrim2.startsWith("&H")) {
                        c40708h.f148317e = C40708h.m165566b("&HAABBGGRR", strTrim2);
                    } else {
                        c40708h.f148317e = C40708h.m165566b("decimalCodedAABBGGRR", strTrim2);
                    }
                } else if (strTrim2.startsWith("&H")) {
                    c40708h.f148317e = C40708h.m165566b("&HBBGGRR", strTrim2);
                } else {
                    c40708h.f148317e = C40708h.m165566b("decimalCodedBBGGRR", strTrim2);
                }
            } else if (strArr2[i11].trim().equalsIgnoreCase("Bold")) {
                c40708h.f148320h = Boolean.parseBoolean(strArr[i11].trim());
            } else if (strArr2[i11].trim().equalsIgnoreCase("Italic")) {
                c40708h.f148319g = Boolean.parseBoolean(strArr[i11].trim());
            } else if (strArr2[i11].trim().equalsIgnoreCase("Underline")) {
                c40708h.f148321i = Boolean.parseBoolean(strArr[i11].trim());
            } else if (strArr2[i11].trim().equalsIgnoreCase("Alignment")) {
                int i12 = Integer.parseInt(strArr[i11].trim());
                if (isASS) {
                    switch (i12) {
                        case 1:
                            c40708h.f148318f = "bottom-left";
                            continue;
                        case 2:
                            c40708h.f148318f = "bottom-center";
                            continue;
                        case 3:
                            c40708h.f148318f = "bottom-right";
                            continue;
                        case 4:
                            c40708h.f148318f = "mid-left";
                            continue;
                        case 5:
                            c40708h.f148318f = "mid-center";
                            continue;
                        case 6:
                            c40708h.f148318f = "mid-right";
                            continue;
                        case 7:
                            c40708h.f148318f = "top-left";
                            continue;
                        case 8:
                            c40708h.f148318f = "top-center";
                            continue;
                        case 9:
                            c40708h.f148318f = "top-right";
                            continue;
                        default:
                            str = str2 + "undefined alignment for style at line " + index + "\n\n";
                            break;
                    }
                    str2 = str;
                } else {
                    switch (i12) {
                        case 1:
                            c40708h.f148318f = "mid-left";
                            continue;
                        case 2:
                            c40708h.f148318f = "mid-center";
                            continue;
                        case 3:
                            c40708h.f148318f = "mid-right";
                            continue;
                        case 4:
                        case 8:
                        default:
                            str = str2 + "undefined alignment for style at line " + index + "\n\n";
                            break;
                        case 5:
                            c40708h.f148318f = "top-left";
                            continue;
                        case 6:
                            c40708h.f148318f = "top-center";
                            continue;
                        case 7:
                            c40708h.f148318f = "top-right";
                            continue;
                        case 9:
                            c40708h.f148318f = "bottom-left";
                            continue;
                        case 10:
                            c40708h.f148318f = "bottom-center";
                            continue;
                        case 11:
                            c40708h.f148318f = "bottom-right";
                            continue;
                    }
                    str2 = str;
                }
            }
            i11++;
            strArr = line;
            strArr2 = styleFormat;
        }
        return c40708h;
    }

    @Override // p1014vb.InterfaceC40711k
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public String[] mo165543b(C40712l tto) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!tto.f148340m) {
            return null;
        }
        ArrayList arrayList = new ArrayList(tto.f148334g.size() + 30 + tto.f148336i.size());
        arrayList.add(0, "[Script Info]");
        String str = tto.f148328a;
        arrayList.add(1, (str == null || str.isEmpty()) ? "Title: " + tto.f148332e : "Title: " + tto.f148328a);
        String str2 = tto.f148331d;
        arrayList.add(2, (str2 == null || str2.isEmpty()) ? "Original Script: Unknown" : "Original Script: " + tto.f148331d);
        String str3 = tto.f148330c;
        if (str3 == null || str3.isEmpty()) {
            i11 = 3;
        } else {
            arrayList.add(3, "; " + tto.f148330c);
            i11 = 4;
        }
        String str4 = tto.f148329b;
        if (str4 != null && !str4.isEmpty()) {
            arrayList.add(i11, "; " + tto.f148329b);
            i11++;
        }
        int i16 = i11 + 1;
        arrayList.add(i11, "; Converted by the Online Subtitle Converter developed by J. David Requejo");
        if (tto.f148338k) {
            i12 = i11 + 2;
            arrayList.add(i16, "Script Type: V4.00+");
        } else {
            i12 = i11 + 2;
            arrayList.add(i16, "Script Type: V4.00");
        }
        arrayList.add(i12, "Collisions: Normal");
        int i17 = i12 + 2;
        arrayList.add(i12 + 1, "Timer: 100,0000");
        if (tto.f148338k) {
            arrayList.add(i17, "WrapStyle: 1");
            i17 = i12 + 3;
        }
        int i18 = i17 + 1;
        arrayList.add(i17, "");
        if (tto.f148338k) {
            i13 = i17 + 2;
            arrayList.add(i18, "[V4+ Styles]");
        } else {
            i13 = i17 + 2;
            arrayList.add(i18, "[V4 Styles]");
        }
        if (tto.f148338k) {
            i14 = i13 + 1;
            arrayList.add(i13, "Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, OutlineColour, BackColour, Bold, Italic, Underline, StrikeOut, ScaleX, ScaleY, Spacing, Angle, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, Encoding");
        } else {
            i14 = i13 + 1;
            arrayList.add(i13, "Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, TertiaryColour, BackColour, Bold, Italic, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, AlphaLevel, Encoding");
        }
        for (C40708h c40708h : tto.f148334g.values()) {
            String str5 = ((((((("Style: " + c40708h.f148313a + ",") + c40708h.f148314b + ",") + c40708h.f148315c + ",") + m165545d(tto.f148338k, c40708h)) + m165546e(tto.f148338k, c40708h)) + "1,2,2,") + m165544c(tto.f148338k, c40708h.f148318f)) + ",0,0,0,";
            if (!tto.f148338k) {
                str5 = str5 + "0,";
            }
            arrayList.add(i14, str5 + "0");
            i14++;
        }
        arrayList.add(i14, "");
        int i19 = i14 + 2;
        arrayList.add(i14 + 1, "[Events]");
        if (tto.f148338k) {
            i15 = i14 + 3;
            arrayList.add(i19, "Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        } else {
            i15 = i14 + 3;
            arrayList.add(i19, "Format: Marked, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        }
        for (C40701a c40701a : tto.f148336i.values()) {
            int i21 = tto.f148339l;
            if (i21 != 0) {
                c40701a.f148309c.f148327a += i21;
                c40701a.f148310d.f148327a += i21;
            }
            String str6 = ("Dialogue: 0," + c40701a.f148309c.m165568a("h:mm:ss.cs") + ",") + c40701a.f148310d.m165568a("h:mm:ss.cs") + ",";
            int i22 = tto.f148339l;
            if (i22 != 0) {
                c40701a.f148309c.f148327a -= i22;
                c40701a.f148310d.f148327a -= i22;
            }
            arrayList.add(i15, ((c40701a.f148307a != null ? str6 + c40701a.f148307a.f148313a : str6 + "Default") + ",,0000,0000,0000,,") + c40701a.f148311e.replaceAll("<br />", "�N").replaceAll("\\<.*?\\>", "").replace((char) 65533, '\\'));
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
