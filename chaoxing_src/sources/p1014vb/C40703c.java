package p1014vb;

import b10.C2852g;
import com.baidu.entity.p132pb.PoiResult;
import com.baidu.platform.comapi.map.NodeType;
import com.chaoxing.fanya.subtitle.FatalParsingException;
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
/* renamed from: vb.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40703c implements InterfaceC40711k {
    /* JADX WARN: Can't wrap try/catch for region: R(9:16|17|(1:(7:20|(2:22|23)(3:26|27|28)|29|30|181|152|186)(1:33))(2:34|(1:36)(8:38|(1:43)(1:42)|44|(5:46|(2:48|(2:50|(3:52|(3:54|(2:56|(2:(4:72|(1:74)|(1:76)|77)|78)(2:62|(2:64|(2:66|88)(2:67|68))(1:70)))(2:(2:81|(5:83|(2:86|84)|187|87|68))|88)|69)(2:89|90)|79)(1:91))(1:92))(2:(5:94|(9:96|(1:100)|(1:104)|105|(1:107)(1:108)|109|(2:111|112)|113|114)(2:124|(4:126|(1:128)(1:129)|130|131)(2:135|(2:138|(2:140|(1:142)(1:143))(2:144|(2:146|(1:148)(1:149))))(1:137)))|166|172|173)(1:150)|133)|181|152|186)(1:151)|115|181|152|186))|37|30|181|152|186|14) */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03b3, code lost:
    
        r2.f148337j += "unexpected end of file at line " + r10 + ", maybe last caption is not complete.\n\n";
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
    @Override // p1014vb.InterfaceC40711k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40712l mo165542a(String fileName, InputStream is2) throws IOException, FatalParsingException {
        int i11;
        String strTrim;
        BufferedReader bufferedReader;
        int i12;
        int i13;
        String[] strArr;
        boolean z11;
        C40701a c40701a;
        boolean z12;
        C40712l c40712l = new C40712l();
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(is2));
        c40712l.f148332e = fileName;
        c40712l.f148328a = fileName;
        try {
            try {
            } catch (NullPointerException unused) {
                i11 = 1;
            }
            if (!bufferedReader2.readLine().trim().equalsIgnoreCase("Scenarist_SCC V1.0")) {
                throw new FatalParsingException("The fist line should define the file type: \"Scenarist_SCC V1.0\"");
            }
            m165552e(c40712l);
            c40712l.f148337j += "Only data from CC channel 1 will be extracted.\n\n";
            String line = bufferedReader2.readLine();
            C40701a c40701a2 = null;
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
                    C40710j c40710j = new C40710j("h:m:s:f/fps", sb2.toString());
                    int i14 = 0;
                    for (String[] strArrSplit2 = strArrSplit[1].split(" "); i14 < strArrSplit2.length; strArrSplit2 = strArr) {
                        int i15 = i14;
                        int i16 = Integer.parseInt(strArrSplit2[i14], 16);
                        int i17 = i16 & 32639;
                        if ((i16 & 24576) == 0) {
                            i12 = i11;
                            if (i17 == 0) {
                                z12 = z13;
                                c40710j.f148327a = (int) (c40710j.f148327a + 33.366700033366705d);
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
                                                if (!z14 && !c40701a2.f148311e.isEmpty()) {
                                                    c40701a2.f148311e += "<br />";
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
                                                            str2 = str2 + m165554g(i19);
                                                        } else {
                                                            c40701a2.f148311e += m165554g(i19);
                                                        }
                                                    } else if ((i16 & 5728) == 4640) {
                                                        int i21 = i16 & 287;
                                                        if (z14) {
                                                            m165555h(str2, i21);
                                                        } else {
                                                            m165555h(c40701a2.f148311e, i21);
                                                        }
                                                    }
                                                }
                                            }
                                            is2.close();
                                            c40712l.f148340m = true;
                                            return c40712l;
                                        }
                                        strArr = strArrSplit2;
                                        z13 = z17;
                                    } else if ((i16 & 256) == 0) {
                                        int i22 = i16 & 15;
                                        if (i22 != 0) {
                                            if (i22 != 9) {
                                                if (i22 == 12) {
                                                    if (c40701a2 != null) {
                                                        c40701a2.f148310d = c40710j;
                                                        C40710j c40710j2 = c40701a2.f148309c;
                                                        if (c40710j2 != null) {
                                                            for (int i23 = c40710j2.f148327a; c40712l.f148336i.containsKey(Integer.valueOf(i23)); i23++) {
                                                            }
                                                            c40712l.f148336i.put(Integer.valueOf(c40701a2.f148309c.f148327a), c40701a2);
                                                            c40701a = new C40701a();
                                                            strArr = strArrSplit2;
                                                            c40701a2 = c40701a;
                                                        }
                                                    }
                                                    strArr = strArrSplit2;
                                                } else if (i22 == 5 || i22 == 6 || i22 == 7) {
                                                    if (c40701a2 != null) {
                                                        c40701a2.f148310d = c40710j;
                                                        String str3 = "" + str;
                                                        if (z15) {
                                                            str3 = str3 + "U";
                                                        }
                                                        if (z16) {
                                                            str3 = str3 + "I";
                                                        }
                                                        c40701a2.f148307a = c40712l.f148334g.get(str3);
                                                        c40712l.f148336i.put(Integer.valueOf(c40701a2.f148309c.f148327a), c40701a2);
                                                    }
                                                    C40701a c40701a3 = new C40701a();
                                                    c40701a3.f148309c = c40710j;
                                                    strArr = strArrSplit2;
                                                    c40701a2 = c40701a3;
                                                    str2 = "";
                                                } else if (i22 == 14) {
                                                    strArr = strArrSplit2;
                                                    str2 = "";
                                                } else if (i22 != 15) {
                                                    strArr = strArrSplit2;
                                                } else {
                                                    c40701a = new C40701a();
                                                    c40701a.f148309c = c40710j;
                                                    c40701a.f148311e += str2;
                                                    strArr = strArrSplit2;
                                                    c40701a2 = c40701a;
                                                }
                                                z13 = true;
                                            } else {
                                                C40701a c40701a4 = new C40701a();
                                                c40701a4.f148309c = c40710j;
                                                strArr = strArrSplit2;
                                                c40701a2 = c40701a4;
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
                                str2 = (str2 + m165553f(b11)) + m165553f(b12);
                                i12 = i11;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                i12 = i11;
                                sb3.append(c40701a2.f148311e);
                                sb3.append(m165553f(b11));
                                c40701a2.f148311e = sb3.toString();
                                c40701a2.f148311e += m165553f(b12);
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
            c40701a2.f148310d = new C40710j("h:m:s:f/fps", "99:59:59:29/29.97");
            C40710j c40710j3 = c40701a2.f148309c;
            if (c40710j3 != null) {
                for (int i25 = c40710j3.f148327a; c40712l.f148336i.containsKey(Integer.valueOf(i25)); i25++) {
                }
                c40712l.f148336i.put(Integer.valueOf(c40701a2.f148309c.f148327a), c40701a2);
            }
            c40712l.m165569a();
            is2.close();
            c40712l.f148340m = true;
            return c40712l;
        } catch (Throwable th2) {
            is2.close();
            throw th2;
        }
    }

    /* renamed from: c */
    public final String m165550c(char[] chars) {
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
    public final String m165551d(C40701a newC) {
        String[] strArrSplit = newC.f148311e.split("<br />");
        if (strArrSplit[0].length() > 32) {
            strArrSplit[0] = strArrSplit[0].substring(0, 32);
        }
        strArrSplit[0].length();
        String str = ("1340 1340 ") + m165550c(strArrSplit[0].toCharArray());
        if (strArrSplit.length > 1) {
            if (strArrSplit[1].length() > 32) {
                strArrSplit[1] = strArrSplit[1].substring(0, 32);
            }
            strArrSplit[1].length();
            str = (str + "13e0 13e0 ") + m165550c(strArrSplit[1].toCharArray());
            if (strArrSplit.length > 2) {
                if (strArrSplit[2].length() > 32) {
                    strArrSplit[2] = strArrSplit[2].substring(0, 32);
                }
                strArrSplit[2].length();
                str = (str + "9440 9440 ") + m165550c(strArrSplit[2].toCharArray());
                if (strArrSplit.length > 3) {
                    if (strArrSplit[3].length() > 32) {
                        strArrSplit[3] = strArrSplit[3].substring(0, 32);
                    }
                    strArrSplit[3].length();
                    return (str + "94e0 94e0 ") + m165550c(strArrSplit[3].toCharArray());
                }
            }
        }
        return str;
    }

    /* renamed from: e */
    public final void m165552e(C40712l tto) {
        C40708h c40708h = new C40708h(C2852g.f2831b);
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
    }

    /* renamed from: f */
    public final String m165553f(byte c11) {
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
    public final String m165554g(int word) {
        switch (word) {
        }
        return "�";
    }

    @Override // p1014vb.InterfaceC40711k
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String[] mo165543b(C40712l tto) {
        String str;
        if (!tto.f148340m) {
            return null;
        }
        ArrayList arrayList = new ArrayList((tto.f148336i.size() * 2) + 20);
        arrayList.add(0, "Scenarist_SCC V1.0\n");
        C40701a c40701a = new C40701a();
        c40701a.f148311e = "";
        c40701a.f148310d = new C40710j("h:mm:ss.cs", "0:00:00.00");
        int i11 = 1;
        for (C40701a c40701a2 : tto.f148336i.values()) {
            int i12 = c40701a.f148310d.f148327a;
            C40710j c40710j = c40701a2.f148309c;
            int i13 = c40710j.f148327a;
            if (i12 > i13) {
                c40701a2.f148311e += "<br />" + c40701a.f148311e;
                c40701a2.f148309c.f148327a = (int) (r1.f148327a - 33.366700033366705d);
                String str2 = "" + c40701a2.f148309c.m165568a("hh:mm:ss:ff/29.97") + "\t942c 942c ";
                c40701a2.f148309c.f148327a = (int) (r6.f148327a + 33.366700033366705d);
                str = str2 + "94ae 94ae 9420 9420 ";
            } else if (i12 < i13) {
                String str3 = "" + c40701a.f148310d.m165568a("hh:mm:ss:ff/29.97") + "\t942c 942c\n\n";
                c40701a2.f148309c.f148327a = (int) (r6.f148327a - 33.366700033366705d);
                str = str3 + c40701a2.f148309c.m165568a("hh:mm:ss:ff/29.97") + "\t94ae 94ae 9420 9420 ";
                c40701a2.f148309c.f148327a = (int) (r6.f148327a + 33.366700033366705d);
            } else {
                c40710j.f148327a = (int) (i13 - 33.366700033366705d);
                str = "" + c40701a2.f148309c.m165568a("hh:mm:ss:ff/29.97") + "\t942c 942c 94ae 94ae 9420 9420 ";
                c40701a2.f148309c.f148327a = (int) (r6.f148327a + 33.366700033366705d);
            }
            arrayList.add(i11, (str + m165551d(c40701a2)) + "8080 8080 942f 942f\n");
            c40701a = c40701a2;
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
    public final void m165555h(String textBuffer, int word) {
    }
}
