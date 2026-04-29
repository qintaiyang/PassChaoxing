package p576ff;

import com.chaoxing.mobile.chat.rtc.base.EaseCallType;
import com.chaoxing.mobile.chat.rtc.base.SdkType;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ff.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33049a {

    /* renamed from: a */
    public String f127207a;

    /* renamed from: b */
    public String f127208b;

    /* renamed from: c */
    public boolean f127209c;

    /* renamed from: d */
    public String f127210d;

    /* renamed from: e */
    public String f127211e;

    /* renamed from: f */
    public EaseCallType f127212f;

    /* renamed from: g */
    public SdkType f127213g = SdkType.AGORA;

    /* renamed from: h */
    public JSONObject f127214h;

    /* renamed from: a */
    public String m134272a() {
        return this.f127211e;
    }

    /* renamed from: b */
    public EaseCallType m134273b() {
        return this.f127212f;
    }

    /* renamed from: c */
    public String m134274c() {
        return this.f127210d;
    }

    /* renamed from: d */
    public String m134275d() {
        return this.f127207a;
    }

    /* renamed from: e */
    public JSONObject m134276e() {
        return this.f127214h;
    }

    /* renamed from: f */
    public String m134277f() {
        return this.f127208b;
    }

    /* renamed from: g */
    public SdkType m134278g() {
        return this.f127213g;
    }

    /* renamed from: h */
    public boolean m134279h() {
        return this.f127209c;
    }

    /* renamed from: i */
    public void m134280i(String callId) {
        this.f127211e = callId;
    }

    /* renamed from: j */
    public void m134281j(EaseCallType callKitType) {
        this.f127212f = callKitType;
    }

    /* renamed from: k */
    public void m134282k(String callerDevId) {
        this.f127210d = callerDevId;
    }

    /* renamed from: l */
    public void m134283l(String channelName) {
        this.f127207a = channelName;
    }

    /* renamed from: m */
    public void m134284m(boolean comming) {
        this.f127209c = comming;
    }

    /* renamed from: n */
    public void m134285n(JSONObject ext) {
        this.f127214h = ext;
    }

    /* renamed from: o */
    public void m134286o(String fromUser) {
        this.f127208b = fromUser;
    }

    /* renamed from: p */
    public void m134287p(SdkType sdkType) {
        this.f127213g = sdkType;
    }
}
