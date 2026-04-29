package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import com.chaoxing.fanya.aphone.p212ui.course.CourseTopicLabel;
import com.chaoxing.fanya.common.model.LiveStatus;
import com.chaoxing.fanya.common.model.StudentMission;
import com.chaoxing.fanya.common.model.StudentMissionData;
import com.chaoxing.fanya.common.model.StudentMissionGroup;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11584j0 {
    /* renamed from: a */
    public final List<StudentMissionData> m44549a(List<StudentMission> missions, List<StudentMissionGroup> groups) {
        ArrayList arrayList = new ArrayList();
        if (missions != null && missions.size() > 0) {
            for (StudentMissionGroup studentMissionGroup : groups) {
                StudentMissionData studentMissionData = new StudentMissionData();
                studentMissionData.setGroup(studentMissionGroup);
                ArrayList arrayList2 = new ArrayList();
                for (StudentMission studentMission : missions) {
                    if (studentMissionGroup.getId() == studentMission.getGroupId()) {
                        arrayList2.add(studentMission);
                    }
                }
                studentMissionData.setChildList(arrayList2);
                arrayList.add(studentMissionData);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Result m44550b(String ss2) {
        Result result = new Result();
        if (C26117w.m106865q(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            int iOptInt = new JSONObject(ss2).optInt("status");
            result.setStatus(1);
            result.setData(Integer.valueOf(iOptInt));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }

    /* renamed from: c */
    public Result m44551c(String ss2) {
        Result result = new Result();
        if (C26117w.m106867s(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            LiveStatus liveStatus = (LiveStatus) C41243d.m166798a().m107935r(ss2, LiveStatus.class);
            result.setStatus(1);
            result.setData(liveStatus);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }

    /* renamed from: d */
    public Result m44552d(String ss2) {
        Result result = new Result();
        if (C26117w.m106865q(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            int iOptInt = jSONObject.optInt("status");
            int iOptInt2 = jSONObject.optInt("islook");
            result.setStatus(iOptInt);
            result.setData(Integer.valueOf(iOptInt2));
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }

    /* renamed from: e */
    public Result m44553e(String rawData) {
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

    /* renamed from: f */
    public Result m44554f(String ss2) {
        Result result = new Result();
        if (C26117w.m106867s(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("errorMsg");
            result.setStatus(iOptInt);
            result.setRawData(ss2);
            result.setMessage(strOptString);
            if (iOptInt == 1) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("activeList");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("groupList");
                Gson gsonM166798a = C41243d.m166798a();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    arrayList.add((StudentMission) gsonM166798a.m107935r(jSONArrayOptJSONArray.optJSONObject(i11).toString(), StudentMission.class));
                }
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        arrayList2.add((StudentMissionGroup) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.optJSONObject(i12).toString(), StudentMissionGroup.class));
                    }
                }
                result.setData(m44549a(arrayList, arrayList2));
            }
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }
}
