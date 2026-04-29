package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmDrawableResource extends BmObject {

    /* renamed from: a */
    private static Object f14677a = new Object();

    /* renamed from: b */
    private static List<WeakReference<BmDrawableResource>> f14678b = new ArrayList();

    /* renamed from: c */
    private InterfaceC5151a f14679c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.bmsdk.style.BmDrawableResource$a */
    public interface InterfaceC5151a {
    }

    private BmDrawableResource() {
        super(55, 0L);
        this.f14679c = null;
    }

    private static native boolean nativeSetListener(long j11, boolean z11);

    public BmDrawableResource(int i11, long j11) {
        super(i11, j11);
        this.f14679c = null;
    }
}
