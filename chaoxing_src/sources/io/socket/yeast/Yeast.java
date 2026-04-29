package io.socket.yeast;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Yeast {
    private static char[] alphabet;
    private static int length;
    private static Map<Character, Integer> map;
    private static String prev;
    private static int seed;

    static {
        char[] charArray = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".toCharArray();
        alphabet = charArray;
        length = charArray.length;
        seed = 0;
        map = new HashMap(length);
        for (int i11 = 0; i11 < length; i11++) {
            map.put(Character.valueOf(alphabet[i11]), Integer.valueOf(i11));
        }
    }

    public static String encode(long j11) {
        StringBuilder sb2 = new StringBuilder();
        do {
            sb2.insert(0, alphabet[(int) (j11 % length)]);
            j11 /= length;
        } while (j11 > 0);
        return sb2.toString();
    }

    public static String yeast() {
        String strEncode = encode(new Date().getTime());
        if (!strEncode.equals(prev)) {
            seed = 0;
            prev = strEncode;
            return strEncode;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strEncode);
        sb2.append(C3734b.f7400h);
        int i11 = seed;
        seed = i11 + 1;
        sb2.append(encode(i11));
        return sb2.toString();
    }

    private Yeast() {
    }

    public static long decode(String str) {
        long jIntValue = 0;
        for (int i11 = 0; i11 < str.toCharArray().length; i11++) {
            jIntValue = (jIntValue * length) + map.get(Character.valueOf(r7[i11])).intValue();
        }
        return jIntValue;
    }
}
