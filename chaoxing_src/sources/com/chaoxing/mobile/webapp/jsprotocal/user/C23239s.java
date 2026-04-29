package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.mobile.resource.flower.DialogC21126i;
import com.chaoxing.mobile.resource.flower.SubFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import ml.C37777n;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_PETAL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23239s extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85740k = 1;

    /* renamed from: l */
    public static final int f85741l = 2;

    /* renamed from: H */
    public final SubFlowerData m93141H(JSONObject subJson) {
        SubFlowerData subFlowerData;
        SubFlowerData subFlowerData2 = null;
        try {
            subFlowerData = new SubFlowerData();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            JSONObject jSONObjectOptJSONObject = subJson.optJSONObject("count");
            subFlowerData.setSubCount(jSONObjectOptJSONObject.optInt(C37777n.f139415n));
            subFlowerData.setPraiseCount(jSONObjectOptJSONObject.optInt(C37777n.f139416o));
            subFlowerData.setTopicCount(jSONObjectOptJSONObject.optInt("topicCount"));
            subFlowerData.setReadCount(jSONObjectOptJSONObject.optInt(C37777n.f139418q));
            return subFlowerData;
        } catch (Exception e12) {
            e = e12;
            subFlowerData2 = subFlowerData;
            e.printStackTrace();
            return subFlowerData2;
        }
    }

    /* renamed from: G */
    public final void m93140G(JSONObject jsonObject) {
        try {
            String strOptString = jsonObject.optString("petalInfo");
            if (C26117w.m106865q(strOptString)) {
                return;
            }
            UserFlower userFlower = (UserFlower) C41243d.m166798a().m107935r(strOptString, UserFlower.class);
            JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject(Constants.KEY_USER_ID);
            Account account = new Account();
            account.setUid(jSONObjectOptJSONObject.optInt("uid") + "");
            account.setPuid(new JSONObject(strOptString).optInt("puid") + "");
            account.setName(jSONObjectOptJSONObject.optString("name"));
            account.setRights(jSONObjectOptJSONObject.optInt(StudyStatistics.RIGHT));
            account.setSex(jSONObjectOptJSONObject.optInt("sex", -1));
            m93143J("", userFlower.getCount(), account, jSONObjectOptJSONObject.isNull("isFriend") ? -1 : jSONObjectOptJSONObject.optInt("isFriend"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    public final void m93142I(String title, SubFlowerData subStatisData) {
        DialogC21126i dialogC21126i = new DialogC21126i(this.f84530a);
        dialogC21126i.setCanceledOnTouchOutside(true);
        dialogC21126i.m83492d(title, subStatisData);
        dialogC21126i.show();
        C6778g.m24682d().m24683a(dialogC21126i);
    }

    /* renamed from: J */
    public final void m93143J(String title, UserFlowerData userStatisData, Account user, int isFriend) {
        UserFlowerDetailDialog userFlowerDetailDialog = new UserFlowerDetailDialog(this.f84530a);
        userFlowerDetailDialog.setCanceledOnTouchOutside(true);
        userFlowerDetailDialog.m83373J(title, userStatisData, user, isFriend);
        userFlowerDetailDialog.show();
        C6778g.m24682d().m24683a(userFlowerDetailDialog);
    }

    public C23239s(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("type");
                if (iOptInt == 1) {
                    if (!AccountManager.m97946E().m98012c0()) {
                        m93140G(jSONObject);
                        return;
                    } else {
                        AccountManager.m97946E().m97988O0();
                        return;
                    }
                }
                if (iOptInt == 2) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("petalInfo");
                    String strOptString = jSONObjectOptJSONObject.optString("title");
                    SubFlowerData subFlowerDataM93141H = m93141H(jSONObjectOptJSONObject);
                    if (subFlowerDataM93141H != null) {
                        m93142I(strOptString, subFlowerDataM93141H);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
