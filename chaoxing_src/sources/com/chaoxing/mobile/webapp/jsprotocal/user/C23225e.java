package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.p295ui.WebClient;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLINET_SELECT_PERSON")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23225e extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85692k = 65299;

    /* renamed from: G */
    public final void m93107G(JSONObject jsonObject) {
        DataHolder dataHolderM31235r = DataHolder.m31235r((LifecycleOwner) this.f84530a, JSONObject.class);
        Bundle bundle = new Bundle();
        dataHolderM31235r.m31239k(jsonObject).m31238j(true);
        bundle.putString(SelectPersonFragment.f36769E, dataHolderM31235r.m31237g());
        C8107h.m31048c(this.f84530a, SelectPersonFragment.class, bundle, 65299);
    }

    public C23225e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        SelPersonInfo selPersonInfo;
        if (requestCode == 65299 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra(SelectPersonFragment.f36769E);
            if (!TextUtils.isEmpty(stringExtra) && (selPersonInfo = (SelPersonInfo) DataHolder.m31229e(stringExtra, SelPersonInfo.class).m31236f()) != null) {
                SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = selPersonInfo.list_person;
                SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj2 = selPersonInfo.list_dept;
                SelPersonInfo.ArrayListObj<Clazz> arrayListObj3 = selPersonInfo.list_clazz;
                SelPersonInfo.ArrayListObj<Group> arrayListObj4 = selPersonInfo.list_group;
                SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
                try {
                    JSONObject jSONObject = new JSONObject();
                    C41243d.m166798a();
                    if (arrayListObj != null && !arrayListObj.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<ContactPersonInfo> it = arrayListObj.iterator();
                        while (it.hasNext()) {
                            ContactPersonInfo next = it.next();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", next.getName());
                            jSONObject2.put("pic", next.getPic());
                            jSONObject2.put("puid", next.getPuid());
                            jSONArray.put(jSONObject2);
                        }
                        jSONObject.put("personList", jSONArray);
                    }
                    if (arrayListObj2 != null && !arrayListObj2.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<ContactsDepartmentInfo> it2 = arrayListObj2.iterator();
                        while (it2.hasNext()) {
                            ContactsDepartmentInfo next2 = it2.next();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("id", next2.getId());
                            jSONObject3.put("name", next2.getName());
                            jSONObject3.put("custom", next2.getCustom());
                            jSONArray2.put(jSONObject3);
                        }
                        jSONObject.put("deptList", jSONArray2);
                    }
                    if (arrayListObj3 != null && !arrayListObj3.isEmpty()) {
                        JSONArray jSONArray3 = new JSONArray();
                        Iterator<Clazz> it3 = arrayListObj3.iterator();
                        while (it3.hasNext()) {
                            Clazz next3 = it3.next();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("id", next3.f23564id);
                            Course course = next3.course;
                            if (course != null) {
                                jSONObject4.put("courseId", course.f23564id);
                            }
                            jSONObject4.put("name", next3.name);
                            jSONArray3.put(jSONObject4);
                        }
                        jSONObject.put("clazzList", jSONArray3);
                    }
                    if (arrayListObj4 != null && !arrayListObj4.isEmpty()) {
                        JSONArray jSONArray4 = new JSONArray();
                        Iterator<Group> it4 = arrayListObj4.iterator();
                        while (it4.hasNext()) {
                            Group next4 = it4.next();
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("id", next4.getId());
                            jSONObject5.put("name", next4.getName());
                            jSONObject5.put("bbsid", next4.getBbsid());
                            if (next4.getLogo_img() != null) {
                                jSONObject5.put("pic", next4.getLogo_img().getImgUrl());
                            }
                            jSONArray4.put(jSONObject5);
                        }
                        jSONObject.put("groupList", jSONArray4);
                    }
                    if (arrayListObj5 != null && !arrayListObj5.isEmpty()) {
                        JSONArray jSONArray5 = new JSONArray();
                        Iterator<AttChatGroup> it5 = arrayListObj5.iterator();
                        while (it5.hasNext()) {
                            AttChatGroup next5 = it5.next();
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("id", next5.getGroupId());
                            jSONObject6.put("name", next5.getGroupName());
                            if (next5.getListPic() != null && !next5.getListPic().isEmpty()) {
                                JSONArray jSONArray6 = new JSONArray();
                                for (int i11 = 0; i11 < next5.getListPic().size(); i11++) {
                                    jSONArray6.put(next5.getListPic().get(i11));
                                }
                                jSONObject6.put("avatar", jSONArray6);
                            }
                            jSONArray5.put(jSONObject6);
                        }
                        jSONObject.put("chatGroupList", jSONArray5);
                    }
                    if (jSONObject.length() > 0) {
                        m91916q(jSONObject.toString());
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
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
            m93107G(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
