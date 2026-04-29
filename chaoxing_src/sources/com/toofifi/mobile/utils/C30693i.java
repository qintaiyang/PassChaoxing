package com.toofifi.mobile.utils;

import com.alibaba.android.arouter.utils.C3734b;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import u20.C40427g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30693i {

    /* renamed from: a */
    public static String f117358a;

    /* renamed from: b */
    public static final String[] f117359b;

    /* renamed from: c */
    public static final List<String> f117360c;

    /* renamed from: d */
    public static final String[] f117361d;

    static {
        String[] strArrSplit = "0,1,2,3,4,5,6,7,8,9,A,B,C,D,E,F,G,H,I,J,K,L,M,N,O,P,Q,R,S,T,U,V,W,X,Y,Z".split(",");
        f117359b = strArrSplit;
        f117360c = Arrays.asList(strArrSplit);
        f117361d = new String[]{"0", "5831697402", "6978310245", "4185637092", "9632587410", "3579160842", "2306951478", "8520369741", "1763852094", "7025916483"};
    }

    /* renamed from: a */
    public static int m124492a(String str) throws NumberFormatException {
        int i11;
        if (str.matches("[0-9]+")) {
            i11 = Integer.parseInt(str);
        } else {
            String upperCase = str.toUpperCase();
            int length = upperCase.length();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i12 = 0; i12 < length; i12++) {
                int iIndexOf = f117360c.indexOf(String.valueOf(upperCase.charAt(i12)));
                if (iIndexOf >= 0) {
                    int i13 = iIndexOf % 10;
                    if (iIndexOf > 9 && i13 == 0) {
                        i13 = 1;
                    }
                    stringBuffer.append(i13);
                }
            }
            i11 = Integer.parseInt(stringBuffer.toString());
        }
        System.out.println("parsePincodeToInt() pincodeStr = " + str + ", final pincode = " + i11);
        return i11;
    }

    /* renamed from: b */
    public static long m124493b(String str) {
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < 36; i11++) {
            map.put(Character.valueOf("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(i11)), Integer.valueOf(i11));
        }
        int length = str.length();
        BigInteger bigInteger = new BigInteger("0");
        for (int i12 = 0; i12 < length; i12++) {
            String upperCase = String.valueOf(str.charAt(i12)).toUpperCase();
            bigInteger = bigInteger.add(new BigInteger("36").pow((length - i12) - 1).multiply(new BigInteger(map.get(Character.valueOf(upperCase.charAt(0))) + "")));
        }
        return bigInteger.longValue();
    }

    /* renamed from: c */
    public static String m124494c(long j11) {
        StringBuffer stringBuffer = new StringBuffer();
        if (j11 == 0) {
            stringBuffer.append("0");
        }
        while (j11 > 0) {
            stringBuffer.append(f117359b[(int) (j11 % 36)]);
            j11 /= 36;
        }
        return stringBuffer.reverse().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0248 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0249 A[RETURN] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m124495d(String str) throws NumberFormatException {
        char c11;
        ?? r17;
        long jM124493b;
        String str2;
        int i11;
        String string;
        StringBuilder sb2;
        long j11;
        String strM124475c;
        String[] strArrSplit;
        StringBuilder sb3;
        String str3;
        int i12;
        if (C40427g.m164314k(str)) {
            return str;
        }
        int length = str.length();
        if (length != 6 && length != 8) {
            return "";
        }
        boolean zMatches = str.matches("[0-9]+");
        if (zMatches) {
            if (str.length() != 6 || (i12 = Integer.parseInt(String.valueOf(str.charAt(0)))) <= 0 || i12 > 9) {
                string = "";
            } else {
                StringBuffer stringBuffer = new StringBuffer("");
                String str4 = f117361d[i12];
                for (int i13 = 1; i13 < str.length(); i13++) {
                    stringBuffer.append(str4.charAt(Integer.parseInt(String.valueOf(str.charAt(i13)))));
                }
                int i14 = Integer.parseInt(stringBuffer.toString());
                string = ((i14 / 255) - 1) + C3734b.f7400h + (i14 % 255);
            }
            c11 = 1;
            r17 = 0;
        } else {
            long[] jArr = new long[4];
            int length2 = str.length();
            int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".indexOf(str.charAt(0));
            String strSubstring = "VWX9YZAPQR7STU8B0CD1EF2GL5MN6OH3IJ4K".substring(0, iIndexOf);
            String str5 = "VWX9YZAPQR7STU8B0CD1EF2GL5MN6OH3IJ4K".substring(iIndexOf, 36) + strSubstring;
            f117358a = str5;
            str5.indexOf(str.charAt(0));
            int iIndexOf2 = f117358a.indexOf(str.charAt(1));
            int iIndexOf3 = f117358a.indexOf(str.charAt(2));
            c11 = 1;
            r17 = 0;
            int iIndexOf4 = f117358a.indexOf(str.charAt(3));
            int iIndexOf5 = f117358a.indexOf(str.charAt(4));
            int iIndexOf6 = f117358a.indexOf(str.charAt(5));
            String strM124494c = m124494c(iIndexOf2);
            String strM124494c2 = m124494c(iIndexOf3);
            String strM124494c3 = m124494c(iIndexOf4);
            String strM124494c4 = m124494c(iIndexOf5);
            String strM124494c5 = m124494c(iIndexOf6);
            if (length2 == 6) {
                str2 = strM124494c + strM124494c2 + strM124494c3 + strM124494c4 + strM124494c5;
            } else if (length2 == 8) {
                int iIndexOf7 = f117358a.indexOf(str.charAt(6));
                int iIndexOf8 = f117358a.indexOf(str.charAt(7));
                str2 = strM124494c + strM124494c2 + strM124494c3 + strM124494c4 + strM124494c5 + m124494c(iIndexOf7) + m124494c(iIndexOf8);
            } else {
                jM124493b = 0;
                for (i11 = 0; jM124493b > 0 && i11 < 4; i11++) {
                    jArr[i11] = jM124493b % 255;
                    jM124493b /= 255;
                }
                if (length2 != 6) {
                    sb2 = new StringBuilder();
                    sb2.append(jArr[2]);
                    sb2.append(C3734b.f7400h);
                    sb2.append(jArr[1]);
                    sb2.append(C3734b.f7400h);
                    j11 = jArr[0];
                } else if (length2 == 8) {
                    sb2 = new StringBuilder();
                    sb2.append(jArr[3]);
                    sb2.append(C3734b.f7400h);
                    sb2.append(jArr[2]);
                    sb2.append(C3734b.f7400h);
                    sb2.append(jArr[1]);
                    sb2.append(C3734b.f7400h);
                    j11 = jArr[0];
                } else {
                    string = null;
                    System.out.println("decript() ip=" + string);
                }
                sb2.append(j11);
                string = sb2.toString();
                System.out.println("decript() ip=" + string);
            }
            jM124493b = m124493b(str2);
            while (jM124493b > 0) {
                jArr[i11] = jM124493b % 255;
                jM124493b /= 255;
            }
            if (length2 != 6) {
            }
            sb2.append(j11);
            string = sb2.toString();
            System.out.println("decript() ip=" + string);
        }
        if (string == null || string.length() == 0 || (strM124475c = C30690f.m124475c(r17)) == null || strM124475c.length() == 0 || (strArrSplit = strM124475c.split("\\.")) == null || strArrSplit.length < 4) {
            return "";
        }
        if (zMatches) {
            sb3 = new StringBuilder();
            sb3.append(strArrSplit[r17]);
            sb3.append(C3734b.f7400h);
            str3 = strArrSplit[c11];
        } else {
            if (length != 6) {
                if (length != 8) {
                    string = "";
                }
                return C40427g.m164314k(string) ? "" : string;
            }
            sb3 = new StringBuilder();
            str3 = strArrSplit[r17];
        }
        sb3.append(str3);
        sb3.append(C3734b.f7400h);
        sb3.append(string);
        string = sb3.toString();
        if (C40427g.m164314k(string)) {
        }
    }
}
