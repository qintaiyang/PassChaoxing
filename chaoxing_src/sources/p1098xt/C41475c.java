package p1098xt;

import b10.C2852g;
import com.baidu.entity.p132pb.PoiResult;
import com.baidu.platform.comapi.map.NodeType;
import com.chaoxing.videoplayer.subtitles.format.FatalParsingException;
import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;
import com.p457uc.crashsdk.export.LogType;
import com.tencent.connect.common.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41475c implements InterfaceC41482j {
    /* JADX WARN: Can't wrap try/catch for region: R(9:16|17|(1:(7:20|(2:22|23)(3:26|27|28)|29|30|181|152|186)(1:33))(2:34|(1:36)(8:38|(1:43)(1:42)|44|(5:46|(2:48|(2:50|(3:52|(3:54|(2:56|(2:(4:72|(1:74)|(1:76)|77)|78)(2:62|(2:64|(2:66|88)(2:67|68))(1:70)))(2:(2:81|(5:83|(2:86|84)|187|87|68))|88)|69)(2:89|90)|79)(1:91))(1:92))(2:(5:94|(9:96|(1:100)|(1:104)|105|(1:107)(1:108)|109|(2:111|112)|113|114)(2:124|(4:126|(1:128)(1:129)|130|131)(2:135|(2:138|(2:140|(1:142)(1:143))(2:144|(2:146|(1:148)(1:149))))(1:137)))|166|172|173)(1:150)|133)|181|152|186)(1:151)|115|181|152|186))|37|30|181|152|186|14) */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03b3, code lost:
    
        r2.f150816j += "unexpected end of file at line " + r10 + ", maybe last caption is not complete.\n\n";
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0118, code lost:
    
        r10 = r21;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c1 A[PHI: r0 r13
  0x02c1: PHI (r0v37 boolean) = (r0v29 boolean), (r0v41 boolean) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02c1: PHI (r13v14 java.lang.String) = (r13v3 java.lang.String), (r13v16 java.lang.String) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c6 A[PHI: r0 r13
  0x02c6: PHI (r0v36 boolean) = (r0v29 boolean), (r0v41 boolean) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02c6: PHI (r13v12 java.lang.String) = (r13v3 java.lang.String), (r13v16 java.lang.String) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cb A[PHI: r0 r13
  0x02cb: PHI (r0v35 boolean) = (r0v29 boolean), (r0v41 boolean) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02cb: PHI (r13v11 java.lang.String) = (r13v3 java.lang.String), (r13v16 java.lang.String) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d0 A[PHI: r0 r13
  0x02d0: PHI (r0v34 boolean) = (r0v29 boolean), (r0v41 boolean) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02d0: PHI (r13v10 java.lang.String) = (r13v3 java.lang.String), (r13v16 java.lang.String) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d5 A[PHI: r0 r13
  0x02d5: PHI (r0v33 boolean) = (r0v29 boolean), (r0v41 boolean) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02d5: PHI (r13v9 java.lang.String) = (r13v3 java.lang.String), (r13v16 java.lang.String) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02da A[PHI: r0 r13
  0x02da: PHI (r0v32 boolean) = (r0v29 boolean), (r0v41 boolean) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02da: PHI (r13v8 java.lang.String) = (r13v3 java.lang.String), (r13v16 java.lang.String) binds: [B:131:0x02f4, B:112:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p1098xt.InterfaceC41482j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C41483k mo167865a(String fileName, InputStream is2) throws FatalParsingException, IOException {
        int i11;
        String strTrim;
        BufferedReader bufferedReader;
        int i12;
        int i13;
        String[] strArr;
        boolean z11;
        C41473a c41473a;
        boolean z12;
        C41483k c41483k = new C41483k();
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(is2));
        c41483k.f150811e = fileName;
        c41483k.f150807a = fileName;
        try {
            try {
            } catch (NullPointerException unused) {
                i11 = 1;
            }
            if (!bufferedReader2.readLine().trim().equalsIgnoreCase("Scenarist_SCC V1.0")) {
                throw new FatalParsingException("The fist line should define the file type: \"Scenarist_SCC V1.0\"");
            }
            m167875e(c41483k);
            c41483k.f150816j += "Only data from CC channel 1 will be extracted.\n\n";
            String line = bufferedReader2.readLine();
            C41473a c41473a2 = null;
            String str = null;
            String str2 = "";
            i11 = 1;
            boolean z13 = false;
            boolean z14 = true;
            boolean z15 = false;
            boolean z16 = false;
            while (line != null) {
                try {
                    strTrim = line.trim();
                    i11++;
                } catch (NullPointerException unused2) {
                }
                if (strTrim.isEmpty()) {
                    bufferedReader = bufferedReader2;
                } else {
                    String[] strArrSplit = strTrim.split("\t");
                    StringBuilder sb2 = new StringBuilder();
                    bufferedReader = bufferedReader2;
                    sb2.append(strArrSplit[0]);
                    sb2.append("/29.97");
                    C41481i c41481i = new C41481i("h:m:s:f/fps", sb2.toString());
                    int i14 = 0;
                    for (String[] strArrSplit2 = strArrSplit[1].split(" "); i14 < strArrSplit2.length; strArrSplit2 = strArr) {
                        int i15 = i14;
                        int i16 = Integer.parseInt(strArrSplit2[i14], 16);
                        int i17 = i16 & 32639;
                        if ((i16 & 24576) == 0) {
                            i12 = i11;
                            if (i17 == 0) {
                                z12 = z13;
                                c41481i.f150806a = (int) (c41481i.f150806a + 33.366700033366705d);
                            } else {
                                boolean z17 = z13;
                                i13 = i15 + 1;
                                if (i13 >= strArrSplit2.length || !strArrSplit2[i15].equals(strArrSplit2[i13])) {
                                    i13 = i15;
                                }
                                if ((i16 & 2048) == 0) {
                                    if ((i16 & 5744) != 5152) {
                                        if (z17) {
                                            strArr = strArrSplit2;
                                            if ((i16 & LDDeviceOperatorMessage.MSG_RESPONSE_READ_7816) == 4160) {
                                                if (z14 && !str2.isEmpty()) {
                                                    str2 = str2 + "<br />";
                                                }
                                                if (!z14 && !c41473a2.f150795e.isEmpty()) {
                                                    c41473a2.f150795e += "<br />";
                                                }
                                                z11 = (i16 & 1) == 1;
                                                if ((i16 & 16) != 16) {
                                                    switch ((short) ((i16 & 14) >> 1)) {
                                                        case 1:
                                                            z15 = z11;
                                                            str = "green";
                                                            z16 = false;
                                                            z13 = z17;
                                                            break;
                                                        case 2:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = "blue";
                                                            z16 = false;
                                                            break;
                                                        case 3:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = "cyan";
                                                            z16 = false;
                                                            break;
                                                        case 4:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = "red";
                                                            z16 = false;
                                                            break;
                                                        case 5:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = "yellow";
                                                            z16 = false;
                                                            break;
                                                        case 6:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = "magenta";
                                                            z16 = false;
                                                            break;
                                                        case 7:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = C2852g.f2831b;
                                                            z16 = true;
                                                            break;
                                                    }
                                                }
                                                z15 = z11;
                                                z13 = z17;
                                                str = C2852g.f2831b;
                                                z16 = false;
                                            } else {
                                                int i18 = i16 & NodeType.E_OP_POI;
                                                if (i18 == 4384) {
                                                    z11 = (i16 & 1) == 1;
                                                    switch ((short) ((i16 & 14) >> 1)) {
                                                        case 0:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            str = C2852g.f2831b;
                                                            z16 = false;
                                                            break;
                                                        case 1:
                                                            break;
                                                        case 2:
                                                            break;
                                                        case 3:
                                                            break;
                                                        case 4:
                                                            break;
                                                        case 5:
                                                            break;
                                                        case 6:
                                                            break;
                                                        case 7:
                                                            z15 = z11;
                                                            z13 = z17;
                                                            z16 = true;
                                                            break;
                                                        default:
                                                            z15 = z11;
                                                            break;
                                                    }
                                                } else if ((i16 & 6012) != 5920) {
                                                    if (i18 == 4400) {
                                                        int i19 = i16 & 15;
                                                        if (z14) {
                                                            str2 = str2 + m167877g(i19);
                                                        } else {
                                                            c41473a2.f150795e += m167877g(i19);
                                                        }
                                                    } else if ((i16 & 5728) == 4640) {
                                                        int i21 = i16 & 287;
                                                        if (z14) {
                                                            m167878h(str2, i21);
                                                        } else {
                                                            m167878h(c41473a2.f150795e, i21);
                                                        }
                                                    }
                                                }
                                            }
                                            is2.close();
                                            c41483k.f150819m = true;
                                            return c41483k;
                                        }
                                        strArr = strArrSplit2;
                                        z13 = z17;
                                    } else if ((i16 & 256) == 0) {
                                        int i22 = i16 & 15;
                                        if (i22 != 0) {
                                            if (i22 != 9) {
                                                if (i22 == 12) {
                                                    if (c41473a2 != null) {
                                                        c41473a2.f150794d = c41481i;
                                                        C41481i c41481i2 = c41473a2.f150793c;
                                                        if (c41481i2 != null) {
                                                            for (int i23 = c41481i2.f150806a; c41483k.f150815i.containsKey(Integer.valueOf(i23)); i23++) {
                                                            }
                                                            c41483k.f150815i.put(Integer.valueOf(c41473a2.f150793c.f150806a), c41473a2);
                                                            c41473a = new C41473a();
                                                            strArr = strArrSplit2;
                                                            c41473a2 = c41473a;
                                                        }
                                                    }
                                                    strArr = strArrSplit2;
                                                } else if (i22 == 5 || i22 == 6 || i22 == 7) {
                                                    if (c41473a2 != null) {
                                                        c41473a2.f150794d = c41481i;
                                                        String str3 = "" + str;
                                                        if (z15) {
                                                            str3 = str3 + "U";
                                                        }
                                                        if (z16) {
                                                            str3 = str3 + "I";
                                                        }
                                                        c41473a2.f150791a = c41483k.f150813g.get(str3);
                                                        c41483k.f150815i.put(Integer.valueOf(c41473a2.f150793c.f150806a), c41473a2);
                                                    }
                                                    C41473a c41473a3 = new C41473a();
                                                    c41473a3.f150793c = c41481i;
                                                    strArr = strArrSplit2;
                                                    c41473a2 = c41473a3;
                                                    str2 = "";
                                                } else if (i22 == 14) {
                                                    strArr = strArrSplit2;
                                                    str2 = "";
                                                } else if (i22 != 15) {
                                                    strArr = strArrSplit2;
                                                } else {
                                                    c41473a = new C41473a();
                                                    c41473a.f150793c = c41481i;
                                                    c41473a.f150795e += str2;
                                                    strArr = strArrSplit2;
                                                    c41473a2 = c41473a;
                                                }
                                                z13 = true;
                                            } else {
                                                C41473a c41473a4 = new C41473a();
                                                c41473a4.f150793c = c41481i;
                                                strArr = strArrSplit2;
                                                c41473a2 = c41473a4;
                                            }
                                            z13 = true;
                                            z14 = false;
                                        } else {
                                            strArr = strArrSplit2;
                                            str2 = "";
                                            z13 = true;
                                            z14 = true;
                                        }
                                    } else {
                                        strArr = strArrSplit2;
                                        z13 = false;
                                    }
                                    i14 = i13 + 1;
                                    i11 = i12;
                                } else {
                                    strArr = strArrSplit2;
                                    z13 = false;
                                }
                                i14 = i13 + 1;
                                i11 = i12;
                            }
                        } else if (z13) {
                            byte b11 = (byte) ((i16 & LogType.UNEXP_ALL) >>> 8);
                            byte b12 = (byte) (i16 & 127);
                            if (z14) {
                                str2 = (str2 + m167876f(b11)) + m167876f(b12);
                                i12 = i11;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                i12 = i11;
                                sb3.append(c41473a2.f150795e);
                                sb3.append(m167876f(b11));
                                c41473a2.f150795e = sb3.toString();
                                c41473a2.f150795e += m167876f(b12);
                            }
                            strArr = strArrSplit2;
                            i13 = i15;
                            i14 = i13 + 1;
                            i11 = i12;
                        } else {
                            i12 = i11;
                            z12 = z13;
                        }
                        strArr = strArrSplit2;
                        z13 = z12;
                        i13 = i15;
                        i14 = i13 + 1;
                        i11 = i12;
                    }
                }
                int i24 = i11;
                line = bufferedReader.readLine();
                bufferedReader2 = bufferedReader;
                i11 = i24;
            }
            c41473a2.f150794d = new C41481i("h:m:s:f/fps", "99:59:59:29/29.97");
            C41481i c41481i3 = c41473a2.f150793c;
            if (c41481i3 != null) {
                for (int i25 = c41481i3.f150806a; c41483k.f150815i.containsKey(Integer.valueOf(i25)); i25++) {
                }
                c41483k.f150815i.put(Integer.valueOf(c41473a2.f150793c.f150806a), c41473a2);
            }
            c41483k.m167891a();
            is2.close();
            c41483k.f150819m = true;
            return c41483k;
        } catch (Throwable th2) {
            is2.close();
            throw th2;
        }
    }

    /* renamed from: c */
    public final String m167873c(char[] chars) {
        String str = "";
        int i11 = 0;
        while (i11 < chars.length) {
            char c11 = chars[i11];
            if (c11 == '|') {
                str = str + "7f";
            } else if (c11 != 65533) {
                switch (c11) {
                    case ' ':
                        str = str + "20";
                        break;
                    case '!':
                        str = str + "a1";
                        break;
                    case '\"':
                        str = str + "a2";
                        break;
                    case '#':
                        str = str + "23";
                        break;
                    case '$':
                        str = str + "a4";
                        break;
                    case '%':
                        str = str + Constants.VIA_REPORT_TYPE_CHAT_AUDIO;
                        break;
                    case '&':
                        str = str + Constants.VIA_REPORT_TYPE_CHAT_VIDEO;
                        break;
                    case '\'':
                        str = str + "a7";
                        break;
                    case '(':
                        str = str + "a8";
                        break;
                    case ')':
                        str = str + "29";
                        break;
                    default:
                        switch (c11) {
                            case '+':
                                str = str + "ab";
                                break;
                            case ',':
                                str = str + "2c";
                                break;
                            case '-':
                                str = str + "ad";
                                break;
                            case '.':
                                str = str + "ae";
                                break;
                            case '/':
                                str = str + "2f";
                                break;
                            case '0':
                                str = str + "b0";
                                break;
                            case '1':
                                str = str + "31";
                                break;
                            case '2':
                                str = str + "32";
                                break;
                            case '3':
                                str = str + "b3";
                                break;
                            case '4':
                                str = str + "34";
                                break;
                            case '5':
                                str = str + "b5";
                                break;
                            case '6':
                                str = str + "b6";
                                break;
                            case '7':
                                str = str + "37";
                                break;
                            case '8':
                                str = str + "38";
                                break;
                            case '9':
                                str = str + "b9";
                                break;
                            case ':':
                                str = str + "ba";
                                break;
                            case ';':
                                str = str + "3b";
                                break;
                            case '<':
                                str = str + "bc";
                                break;
                            case '=':
                                str = str + "3d";
                                break;
                            case '>':
                                str = str + "3e";
                                break;
                            case '?':
                                str = str + "bf";
                                break;
                            case '@':
                                str = str + "40";
                                break;
                            case 'A':
                                str = str + "c1";
                                break;
                            case 'B':
                                str = str + "c2";
                                break;
                            case 'C':
                                str = str + "43";
                                break;
                            case 'D':
                                str = str + "c4";
                                break;
                            case 'E':
                                str = str + "45";
                                break;
                            case 'F':
                                str = str + "46";
                                break;
                            case 'G':
                                str = str + "c7";
                                break;
                            case 'H':
                                str = str + "c8";
                                break;
                            case 'I':
                                str = str + "49";
                                break;
                            case 'J':
                                str = str + "4a";
                                break;
                            case 'K':
                                str = str + "cb";
                                break;
                            case 'L':
                                str = str + "4c";
                                break;
                            case 'M':
                                str = str + "cd";
                                break;
                            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                                str = str + "ce";
                                break;
                            case 'O':
                                str = str + "4f";
                                break;
                            case 'P':
                                str = str + "d0";
                                break;
                            case 'Q':
                                str = str + "51";
                                break;
                            case 'R':
                                str = str + "52";
                                break;
                            case 'S':
                                str = str + "d3";
                                break;
                            case 'T':
                                str = str + "54";
                                break;
                            case 'U':
                                str = str + "d5";
                                break;
                            case 'V':
                                str = str + "d6";
                                break;
                            case 'W':
                                str = str + "57";
                                break;
                            case 'X':
                                str = str + "58";
                                break;
                            case 'Y':
                                str = str + "d9";
                                break;
                            case 'Z':
                                str = str + "da";
                                break;
                            case '[':
                                str = str + "5b";
                                break;
                            default:
                                switch (c11) {
                                    case 'a':
                                        str = str + "61";
                                        break;
                                    case 'b':
                                        str = str + "62";
                                        break;
                                    case 'c':
                                        str = str + "e3";
                                        break;
                                    case 'd':
                                        str = str + "64";
                                        break;
                                    case 'e':
                                        str = str + "e5";
                                        break;
                                    case 'f':
                                        str = str + "e6";
                                        break;
                                    case 'g':
                                        str = str + "67";
                                        break;
                                    case 'h':
                                        str = str + "68";
                                        break;
                                    case 'i':
                                        str = str + "e9";
                                        break;
                                    case 'j':
                                        str = str + "ea";
                                        break;
                                    case 'k':
                                        str = str + "6b";
                                        break;
                                    case 'l':
                                        str = str + "ec";
                                        break;
                                    case 'm':
                                        str = str + "6d";
                                        break;
                                    case 'n':
                                        str = str + "6e";
                                        break;
                                    case 'o':
                                        str = str + "ef";
                                        break;
                                    case 'p':
                                        str = str + "70";
                                        break;
                                    case 'q':
                                        str = str + "f1";
                                        break;
                                    case 'r':
                                        str = str + "f2";
                                        break;
                                    case 's':
                                        str = str + "73";
                                        break;
                                    case 't':
                                        str = str + "f4";
                                        break;
                                    case 'u':
                                        str = str + "75";
                                        break;
                                    case 'v':
                                        str = str + "76";
                                        break;
                                    case 'w':
                                        str = str + "f7";
                                        break;
                                    case 'x':
                                        str = str + "f8";
                                        break;
                                    case 'y':
                                        str = str + "79";
                                        break;
                                    case 'z':
                                        str = str + "7a";
                                        break;
                                    default:
                                        str = str + "7f";
                                        break;
                                }
                        }
                }
            } else {
                str = str + "2a";
            }
            if (i11 % 2 == 1) {
                str = str + " ";
            }
            i11++;
        }
        if (i11 % 2 != 1) {
            return str;
        }
        return str + "80 ";
    }

    /* renamed from: d */
    public final String m167874d(C41473a newC) {
        String[] strArrSplit = newC.f150795e.split("<br />");
        if (strArrSplit[0].length() > 32) {
            strArrSplit[0] = strArrSplit[0].substring(0, 32);
        }
        strArrSplit[0].length();
        String str = ("1340 1340 ") + m167873c(strArrSplit[0].toCharArray());
        if (strArrSplit.length > 1) {
            if (strArrSplit[1].length() > 32) {
                strArrSplit[1] = strArrSplit[1].substring(0, 32);
            }
            strArrSplit[1].length();
            str = (str + "13e0 13e0 ") + m167873c(strArrSplit[1].toCharArray());
            if (strArrSplit.length > 2) {
                if (strArrSplit[2].length() > 32) {
                    strArrSplit[2] = strArrSplit[2].substring(0, 32);
                }
                strArrSplit[2].length();
                str = (str + "9440 9440 ") + m167873c(strArrSplit[2].toCharArray());
                if (strArrSplit.length > 3) {
                    if (strArrSplit[3].length() > 32) {
                        strArrSplit[3] = strArrSplit[3].substring(0, 32);
                    }
                    strArrSplit[3].length();
                    return (str + "94e0 94e0 ") + m167873c(strArrSplit[3].toCharArray());
                }
            }
        }
        return str;
    }

    /* renamed from: e */
    public final void m167875e(C41483k tto) {
        C41480h c41480h = new C41480h(C2852g.f2831b);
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
    }

    /* renamed from: f */
    public final String m167876f(byte c11) {
        if (c11 == 0) {
            return "";
        }
        if (c11 == 42) {
            return "�";
        }
        if (c11 == 92) {
            return "é";
        }
        switch (c11) {
            case 94:
                return "í";
            case 95:
                return "ó";
            case 96:
                return "ú";
            default:
                switch (c11) {
                    case 123:
                        return "ç";
                    case InterfaceC32369r.f125218l0 /* 124 */:
                        return "�";
                    case 125:
                        return "Ñ";
                    case 126:
                        return "ñ";
                    case Byte.MAX_VALUE:
                        return "|";
                    default:
                        return "" + ((char) c11);
                }
        }
    }

    /* renamed from: g */
    public final String m167877g(int word) {
        switch (word) {
        }
        return "�";
    }

    @Override // p1098xt.InterfaceC41482j
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String[] mo167866b(C41483k tto) {
        String str;
        if (!tto.f150819m) {
            return null;
        }
        ArrayList arrayList = new ArrayList((tto.f150815i.size() * 2) + 20);
        arrayList.add(0, "Scenarist_SCC V1.0\n");
        C41473a c41473a = new C41473a();
        c41473a.f150795e = "";
        c41473a.f150794d = new C41481i("h:mm:ss.cs", "0:00:00.00");
        int i11 = 1;
        for (C41473a c41473a2 : tto.f150815i.values()) {
            int i12 = c41473a.f150794d.f150806a;
            C41481i c41481i = c41473a2.f150793c;
            int i13 = c41481i.f150806a;
            if (i12 > i13) {
                c41473a2.f150795e += "<br />" + c41473a.f150795e;
                c41473a2.f150793c.f150806a = (int) (r1.f150806a - 33.366700033366705d);
                String str2 = "" + c41473a2.f150793c.m167890a("hh:mm:ss:ff/29.97") + "\t942c 942c ";
                c41473a2.f150793c.f150806a = (int) (r6.f150806a + 33.366700033366705d);
                str = str2 + "94ae 94ae 9420 9420 ";
            } else if (i12 < i13) {
                String str3 = "" + c41473a.f150794d.m167890a("hh:mm:ss:ff/29.97") + "\t942c 942c\n\n";
                c41473a2.f150793c.f150806a = (int) (r6.f150806a - 33.366700033366705d);
                str = str3 + c41473a2.f150793c.m167890a("hh:mm:ss:ff/29.97") + "\t94ae 94ae 9420 9420 ";
                c41473a2.f150793c.f150806a = (int) (r6.f150806a + 33.366700033366705d);
            } else {
                c41481i.f150806a = (int) (i13 - 33.366700033366705d);
                str = "" + c41473a2.f150793c.m167890a("hh:mm:ss:ff/29.97") + "\t942c 942c 94ae 94ae 9420 9420 ";
                c41473a2.f150793c.f150806a = (int) (r6.f150806a + 33.366700033366705d);
            }
            arrayList.add(i11, (str + m167874d(c41473a2)) + "8080 8080 942f 942f\n");
            c41473a = c41473a2;
            i11++;
        }
        arrayList.add(i11, "");
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i14 = 0; i14 < size; i14++) {
            strArr[i14] = (String) arrayList.get(i14);
        }
        return strArr;
    }

    /* renamed from: h */
    public final void m167878h(String textBuffer, int word) {
    }
}
