package com.baidu.platform.comapi.bmsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmLayer extends BmObject {

    /* renamed from: a */
    private ArrayList<BmDrawItem> f14647a;

    /* renamed from: b */
    private InterfaceC5148c f14648b;

    /* renamed from: c */
    private long f14649c;

    public BmLayer() {
        super(1, nativeCreate());
        this.f14647a = new ArrayList<>();
        this.f14648b = null;
        this.f14649c = 0L;
    }

    private static native boolean nativeAddDrawItem(long j11, long j12);

    private static native boolean nativeAddDrawItemAbove(long j11, long j12, long j13);

    private static native boolean nativeAddDrawItemBelow(long j11, long j12, long j13);

    private static native boolean nativeAddDrawItemByZIndex(long j11, long j12, int i11);

    private static native boolean nativeClearDrawItems(long j11);

    private static native boolean nativeCommitUpdate(long j11);

    private static native long nativeCreate();

    private static native Bundle nativeGetDrawItemRect(long j11, int i11, int i12, int i13, int i14);

    private static native long nativeGetLayerId(long j11);

    private static native boolean nativeHandleClick(long j11, int i11, int i12, int i13, long[] jArr, Bundle bundle);

    private static native boolean nativeRemoveDrawItem(long j11, long j12);

    private static native boolean nativeSetClickable(long j11, boolean z11);

    private static native boolean nativeSetCollisionBaseMap(long j11, boolean z11);

    private static native boolean nativeSetShowLevel(long j11, int i11, int i12);

    private static native boolean nativeSetVisibility(long j11, int i11);

    /* renamed from: a */
    public boolean m16144a(BmDrawItem bmDrawItem, short s11) {
        this.f14647a.add(bmDrawItem);
        return nativeAddDrawItemByZIndex(this.nativeInstance, bmDrawItem.getNativeInstance(), s11);
    }

    /* renamed from: b */
    public boolean m16146b() {
        return nativeCommitUpdate(this.nativeInstance);
    }

    /* renamed from: c */
    public long m16147c() {
        if (this.f14649c == 0) {
            this.f14649c = nativeGetLayerId(this.nativeInstance);
        }
        return this.f14649c;
    }

    /* renamed from: a */
    public boolean m16145a(String str, BmDrawItem bmDrawItem) {
        long j11;
        if (TextUtils.isEmpty(str)) {
            j11 = 0;
        } else {
            int size = this.f14647a.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (str.equals(this.f14647a.get(i11).getName())) {
                    long nativeInstance = this.f14647a.get(i11).getNativeInstance();
                    this.f14647a.add(i11 + 1, bmDrawItem);
                    j11 = nativeInstance;
                    break;
                }
            }
            j11 = 0;
        }
        if (j11 == 0) {
            this.f14647a.add(bmDrawItem);
        }
        return nativeAddDrawItemAbove(this.nativeInstance, j11, bmDrawItem.getNativeInstance());
    }

    public BmLayer(boolean z11) {
        super(1, nativeCreate());
        this.f14647a = new ArrayList<>();
        this.f14648b = null;
        this.f14649c = 0L;
        nativeSetCollisionBaseMap(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16143a(BmDrawItem bmDrawItem) {
        this.f14647a.remove(bmDrawItem);
        return nativeRemoveDrawItem(this.nativeInstance, bmDrawItem.getNativeInstance());
    }

    /* renamed from: a */
    public boolean m16141a() {
        this.f14647a.clear();
        return nativeClearDrawItems(this.nativeInstance);
    }

    /* renamed from: a */
    public BmDrawItem m16139a(String str) {
        Iterator<BmDrawItem> it = this.f14647a.iterator();
        while (it.hasNext()) {
            BmDrawItem next = it.next();
            if (!str.isEmpty() && next.getName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public BmDrawItem m16138a(int i11, int i12, int i13) {
        long[] jArr = {0, 0, -1};
        if (!nativeHandleClick(this.nativeInstance, i11, i12, i13, jArr, new Bundle()) || this.f14648b == null) {
            return null;
        }
        long j11 = jArr[0];
        if (j11 == 0) {
            return null;
        }
        for (int i14 = 0; i14 < this.f14647a.size(); i14++) {
            BmDrawItem bmDrawItem = this.f14647a.get(i14);
            if (bmDrawItem.nativeInstance == j11) {
                return bmDrawItem;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m16142a(int i11, int i12, int i13, boolean z11, boolean z12) {
        BmBaseUI bmBaseUIM16043b;
        long[] jArr = {0, 0, -1};
        Bundle bundle = new Bundle();
        boolean zNativeHandleClick = nativeHandleClick(this.nativeInstance, i11, i12, i13, jArr, bundle);
        if (zNativeHandleClick && this.f14648b != null) {
            int i14 = 0;
            long j11 = jArr[0];
            if (j11 != 0) {
                while (true) {
                    if (i14 >= this.f14647a.size()) {
                        break;
                    }
                    BmDrawItem bmDrawItem = this.f14647a.get(i14);
                    if (bmDrawItem.nativeInstance == j11) {
                        long j12 = jArr[1];
                        if (j12 != 0) {
                            if (bmDrawItem instanceof BmBaseMarker) {
                                bmBaseUIM16043b = ((BmBaseMarker) bmDrawItem).m16077b(j12);
                            } else if (bmDrawItem instanceof Bm3DModel) {
                                bmBaseUIM16043b = ((Bm3DModel) bmDrawItem).m16043b(j12);
                            }
                            if (bundle.containsKey("hole_index")) {
                            }
                            if (bundle.containsKey("multipoint_index")) {
                            }
                            if (z11) {
                            }
                        } else {
                            bmBaseUIM16043b = null;
                            if (bundle.containsKey("hole_index")) {
                                bmDrawItem.m16108a(bundle.getInt("hole_index"));
                            }
                            if (bundle.containsKey("multipoint_index")) {
                                ((BmMultiPoint) bmDrawItem).m16158d(bundle.getInt("multipoint_index"));
                            }
                            if (z11) {
                                if (bmBaseUIM16043b != null) {
                                    this.f14648b.mo14297a(bmDrawItem, bmBaseUIM16043b);
                                    return zNativeHandleClick;
                                }
                                this.f14648b.mo14296a(bmDrawItem);
                                return zNativeHandleClick;
                            }
                            if (z12) {
                                if (bmBaseUIM16043b != null) {
                                    this.f14648b.mo14297a(bmDrawItem, bmBaseUIM16043b);
                                    return zNativeHandleClick;
                                }
                                this.f14648b.mo14296a(bmDrawItem);
                                return zNativeHandleClick;
                            }
                        }
                    } else {
                        i14++;
                    }
                }
            }
        }
        return zNativeHandleClick;
    }

    /* renamed from: a */
    public void m16140a(InterfaceC5148c interfaceC5148c) {
        this.f14648b = interfaceC5148c;
    }
}
