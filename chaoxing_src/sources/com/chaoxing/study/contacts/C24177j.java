package com.chaoxing.study.contacts;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.util.C26119y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24177j<T> {

    /* renamed from: b */
    public static final String f90978b = "ContactsListLoader2";

    /* renamed from: a */
    public Context f90979a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.j$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f90980a;

        /* renamed from: b */
        public final /* synthetic */ Class f90981b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f90980a = val$args;
            this.f90981b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f90980a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f90981b;
        }
    }

    /* renamed from: c */
    public static ParameterizedType m98393c(final Class raw, final Type... args) {
        return new a(args, raw);
    }

    /* renamed from: a */
    public final TMsgList2<T> m98394a(Context context, Exception e11, String errorMsg) {
        TMsgList2<T> tMsgList2 = new TMsgList2<>();
        tMsgList2.setResult(0);
        if (e11 != null) {
            tMsgList2.setErrorMsg(C26119y.m106894K(context, e11));
        } else {
            tMsgList2.setErrorMsg(errorMsg);
        }
        C6335d.m22919d().m23008u().mo22907e(f90978b, "generateErrorResult,errorMsg=" + tMsgList2.getErrorMsg());
        return tMsgList2;
    }

    public C24177j(Context mContext) {
        this.f90979a = mContext;
    }

    /* renamed from: b */
    public TMsgList2<T> m98395b(String url, final Class clazz) {
        TMsgList2<T> tMsgList2;
        if (C6782k.m24737l(url)) {
            Context context = this.f90979a;
            return m98394a(context, null, context.getString(C25727R.string.exception_url_is_empty));
        }
        try {
            String strM135959g = C33627c.m135959g(url);
            if (!TextUtils.isEmpty(strM135959g)) {
                tMsgList2 = (TMsgList2) C41243d.m166798a().m107936s(strM135959g, m98393c(TMsgList2.class, clazz));
            } else {
                tMsgList2 = null;
            }
            if (tMsgList2 == null) {
                Context context2 = this.f90979a;
                return m98394a(context2, null, context2.getString(C25727R.string.exception_json_syntax));
            }
            return tMsgList2;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m98394a(this.f90979a, e11, null);
        }
    }
}
