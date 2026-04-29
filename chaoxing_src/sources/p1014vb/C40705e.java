package p1014vb;

import b10.C2852g;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.fanya.subtitle.FatalParsingException;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40705e implements InterfaceC40711k {
    @Override // p1014vb.InterfaceC40711k
    /* renamed from: a */
    public C40712l mo165542a(String fileName, InputStream is2) throws NumberFormatException, IOException, FatalParsingException {
        String str;
        int i11;
        int i12;
        boolean z11;
        InputStream inputStream = is2;
        String str2 = "";
        String str3 = Constants.COLON_SEPARATOR;
        C40712l c40712l = new C40712l();
        c40712l.f148332e = fileName;
        byte[] bArr = new byte[1024];
        byte[] bArr2 = new byte[128];
        try {
            m165559c(c40712l);
            if (inputStream.read(bArr) < 1024) {
                throw new FatalParsingException("The file must contain at least a GSI block");
            }
            int i13 = Integer.parseInt(new String(new byte[]{bArr[6], bArr[7]}));
            int i14 = Integer.parseInt(new String(new byte[]{bArr[12], bArr[13]}));
            byte[] bArr3 = new byte[32];
            System.arraycopy(bArr, 16, bArr3, 0, 32);
            String str4 = new String(bArr3);
            byte[] bArr4 = new byte[32];
            System.arraycopy(bArr, 48, bArr4, 0, 32);
            String str5 = new String(bArr4);
            int i15 = Integer.parseInt(new String(new byte[]{bArr[238], bArr[239], bArr[240], bArr[241], bArr[242]}));
            int i16 = Integer.parseInt(new String(new byte[]{bArr[243], bArr[244], bArr[245], bArr[246], bArr[247]}));
            c40712l.f148328a = (str4.trim() + " " + str5.trim()).trim();
            if (i14 > 4 || i14 < 0) {
                c40712l.f148337j += "Invalid Character Code table number, corrupt data? will try to parse anyways assuming it is latin.\n\n";
            } else if (i14 != 0) {
                c40712l.f148337j += "Only latin alphabet supported for import from STL, other languages may produce unexpected results.\n\n";
            }
            C40701a c40701a = null;
            int i17 = 0;
            boolean z12 = false;
            int i18 = 0;
            while (true) {
                if (i17 >= i15) {
                    break;
                }
                if (inputStream.read(bArr2) < 128) {
                    c40712l.f148337j += "Unexpected end of file, " + i17 + " blocks read, expecting " + i15 + " blocks in total.\n\n";
                    break;
                }
                if (!z12) {
                    c40701a = new C40701a();
                }
                if (bArr2[1] + (bArr2[2] * 256) != i18) {
                    c40712l.f148337j += "Unexpected subtitle number at TTI block " + i17 + ". Parsing proceeds...\n\n";
                }
                boolean z13 = bArr2[3] != -1;
                String str6 = str2 + ((int) bArr2[5]) + str3 + ((int) bArr2[6]) + str3 + ((int) bArr2[7]) + str3 + ((int) bArr2[8]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                String str7 = str2;
                sb2.append((int) bArr2[9]);
                sb2.append(str3);
                sb2.append((int) bArr2[10]);
                sb2.append(str3);
                sb2.append((int) bArr2[11]);
                sb2.append(str3);
                sb2.append((int) bArr2[12]);
                String string = sb2.toString();
                byte b11 = bArr2[14];
                if (bArr2[15] == 0) {
                    str = str3;
                    i11 = i15;
                    byte[] bArr5 = new byte[112];
                    i12 = i17;
                    z11 = z13;
                    System.arraycopy(bArr2, 16, bArr5, 0, 112);
                    if (z11) {
                        m165560d(c40701a, bArr5, b11, c40712l);
                    } else {
                        c40701a.f148309c = new C40710j("h:m:s:f/fps", str6 + "/" + i13);
                        c40701a.f148310d = new C40710j("h:m:s:f/fps", string + "/" + i13);
                        m165560d(c40701a, bArr5, b11, c40712l);
                    }
                } else {
                    str = str3;
                    i11 = i15;
                    i12 = i17;
                    z11 = z13;
                }
                if (!z11) {
                    i18++;
                }
                i17 = i12 + 1;
                inputStream = is2;
                z12 = z11;
                str3 = str;
                str2 = str7;
                i15 = i11;
            }
            if (i18 != i16) {
                c40712l.f148337j += "Number of parsed subtitles (" + i18 + ") different from expected number of subtitles (" + i16 + ").\n\n";
            }
            is2.close();
            c40712l.m165569a();
            c40712l.f148340m = true;
            return c40712l;
        } catch (Exception e11) {
            e11.printStackTrace();
            throw new FatalParsingException("Format error in the file, migth be due to corrupt data.\n" + e11.getMessage());
        }
    }

    /* renamed from: c */
    public final void m165559c(C40712l tto) {
        C40708h c40708h = new C40708h(C2852g.f2831b);
        c40708h.f148316d = C40708h.m165566b("name", C2852g.f2831b);
        tto.f148334g.put(c40708h.f148313a, c40708h);
        C40708h c40708h2 = new C40708h("whiteU", c40708h);
        c40708h2.f148321i = true;
        tto.f148334g.put(c40708h2.f148313a, c40708h2);
        C40708h c40708h3 = new C40708h("whiteUI", c40708h2);
        c40708h3.f148319g = true;
        tto.f148334g.put(c40708h3.f148313a, c40708h3);
        C40708h c40708h4 = new C40708h("whiteI", c40708h3);
        c40708h4.f148321i = false;
        tto.f148334g.put(c40708h4.f148313a, c40708h4);
        C40708h c40708h5 = new C40708h("green");
        c40708h5.f148316d = C40708h.m165566b("name", "green");
        tto.f148334g.put(c40708h5.f148313a, c40708h5);
        C40708h c40708h6 = new C40708h("greenU", c40708h5);
        c40708h6.f148321i = true;
        tto.f148334g.put(c40708h6.f148313a, c40708h6);
        C40708h c40708h7 = new C40708h("greenUI", c40708h6);
        c40708h7.f148319g = true;
        tto.f148334g.put(c40708h7.f148313a, c40708h7);
        C40708h c40708h8 = new C40708h("greenI", c40708h7);
        c40708h8.f148321i = false;
        tto.f148334g.put(c40708h8.f148313a, c40708h8);
        C40708h c40708h9 = new C40708h("blue");
        c40708h9.f148316d = C40708h.m165566b("name", "blue");
        tto.f148334g.put(c40708h9.f148313a, c40708h9);
        C40708h c40708h10 = new C40708h("blueU", c40708h9);
        c40708h10.f148321i = true;
        tto.f148334g.put(c40708h10.f148313a, c40708h10);
        C40708h c40708h11 = new C40708h("blueUI", c40708h10);
        c40708h11.f148319g = true;
        tto.f148334g.put(c40708h11.f148313a, c40708h11);
        C40708h c40708h12 = new C40708h("blueI", c40708h11);
        c40708h12.f148321i = false;
        tto.f148334g.put(c40708h12.f148313a, c40708h12);
        C40708h c40708h13 = new C40708h("cyan");
        c40708h13.f148316d = C40708h.m165566b("name", "cyan");
        tto.f148334g.put(c40708h13.f148313a, c40708h13);
        C40708h c40708h14 = new C40708h("cyanU", c40708h13);
        c40708h14.f148321i = true;
        tto.f148334g.put(c40708h14.f148313a, c40708h14);
        C40708h c40708h15 = new C40708h("cyanUI", c40708h14);
        c40708h15.f148319g = true;
        tto.f148334g.put(c40708h15.f148313a, c40708h15);
        C40708h c40708h16 = new C40708h("cyanI", c40708h15);
        c40708h16.f148321i = false;
        tto.f148334g.put(c40708h16.f148313a, c40708h16);
        C40708h c40708h17 = new C40708h("red");
        c40708h17.f148316d = C40708h.m165566b("name", "red");
        tto.f148334g.put(c40708h17.f148313a, c40708h17);
        C40708h c40708h18 = new C40708h("redU", c40708h17);
        c40708h18.f148321i = true;
        tto.f148334g.put(c40708h18.f148313a, c40708h18);
        C40708h c40708h19 = new C40708h("redUI", c40708h18);
        c40708h19.f148319g = true;
        tto.f148334g.put(c40708h19.f148313a, c40708h19);
        C40708h c40708h20 = new C40708h("redI", c40708h19);
        c40708h20.f148321i = false;
        tto.f148334g.put(c40708h20.f148313a, c40708h20);
        C40708h c40708h21 = new C40708h("yellow");
        c40708h21.f148316d = C40708h.m165566b("name", "yellow");
        tto.f148334g.put(c40708h21.f148313a, c40708h21);
        C40708h c40708h22 = new C40708h("yellowU", c40708h21);
        c40708h22.f148321i = true;
        tto.f148334g.put(c40708h22.f148313a, c40708h22);
        C40708h c40708h23 = new C40708h("yellowUI", c40708h22);
        c40708h23.f148319g = true;
        tto.f148334g.put(c40708h23.f148313a, c40708h23);
        C40708h c40708h24 = new C40708h("yellowI", c40708h23);
        c40708h24.f148321i = false;
        tto.f148334g.put(c40708h24.f148313a, c40708h24);
        C40708h c40708h25 = new C40708h("magenta");
        c40708h25.f148316d = C40708h.m165566b("name", "magenta");
        tto.f148334g.put(c40708h25.f148313a, c40708h25);
        C40708h c40708h26 = new C40708h("magentaU", c40708h25);
        c40708h26.f148321i = true;
        tto.f148334g.put(c40708h26.f148313a, c40708h26);
        C40708h c40708h27 = new C40708h("magentaUI", c40708h26);
        c40708h27.f148319g = true;
        tto.f148334g.put(c40708h27.f148313a, c40708h27);
        C40708h c40708h28 = new C40708h("magentaI", c40708h27);
        c40708h28.f148321i = false;
        tto.f148334g.put(c40708h28.f148313a, c40708h28);
        C40708h c40708h29 = new C40708h(C2852g.f2830a);
        c40708h29.f148316d = C40708h.m165566b("name", C2852g.f2830a);
        tto.f148334g.put(c40708h29.f148313a, c40708h29);
        C40708h c40708h30 = new C40708h("blackU", c40708h29);
        c40708h30.f148321i = true;
        tto.f148334g.put(c40708h30.f148313a, c40708h30);
        C40708h c40708h31 = new C40708h("blackUI", c40708h30);
        c40708h31.f148319g = true;
        tto.f148334g.put(c40708h31.f148313a, c40708h31);
        C40708h c40708h32 = new C40708h("blackI", c40708h31);
        c40708h32.f148321i = false;
        tto.f148334g.put(c40708h32.f148313a, c40708h32);
    }

    /* renamed from: d */
    public final void m165560d(C40701a currentCaption, byte[] textField, int justification, C40712l tto) {
        String str;
        C40708h c40708h;
        String str2 = C2852g.f2831b;
        String str3 = "";
        int length = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (length < textField.length) {
            byte b11 = textField[length];
            if (b11 < 0) {
                if (b11 <= -113) {
                    int i11 = length + 1;
                    if (i11 < textField.length && b11 == textField[i11]) {
                        length = i11;
                    }
                    byte b12 = textField[length];
                    if (b12 == -118) {
                        currentCaption.f148311e += str3 + "<br />";
                    } else if (b12 != -113) {
                        switch (b12) {
                            case Byte.MIN_VALUE:
                                z12 = true;
                                break;
                            case -127:
                                z12 = false;
                                break;
                            case -126:
                                z11 = true;
                                break;
                            case -125:
                                z11 = false;
                                break;
                        }
                    } else {
                        currentCaption.f148311e += str3;
                        if (z11) {
                            str2 = str2 + "U";
                        }
                        if (z12) {
                            str2 = str2 + "I";
                        }
                        C40708h c40708h2 = tto.f148334g.get(str2);
                        if (justification == 1) {
                            str = str2 + "L";
                            if (tto.f148334g.get(str) == null) {
                                c40708h = new C40708h(str, c40708h2);
                                c40708h.f148318f = "bottom-left";
                                tto.f148334g.put(str, c40708h);
                                str2 = str;
                                c40708h2 = c40708h;
                            } else {
                                c40708h2 = tto.f148334g.get(str);
                                str2 = str;
                            }
                        } else if (justification == 3) {
                            str = str2 + "R";
                            if (tto.f148334g.get(str) == null) {
                                c40708h = new C40708h(str, c40708h2);
                                c40708h.f148318f = "bottom-rigth";
                                tto.f148334g.put(str, c40708h);
                                str2 = str;
                                c40708h2 = c40708h;
                            } else {
                                c40708h2 = tto.f148334g.get(str);
                                str2 = str;
                            }
                        }
                        currentCaption.f148307a = c40708h2;
                        int i12 = currentCaption.f148309c.f148327a;
                        while (tto.f148336i.containsKey(Integer.valueOf(i12))) {
                            i12++;
                        }
                        tto.f148336i.put(Integer.valueOf(i12), currentCaption);
                        length = textField.length;
                    }
                    str3 = "";
                }
            } else if (b11 < 32) {
                int i13 = length + 1;
                if (i13 < textField.length && b11 == textField[i13]) {
                    length = i13;
                }
                switch (textField[length]) {
                    case 0:
                        str2 = C2852g.f2830a;
                        break;
                    case 1:
                        str2 = "red";
                        break;
                    case 2:
                        str2 = "green";
                        break;
                    case 3:
                        str2 = "yellow";
                        break;
                    case 4:
                        str2 = "blue";
                        break;
                    case 5:
                        str2 = "magenta";
                        break;
                    case 6:
                        str2 = "cyan";
                        break;
                    case 7:
                        str2 = C2852g.f2831b;
                        break;
                }
            } else {
                str3 = str3 + new String(new byte[]{b11});
            }
            length++;
        }
    }

    @Override // p1014vb.InterfaceC40711k
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public byte[] mo165543b(C40712l tto) {
        char c11;
        char c12;
        if (!tto.f148340m) {
            return null;
        }
        byte[] bArr = new byte[1024];
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[(tto.f148336i.size() * 128) + 1024];
        byte[] bytes = "850STL25.0110000".getBytes();
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        String str = tto.f148328a;
        if (str == null) {
            str = tto.f148332e;
        }
        byte[] bytes2 = str.getBytes();
        for (int i11 = 0; i11 < 208; i11++) {
            if (i11 < bytes2.length) {
                bArr[i11 + 16] = bytes2[i11];
            } else {
                bArr[i11 + 16] = ISO7816.INS_VERIFY_20;
            }
        }
        String str2 = new SimpleDateFormat("yyMMdd").format(new Date());
        String str3 = str2 + str2 + "00";
        String str4 = "" + tto.f148336i.size();
        while (true) {
            c11 = 5;
            if (str4.length() >= 5) {
                break;
            }
            str4 = "0" + str4;
        }
        String str5 = str3 + str4 + str4 + "0013216100000000";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str5);
        TreeMap<Integer, C40701a> treeMap = tto.f148336i;
        sb2.append(treeMap.get(treeMap.firstKey()).f148309c.m165568a("hhmmssff/25"));
        byte[] bytes3 = (sb2.toString() + "11OOO").getBytes();
        System.arraycopy(bytes3, 0, bArr, 224, bytes3.length);
        for (int i12 = 277; i12 < 1024; i12++) {
            bArr[i12] = ISO7816.INS_VERIFY_20;
        }
        System.arraycopy(bArr, 0, bArr3, 0, 1024);
        int i13 = 0;
        for (C40701a c40701a : tto.f148336i.values()) {
            bArr2[0] = 0;
            bArr2[1] = (byte) (i13 % 256);
            bArr2[2] = (byte) (i13 / 256);
            bArr2[3] = -1;
            bArr2[4] = 0;
            String[] strArrSplit = c40701a.f148309c.m165568a("h:m:s:f/25").split(Constants.COLON_SEPARATOR);
            bArr2[c11] = Byte.parseByte(strArrSplit[0]);
            bArr2[6] = Byte.parseByte(strArrSplit[1]);
            bArr2[7] = Byte.parseByte(strArrSplit[2]);
            bArr2[8] = Byte.parseByte(strArrSplit[3]);
            String[] strArrSplit2 = c40701a.f148310d.m165568a("h:m:s:f/25").split(Constants.COLON_SEPARATOR);
            bArr2[9] = Byte.parseByte(strArrSplit2[0]);
            bArr2[10] = Byte.parseByte(strArrSplit2[1]);
            bArr2[11] = Byte.parseByte(strArrSplit2[2]);
            bArr2[12] = Byte.parseByte(strArrSplit2[3]);
            bArr2[13] = 18;
            C40708h c40708h = c40701a.f148307a;
            if (c40708h != null) {
                c12 = 18;
                if (c40708h.f148318f.contains(StudyStatistics.LEFT)) {
                    bArr2[14] = 1;
                } else if (c40701a.f148307a.f148318f.contains(StudyStatistics.RIGHT)) {
                    bArr2[14] = 3;
                }
            } else {
                c12 = 18;
                bArr2[14] = 2;
            }
            bArr2[15] = 0;
            String[] strArrSplit3 = c40701a.f148311e.split("<br />");
            for (int i14 = 0; i14 < strArrSplit3.length; i14++) {
                strArrSplit3[i14] = strArrSplit3[i14].replaceAll("\\<.*?\\>", "");
            }
            C40708h c40708h2 = c40701a.f148307a;
            int i15 = 16;
            if (c40708h2 != null) {
                if (c40708h2.f148319g) {
                    bArr2[16] = Byte.MIN_VALUE;
                } else {
                    bArr2[16] = FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE;
                }
                if (c40708h2.f148321i) {
                    bArr2[17] = -126;
                } else {
                    bArr2[17] = FileViewProvider.FCP.FCPTAG_FILE_ID;
                }
                String strSubstring = c40708h2.f148316d.substring(0, 6);
                if (strSubstring.equalsIgnoreCase("000000")) {
                    bArr2[c12] = 0;
                } else if (strSubstring.equalsIgnoreCase("0000ff")) {
                    bArr2[c12] = 4;
                } else if (strSubstring.equalsIgnoreCase("00ffff")) {
                    bArr2[c12] = 6;
                } else if (strSubstring.equalsIgnoreCase("00ff00")) {
                    bArr2[c12] = 2;
                } else if (strSubstring.equalsIgnoreCase("ff0000")) {
                    bArr2[c12] = 1;
                } else if (strSubstring.equalsIgnoreCase("ffff00")) {
                    bArr2[c12] = 3;
                } else if (strSubstring.equalsIgnoreCase("ff00ff")) {
                    bArr2[c12] = 5;
                } else {
                    bArr2[c12] = 7;
                }
                i15 = 19;
            }
            int i16 = 0;
            while (i16 < strArrSplit3.length) {
                char[] charArray = strArrSplit3[i16].toCharArray();
                for (int i17 = 0; i17 < charArray.length && i15 <= 126; i17++) {
                    char c13 = charArray[i17];
                    if (c13 >= ' ' && c13 <= 127) {
                        bArr2[i15] = (byte) c13;
                        i15++;
                    }
                }
                i16++;
                if (i16 < strArrSplit3.length) {
                    bArr2[i15] = FileViewProvider.FCP.FCPTAG_LCS;
                    i15++;
                }
            }
            while (i15 < 128) {
                bArr2[i15] = -113;
                i15++;
            }
            System.arraycopy(bArr2, 0, bArr3, (i13 * 128) + 1024, bArr2.length);
            bArr2 = new byte[128];
            i13++;
            c11 = 5;
        }
        return bArr3;
    }
}
