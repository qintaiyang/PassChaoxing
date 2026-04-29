package com.chaoxing.study.contacts;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26119y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24176i<T> {

    /* renamed from: b */
    public static final String f90974b = "ContactsListLoader";

    /* renamed from: a */
    public Context f90975a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.i$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f90976a;

        /* renamed from: b */
        public final /* synthetic */ Class f90977b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f90976a = val$args;
            this.f90977b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f90976a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f90977b;
        }
    }

    /* renamed from: c */
    public static ParameterizedType m98390c(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    /* renamed from: a */
    public final TMsgList<T> m98391a(Context context, Exception e11, String errorMsg) {
        TMsgList<T> tMsgList = new TMsgList<>();
        tMsgList.setResult(0);
        if (e11 != null) {
            tMsgList.setErrorMsg(C26119y.m106894K(context, e11));
        } else {
            tMsgList.setErrorMsg(errorMsg);
        }
        C6335d.m22919d().m23008u().mo22907e(f90974b, "generateErrorResult,errorMsg=" + tMsgList.getErrorMsg());
        return tMsgList;
    }

    /* renamed from: b */
    public TMsgList<T> m98392b(String url, final Class clazz) {
        TMsgList<T> tMsgList;
        if (C6782k.m24737l(url)) {
            Context context = this.f90975a;
            return m98391a(context, null, context.getString(C25727R.string.exception_url_is_empty));
        }
        try {
            String strM135959g = C33627c.m135959g(url);
            if (TextUtils.isEmpty(strM135959g)) {
                C6335d.m22919d().m23008u().mo22911w(f90974b, "result is empty");
                tMsgList = null;
            } else {
                tMsgList = (TMsgList) C41243d.m166798a().m107936s(strM135959g, m98390c(TMsgList.class, clazz));
            }
            if (tMsgList != null) {
                return tMsgList;
            }
            Context context2 = this.f90975a;
            return m98391a(context2, null, context2.getString(C25727R.string.exception_json_syntax));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22911w(f90974b, "getDataList =" + e11);
            return m98391a(this.f90975a, e11, null);
        }
    }

    public C24176i(Context mContext) {
        this.f90975a = mContext;
    }
}
