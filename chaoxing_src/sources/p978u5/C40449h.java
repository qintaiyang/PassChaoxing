package p978u5;

import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.tencent.open.SocialConstants;
import java.util.List;
import org.json.JSONObject;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40449h extends AbstractC40442a {

    /* renamed from: I */
    public int f147659I;

    /* renamed from: J */
    public String f147660J;

    /* renamed from: K */
    public List<AiGuideQuestion> f147661K;

    /* renamed from: L */
    public String f147662L;

    /* renamed from: M */
    public List<StudentAffairsRobot> f147663M;

    /* renamed from: N */
    public List<FindAgent> f147664N;

    /* renamed from: O */
    public boolean f147665O;

    /* renamed from: P */
    public boolean f147666P;

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    /* renamed from: A0 */
    public List<AiGuideQuestion> m164407A0() {
        return this.f147661K;
    }

    /* renamed from: B0 */
    public List<StudentAffairsRobot> m164408B0() {
        return this.f147663M;
    }

    /* renamed from: C0 */
    public boolean m164409C0() {
        return this.f147665O;
    }

    /* renamed from: D0 */
    public boolean m164410D0() {
        return this.f147666P;
    }

    /* renamed from: E0 */
    public void m164411E0(String desc) {
        this.f147660J = desc;
    }

    /* renamed from: F0 */
    public void m164412F0(String fid) {
        this.f147662L = fid;
    }

    /* renamed from: G0 */
    public void m164413G0(int guideType) {
        this.f147659I = guideType;
    }

    /* renamed from: H0 */
    public void m164414H0(List<FindAgent> practiceAgents) {
        this.f147664N = practiceAgents;
    }

    /* renamed from: I0 */
    public void m164415I0(List<AiGuideQuestion> questions) {
        this.f147661K = questions;
    }

    /* renamed from: J0 */
    public void m164416J0(List<StudentAffairsRobot> robots) {
        this.f147663M = robots;
    }

    /* renamed from: K0 */
    public void m164417K0(boolean showNew) {
        this.f147665O = showNew;
    }

    /* renamed from: L0 */
    public void m164418L0(boolean showPadding) {
        this.f147666P = showPadding;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("guide_type", this.f147659I);
            jSONObject.put(SocialConstants.PARAM_APP_DESC, this.f147660J);
            List<AiGuideQuestion> list = this.f147661K;
            if (list != null) {
                jSONObject.put("questions", C41869a.m169307g(list));
            }
            jSONObject.put("fid", this.f147662L);
            List<StudentAffairsRobot> list2 = this.f147663M;
            if (list2 != null) {
                jSONObject.put("robots", C41869a.m169307g(list2));
            }
            List<FindAgent> list3 = this.f147664N;
            if (list3 != null) {
                jSONObject.put("practiceAgents", C41869a.m169307g(list3));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: v0 */
    public String mo19434v0() {
        return this.f147659I == 0 ? this.f147660J : "";
    }

    /* renamed from: w0 */
    public String m164419w0() {
        return this.f147660J;
    }

    /* renamed from: x0 */
    public String m164420x0() {
        return this.f147662L;
    }

    /* renamed from: y0 */
    public int m164421y0() {
        return this.f147659I;
    }

    /* renamed from: z0 */
    public List<FindAgent> m164422z0() {
        return this.f147664N;
    }

    public C40449h() {
        this.f147684b = MessageType.GUIDE;
    }
}
