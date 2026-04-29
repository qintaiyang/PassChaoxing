package p363u5;

import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7379h extends AbstractC7372a {

    /* renamed from: I */
    public int f22960I;

    /* renamed from: J */
    public String f22961J;

    /* renamed from: K */
    public List<AiGuideQuestion> f22962K;

    /* renamed from: L */
    public String f22963L;

    /* renamed from: M */
    public List<StudentAffairsRobot> f22964M;

    /* renamed from: N */
    public List<FindAgent> f22965N;

    /* renamed from: O */
    public boolean f22966O;

    /* renamed from: P */
    public boolean f22967P;

    @Override // p363u5.AbstractC7384m
    /* renamed from: E */
    public boolean mo16144E() {
        return false;
    }

    /* renamed from: A0 */
    public List<AiGuideQuestion> m24629A0() {
        return this.f22962K;
    }

    /* renamed from: B0 */
    public List<StudentAffairsRobot> m24630B0() {
        return this.f22964M;
    }

    /* renamed from: C0 */
    public boolean m24631C0() {
        return this.f22966O;
    }

    /* renamed from: D0 */
    public boolean m24632D0() {
        return this.f22967P;
    }

    /* renamed from: E0 */
    public void m24633E0(String desc) {
        this.f22961J = desc;
    }

    /* renamed from: F0 */
    public void m24634F0(String fid) {
        this.f22963L = fid;
    }

    /* renamed from: G0 */
    public void m24635G0(int guideType) {
        this.f22960I = guideType;
    }

    /* renamed from: H0 */
    public void m24636H0(List<FindAgent> practiceAgents) {
        this.f22965N = practiceAgents;
    }

    /* renamed from: I0 */
    public void m24637I0(List<AiGuideQuestion> questions) {
        this.f22962K = questions;
    }

    /* renamed from: J0 */
    public void m24638J0(List<StudentAffairsRobot> robots) {
        this.f22964M = robots;
    }

    /* renamed from: K0 */
    public void m24639K0(boolean showNew) {
        this.f22966O = showNew;
    }

    /* renamed from: L0 */
    public void m24640L0(boolean showPadding) {
        this.f22967P = showPadding;
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: u0 */
    public String mo16146u0() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("guide_type", this.f22960I);
            jSONObject.put("desc", this.f22961J);
            List<AiGuideQuestion> list = this.f22962K;
            if (list != null) {
                jSONObject.put("questions", C7905a.m26119g(list));
            }
            jSONObject.put("fid", this.f22963L);
            List<StudentAffairsRobot> list2 = this.f22964M;
            if (list2 != null) {
                jSONObject.put("robots", C7905a.m26119g(list2));
            }
            List<FindAgent> list3 = this.f22965N;
            if (list3 != null) {
                jSONObject.put("practiceAgents", C7905a.m26119g(list3));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p363u5.AbstractC7384m
    /* renamed from: v0 */
    public String mo16174v0() {
        return this.f22960I == 0 ? this.f22961J : "";
    }

    /* renamed from: w0 */
    public String m24641w0() {
        return this.f22961J;
    }

    /* renamed from: x0 */
    public String m24642x0() {
        return this.f22963L;
    }

    /* renamed from: y0 */
    public int m24643y0() {
        return this.f22960I;
    }

    /* renamed from: z0 */
    public List<FindAgent> m24644z0() {
        return this.f22965N;
    }

    public C7379h() {
        this.f22985b = MessageType.GUIDE;
    }
}
