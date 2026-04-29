package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import ax.C2815a;
import com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11561c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.c$a */
    public class a extends C2815a<List<ClassTask>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.c$b */
    public class b extends C2815a<List<TaskGroup>> {
        public b() {
        }
    }

    /* renamed from: a */
    public final List<MissionListData> m44319a(List<Attachment> list, List<MissionGroup> taskList) {
        ArrayList arrayList = new ArrayList();
        for (MissionGroup missionGroup : taskList) {
            MissionListData missionListData = new MissionListData();
            missionListData.setMissionGroup(missionGroup);
            ArrayList arrayList2 = new ArrayList();
            for (Attachment attachment : list) {
                AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                if (att_chat_course != null && C26117w.m106852d(missionGroup.getId(), att_chat_course.getPlanId())) {
                    arrayList2.add(attachment);
                }
            }
            missionListData.setMissionList(arrayList2);
            arrayList.add(missionListData);
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List<ClassTaskItem> m44321c(List<TaskGroup> listGroup) {
        ArrayList arrayList = new ArrayList();
        for (TaskGroup taskGroup : listGroup) {
            ClassTaskItem classTaskItem = new ClassTaskItem();
            classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
            classTaskItem.setTaskGroup(taskGroup);
            arrayList.add(classTaskItem);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final void m44322d(List<TaskGroup> listGroup, List<ClassTask> list, List<ClassTask> tempList, List<ClassTaskItem> groupList, List<ClassTaskItem> statusList, int status) {
        for (TaskGroup taskGroup : listGroup) {
            ClassTaskItem classTaskItem = new ClassTaskItem();
            classTaskItem.setGroups(listGroup);
            classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
            classTaskItem.setTaskGroup(taskGroup);
            if (status == 0) {
                groupList.add(classTaskItem);
            }
            for (ClassTask classTask : list) {
                ClassTaskItem classTaskItem2 = new ClassTaskItem();
                classTaskItem2.setGroups(listGroup);
                classTaskItem2.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                classTaskItem2.setClassTask(classTask);
                if (classTask.getPlanId() == taskGroup.getId() && classTask.getStatus() == status) {
                    if (status == 0) {
                        taskGroup.getUnStartList().add(classTaskItem2);
                        classTaskItem.setFold(false);
                    } else if (status == 1) {
                        taskGroup.getStartList().add(classTaskItem2);
                        classTaskItem.setFold(false);
                    } else {
                        taskGroup.getEndList().add(classTaskItem2);
                        classTaskItem.setFold(false);
                    }
                    if (!statusList.contains(classTaskItem)) {
                        statusList.add(classTaskItem);
                    }
                    statusList.add(classTaskItem2);
                    tempList.remove(classTask);
                }
            }
        }
    }

    /* renamed from: e */
    public final List<ClassTaskItem> m44323e(int status, List<ClassTask> list) {
        ArrayList arrayList = new ArrayList();
        for (ClassTask classTask : list) {
            if (classTask.getStatus() == status) {
                ClassTaskItem classTaskItem = new ClassTaskItem();
                classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                classTaskItem.setClassTask(classTask);
                arrayList.add(classTaskItem);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public Result<List<ContactPersonInfo>> m44324f(String ss2) {
        Result<List<ContactPersonInfo>> result = new Result<>();
        result.setStatus(0);
        if (!C26117w.m106865q(ss2)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0).optJSONObject("person");
                    C22775j0.m91371j(C8104e.m30969l().m30979m(), "count", jSONObjectOptJSONObject.optString("count"));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("data");
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setName(jSONObjectOptJSONObject2.optString("username"));
                        contactPersonInfo.setPuid(jSONObjectOptJSONObject2.optString("userid"));
                        contactPersonInfo.setPic(jSONObjectOptJSONObject2.optString("avatarurl"));
                        arrayList.add(contactPersonInfo);
                    }
                    result.setStatus(1);
                    result.setData(arrayList);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: g */
    public Result m44325g(String ss2) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(ss2)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt != 1) {
                String strOptString = jSONObject.optString("messages");
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
                return result;
            }
            TaskGroup taskGroup = new TaskGroup();
            String strOptString2 = jSONObject.optString("messages");
            String strOptString3 = jSONObject.optString("name");
            long jOptLong = jSONObject.optLong("id");
            taskGroup.setName(strOptString3);
            taskGroup.setId(jOptLong);
            result.setStatus(iOptInt);
            result.setMessage(strOptString2);
            result.setData(taskGroup);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: h */
    public Result m44326h(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("message");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: i */
    public Result m44327i(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("result");
            String strOptString2 = jSONObject.optString("message");
            result.setStatus(iOptInt);
            result.setMessage(strOptString2);
            result.setData(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: j */
    public Result m44328j(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                result.setMessage(jSONObject.optString("errorMsg"));
                result.setStatus(0);
                return result;
            }
            result.setMessage(jSONObject.optString("msg"));
            result.setStatus(1);
            result.setData((CourseTopicLabel.GroupRecentData) C0133a.m637b(jSONObject.optString("data"), CourseTopicLabel.GroupRecentData.class));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: k */
    public Result m44329k(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    result.setData((CloudObject) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CloudObject.class));
                    result.setStatus(1);
                    return result;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: l */
    public Result<List<MissionListData>> m44330l(String ss2) {
        Result<List<MissionListData>> result = new Result<>();
        result.setStatus(0);
        if (C26117w.m106867s(ss2)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            int iOptInt = jSONObject.optInt("status");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("taskList");
            ArrayList<Attachment> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                arrayList = C37914j.m156011c(jSONArrayOptJSONArray.toString());
            }
            if (jSONArrayOptJSONArray2 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    arrayList2.add((MissionGroup) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.getJSONObject(i11).toString(), MissionGroup.class));
                }
            }
            List<MissionListData> listM44319a = m44319a(arrayList, arrayList2);
            result.setStatus(iOptInt);
            result.setData(listM44319a);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: m */
    public Result m44331m(String ss2) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(ss2)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("messages");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: n */
    public Result m44332n(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                String strOptString = jSONObject.optString("errorMsg");
                result.setStatus(0);
                result.setMessage(strOptString);
                return result;
            }
            result.setStatus(1);
            result.setData((ClassTask) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), ClassTask.class));
            result.setStatus(1);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: o */
    public Result m44333o(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("message");
            result.setStatus(iOptInt);
            result.setMessage(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: p */
    public Result m44334p(String rawData) {
        Result result = new Result();
        result.setStatus(0);
        if (C26117w.m106865q(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                result.setMessage(jSONObject.optString("errorMsg"));
                result.setStatus(0);
                return result;
            }
            String strOptString = jSONObject.optString("msg");
            result.setRawData(rawData);
            result.setMessage(strOptString);
            result.setStatus(1);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("planList");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("data");
            List<ClassTask> arrayList = new ArrayList<>();
            List<TaskGroup> arrayList2 = new ArrayList<>();
            if (jSONArrayOptJSONArray2 != null) {
                arrayList = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray2.toString(), new a().m2969g());
            }
            if (jSONArrayOptJSONArray != null) {
                arrayList2 = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new b().m2969g());
            }
            result.setData(m44335q(arrayList, arrayList2));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: q */
    public final Map<Integer, List<ClassTaskItem>> m44335q(List<ClassTask> list, List<TaskGroup> listGroup) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        HashMap map = new HashMap();
        m44322d(listGroup, list, arrayList, arrayList5, arrayList4, 0);
        m44322d(listGroup, list, arrayList, arrayList5, arrayList2, 1);
        m44322d(listGroup, list, arrayList, arrayList5, arrayList3, 2);
        m44320b(arrayList, arrayList4, arrayList5, 0);
        m44320b(arrayList, arrayList2, arrayList5, 1);
        m44320b(arrayList, arrayList3, arrayList5, 2);
        map.put(C12264c.f42138o, arrayList4);
        map.put(C12264c.f42139p, arrayList2);
        map.put(C12264c.f42140q, arrayList3);
        map.put(C12264c.f42137n, arrayList5);
        return map;
    }

    /* renamed from: b */
    public final void m44320b(List<ClassTask> tempList, List<ClassTaskItem> statusList, List<ClassTaskItem> groupList, int status) {
        for (ClassTask classTask : tempList) {
            if (!groupList.isEmpty()) {
                ClassTaskItem classTaskItem = groupList.get(0);
                if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP && classTask.getStatus() == status) {
                    ClassTaskItem classTaskItem2 = new ClassTaskItem();
                    classTaskItem2.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                    classTaskItem2.setClassTask(classTask);
                    statusList.add(classTaskItem2);
                    if (status == 0) {
                        classTaskItem.getTaskGroup().getUnStartList().add(classTaskItem2);
                    } else if (status == 1) {
                        classTaskItem.getTaskGroup().getStartList().add(classTaskItem2);
                    } else {
                        classTaskItem.getTaskGroup().getEndList().add(classTaskItem2);
                    }
                    classTaskItem.setFold(false);
                }
            } else {
                return;
            }
        }
    }
}
