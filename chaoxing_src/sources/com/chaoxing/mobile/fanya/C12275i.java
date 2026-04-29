package com.chaoxing.mobile.fanya;

import com.baidu.platform.comapi.UIMsg;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.group.dao.C14164z;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12275i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.i$b */
    public static class b {

        /* renamed from: a */
        public static C12275i f42196a = new C12275i();
    }

    /* renamed from: b */
    public void m47385b(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt != 1) {
                result.setMessage(jSONObject.optString("msg"));
                return;
            }
            result.setStatus(iOptInt);
            ClassManageInfo classManageInfo = new ClassManageInfo();
            classManageInfo.setStudentCount(jSONObject.optInt("studentCount"));
            classManageInfo.setReview(jSONObject.optInt(ChapterDetailActivity.f21982S));
            classManageInfo.setAlertClazzDetail(jSONObject.optInt("alertClazzDetail"));
            classManageInfo.setClsInviteCodeImg(jSONObject.optString("clsInviteCodeImg"));
            classManageInfo.setAddStudentBycouseSet(jSONObject.optInt("addStudentBycouseSet"));
            classManageInfo.setEnableInvitecode(jSONObject.optInt("enableInvitecode"));
            classManageInfo.setIsMoreStudet(jSONObject.optInt("isMoreStudet"));
            classManageInfo.setClsInviteCode(jSONObject.optString("clsInviteCode"));
            classManageInfo.setClazzName(jSONObject.optString("clazzName"));
            classManageInfo.setGroupPower(jSONObject.optInt("groupPower"));
            classManageInfo.setIsretire(jSONObject.optInt("isretire"));
            classManageInfo.setHideRetire(jSONObject.optInt("hideRetire"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("group");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                    if (jSONObject2 != null) {
                        ClassManageGroup classManageGroup = new ClassManageGroup();
                        classManageGroup.setGroupId(jSONObject2.optInt("groupId"));
                        classManageGroup.setGroupName(jSONObject2.optString(C14164z.f48667f));
                        classManageGroup.setGroupStudentCount(jSONObject2.optInt("groupStudentCount"));
                        arrayList.add(classManageGroup);
                    }
                }
            }
            classManageInfo.setGroup(arrayList);
            result.setData(classManageInfo);
            result.setMessage(jSONObject.optString("msg"));
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage("解析数据失败");
        }
    }

    /* renamed from: e */
    public void m47388e(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt != 1) {
                result.setMessage(jSONObject.optString("msg"));
                return;
            }
            result.setStatus(iOptInt);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("groupPlanList");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                        if (jSONObject2 != null) {
                            ClazzGroupPlan clazzGroupPlan = new ClazzGroupPlan();
                            clazzGroupPlan.setCopyGroupPlan(jSONObject2.optString("copyGroupPlan"));
                            clazzGroupPlan.setCancelDefaultPlan(jSONObject2.optString("cancelDefaultPlan"));
                            clazzGroupPlan.setDeleteGroupPlan(jSONObject2.optString("deleteGroupPlan"));
                            clazzGroupPlan.setGroupPlanName(jSONObject2.optString("groupPlanName"));
                            clazzGroupPlan.setGroupPlanId(jSONObject2.optString("groupPlanId"));
                            clazzGroupPlan.setDefaultPlan(jSONObject2.optString("defaultPlan"));
                            clazzGroupPlan.setRenameGroupPlan(jSONObject2.optString("renameGroupPlan"));
                            arrayList.add(clazzGroupPlan);
                        }
                    }
                }
                result.setData(arrayList);
            }
            result.setMessage(jSONObject.optString("msg"));
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage("解析数据失败");
        }
    }

    public C12275i() {
    }

    /* renamed from: a */
    public static C12275i m47384a() {
        return b.f42196a;
    }

    /* renamed from: c */
    public void m47386c(Result result, String name) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            boolean zOptBoolean = jSONObject.optBoolean("status");
            String strOptString = jSONObject.optString("msg");
            result.setMessage(strOptString);
            if (zOptBoolean) {
                ClassManageGroup classManageGroup = new ClassManageGroup();
                classManageGroup.setGroupId(jSONObject.optLong("id"));
                classManageGroup.setGroupName(name);
                result.setData(classManageGroup);
                result.setStatus(1);
                if (C26117w.m106867s(strOptString)) {
                    result.setMessage("操作成功");
                    return;
                }
                return;
            }
            result.setStatus(0);
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(UIMsg.UI_TIP_DATA_ANALYSIS_FAILD);
        }
    }

    /* renamed from: d */
    public void m47387d(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            boolean zOptBoolean = jSONObject.optBoolean("status");
            String strOptString = jSONObject.optString("msg");
            result.setMessage(strOptString);
            if (zOptBoolean) {
                result.setStatus(1);
                if (C26117w.m106867s(strOptString)) {
                    result.setMessage("操作成功");
                    return;
                }
                return;
            }
            result.setStatus(0);
        } catch (Exception e11) {
            result.setStatus(0);
            result.setMessage(UIMsg.UI_TIP_DATA_ANALYSIS_FAILD);
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m47389f(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            result.setMessage(strOptString);
            if (iOptInt == 1) {
                result.setStatus(iOptInt);
                if (C26117w.m106867s(strOptString)) {
                    result.setMessage("操作成功");
                    return;
                }
                return;
            }
            result.setMessage(jSONObject.optString("errorMsg"));
            result.setStatus(0);
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(UIMsg.UI_TIP_DATA_ANALYSIS_FAILD);
        }
    }
}
