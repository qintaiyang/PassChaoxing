package com.baidu.platform.comapi.bmsdk.style;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmFrameResource extends BmDrawableResource {
    private BmFrameResource() {
        super(57, nativeCreate());
    }

    /* renamed from: a */
    private void m16196a(List<BmBitmapResource> list, int[] iArr, int i11) {
        if (list == null || list.size() == 0) {
            return;
        }
        long[] jArr = new long[list.size()];
        Iterator<BmBitmapResource> it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            jArr[i12] = it.next().getNativeInstance();
            i12++;
        }
        nativeSetBitmapResources(this.nativeInstance, jArr, i12, iArr, iArr.length, i11);
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResources(long j11, long[] jArr, int i11, int[] iArr, int i12, int i13);

    private static native boolean nativeSetResIds(long j11, int[] iArr, int i11, int[] iArr2, int i12, int i13);

    public BmFrameResource(List<BmBitmapResource> list, int i11, int i12) {
        super(57, nativeCreate());
        m16195a(list, i11, i12);
    }

    /* renamed from: a */
    private void m16195a(List<BmBitmapResource> list, int i11, int i12) {
        if (list == null || list.size() == 0) {
            return;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i13 = 0; i13 < size; i13++) {
            iArr[i13] = i11;
        }
        m16196a(list, iArr, i12);
    }
}
