package com.landicorp.android.band.openmobileapi.internal;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class HistoricalBytesUtilities {
    public static byte[] getHistBytes(byte[] bArr) {
        byte b11 = bArr[1];
        boolean z11 = (b11 & InterfaceC3877j.a.f7822b0) != 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(b11 & 15));
        int i11 = 2;
        while (z11) {
            if ((b11 & 16) != 0) {
                i11++;
            }
            if ((b11 & ISO7816.INS_VERIFY_20) != 0) {
                i11++;
            }
            if ((b11 & InterfaceC3877j.a.f7832g0) != 0) {
                i11++;
            }
            if ((b11 & 128) != 0) {
                b11 = bArr[i11];
                z11 = (b11 & InterfaceC3877j.a.f7822b0) != 0;
                arrayList.add(Integer.valueOf(b11 & 15));
                i11++;
            } else {
                z11 = false;
            }
        }
        int length = bArr.length - i11;
        if (isTckPresent(arrayList)) {
            length--;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i11, bArr2, 0, length);
        return bArr2;
    }

    private HistoricalBytesUtilities() {
    }

    private static boolean isTckPresent(ArrayList<Integer> arrayList) {
        if (arrayList.size() != 1 || !arrayList.contains(0)) {
            return true;
        }
        return false;
    }
}
