package com.vivo.push.restructure.p491c;

import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.vivo.push.C31715m;
import com.vivo.push.p481b.C31643x;
import com.vivo.push.restructure.p490b.InterfaceC31741a;
import com.vivo.push.util.C31802u;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31748b implements InterfaceC31747a {

    /* renamed from: a */
    private InterfaceC31741a f121567a;

    @Override // com.vivo.push.restructure.p491c.InterfaceC31747a
    /* renamed from: a */
    public final void mo127978a(int i11, String str) {
        C31802u.m128151d("ReportImpl", "reportIntercepted() , msgID = " + str + ", code = " + i11);
        if (i11 <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        C31643x c31643x = new C31643x(i11);
        HashMap<String, String> map = new HashMap<>();
        map.put(C27108b.f102096c, str);
        InterfaceC31741a interfaceC31741a = this.f121567a;
        if (interfaceC31741a != null) {
            String strMo127953a = interfaceC31741a.mo127953a();
            if (!TextUtils.isEmpty(strMo127953a)) {
                map.put("remoteAppId", strMo127953a);
            }
        }
        c31643x.m127727a(map);
        C31715m.m127857a().m127873a(c31643x);
    }

    public C31748b(InterfaceC31741a interfaceC31741a) {
        this.f121567a = interfaceC31741a;
    }
}
