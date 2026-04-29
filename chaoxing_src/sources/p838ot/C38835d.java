package p838ot;

import java.util.HashMap;
import java.util.Map;
import p840ov.InterfaceC38838b;
import yt.C41764b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ot.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38835d implements InterfaceC38838b {

    /* renamed from: a */
    public static final Map<String, String> f141656a = new HashMap();

    @Override // p840ov.InterfaceC38838b
    /* renamed from: a */
    public Map<String, String> mo158618a(String url) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("****** proxy addHeaders ****** ");
        Map<String, String> map = f141656a;
        sb2.append(map.size());
        C41764b.m168903h(sb2.toString());
        return map;
    }
}
