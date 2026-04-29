package com.chaoxing.mobile.webapp;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.table.ProtocolTable;
import com.chaoxing.securitylib.napi.SecurityLib;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23295r {

    /* renamed from: c */
    public static List<String> f85910c;

    /* renamed from: a */
    public List<AbstractC22898a> f85911a = new ArrayList();

    /* renamed from: b */
    public ProtocolTable f85912b = m93323c();

    /* renamed from: a */
    public static int m93321a(String url, String value) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(value).optJSONObject("signConfig");
            if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.keys().hasNext()) {
                return 2;
            }
            String strOptString = jSONObjectOptJSONObject.optString("jsbridgeSignal");
            if (!C33960f.m137137m(strOptString)) {
                return 0;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("domainLength");
            long jOptLong = jSONObjectOptJSONObject.optLong("jsbridgeTime");
            if (C33960f.m137137m(url)) {
                url = Uri.parse(url).getSchemeSpecificPart();
                if (C33960f.m137137m(url)) {
                    url = url.substring(2, iOptInt + 2);
                }
            }
            if (SecurityLib.verifyJsSign(Base64.decode(strOptString, 0), (url + jOptLong).getBytes())) {
                return System.currentTimeMillis() > jOptLong ? 3 : 1;
            }
            return 4;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 2;
        }
    }

    /* renamed from: b */
    public final AbstractC22898a m93322b(Class<? extends AbstractC22898a> clazz, Activity activity, WebClient webClient) {
        Constructor<?>[] constructors;
        Constructor<?> constructor;
        Class<?>[] parameterTypes;
        if (clazz != null && (constructors = clazz.getConstructors()) != null && constructors.length != 0) {
            int length = constructors.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    constructor = null;
                    parameterTypes = null;
                    break;
                }
                constructor = constructors[i11];
                parameterTypes = constructor.getParameterTypes();
                if (parameterTypes.length == 2) {
                    break;
                }
                i11++;
            }
            Object[] objArr = new Object[parameterTypes.length];
            for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                Class<?> cls = parameterTypes[i12];
                if (Activity.class.isAssignableFrom(cls)) {
                    objArr[i12] = activity;
                } else {
                    if (!WebClient.class.isAssignableFrom(cls)) {
                        return null;
                    }
                    objArr[i12] = webClient;
                }
            }
            try {
                return (AbstractC22898a) constructor.newInstance(objArr);
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            } catch (InstantiationException e12) {
                e12.printStackTrace();
            } catch (InvocationTargetException e13) {
                e13.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: c */
    public final ProtocolTable m93323c() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = Class.forName(ProtocolTable.class.getCanonicalName() + ProtocolTable.f85928a).getConstructor(null).newInstance(null);
            if (objNewInstance instanceof ProtocolTable) {
                return (ProtocolTable) objNewInstance;
            }
        } catch (ClassNotFoundException e11) {
            e = e11;
            e.printStackTrace();
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
        } catch (InstantiationException e13) {
            e13.printStackTrace();
        } catch (NoSuchMethodException e14) {
            e = e14;
            e.printStackTrace();
        } catch (InvocationTargetException e15) {
            e15.printStackTrace();
        }
        return null;
    }

    static {
        ArrayList arrayList = new ArrayList();
        f85910c = arrayList;
        arrayList.add("CLIENT_ADD_MEMBER");
        f85910c.add("CLIENT_POST_DATAINFO");
        f85910c.add("CLIENT_OPEN_HYNOTE");
        f85910c.add("CLIENT_MEETING_RECORD_ACTIONS");
        f85910c.add("CLIENT_PROJECTOR_FILE");
        f85910c.add("CLIENT_BEGIN_PROJECTOR");
        f85910c.add("CLIENT_STOP_PROJECTOR");
        f85910c.add("COURSE_START_PROJECTOR");
        f85910c.add("COURSE_STOP_PROJECTOR");
        f85910c.add("CLIENT_OPEN_GROUP_TASK");
        f85910c.add("CLIENT_FACE_REC");
        f85910c.add("CLIENT_OPEN_REMIND");
        f85910c.add("CLIENT_OPEN_EMAIL");
        f85910c.add("CLIENT_JOIN_AV_MEETING");
        f85910c.add("CLIENT_OPEN_PAY");
        f85910c.add("CLIENT_GOTO_HOME_TAB");
        f85910c.add("CLIENT_OUTPUT_CHAPTER");
        f85910c.add("CLIENT_OPEN_MYRES");
        f85910c.add("CLIENT_RES_BOOKMARK");
        f85910c.add("CLIENT_TEACHER_OPEN_WORKOREXAM");
    }

    /* renamed from: d */
    public void m93324d() {
        for (AbstractC22898a abstractC22898a : this.f85911a) {
            if (abstractC22898a != null) {
                abstractC22898a.destory();
            }
        }
    }

    /* renamed from: f */
    public List<AbstractC22898a> m93326f() {
        return this.f85911a;
    }

    /* renamed from: g */
    public void m93327g() {
        for (AbstractC22898a abstractC22898a : this.f85911a) {
            if (abstractC22898a != null) {
                abstractC22898a.mo91914o();
            }
        }
    }

    /* renamed from: h */
    public void m93328h() {
        for (AbstractC22898a abstractC22898a : this.f85911a) {
            if (abstractC22898a != null) {
                abstractC22898a.mo91915p();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public AbstractC22898a m93325e(String protocolName, Activity activity, WebClient webClient) {
        Class<?> clsMo93351b;
        if (TextUtils.isEmpty(protocolName)) {
            return null;
        }
        for (AbstractC22898a abstractC22898a : this.f85911a) {
            if (abstractC22898a.mo88546b(protocolName)) {
                return abstractC22898a;
            }
        }
        ProtocolTable protocolTable = this.f85912b;
        if (protocolTable == null || (clsMo93351b = protocolTable.mo93351b(protocolName)) == null || !AbstractC22898a.class.isAssignableFrom(clsMo93351b)) {
            return null;
        }
        AbstractC22898a abstractC22898aM93322b = m93322b(clsMo93351b, activity, webClient);
        if (abstractC22898aM93322b != null) {
            abstractC22898aM93322b.m91919u(protocolName);
            this.f85911a.add(abstractC22898aM93322b);
        }
        return abstractC22898aM93322b;
    }
}
