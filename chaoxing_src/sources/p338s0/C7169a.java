package p338s0;

import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7169a {

    /* renamed from: a */
    public static final long f22504a = C3753x.m7964a("argsTypes");

    /* renamed from: b */
    public static final long f22505b = C3753x.m7964a("argsObjs");

    /* renamed from: a */
    public static Object[] m23979a(String str, InterfaceC7170b interfaceC7170b) {
        String[] strArr;
        Method methodM23980a;
        String[] strArr2;
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        String str2 = null;
        if (jSONReaderM6709A1.mo6837k1('{')) {
            if (jSONReaderM6709A1.mo6854o2() == f22504a) {
                if (jSONReaderM6709A1.mo6837k1('[')) {
                    String str3 = null;
                    ArrayList arrayList = null;
                    String str4 = null;
                    int i9 = 0;
                    while (!jSONReaderM6709A1.mo6837k1(']')) {
                        if (!jSONReaderM6709A1.m6773O0()) {
                            String strMo6819e3 = jSONReaderM6709A1.mo6819e3();
                            if (i9 == 0) {
                                str3 = strMo6819e3;
                            } else if (i9 == 1) {
                                str4 = strMo6819e3;
                            } else if (i9 == 2) {
                                arrayList = new ArrayList();
                                arrayList.add(str3);
                                arrayList.add(str4);
                                arrayList.add(strMo6819e3);
                            } else {
                                arrayList.add(strMo6819e3);
                            }
                            i9++;
                        } else {
                            throw new JSONException("illegal format");
                        }
                    }
                    jSONReaderM6709A1.mo6837k1(',');
                    if (i9 == 0) {
                        strArr2 = new String[0];
                    } else if (i9 == 1) {
                        strArr2 = new String[]{str3};
                    } else if (i9 == 2) {
                        strArr2 = new String[]{str3, str4};
                    } else {
                        strArr2 = new String[arrayList.size()];
                        arrayList.toArray(strArr2);
                    }
                    methodM23980a = interfaceC7170b.m23980a(strArr2);
                } else {
                    throw new JSONException("illegal format");
                }
            } else {
                methodM23980a = null;
            }
            if (methodM23980a != null) {
                Type[] genericParameterTypes = methodM23980a.getGenericParameterTypes();
                if (jSONReaderM6709A1.mo6854o2() == f22505b) {
                    return jSONReaderM6709A1.m6818e2(genericParameterTypes);
                }
                throw new JSONException("illegal format");
            }
            JSONObject object = AbstractC3221g.parseObject(str);
            Method methodM23980a2 = interfaceC7170b.m23980a((String[]) object.getObject("argsTypes", String[].class));
            JSONArray jSONArray = object.getJSONArray("argsObjs");
            if (jSONArray == null) {
                return null;
            }
            Type[] genericParameterTypes2 = methodM23980a2.getGenericParameterTypes();
            Object[] objArr = new Object[genericParameterTypes2.length];
            for (int i10 = 0; i10 < genericParameterTypes2.length; i10++) {
                objArr[i10] = jSONArray.getObject(i10, genericParameterTypes2[i10]);
            }
            return objArr;
        }
        if (!jSONReaderM6709A1.mo6837k1('[')) {
            return null;
        }
        if (jSONReaderM6709A1.mo6837k1('[')) {
            ArrayList arrayList2 = null;
            String str5 = null;
            int i11 = 0;
            while (!jSONReaderM6709A1.mo6837k1(']')) {
                if (!jSONReaderM6709A1.m6773O0()) {
                    String strMo6819e32 = jSONReaderM6709A1.mo6819e3();
                    if (i11 == 0) {
                        str2 = strMo6819e32;
                    } else if (i11 == 1) {
                        str5 = strMo6819e32;
                    } else if (i11 == 2) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(str2);
                        arrayList2.add(str5);
                        arrayList2.add(strMo6819e32);
                    } else {
                        arrayList2.add(strMo6819e32);
                    }
                    i11++;
                } else {
                    throw new JSONException("illegal format");
                }
            }
            jSONReaderM6709A1.mo6837k1(',');
            if (i11 == 0) {
                strArr = new String[0];
            } else if (i11 == 1) {
                strArr = new String[]{str2};
            } else if (i11 == 2) {
                strArr = new String[]{str2, str5};
            } else {
                String[] strArr3 = new String[arrayList2.size()];
                arrayList2.toArray(strArr3);
                strArr = strArr3;
            }
            return jSONReaderM6709A1.m6818e2(interfaceC7170b.m23980a(strArr).getGenericParameterTypes());
        }
        throw new JSONException("illegal format");
    }
}
