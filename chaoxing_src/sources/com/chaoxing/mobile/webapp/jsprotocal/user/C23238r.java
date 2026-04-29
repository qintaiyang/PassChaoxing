package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.fanya.p229ui.HomeworkStudentsFragment;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.p239ui.SelReceiverModuleActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.ChooseContactsPersonnelActivity;
import com.chaoxing.study.contacts.p267ui.ContactsPersonActivity;
import com.chaoxing.study.contacts.p267ui.GroupMemberActivity;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26115u;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHOOSE_ALLTYPE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23238r extends AbstractC22898a {

    /* renamed from: J */
    public static final int f85710J = 65299;

    /* renamed from: K */
    public static final int f85711K = 1;

    /* renamed from: L */
    public static final int f85712L = 2;

    /* renamed from: M */
    public static final int f85713M = 4;

    /* renamed from: N */
    public static final int f85714N = 3;

    /* renamed from: A */
    public String f85715A;

    /* renamed from: B */
    public String f85716B;

    /* renamed from: C */
    public String f85717C;

    /* renamed from: D */
    public int f85718D;

    /* renamed from: E */
    public int f85719E;

    /* renamed from: F */
    public int f85720F;

    /* renamed from: G */
    public int f85721G;

    /* renamed from: H */
    public int f85722H;

    /* renamed from: I */
    public int f85723I;

    /* renamed from: k */
    public int f85724k;

    /* renamed from: l */
    public int f85725l;

    /* renamed from: m */
    public int f85726m;

    /* renamed from: n */
    public int f85727n;

    /* renamed from: o */
    public int f85728o;

    /* renamed from: p */
    public int f85729p;

    /* renamed from: q */
    public int f85730q;

    /* renamed from: r */
    public int f85731r;

    /* renamed from: s */
    public int f85732s;

    /* renamed from: t */
    public int f85733t;

    /* renamed from: u */
    public int f85734u;

    /* renamed from: v */
    public String f85735v;

    /* renamed from: w */
    public String f85736w;

    /* renamed from: x */
    public String f85737x;

    /* renamed from: y */
    public JSONObject f85738y;

    /* renamed from: z */
    public String f85739z;

    /* renamed from: G */
    public final void m93128G() {
        if (this.f85728o == 1 && !C26115u.m106829l(this.f85715A)) {
            m93134M(this.f85715A);
            return;
        }
        if (this.f85727n == 1 && !C26115u.m106829l(this.f85716B) && C26103i.m106649t(this.f85717C) > 0) {
            m93130I(this.f85717C, this.f85716B);
            return;
        }
        if (this.f85727n == 1 && !C26115u.m106829l(this.f85716B) && C26103i.m106649t(this.f85717C) <= 0) {
            m93129H(this.f85716B);
            return;
        }
        if (this.f85724k == 1 && C26103i.m106649t(this.f85735v) > 0 && C26103i.m106649t(this.f85739z) <= 0) {
            m93131J();
            return;
        }
        if (this.f85724k == 1 && C26103i.m106649t(this.f85735v) > 0 && C26103i.m106649t(this.f85739z) > 0) {
            m93132K();
            return;
        }
        if (this.f85726m == 1 && C26103i.m106649t(this.f85735v) == -1 && C26103i.m106649t(this.f85739z) > 0) {
            m93133L();
            return;
        }
        if (this.f85725l == 1 && C26103i.m106649t(this.f85735v) > 0 && C26103i.m106649t(this.f85737x) == 0 && C26103i.m106649t(this.f85739z) <= 0) {
            m93135N();
            return;
        }
        if (this.f85725l == 1 && C26103i.m106649t(this.f85735v) > 0 && C26103i.m106649t(this.f85737x) != 0 && C26103i.m106649t(this.f85739z) <= 0) {
            m93136O();
        } else {
            if (this.f85725l != 1 || C26103i.m106649t(this.f85735v) <= 0 || C26103i.m106649t(this.f85737x) == 0 || C26103i.m106649t(this.f85739z) <= 0) {
                return;
            }
            m93137P();
        }
    }

    /* renamed from: H */
    public final void m93129H(String courseId) {
        Intent intent = new Intent(m91909j(), (Class<?>) SelClazzReceiverActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseId", courseId);
        if (this.f85720F == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        if (this.f85723I == 1) {
            bundle.putBoolean("choosePersonisShow", true);
        } else {
            bundle.putBoolean("choosePersonisShow", false);
        }
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 3);
    }

    /* renamed from: I */
    public final void m93130I(String classId, String courseId) {
        Intent intent = new Intent(m91909j(), (Class<?>) FragmentContainerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("clazzid", classId);
        bundle.putString("courseid", courseId);
        if (this.f85723I == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        intent.putExtras(bundle);
        intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, HomeworkStudentsFragment.class.getName());
        this.f84530a.startActivityForResult(intent, 3);
    }

    /* renamed from: J */
    public final void m93131J() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ContactsPersonActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.putString("topTitle", this.f85736w);
        bundle.putString("fid_mu", this.f85735v);
        if (this.f85719E == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 4);
    }

    /* renamed from: K */
    public final void m93132K() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ContactsPersonActivity.class);
        Bundle bundle = new Bundle();
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setFid(this.f85735v);
        contactsDepartmentInfo.setName(this.f85736w);
        contactsDepartmentInfo.setId(this.f85739z);
        if (this.f85719E == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        bundle.putParcelable("dept", contactsDepartmentInfo);
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 4);
    }

    /* renamed from: L */
    public final void m93133L() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ContactsPersonActivity.class);
        Bundle bundle = new Bundle();
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setFid("-1");
        contactsDepartmentInfo.setName(this.f85736w);
        contactsDepartmentInfo.setId(this.f85739z);
        if (this.f85719E == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        bundle.putParcelable("dept", contactsDepartmentInfo);
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 4);
    }

    /* renamed from: M */
    public final void m93134M(String bbsid) {
        Group group = new Group();
        group.setBbsid(bbsid);
        if (TextUtils.isEmpty(this.f85736w)) {
            group.setName("");
        } else {
            group.setName(this.f85736w);
        }
        Intent intent = new Intent(this.f84530a, (Class<?>) GroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", TextUtils.isEmpty(group.getId()) ? "" : group.getId());
        bundle.putParcelable("group", group);
        bundle.putString("groupTitle", group.getName());
        bundle.putBoolean("choiceModel", true);
        if (this.f85723I == 1) {
            bundle.putBoolean("choosePersonisShow", true);
        } else {
            bundle.putBoolean("choosePersonisShow", false);
        }
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 1);
    }

    /* renamed from: N */
    public final void m93135N() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ChooseContactsPersonnelActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("fid_mu", this.f85735v);
        bundle.putString("topTitle", this.f85736w);
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 2);
    }

    /* renamed from: O */
    public final void m93136O() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ChooseContactsPersonnelActivity.class);
        Bundle bundle = new Bundle();
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setFid(this.f85735v);
        contactsDepartmentInfo.setName(this.f85736w);
        contactsDepartmentInfo.setServiceId(this.f85737x);
        if (this.f85718D == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        bundle.putParcelable("dept", contactsDepartmentInfo);
        bundle.putString("fid_mu", this.f85735v);
        bundle.putString("topTitle", this.f85736w);
        bundle.putString(Constants.KEY_SERVICE_ID, this.f85737x);
        bundle.putInt("functionalDept", this.f85733t);
        bundle.putInt("showChatGroup", this.f85729p);
        bundle.putInt("chooseChatGroup", this.f85721G);
        bundle.putInt("choosePerson", this.f85723I);
        bundle.putInt("isShowSelAll", this.f85734u);
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 2);
    }

    /* renamed from: P */
    public final void m93137P() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ChooseContactsPersonnelActivity.class);
        Bundle bundle = new Bundle();
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setFid(this.f85735v);
        contactsDepartmentInfo.setName(this.f85736w);
        contactsDepartmentInfo.setServiceId(this.f85737x);
        contactsDepartmentInfo.setId(this.f85739z);
        if (this.f85718D == 1) {
            bundle.putBoolean("choiceMode", true);
        } else {
            bundle.putBoolean("choiceMode", false);
        }
        bundle.putString("fid_mu", this.f85735v);
        bundle.putString("topTitle", this.f85736w);
        bundle.putParcelable("dept", contactsDepartmentInfo);
        bundle.putString(Constants.KEY_SERVICE_ID, this.f85737x);
        bundle.putInt("functionalDept", this.f85733t);
        bundle.putInt("showChatGroup", this.f85729p);
        bundle.putInt("chooseChatGroup", this.f85721G);
        bundle.putInt("choosePerson", this.f85723I);
        bundle.putInt("isShowSelAll", this.f85734u);
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, 2);
    }

    /* renamed from: Q */
    public final void m93138Q(JSONObject jsonObject, String jsonValue) {
        Intent intent = new Intent();
        intent.putExtra("jsonValue", jsonValue);
        SelReceiverModuleActivity.m76960U5(this.f84530a, intent.getExtras(), 65299);
    }

    /* renamed from: R */
    public final void m93139R(SelPersonInfo selPersonInfo) {
        if (selPersonInfo != null) {
            SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = selPersonInfo.list_person;
            SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj2 = selPersonInfo.list_dept;
            SelPersonInfo.ArrayListObj<Clazz> arrayListObj3 = selPersonInfo.list_clazz;
            SelPersonInfo.ArrayListObj<Group> arrayListObj4 = selPersonInfo.list_group;
            SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
            SelPersonInfo.ArrayListObj<CommonReceiver> arrayListObj6 = selPersonInfo.list_common;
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
                        jSONObject3.put("fid", next2.getFid());
                        jSONObject3.put("name", next2.getName());
                        jSONObject3.put(Constants.KEY_SERVICE_ID, next2.getServiceId());
                        jSONObject3.put("type", next2.getNoticeReceiveType());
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
                if (arrayListObj6 != null && !arrayListObj6.isEmpty()) {
                    JSONArray jSONArray7 = new JSONArray();
                    Iterator<CommonReceiver> it6 = arrayListObj6.iterator();
                    while (it6.hasNext()) {
                        CommonReceiver next6 = it6.next();
                        JSONObject jSONObject7 = new JSONObject();
                        if (next6.getType() == 14) {
                            jSONObject7.put("id", next6.getId());
                            jSONObject7.put("name", next6.getName());
                        } else {
                            jSONObject7.put("id", next6.getExt());
                            jSONObject7.put("fid", next6.getId());
                            jSONObject7.put("name", next6.getName());
                        }
                        jSONArray7.put(jSONObject7);
                    }
                    jSONObject.put("structureList", jSONArray7);
                }
                if (jSONObject.length() > 0) {
                    m91917r("CLIENT_CHOOSE_ALLTYPE_RESULT", jSONObject.toString());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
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
            this.f85724k = jSONObject.optInt("showContact", 0);
            this.f85725l = jSONObject.optInt("showStructures", 0);
            this.f85726m = jSONObject.optInt("showTeam", 0);
            this.f85727n = jSONObject.optInt("showCourse", 0);
            this.f85728o = jSONObject.optInt("showGroup", 0);
            this.f85729p = jSONObject.optInt("showChatGroup", 0);
            this.f85730q = jSONObject.optInt("showMyFollower", 0);
            this.f85731r = jSONObject.optInt("showFollowerMy", 0);
            this.f85718D = jSONObject.optInt("chooseUnit", 0);
            this.f85719E = jSONObject.optInt("chooseDept", 0);
            this.f85720F = jSONObject.optInt("chooseClazz", 0);
            this.f85721G = jSONObject.optInt("chooseChatGroup", 0);
            this.f85722H = jSONObject.optInt("chooseGroup", 0);
            this.f85723I = jSONObject.optInt("choosePerson", 0);
            this.f85732s = jSONObject.optInt("multiple", 0);
            this.f85733t = jSONObject.optInt("functionalDept", 0);
            this.f85734u = jSONObject.optInt("isShowSelAll", 0);
            this.f85735v = jSONObject.optString("fid", "");
            this.f85736w = jSONObject.optString("name", "");
            this.f85737x = jSONObject.optString(Constants.KEY_SERVICE_ID, "");
            this.f85739z = jSONObject.optString("departmentId", "");
            this.f85715A = jSONObject.optString("bbsid", "");
            this.f85716B = jSONObject.optString("courseId", "");
            this.f85717C = jSONObject.optString("classId", "");
            m91913n();
            if (this.f85724k + this.f85725l + this.f85726m + this.f85727n + this.f85728o + this.f85729p + this.f85730q + this.f85731r >= 2) {
                m93138Q(jSONObject, value);
            } else {
                m93128G();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23238r(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65299) {
            if (resultCode == -1 && data != null) {
                m93139R((SelPersonInfo) data.getParcelableExtra(C33665n.f128666z));
                return;
            }
            return;
        }
        if (requestCode == 1) {
            if (resultCode == -1 && data != null) {
                SelPersonInfo selPersonInfo = new SelPersonInfo();
                ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = C38006a.m156580b(true);
                }
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedGroupItems");
                if (parcelableArrayListExtra2 != null) {
                    selPersonInfo.list_group.clear();
                    selPersonInfo.list_group.addAll(parcelableArrayListExtra2);
                }
                if (parcelableArrayListExtra != null) {
                    selPersonInfo.setPersonList(parcelableArrayListExtra, 0);
                }
                m93139R(selPersonInfo);
                return;
            }
            return;
        }
        if (requestCode == 3) {
            if (resultCode == -1 && data != null) {
                SelPersonInfo selPersonInfo2 = new SelPersonInfo();
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedClazzItems");
                if (parcelableArrayListExtra4 != null) {
                    selPersonInfo2.list_clazz.clear();
                    selPersonInfo2.list_clazz.addAll(parcelableArrayListExtra4);
                }
                if (parcelableArrayListExtra3 != null) {
                    selPersonInfo2.setPersonList(parcelableArrayListExtra3, 0);
                }
                m93139R(selPersonInfo2);
                return;
            }
            return;
        }
        if (requestCode == 2) {
            if (resultCode == -1 && data != null) {
                SelPersonInfo selPersonInfo3 = new SelPersonInfo();
                ArrayList<ContactPersonInfo> parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra5 == null) {
                    parcelableArrayListExtra5 = C38006a.m156580b(true);
                }
                ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedDeptItems");
                if (parcelableArrayListExtra5 != null || parcelableArrayListExtra6 != null) {
                    if (parcelableArrayListExtra5 != null) {
                        selPersonInfo3.setPersonList(parcelableArrayListExtra5, 0);
                    }
                    if (parcelableArrayListExtra6 != null) {
                        selPersonInfo3.setDepartmentInfoList(parcelableArrayListExtra6, true);
                    }
                    m93139R(selPersonInfo3);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 4 && resultCode == -1 && data != null) {
            SelPersonInfo selPersonInfo4 = new SelPersonInfo();
            ArrayList<ContactPersonInfo> parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra7 == null) {
                parcelableArrayListExtra7 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra7 != null || parcelableArrayListExtra8 != null) {
                if (parcelableArrayListExtra7 != null) {
                    selPersonInfo4.setPersonList(parcelableArrayListExtra7, 0);
                }
                if (parcelableArrayListExtra8 != null) {
                    selPersonInfo4.setDepartmentInfoList(parcelableArrayListExtra8, false);
                }
                m93139R(selPersonInfo4);
            }
        }
    }
}
