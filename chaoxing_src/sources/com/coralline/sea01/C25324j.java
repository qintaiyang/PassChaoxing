package com.coralline.sea01;

import android.content.res.AssetManager;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25324j {
    /* renamed from: a */
    public InterfaceC25330l m103541a(String str, List<String> list, String str2, String str3, AssetManager assetManager, String str4) {
        return new C25321i(new C25333m(assetManager, str4, str, list), str, str2, str3, list, true, "assets");
    }

    /* renamed from: a */
    public InterfaceC25330l m103542a(String str, List<String> list, String str2, String str3, String str4, String str5) {
        boolean zEquals = str2.equals(str4);
        boolean zEquals2 = str3.equals(str5);
        if (zEquals && !zEquals2) {
            return null;
        }
        if (zEquals || !zEquals2) {
            return new C25321i(new C25339o(str4, str5, list), str, str2, str3, list, !zEquals, "sandbox");
        }
        return null;
    }
}
