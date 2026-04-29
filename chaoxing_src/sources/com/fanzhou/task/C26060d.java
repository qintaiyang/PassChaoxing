package com.fanzhou.task;

import android.content.Context;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import p1063wv.C41243d;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.task.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26060d<T> {

    /* renamed from: a */
    public Context f100079a;

    /* renamed from: b */
    public String f100080b;

    /* renamed from: c */
    public Map<String, String> f100081c;

    /* renamed from: d */
    public Class f100082d;

    /* renamed from: e */
    public boolean f100083e;

    /* renamed from: f */
    public boolean f100084f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.task.d$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f100085a;

        /* renamed from: b */
        public final /* synthetic */ Class f100086b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f100085a = val$args;
            this.f100086b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f100085a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f100086b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.task.d$b */
    public class b implements InterfaceC40498c<TMsgList<T>> {
        public b() {
        }

        /* renamed from: a */
        public TMsgList<T> m106472a() {
            TMsgList<T> tMsgListM106469e;
            String strM135960h;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
                tMsgListM106469e = C26060d.m106469e(C26060d.this.f100079a, e11, null);
            }
            if (C6782k.m24737l(C26060d.this.f100080b)) {
                TMsgList<T> tMsgListM106469e2 = C26060d.m106469e(C26060d.this.f100079a, null, C26060d.this.f100079a.getString(C25727R.string.exception_url_is_empty));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsgListM106469e2;
            }
            if (C26060d.this.f100081c == null) {
                strM135960h = C33627c.m135959g(C26060d.this.f100080b);
            } else {
                strM135960h = C33627c.m135960h(C26060d.this.f100080b, C26060d.this.f100081c);
            }
            if (C6782k.m24737l(strM135960h)) {
                TMsgList<T> tMsgListM106469e3 = C26060d.m106469e(C26060d.this.f100079a, null, C26060d.this.f100079a.getString(C25727R.string.exception_data_is_empty));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsgListM106469e3;
            }
            tMsgListM106469e = (TMsgList) C41243d.m166798a().m107936s(strM135960h, C26060d.m106470g(TMsgList.class, C26060d.this.f100082d));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgListM106469e;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsgList<T> tMsgListM106472a = m106472a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgListM106472a;
        }
    }

    public C26060d(Context context, String url, Class clazz) {
        this(context, url, clazz, null);
    }

    public C26060d(Context context, String url, Class clazz, InterfaceC26057a listener) {
        this(context, url, null, clazz, listener);
    }

    /* renamed from: e */
    public static <T> TMsgList<T> m106469e(Context context, Exception e11, String errorMsg) {
        TMsgList<T> tMsgList = new TMsgList<>();
        tMsgList.setResult(0);
        if (e11 != null) {
            tMsgList.setErrorMsg(C26119y.m106894K(context, e11));
            return tMsgList;
        }
        tMsgList.setErrorMsg(errorMsg);
        return tMsgList;
    }

    /* renamed from: g */
    public static ParameterizedType m106470g(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    public C26060d(Context context, String url, Map<String, String> nameValuePairs, Class clazz, InterfaceC26057a listener) {
        this(context, url, nameValuePairs, clazz, false, listener);
    }

    /* renamed from: f */
    public void m106471f(InterfaceC40499d callback) {
        C40496a.m164887c().mo31222a(new b()).mo31205b(callback);
    }

    public C26060d(Context context, String url, Map<String, String> nameValuePairs, Class clazz, boolean saveCookies, InterfaceC26057a listener) {
        this(context, url, nameValuePairs, clazz, saveCookies, false, listener);
    }

    public C26060d(Context context, String url, Map<String, String> nameValuePairs, Class clazz, boolean saveCookies, boolean paraUnEncodeUTF_8, InterfaceC26057a listener) {
        this.f100079a = context.getApplicationContext();
        this.f100080b = url;
        this.f100081c = nameValuePairs;
        this.f100082d = clazz;
        this.f100083e = saveCookies;
        this.f100084f = paraUnEncodeUTF_8;
    }
}
