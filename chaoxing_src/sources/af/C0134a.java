package af;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.hyphenate.chat.EMGroup;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: af.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0134a {

    /* renamed from: a */
    public String f406a;

    /* renamed from: b */
    public JSONObject f407b;

    /* renamed from: a */
    public String m643a() {
        JSONObject jSONObject = this.f407b;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("aid");
    }

    /* renamed from: b */
    public JSONObject m644b() {
        return this.f407b;
    }

    /* renamed from: c */
    public String m645c() {
        return this.f406a;
    }

    /* renamed from: d */
    public String m646d() {
        JSONObject jSONObject = this.f407b;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("groupType", null);
    }

    /* renamed from: e */
    public long m647e() {
        JSONObject jSONObject = this.f407b;
        return jSONObject == null ? System.currentTimeMillis() : jSONObject.optLong("atime");
    }

    /* renamed from: f */
    public boolean m648f() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && "103".equals(jSONObject.optString("groupType", ""));
    }

    /* renamed from: g */
    public boolean m649g() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && "101".equals(jSONObject.optString("groupType", ""));
    }

    /* renamed from: h */
    public boolean m650h() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && jSONObject.optInt("needVerify") == 1;
    }

    /* renamed from: i */
    public boolean m651i() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && "105".equals(jSONObject.optString("groupType", ""));
    }

    /* renamed from: j */
    public boolean m652j() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && jSONObject.optInt("showQRCode") == 1;
    }

    /* renamed from: k */
    public boolean m653k() {
        return this.f407b != null && m648f();
    }

    /* renamed from: l */
    public boolean m654l() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && jSONObject.optInt(NotificationCompat.GROUP_KEY_SILENT) == 1;
    }

    /* renamed from: m */
    public boolean m655m() {
        JSONObject jSONObject = this.f407b;
        return jSONObject != null && jSONObject.optInt("stuFeedback") == 1;
    }

    /* renamed from: n */
    public void m656n(JSONObject description) {
        this.f407b = description;
    }

    /* renamed from: p */
    public void m658p(String groupId) {
        this.f406a = groupId;
    }

    /* renamed from: o */
    public void m657o(EMGroup emGroup) {
        String description = emGroup.getDescription();
        m658p(emGroup.getGroupId());
        if (!TextUtils.isEmpty(description)) {
            try {
                this.f407b = new JSONObject(description);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
