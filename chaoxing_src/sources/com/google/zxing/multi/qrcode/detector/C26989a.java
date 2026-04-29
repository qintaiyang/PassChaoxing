package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.qrcode.detector.C27065c;
import com.google.zxing.qrcode.detector.C27067e;
import java.util.ArrayList;
import java.util.Map;
import p637hx.C33702b;
import p637hx.C33706f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.multi.qrcode.detector.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26989a extends C27065c {

    /* renamed from: c */
    public static final C33706f[] f101637c = new C33706f[0];

    public C26989a(C33702b c33702b) {
        super(c33702b);
    }

    /* renamed from: n */
    public C33706f[] m108628n(Map<DecodeHintType, ?> map) throws NotFoundException {
        InterfaceC26986m interfaceC26986m;
        C33702b c33702bM108942h = m108942h();
        if (map == null) {
            interfaceC26986m = null;
        } else {
            interfaceC26986m = (InterfaceC26986m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        C27067e[] c27067eArrM108626u = new MultiFinderPatternFinder(c33702bM108942h, interfaceC26986m).m108626u(map);
        if (c27067eArrM108626u.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (C27067e c27067e : c27067eArrM108626u) {
                try {
                    arrayList.add(m108944j(c27067e));
                } catch (ReaderException unused) {
                }
            }
            if (arrayList.isEmpty()) {
                return f101637c;
            }
            return (C33706f[]) arrayList.toArray(f101637c);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
