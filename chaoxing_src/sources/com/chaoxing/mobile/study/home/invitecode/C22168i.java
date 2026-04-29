package com.chaoxing.mobile.study.home.invitecode;

import ae.C0133a;
import com.taobao.accs.common.Constants;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.invitecode.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22168i extends AbstractC33340c<InviteCodeResult> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.i$a */
    public class a implements InterfaceC33966l<InviteCodeResult> {

        /* renamed from: a */
        public final /* synthetic */ String f81695a;

        public a(final String val$jsonBody) {
            this.f81695a = val$jsonBody;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteCodeResult run() throws Throwable {
            InviteCodeResult inviteCodeResult = new InviteCodeResult();
            JSONObject jSONObject = new JSONObject(this.f81695a);
            int iOptInt = jSONObject.optInt("result");
            inviteCodeResult.setResult(iOptInt);
            inviteCodeResult.setSysid(jSONObject.optString("sysid"));
            switch (iOptInt) {
                case 1:
                    inviteCodeResult.setMsg(jSONObject.optString("msg"));
                    break;
                case 2:
                    inviteCodeResult.setMsg(jSONObject.optString("msg"));
                    inviteCodeResult.setData((InviteCodeResultData) C0133a.m637b(jSONObject.optJSONObject("data").toString(), InviteCodeResultData.class));
                    break;
                case 3:
                    inviteCodeResult.setMsg(jSONObject.optString("msg"));
                    break;
                case 4:
                    inviteCodeResult.setData((InviteCodeResultData) C0133a.m637b(jSONObject.optJSONObject("data").toString(), InviteCodeResultData.class));
                    break;
                case 5:
                    inviteCodeResult.setMsg(jSONObject.optString("msg"));
                    inviteCodeResult.setData((InviteCodeResultData) C0133a.m637b(jSONObject.optJSONObject("data").toString(), InviteCodeResultData.class));
                    break;
                case 6:
                    inviteCodeResult.setMsg(jSONObject.optString("msg"));
                    inviteCodeResult.setData((InviteCodeResultData) C0133a.m637b(jSONObject.optJSONObject("data").toString(), InviteCodeResultData.class));
                    break;
                default:
                    inviteCodeResult.setErrorCode(jSONObject.optInt(Constants.KEY_ERROR_CODE));
                    inviteCodeResult.setErrorMsg(jSONObject.optString("errorMsg"));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null;
                    inviteCodeResult.setData(C33960f.m137137m(string) ? (InviteCodeResultData) C0133a.m637b(string, InviteCodeResultData.class) : null);
                    break;
            }
            return inviteCodeResult;
        }
    }

    @Override // ge.AbstractC33340c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InviteCodeResult mo879a(ResponseBody responseBody) throws IOException {
        return (InviteCodeResult) C33968n.m137220a(new InviteCodeResult(), new a(responseBody.string()));
    }
}
