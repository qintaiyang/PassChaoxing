package com.huawei.hms.scankit;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p319p.C27664j0;
import com.huawei.hms.scankit.p319p.C27675k1;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.EnumC27685l1;
import com.huawei.hms.scankit.p319p.InterfaceC27785v6;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27563d extends Thread {

    /* renamed from: a */
    private Context f103744a;

    /* renamed from: b */
    private final C27664j0 f103745b;

    /* renamed from: c */
    private final Map<EnumC27685l1, Object> f103746c;

    /* renamed from: d */
    private Handler f103747d;

    /* renamed from: e */
    private HandlerC27559a f103748e;

    /* renamed from: g */
    private Rect f103750g;

    /* renamed from: h */
    private boolean f103751h = true;

    /* renamed from: f */
    private final CountDownLatch f103749f = new CountDownLatch(1);

    /* renamed from: a */
    public void m110922a(Rect rect) {
        this.f103750g = rect;
    }

    /* renamed from: b */
    public void m110924b() {
        this.f103744a = null;
    }

    /* renamed from: a */
    public Handler m110921a() throws InterruptedException {
        try {
            this.f103749f.await();
        } catch (InterruptedException unused) {
            C27718o4.m111792b("exception", "InterruptedException");
        }
        return this.f103747d;
    }

    public C27563d(Context context, C27664j0 c27664j0, HandlerC27559a handlerC27559a, Collection<BarcodeFormat> collection, Map<EnumC27685l1, ?> map, String str, InterfaceC27785v6 interfaceC27785v6) {
        this.f103744a = context;
        this.f103748e = handlerC27559a;
        this.f103745b = c27664j0;
        EnumMap enumMap = new EnumMap(EnumC27685l1.class);
        this.f103746c = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        if (collection == null || collection.isEmpty()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            collection = EnumSet.noneOf(BarcodeFormat.class);
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_product", true)) {
                collection.addAll(C27675k1.f104376a);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_1D_industrial", true)) {
                collection.addAll(C27675k1.f104378c);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_QR", true)) {
                collection.addAll(C27675k1.f104379d);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Data_Matrix", true)) {
                collection.addAll(C27675k1.f104381f);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_Aztec", false)) {
                collection.addAll(C27675k1.f104380e);
            }
            if (defaultSharedPreferences.getBoolean("preferences_decode_PDF417", false)) {
                collection.addAll(C27675k1.f104382g);
            }
        }
        enumMap.put((EnumMap) EnumC27685l1.f104399c, (EnumC27685l1) collection);
        if (str != null) {
            enumMap.put((EnumMap) EnumC27685l1.f104404h, (EnumC27685l1) str);
        }
        enumMap.put((EnumMap) EnumC27685l1.f104406j, (EnumC27685l1) interfaceC27785v6);
        C27718o4.m111794d("DecodeThread", "Hints: " + enumMap);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f103747d = new HandlerC27562c(this.f103744a, this.f103745b, this.f103748e, this.f103746c, this.f103750g, this.f103751h);
        this.f103749f.countDown();
        Looper.loop();
    }

    /* renamed from: a */
    public void m110923a(boolean z11) {
        this.f103751h = z11;
    }
}
