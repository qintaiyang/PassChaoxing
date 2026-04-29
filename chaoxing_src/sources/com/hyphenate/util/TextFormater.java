package com.hyphenate.util;

import android.content.Context;
import com.chaoxing.mobile.group.p230ui.ResourceFolderCreatorActivity;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TextFormater {
    private static final int GB_SP_DIFF = 160;
    private static final int[] secPosvalueList = {1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787, 3106, 3212, 3472, 3635, 3722, 3730, ResourceFolderCreatorActivity.f53519l, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5600};
    private static final char[] firstLetter = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z'};

    private static char convert(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = (byte) (bArr[i11] - 160);
        }
        int i12 = (bArr[0] * 100) + bArr[1];
        for (int i13 = 0; i13 < 23; i13++) {
            int[] iArr = secPosvalueList;
            if (i12 >= iArr[i13] && i12 < iArr[i13 + 1]) {
                return firstLetter[i13];
            }
        }
        return '-';
    }

    public static String getDataSize(long j11) {
        DecimalFormat decimalFormat = new DecimalFormat("###.00");
        if (j11 < 0) {
            return "error";
        }
        if (j11 < 1024) {
            return j11 + "bytes";
        }
        if (j11 < 1048576) {
            return decimalFormat.format(j11 / 1024.0f) + NBSSpanMetricUnit.Kilobytes;
        }
        if (j11 < 1073741824) {
            return decimalFormat.format((j11 / 1024.0f) / 1024.0f) + NBSSpanMetricUnit.Megabytes;
        }
        return decimalFormat.format(((j11 / 1024.0f) / 1024.0f) / 1024.0f) + "GB";
    }

    public static String getKBDataSize(long j11) {
        DecimalFormat decimalFormat = new DecimalFormat("###.00");
        if (j11 < 1024) {
            return j11 + NBSSpanMetricUnit.Kilobytes;
        }
        if (j11 < 1048576) {
            return decimalFormat.format(j11 / 1024.0f) + NBSSpanMetricUnit.Megabytes;
        }
        if (j11 >= 1073741824) {
            return "error";
        }
        return decimalFormat.format((j11 / 1024.0f) / 1024.0f) + "GB";
    }

    public static String formatStr(Context context, int i11, String str) {
        return String.format(context.getText(i11).toString(), str);
    }

    public static String getFirstLetter(String str) {
        String lowerCase = str.toLowerCase();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < lowerCase.length(); i11++) {
            char[] cArr = {lowerCase.charAt(i11)};
            byte[] bytes = new String(cArr).getBytes();
            byte b11 = bytes[0];
            if (b11 < 128 && b11 > 0) {
                sb2.append(cArr);
            } else {
                sb2.append(convert(bytes));
            }
        }
        return sb2.toString().substring(0, 1);
    }
}
