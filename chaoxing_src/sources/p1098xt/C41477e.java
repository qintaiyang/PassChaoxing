package p1098xt;

import b10.C2852g;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.videoplayer.subtitles.format.FatalParsingException;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41477e implements InterfaceC41482j {
    @Override // p1098xt.InterfaceC41482j
    /* renamed from: a */
    public C41483k mo167865a(String fileName, InputStream is2) throws FatalParsingException, NumberFormatException, IOException {
        String str;
        int i11;
        int i12;
        boolean z11;
        InputStream inputStream = is2;
        String str2 = "";
        String str3 = Constants.COLON_SEPARATOR;
        C41483k c41483k = new C41483k();
        c41483k.f150811e = fileName;
        byte[] bArr = new byte[1024];
        byte[] bArr2 = new byte[128];
        try {
            m167882c(c41483k);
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
            c41483k.f150807a = (str4.trim() + " " + str5.trim()).trim();
            if (i14 > 4 || i14 < 0) {
                c41483k.f150816j += "Invalid Character Code table number, corrupt data? will try to parse anyways assuming it is latin.\n\n";
            } else if (i14 != 0) {
                c41483k.f150816j += "Only latin alphabet supported for import from STL, other languages may produce unexpected results.\n\n";
            }
            C41473a c41473a = null;
            int i17 = 0;
            boolean z12 = false;
            int i18 = 0;
            while (true) {
                if (i17 >= i15) {
                    break;
                }
                if (inputStream.read(bArr2) < 128) {
                    c41483k.f150816j += "Unexpected end of file, " + i17 + " blocks read, expecting " + i15 + " blocks in total.\n\n";
                    break;
                }
                if (!z12) {
                    c41473a = new C41473a();
                }
                if (bArr2[1] + (bArr2[2] * 256) != i18) {
                    c41483k.f150816j += "Unexpected subtitle number at TTI block " + i17 + ". Parsing proceeds...\n\n";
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
                        m167883d(c41473a, bArr5, b11, c41483k);
                    } else {
                        c41473a.f150793c = new C41481i("h:m:s:f/fps", str6 + "/" + i13);
                        c41473a.f150794d = new C41481i("h:m:s:f/fps", string + "/" + i13);
                        m167883d(c41473a, bArr5, b11, c41483k);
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
                c41483k.f150816j += "Number of parsed subtitles (" + i18 + ") different from expected number of subtitles (" + i16 + ").\n\n";
            }
            is2.close();
            c41483k.m167891a();
            c41483k.f150819m = true;
            return c41483k;
        } catch (Exception e11) {
            e11.printStackTrace();
            throw new FatalParsingException("Format error in the file, migth be due to corrupt data.\n" + e11.getMessage());
        }
    }

    /* renamed from: c */
    public final void m167882c(C41483k tto) {
        C41480h c41480h = new C41480h(C2852g.f2831b);
        c41480h.f150800d = C41480h.m167889b("name", C2852g.f2831b);
        tto.f150813g.put(c41480h.f150797a, c41480h);
        C41480h c41480h2 = new C41480h("whiteU", c41480h);
        c41480h2.f150805i = true;
        tto.f150813g.put(c41480h2.f150797a, c41480h2);
        C41480h c41480h3 = new C41480h("whiteUI", c41480h2);
        c41480h3.f150803g = true;
        tto.f150813g.put(c41480h3.f150797a, c41480h3);
        C41480h c41480h4 = new C41480h("whiteI", c41480h3);
        c41480h4.f150805i = false;
        tto.f150813g.put(c41480h4.f150797a, c41480h4);
        C41480h c41480h5 = new C41480h("green");
        c41480h5.f150800d = C41480h.m167889b("name", "green");
        tto.f150813g.put(c41480h5.f150797a, c41480h5);
        C41480h c41480h6 = new C41480h("greenU", c41480h5);
        c41480h6.f150805i = true;
        tto.f150813g.put(c41480h6.f150797a, c41480h6);
        C41480h c41480h7 = new C41480h("greenUI", c41480h6);
        c41480h7.f150803g = true;
        tto.f150813g.put(c41480h7.f150797a, c41480h7);
        C41480h c41480h8 = new C41480h("greenI", c41480h7);
        c41480h8.f150805i = false;
        tto.f150813g.put(c41480h8.f150797a, c41480h8);
        C41480h c41480h9 = new C41480h("blue");
        c41480h9.f150800d = C41480h.m167889b("name", "blue");
        tto.f150813g.put(c41480h9.f150797a, c41480h9);
        C41480h c41480h10 = new C41480h("blueU", c41480h9);
        c41480h10.f150805i = true;
        tto.f150813g.put(c41480h10.f150797a, c41480h10);
        C41480h c41480h11 = new C41480h("blueUI", c41480h10);
        c41480h11.f150803g = true;
        tto.f150813g.put(c41480h11.f150797a, c41480h11);
        C41480h c41480h12 = new C41480h("blueI", c41480h11);
        c41480h12.f150805i = false;
        tto.f150813g.put(c41480h12.f150797a, c41480h12);
        C41480h c41480h13 = new C41480h("cyan");
        c41480h13.f150800d = C41480h.m167889b("name", "cyan");
        tto.f150813g.put(c41480h13.f150797a, c41480h13);
        C41480h c41480h14 = new C41480h("cyanU", c41480h13);
        c41480h14.f150805i = true;
        tto.f150813g.put(c41480h14.f150797a, c41480h14);
        C41480h c41480h15 = new C41480h("cyanUI", c41480h14);
        c41480h15.f150803g = true;
        tto.f150813g.put(c41480h15.f150797a, c41480h15);
        C41480h c41480h16 = new C41480h("cyanI", c41480h15);
        c41480h16.f150805i = false;
        tto.f150813g.put(c41480h16.f150797a, c41480h16);
        C41480h c41480h17 = new C41480h("red");
        c41480h17.f150800d = C41480h.m167889b("name", "red");
        tto.f150813g.put(c41480h17.f150797a, c41480h17);
        C41480h c41480h18 = new C41480h("redU", c41480h17);
        c41480h18.f150805i = true;
        tto.f150813g.put(c41480h18.f150797a, c41480h18);
        C41480h c41480h19 = new C41480h("redUI", c41480h18);
        c41480h19.f150803g = true;
        tto.f150813g.put(c41480h19.f150797a, c41480h19);
        C41480h c41480h20 = new C41480h("redI", c41480h19);
        c41480h20.f150805i = false;
        tto.f150813g.put(c41480h20.f150797a, c41480h20);
        C41480h c41480h21 = new C41480h("yellow");
        c41480h21.f150800d = C41480h.m167889b("name", "yellow");
        tto.f150813g.put(c41480h21.f150797a, c41480h21);
        C41480h c41480h22 = new C41480h("yellowU", c41480h21);
        c41480h22.f150805i = true;
        tto.f150813g.put(c41480h22.f150797a, c41480h22);
        C41480h c41480h23 = new C41480h("yellowUI", c41480h22);
        c41480h23.f150803g = true;
        tto.f150813g.put(c41480h23.f150797a, c41480h23);
        C41480h c41480h24 = new C41480h("yellowI", c41480h23);
        c41480h24.f150805i = false;
        tto.f150813g.put(c41480h24.f150797a, c41480h24);
        C41480h c41480h25 = new C41480h("magenta");
        c41480h25.f150800d = C41480h.m167889b("name", "magenta");
        tto.f150813g.put(c41480h25.f150797a, c41480h25);
        C41480h c41480h26 = new C41480h("magentaU", c41480h25);
        c41480h26.f150805i = true;
        tto.f150813g.put(c41480h26.f150797a, c41480h26);
        C41480h c41480h27 = new C41480h("magentaUI", c41480h26);
        c41480h27.f150803g = true;
        tto.f150813g.put(c41480h27.f150797a, c41480h27);
        C41480h c41480h28 = new C41480h("magentaI", c41480h27);
        c41480h28.f150805i = false;
        tto.f150813g.put(c41480h28.f150797a, c41480h28);
        C41480h c41480h29 = new C41480h(C2852g.f2830a);
        c41480h29.f150800d = C41480h.m167889b("name", C2852g.f2830a);
        tto.f150813g.put(c41480h29.f150797a, c41480h29);
        C41480h c41480h30 = new C41480h("blackU", c41480h29);
        c41480h30.f150805i = true;
        tto.f150813g.put(c41480h30.f150797a, c41480h30);
        C41480h c41480h31 = new C41480h("blackUI", c41480h30);
        c41480h31.f150803g = true;
        tto.f150813g.put(c41480h31.f150797a, c41480h31);
        C41480h c41480h32 = new C41480h("blackI", c41480h31);
        c41480h32.f150805i = false;
        tto.f150813g.put(c41480h32.f150797a, c41480h32);
    }

    /* renamed from: d */
    public final void m167883d(C41473a currentCaption, byte[] textField, int justification, C41483k tto) {
        String str;
        C41480h c41480h;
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
                        currentCaption.f150795e += str3 + "<br />";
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
                        currentCaption.f150795e += str3;
                        if (z11) {
                            str2 = str2 + "U";
                        }
                        if (z12) {
                            str2 = str2 + "I";
                        }
                        C41480h c41480h2 = tto.f150813g.get(str2);
                        if (justification == 1) {
                            str = str2 + "L";
                            if (tto.f150813g.get(str) == null) {
                                c41480h = new C41480h(str, c41480h2);
                                c41480h.f150802f = "bottom-left";
                                tto.f150813g.put(str, c41480h);
                                str2 = str;
                                c41480h2 = c41480h;
                            } else {
                                c41480h2 = tto.f150813g.get(str);
                                str2 = str;
                            }
                        } else if (justification == 3) {
                            str = str2 + "R";
                            if (tto.f150813g.get(str) == null) {
                                c41480h = new C41480h(str, c41480h2);
                                c41480h.f150802f = "bottom-rigth";
                                tto.f150813g.put(str, c41480h);
                                str2 = str;
                                c41480h2 = c41480h;
                            } else {
                                c41480h2 = tto.f150813g.get(str);
                                str2 = str;
                            }
                        }
                        currentCaption.f150791a = c41480h2;
                        int i12 = currentCaption.f150793c.f150806a;
                        while (tto.f150815i.containsKey(Integer.valueOf(i12))) {
                            i12++;
                        }
                        tto.f150815i.put(Integer.valueOf(i12), currentCaption);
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

    @Override // p1098xt.InterfaceC41482j
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public byte[] mo167866b(C41483k tto) {
        char c11;
        char c12;
        if (!tto.f150819m) {
            return null;
        }
        byte[] bArr = new byte[1024];
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[(tto.f150815i.size() * 128) + 1024];
        byte[] bytes = "850STL25.0110000".getBytes();
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        String str = tto.f150807a;
        if (str == null) {
            str = tto.f150811e;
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
        String str4 = "" + tto.f150815i.size();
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
        TreeMap<Integer, C41473a> treeMap = tto.f150815i;
        sb2.append(treeMap.get(treeMap.firstKey()).f150793c.m167890a("hhmmssff/25"));
        byte[] bytes3 = (sb2.toString() + "11OOO").getBytes();
        System.arraycopy(bytes3, 0, bArr, 224, bytes3.length);
        for (int i12 = 277; i12 < 1024; i12++) {
            bArr[i12] = ISO7816.INS_VERIFY_20;
        }
        System.arraycopy(bArr, 0, bArr3, 0, 1024);
        int i13 = 0;
        for (C41473a c41473a : tto.f150815i.values()) {
            bArr2[0] = 0;
            bArr2[1] = (byte) (i13 % 256);
            bArr2[2] = (byte) (i13 / 256);
            bArr2[3] = -1;
            bArr2[4] = 0;
            String[] strArrSplit = c41473a.f150793c.m167890a("h:m:s:f/25").split(Constants.COLON_SEPARATOR);
            bArr2[c11] = Byte.parseByte(strArrSplit[0]);
            bArr2[6] = Byte.parseByte(strArrSplit[1]);
            bArr2[7] = Byte.parseByte(strArrSplit[2]);
            bArr2[8] = Byte.parseByte(strArrSplit[3]);
            String[] strArrSplit2 = c41473a.f150794d.m167890a("h:m:s:f/25").split(Constants.COLON_SEPARATOR);
            bArr2[9] = Byte.parseByte(strArrSplit2[0]);
            bArr2[10] = Byte.parseByte(strArrSplit2[1]);
            bArr2[11] = Byte.parseByte(strArrSplit2[2]);
            bArr2[12] = Byte.parseByte(strArrSplit2[3]);
            bArr2[13] = 18;
            C41480h c41480h = c41473a.f150791a;
            if (c41480h != null) {
                c12 = 18;
                if (c41480h.f150802f.contains(StudyStatistics.LEFT)) {
                    bArr2[14] = 1;
                } else if (c41473a.f150791a.f150802f.contains(StudyStatistics.RIGHT)) {
                    bArr2[14] = 3;
                }
            } else {
                c12 = 18;
                bArr2[14] = 2;
            }
            bArr2[15] = 0;
            String[] strArrSplit3 = c41473a.f150795e.split("<br />");
            for (int i14 = 0; i14 < strArrSplit3.length; i14++) {
                strArrSplit3[i14] = strArrSplit3[i14].replaceAll("\\<.*?\\>", "");
            }
            C41480h c41480h2 = c41473a.f150791a;
            int i15 = 16;
            if (c41480h2 != null) {
                if (c41480h2.f150803g) {
                    bArr2[16] = Byte.MIN_VALUE;
                } else {
                    bArr2[16] = FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE;
                }
                if (c41480h2.f150805i) {
                    bArr2[17] = -126;
                } else {
                    bArr2[17] = FileViewProvider.FCP.FCPTAG_FILE_ID;
                }
                String strSubstring = c41480h2.f150800d.substring(0, 6);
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
