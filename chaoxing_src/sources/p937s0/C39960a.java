package p937s0;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39960a {

    /* renamed from: a */
    public static final long f145748a = C4279x.m11246a("argsTypes");

    /* renamed from: b */
    public static final long f145749b = C4279x.m11246a("argsObjs");

    /* renamed from: a */
    public static Object[] m162466a(String str, InterfaceC39961b interfaceC39961b) {
        String[] strArr;
        Method methodM162467a;
        String[] strArr2;
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        String str2 = null;
        if (jSONReaderM9991A1.mo10119k1('{')) {
            if (jSONReaderM9991A1.mo10136o2() == f145748a) {
                if (jSONReaderM9991A1.mo10119k1('[')) {
                    String str3 = null;
                    ArrayList arrayList = null;
                    String str4 = null;
                    int i11 = 0;
                    while (!jSONReaderM9991A1.mo10119k1(']')) {
                        if (!jSONReaderM9991A1.m10055O0()) {
                            String strMo10101e3 = jSONReaderM9991A1.mo10101e3();
                            if (i11 == 0) {
                                str3 = strMo10101e3;
                            } else if (i11 == 1) {
                                str4 = strMo10101e3;
                            } else if (i11 == 2) {
                                arrayList = new ArrayList();
                                arrayList.add(str3);
                                arrayList.add(str4);
                                arrayList.add(strMo10101e3);
                            } else {
                                arrayList.add(strMo10101e3);
                            }
                            i11++;
                        } else {
                            throw new JSONException("illegal format");
                        }
                    }
                    jSONReaderM9991A1.mo10119k1(',');
                    if (i11 == 0) {
                        strArr2 = new String[0];
                    } else if (i11 == 1) {
                        strArr2 = new String[]{str3};
                    } else if (i11 == 2) {
                        strArr2 = new String[]{str3, str4};
                    } else {
                        strArr2 = new String[arrayList.size()];
                        arrayList.toArray(strArr2);
                    }
                    methodM162467a = interfaceC39961b.m162467a(strArr2);
                } else {
                    throw new JSONException("illegal format");
                }
            } else {
                methodM162467a = null;
            }
            if (methodM162467a != null) {
                Type[] genericParameterTypes = methodM162467a.getGenericParameterTypes();
                if (jSONReaderM9991A1.mo10136o2() == f145749b) {
                    return jSONReaderM9991A1.m10100e2(genericParameterTypes);
                }
                throw new JSONException("illegal format");
            }
            JSONObject object = AbstractC3746g.parseObject(str);
            Method methodM162467a2 = interfaceC39961b.m162467a((String[]) object.getObject("argsTypes", String[].class));
            JSONArray jSONArray = object.getJSONArray("argsObjs");
            if (jSONArray == null) {
                return null;
            }
            Type[] genericParameterTypes2 = methodM162467a2.getGenericParameterTypes();
            Object[] objArr = new Object[genericParameterTypes2.length];
            for (int i12 = 0; i12 < genericParameterTypes2.length; i12++) {
                objArr[i12] = jSONArray.getObject(i12, genericParameterTypes2[i12]);
            }
            return objArr;
        }
        if (!jSONReaderM9991A1.mo10119k1('[')) {
            return null;
        }
        if (jSONReaderM9991A1.mo10119k1('[')) {
            ArrayList arrayList2 = null;
            String str5 = null;
            int i13 = 0;
            while (!jSONReaderM9991A1.mo10119k1(']')) {
                if (!jSONReaderM9991A1.m10055O0()) {
                    String strMo10101e32 = jSONReaderM9991A1.mo10101e3();
                    if (i13 == 0) {
                        str2 = strMo10101e32;
                    } else if (i13 == 1) {
                        str5 = strMo10101e32;
                    } else if (i13 == 2) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(str2);
                        arrayList2.add(str5);
                        arrayList2.add(strMo10101e32);
                    } else {
                        arrayList2.add(strMo10101e32);
                    }
                    i13++;
                } else {
                    throw new JSONException("illegal format");
                }
            }
            jSONReaderM9991A1.mo10119k1(',');
            if (i13 == 0) {
                strArr = new String[0];
            } else if (i13 == 1) {
                strArr = new String[]{str2};
            } else if (i13 == 2) {
                strArr = new String[]{str2, str5};
            } else {
                String[] strArr3 = new String[arrayList2.size()];
                arrayList2.toArray(strArr3);
                strArr = strArr3;
            }
            return jSONReaderM9991A1.m10100e2(interfaceC39961b.m162467a(strArr).getGenericParameterTypes());
        }
        throw new JSONException("illegal format");
    }
}
