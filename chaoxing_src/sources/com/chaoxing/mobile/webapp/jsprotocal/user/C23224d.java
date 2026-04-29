package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.ChooseContactsPersonnelActivity;
import com.fanzhou.p295ui.WebClient;
import com.google.gson.Gson;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHOOSE_STRUCTURE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23224d extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85690k = 65330;

    /* renamed from: l */
    public static final int f85691l = 65331;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0168  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m93106G(JSONObject jsonObject) {
        ArrayList arrayList;
        boolean z11;
        Intent intent;
        Intent intent2 = new Intent(this.f84530a, (Class<?>) ChooseContactsPersonnelActivity.class);
        Bundle bundle = new Bundle();
        C38006a.m156581c(new ArrayList());
        bundle.putParcelableArrayList("selectedDeptItems", new ArrayList<>());
        bundle.putInt("NEWJSP", 1);
        int iOptInt = jsonObject.optInt("multiple", 0);
        int iOptInt2 = jsonObject.optInt("chooseDept", 0);
        int iOptInt3 = jsonObject.optInt("isShowSelAll", 0);
        boolean z12 = iOptInt == 1;
        boolean z13 = iOptInt2 == 1;
        int iOptInt4 = jsonObject.optInt("deptType", 0);
        int iOptInt5 = jsonObject.optInt("functionalDept", 0);
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("userIds");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int i11 = 0;
            while (i11 < jSONArrayOptJSONArray.length()) {
                int iOptInt6 = jSONArrayOptJSONArray.optInt(i11);
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setPuid(iOptInt6 + "");
                arrayList2.add(contactPersonInfo);
                i11++;
                z12 = z12;
            }
        }
        boolean z14 = z12;
        if (arrayList2.size() > 0) {
            C38006a.m156581c(arrayList2);
        }
        JSONArray jSONArrayOptJSONArray2 = jsonObject.optJSONArray("chatIds");
        if (jSONArrayOptJSONArray2 != null) {
            arrayList = new ArrayList();
            for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                int iOptInt7 = jSONArrayOptJSONArray2.optInt(i12);
                ConversationInfo conversationInfo = new ConversationInfo();
                conversationInfo.setId(iOptInt7 + "");
                arrayList.add(conversationInfo);
            }
        } else {
            arrayList = null;
        }
        int iOptInt8 = jsonObject.optInt("showChatGroup", 0);
        int iOptInt9 = jsonObject.optInt("chooseChatGroup", 0);
        boolean z15 = z13;
        int iOptInt10 = jsonObject.optInt("choosePerson", 1);
        ArrayList arrayList3 = arrayList;
        if (iOptInt4 != 2) {
            z11 = true;
            if (iOptInt4 != 1) {
                bundle.putBoolean("onlyChoicePerson", false);
            }
            int i13 = C10883e.f36869n;
            if (z14) {
                i13 = C10883e.f36871o;
            } else if (z15) {
                i13 = C10883e.f36867m;
            }
            bundle.putString("fid_mu", jsonObject.optString("fid", ""));
            bundle.putString("topTitle", jsonObject.optString("fidName", ""));
            bundle.putString(Constants.KEY_SERVICE_ID, jsonObject.optString(Constants.KEY_SERVICE_ID, ""));
            bundle.putInt("functionalDept", iOptInt5);
            bundle.putInt(C10883e.f36843a, i13);
            bundle.putInt("showChatGroup", iOptInt8);
            bundle.putInt("chooseChatGroup", iOptInt9);
            bundle.putInt("choosePerson", iOptInt10);
            bundle.putInt("isShowSelAll", iOptInt3);
            if (arrayList3 != null || arrayList3.isEmpty()) {
                intent = intent2;
            } else {
                intent = intent2;
                intent.putExtra("selectedChatItems", arrayList3);
            }
            intent.putExtras(bundle);
            m91910k().startActivityForResult(intent, 65330);
        }
        z11 = true;
        bundle.putBoolean("onlyChoicePerson", z11);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        int i132 = C10883e.f36869n;
        if (z14) {
        }
        bundle.putString("fid_mu", jsonObject.optString("fid", ""));
        bundle.putString("topTitle", jsonObject.optString("fidName", ""));
        bundle.putString(Constants.KEY_SERVICE_ID, jsonObject.optString(Constants.KEY_SERVICE_ID, ""));
        bundle.putInt("functionalDept", iOptInt5);
        bundle.putInt(C10883e.f36843a, i132);
        bundle.putInt("showChatGroup", iOptInt8);
        bundle.putInt("chooseChatGroup", iOptInt9);
        bundle.putInt("choosePerson", iOptInt10);
        bundle.putInt("isShowSelAll", iOptInt3);
        if (arrayList3 != null) {
            intent = intent2;
        }
        intent.putExtras(bundle);
        m91910k().startActivityForResult(intent, 65330);
    }

    public C23224d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65330 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            try {
                JSONObject jSONObject = new JSONObject();
                Gson gsonM166798a = C41243d.m166798a();
                if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<ContactPersonInfo> it = parcelableArrayListExtra.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(new JSONObject(gsonM166798a.m107913D(it.next())));
                    }
                    jSONObject.put("personList", jSONArray);
                }
                if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = parcelableArrayListExtra2.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put(new JSONObject(gsonM166798a.m107913D((ContactsDepartmentInfo) it2.next())));
                    }
                    jSONObject.put("deptList", jSONArray2);
                }
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedChatGroupItems");
                if (parcelableArrayListExtra3 != null && !parcelableArrayListExtra3.isEmpty()) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = parcelableArrayListExtra3.iterator();
                    while (it3.hasNext()) {
                        jSONArray3.put(new JSONObject(gsonM166798a.m107913D((AttChatGroup) it3.next())));
                    }
                    jSONObject.put("chatGroupList", jSONArray3);
                }
                if (jSONObject.length() > 0) {
                    m91917r("CLIENT_CHOOSE_CONTACT_RESULT", jSONObject.toString());
                    return;
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (requestCode == 65331 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedDeptItems");
            try {
                JSONObject jSONObject2 = new JSONObject();
                Gson gsonM166798a2 = C41243d.m166798a();
                if (parcelableArrayListExtra4 != null && !parcelableArrayListExtra4.isEmpty()) {
                    JSONArray jSONArray4 = new JSONArray();
                    Iterator it4 = parcelableArrayListExtra4.iterator();
                    while (it4.hasNext()) {
                        jSONArray4.put(new JSONObject(gsonM166798a2.m107913D((ContactsDepartmentInfo) it4.next())));
                    }
                    jSONObject2.put("deptList", jSONArray4);
                }
                if (jSONObject2.length() > 0) {
                    m91917r("CLIENT_CHOOSE_CONTACT_RESULT", jSONObject2.toString());
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            m91913n();
            m93106G(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
