package com.huawei.hms.scankit.p319p;

import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27752s0 extends AbstractC27649h5 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.s0$a */
    public enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5, com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.mo111183a(str, barcodeFormat, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got " + barcodeFormat);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) throws NumberFormatException {
        int length = str.length();
        if (length >= 1 && length <= 80) {
            int iM111408a = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt < ' ' || cCharAt > '~') {
                    switch (cCharAt) {
                        case 241:
                        case OneKeyOperationActivity.f53343q /* 242 */:
                        case 243:
                        case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                            break;
                        default:
                            throw new IllegalArgumentException("Bad character in input: " + cCharAt);
                    }
                }
            }
            ArrayList<int[]> arrayList = new ArrayList();
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 1;
            while (i12 < length) {
                int iM111986a = m111986a(str, i12, i14);
                int iCharAt = 100;
                if (iM111986a == i14) {
                    switch (str.charAt(i12)) {
                        case 241:
                            iCharAt = 102;
                            i12++;
                            break;
                        case OneKeyOperationActivity.f53343q /* 242 */:
                            iCharAt = 97;
                            i12++;
                            break;
                        case 243:
                            iCharAt = 96;
                            i12++;
                            break;
                        case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                            i12++;
                            break;
                        default:
                            if (i14 == 100) {
                                iCharAt = str.charAt(i12) - ' ';
                            } else {
                                try {
                                    iCharAt = Integer.parseInt(str.substring(i12, i12 + 2));
                                    i12++;
                                } catch (NumberFormatException unused) {
                                    throw new IllegalArgumentException("contents substring can not format integer");
                                }
                            }
                            i12++;
                            break;
                    }
                } else {
                    iCharAt = i14 == 0 ? iM111986a == 100 ? 104 : 105 : iM111986a;
                    i14 = iM111986a;
                }
                arrayList.add(C27743r0.f104627a[iCharAt]);
                i13 += iCharAt * i15;
                if (i12 != 0) {
                    i15++;
                }
            }
            int[][] iArr = C27743r0.f104627a;
            arrayList.add(iArr[i13 % 103]);
            arrayList.add(iArr[106]);
            int i16 = 0;
            for (int[] iArr2 : arrayList) {
                for (int i17 : iArr2) {
                    i16 += i17;
                }
            }
            boolean[] zArr = new boolean[i16];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                iM111408a += AbstractC27649h5.m111408a(zArr, iM111408a, (int[]) it.next(), true);
            }
            return zArr;
        }
        throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
    }

    /* renamed from: a */
    private static a m111987a(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        if (i11 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i12 = i11 + 1;
        if (i12 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i12);
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            return a.TWO_DIGITS;
        }
        return a.ONE_DIGIT;
    }

    /* renamed from: a */
    private static int m111986a(CharSequence charSequence, int i11, int i12) {
        a aVar;
        a aVarM111987a;
        a aVarM111987a2;
        a aVarM111987a3 = m111987a(charSequence, i11);
        a aVar2 = a.UNCODABLE;
        if (aVarM111987a3 != aVar2 && aVarM111987a3 != (aVar = a.ONE_DIGIT)) {
            if (i12 == 99) {
                return 99;
            }
            if (i12 == 100) {
                a aVar3 = a.FNC_1;
                if (aVarM111987a3 == aVar3 || (aVarM111987a = m111987a(charSequence, i11 + 2)) == aVar2 || aVarM111987a == aVar) {
                    return 100;
                }
                if (aVarM111987a == aVar3) {
                    return m111987a(charSequence, i11 + 3) == a.TWO_DIGITS ? 99 : 100;
                }
                int i13 = i11 + 4;
                while (true) {
                    aVarM111987a2 = m111987a(charSequence, i13);
                    if (aVarM111987a2 != a.TWO_DIGITS) {
                        break;
                    }
                    i13 += 2;
                }
                return aVarM111987a2 == a.ONE_DIGIT ? 100 : 99;
            }
            if (aVarM111987a3 == a.FNC_1) {
                aVarM111987a3 = m111987a(charSequence, i11 + 1);
            }
            if (aVarM111987a3 == a.TWO_DIGITS) {
                return 99;
            }
        }
        return 100;
    }
}
