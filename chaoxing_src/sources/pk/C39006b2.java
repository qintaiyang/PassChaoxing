package pk;

import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.fanzhou.util.C26115u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pk.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39006b2 {

    /* renamed from: b */
    public static final C39006b2 f142027b = new C39006b2();

    /* renamed from: a */
    public WfwUnitConfig f142028a;

    /* renamed from: c */
    public void m159042c() {
        this.f142028a = null;
    }

    /* renamed from: a */
    public static C39006b2 m159040a() {
        return f142027b;
    }

    /* renamed from: b */
    public WfwUnitConfig m159041b() {
        return this.f142028a;
    }

    /* renamed from: d */
    public void m159043d(WfwUnitConfig sWfwUnitConfig) {
        this.f142028a = sWfwUnitConfig;
    }

    /* renamed from: e */
    public boolean m159044e() {
        return C20086d1.m79259b(this.f142028a) && !C26115u.m106829l(this.f142028a.getWfwUnitName());
    }

    /* renamed from: f */
    public boolean m159045f() {
        return C20086d1.m79259b(this.f142028a) && !C26115u.m106829l(this.f142028a.getWfwfid());
    }
}
