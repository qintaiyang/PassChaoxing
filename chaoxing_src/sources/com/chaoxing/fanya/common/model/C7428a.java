package com.chaoxing.fanya.common.model;

import com.chaoxing.fanya.common.model.BaseGearBean;
import com.chaoxing.mobile.note.ContentItems;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.common.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7428a<T extends BaseGearBean> {

    /* renamed from: d */
    public static final Class[] f23577d = {Integer.TYPE, Integer.class, Long.TYPE, Long.class, Double.TYPE, Double.class, Float.TYPE, Float.class, Boolean.TYPE, Boolean.class, String.class};

    /* renamed from: a */
    public Class<T> f23578a;

    /* renamed from: b */
    public Field[] f23579b;

    /* renamed from: c */
    public T f23580c;

    /* renamed from: a */
    public String m27552a() {
        return m27553b(false);
    }

    /* renamed from: d */
    public T m27555d(JSONObject jo2, String fieldName) {
        ArrayList<T> arrayListM27558g;
        if (jo2 == null || (arrayListM27558g = m27558g(jo2, fieldName)) == null || arrayListM27558g.isEmpty()) {
            return null;
        }
        return arrayListM27558g.get(0);
    }

    /* renamed from: e */
    public T m27556e(JSONObject joData) throws IllegalAccessException, InstantiationException {
        T t11 = null;
        if (joData == null) {
            return null;
        }
        try {
            T tNewInstance = this.f23578a.newInstance();
            try {
                for (Field field : this.f23579b) {
                    m27561j(tNewInstance, field, joData);
                }
                tNewInstance.setJsonData(joData);
                tNewInstance.parseJsonData();
                return tNewInstance;
            } catch (Exception e11) {
                e = e11;
                t11 = tNewInstance;
                e.printStackTrace();
                return t11;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: f */
    public ArrayList<T> m27557f(JSONObject jo2) {
        JSONArray jSONArrayOptJSONArray;
        if (jo2 == null || (jSONArrayOptJSONArray = jo2.optJSONArray("data")) == null) {
            return null;
        }
        return m27559h(jSONArrayOptJSONArray);
    }

    /* renamed from: g */
    public ArrayList<T> m27558g(JSONObject jo2, String fieldName) {
        JSONObject jSONObjectOptJSONObject;
        if (jo2 == null || (jSONObjectOptJSONObject = jo2.optJSONObject(fieldName)) == null) {
            return null;
        }
        return m27557f(jSONObjectOptJSONObject);
    }

    /* renamed from: b */
    public String m27553b(boolean appendUrl) {
        String strAppendUrlParms;
        StringBuilder sb2 = new StringBuilder();
        for (Field field : this.f23579b) {
            if (m27560i(field)) {
                sb2.append(field.getName());
                sb2.append(",");
            }
        }
        if (sb2.length() == 0) {
            return null;
        }
        sb2.deleteCharAt(sb2.length() - 1);
        if (appendUrl && (strAppendUrlParms = this.f23580c.appendUrlParms()) != null) {
            sb2.append(strAppendUrlParms);
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public ArrayList<T> m27559h(JSONArray jSONArray) throws IllegalAccessException, InstantiationException {
        ContentItems contentItems = (ArrayList<T>) new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    BaseGearBean baseGearBeanM27556e = m27556e(jSONObject);
                    if (baseGearBeanM27556e != null) {
                        contentItems.add(baseGearBeanM27556e);
                        baseGearBeanM27556e.setJsonData(jSONObject);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return contentItems;
    }

    public C7428a(Class<T> clazz) {
        this.f23578a = clazz;
        this.f23579b = clazz.getFields();
        try {
            this.f23580c = clazz.newInstance();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public T m27554c(JSONObject jo2) {
        ArrayList<T> arrayListM27557f = m27557f(jo2);
        if (arrayListM27557f != null && !arrayListM27557f.isEmpty()) {
            return arrayListM27557f.get(0);
        }
        return null;
    }

    /* renamed from: i */
    public final boolean m27560i(Field field) {
        Class<?> type = field.getType();
        for (Class<?> cls : f23577d) {
            if (type == cls) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public final void m27561j(T t11, Field field, JSONObject joData) throws IllegalAccessException, IllegalArgumentException {
        Class<?> type = field.getType();
        try {
            if (type != Integer.TYPE && type != Integer.class) {
                if (type != Float.TYPE && type != Float.class) {
                    if (type != Long.TYPE && type != Long.class) {
                        if (type != Double.TYPE && type != Double.class) {
                            if (type != Boolean.TYPE && type != Boolean.class) {
                                if (type == String.class) {
                                    field.set(t11, joData.optString(field.getName()));
                                    return;
                                }
                                return;
                            }
                            field.setBoolean(t11, joData.optBoolean(field.getName()));
                            return;
                        }
                        field.setDouble(t11, joData.optDouble(field.getName(), 0.0d));
                        return;
                    }
                    field.setLong(t11, joData.optLong(field.getName(), 0L));
                    return;
                }
                field.setFloat(t11, (float) joData.optDouble(field.getName(), 0.0d));
                return;
            }
            field.setInt(t11, joData.optInt(field.getName(), 0));
        } catch (IllegalAccessException | IllegalArgumentException unused) {
        }
    }
}
