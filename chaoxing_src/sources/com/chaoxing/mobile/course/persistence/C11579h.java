package com.chaoxing.mobile.course.persistence;

import ax.C2815a;
import com.chaoxing.libhtmleditor.bean.EditorDataInfo;
import com.chaoxing.mobile.fanya.GroupActiveData;
import com.chaoxing.mobile.fanya.MissionTask;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11579h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.h$a */
    public class a extends C2815a<ArrayList<EditorDataInfo>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.h$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f39626a;

        /* renamed from: b */
        public final /* synthetic */ Class f39627b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f39626a = val$args;
            this.f39627b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f39626a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f39627b;
        }
    }

    /* renamed from: i */
    public static ParameterizedType m44468i(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: a */
    public Result m44469a(String rawData) {
        Result result = new Result();
        try {
            result.setRawData(rawData);
            result.setStatus(0);
            if (C33960f.m137129e(rawData)) {
                return result;
            }
            TData tData = (TData) C41243d.m166798a().m107936s(rawData, m44468i(TData.class, new a().m2969g()));
            if (tData == null) {
                result.setStatus(0);
                return result;
            }
            result.setData(tData);
            result.setStatus(1);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: b */
    public Result m44470b(int type, String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (!C33960f.m137129e(rawData)) {
            if (type == 1) {
                try {
                    JSONObject jSONObject = new JSONObject(rawData);
                    int iOptInt = jSONObject.optInt("result");
                    String strOptString = jSONObject.optString("msg");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (iOptInt != 1) {
                        result.setStatus(0);
                        result.setMessage(strOptString);
                        return result;
                    }
                    MissionTask missionTask = (MissionTask) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), MissionTask.class);
                    result.setStatus(1);
                    result.setMessage(strOptString);
                    result.setData(missionTask);
                    return result;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(rawData);
                    int iOptInt2 = jSONObject2.optInt("status");
                    String strOptString2 = jSONObject2.optString("messages");
                    if (iOptInt2 != 1) {
                        result.setStatus(0);
                        result.setMessage(strOptString2);
                        return result;
                    }
                    MissionTask missionTask2 = (MissionTask) C41243d.m166798a().m107935r(rawData, MissionTask.class);
                    result.setStatus(1);
                    result.setMessage(strOptString2);
                    result.setData(missionTask2);
                    return result;
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
        }
        return result;
    }

    /* renamed from: c */
    public Result m44471c(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (!C33960f.m137129e(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                if (jSONObject.optInt("result") == 1) {
                    String strOptString = jSONObject.optString("data");
                    if (!C26117w.m106865q(strOptString)) {
                        result.setData((MissionTask) C41243d.m166798a().m107935r(strOptString, MissionTask.class));
                        result.setStatus(1);
                        return result;
                    }
                } else if (C26117w.m106865q(jSONObject.optString("errorMsg"))) {
                    result.setStatus(0);
                    result.setMessage("获取任务出错");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: d */
    public Result m44472d(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("messages");
            if (iOptInt != 1) {
                result.setStatus(0);
                result.setMessage(strOptString);
                return result;
            }
            MissionTask missionTask = (MissionTask) C41243d.m166798a().m107935r(rawData, MissionTask.class);
            result.setStatus(1);
            result.setMessage(strOptString);
            result.setData(missionTask);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: e */
    public Result m44473e(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            boolean zOptBoolean = jSONObject.optBoolean("status", false);
            String strOptString = jSONObject.optString("msg");
            if (C26117w.m106865q(strOptString)) {
                strOptString = "保存失败";
            }
            if (zOptBoolean) {
                result.setMessage("保存成功");
                result.setStatus(1);
                return result;
            }
            result.setStatus(0);
            result.setMessage(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: f */
    public Result m44474f(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (iOptInt != 1) {
                String strOptString2 = jSONObject.optString("errorMsg");
                result.setStatus(0);
                result.setMessage(strOptString2);
                return result;
            }
            GroupActiveData groupActiveData = (GroupActiveData) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), GroupActiveData.class);
            if (groupActiveData == null) {
                groupActiveData = new GroupActiveData();
                groupActiveData.setMessage("保存成功");
            }
            result.setStatus(1);
            result.setMessage(strOptString);
            result.setData(groupActiveData);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: g */
    public Result m44475g(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (!C33960f.m137129e(rawData)) {
            try {
                SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
                if (simpleData != null) {
                    if (simpleData.getResult() == 1) {
                        result.setStatus(1);
                        result.setMessage(simpleData.getMsg());
                        return result;
                    }
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                result.setStatus(0);
                return result;
            }
        }
        return result;
    }

    /* renamed from: h */
    public Result m44476h(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("messages");
            if (iOptInt == 1) {
                result.setStatus(1);
                result.setMessage(strOptString);
                return result;
            }
            result.setStatus(0);
            result.setMessage(strOptString);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }
}
