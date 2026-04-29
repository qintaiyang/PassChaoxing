package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import com.chaoxing.mobile.course.bean.DiscussionDetail;
import com.chaoxing.mobile.fanya.ClassTask;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11577g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.g$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f39621a;

        /* renamed from: b */
        public final /* synthetic */ Class f39622b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f39621a = val$args;
            this.f39622b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f39621a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f39622b;
        }
    }

    /* renamed from: d */
    public static void m44459d(Result result, Class dataModel) {
        try {
            Data1 data1 = (Data1) C41243d.m166798a().m107936s(result.getRawData(), m44460g(Data1.class, dataModel));
            if (data1 != null) {
                if (data1.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(data1.getErrorMsg());
                } else {
                    if (data1.getData() == null) {
                        result.setStatus(0);
                        return;
                    }
                    result.setStatus(1);
                    result.setData(data1.getData());
                    result.setMessage(data1.getMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
        }
    }

    /* renamed from: g */
    public static ParameterizedType m44460g(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    /* renamed from: a */
    public Result m44461a(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(0);
                return result;
            }
            DiscussionDetail discussionDetail = (DiscussionDetail) C0133a.m637b(jSONObject.optJSONObject("data").toString(), DiscussionDetail.class);
            result.setStatus(1);
            result.setData(discussionDetail);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: b */
    public Result m44462b(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(0);
                return result;
            }
            DiscussionDetail discussionDetail = (DiscussionDetail) C0133a.m637b(jSONObject.optJSONObject("data").toString(), DiscussionDetail.class);
            result.setStatus(1);
            result.setData(discussionDetail);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: c */
    public Result m44463c(String rawData) {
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

    /* renamed from: e */
    public Result m44464e(String rawData) {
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

    /* renamed from: f */
    public Result m44465f(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        result.setStatus(0);
        if (C33960f.m137129e(rawData)) {
            return result;
        }
        m44459d(result, ClassTask.class);
        return result;
    }
}
