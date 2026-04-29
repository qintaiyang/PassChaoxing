package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDynamicList;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.NameValuePair;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DataDynamicListLoader<T> extends AsyncTaskLoader<TDataDynamicList<T>> {

    /* renamed from: a */
    public Context f61812a;

    /* renamed from: b */
    public String f61813b;

    /* renamed from: c */
    public List<NameValuePair> f61814c;

    /* renamed from: d */
    public Class f61815d;

    /* renamed from: e */
    public boolean f61816e;

    /* renamed from: f */
    public boolean f61817f;

    /* renamed from: g */
    public Bundle f61818g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.DataDynamicListLoader$a */
    public class C17275a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f61819a;

        /* renamed from: b */
        public final /* synthetic */ Class f61820b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C17275a(final Type[] val$args, final Class val$raw) {
            this.f61819a = val$args;
            this.f61820b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f61819a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f61820b;
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public TDataDynamicList<T> loadInBackground() {
        String strM135959g;
        try {
            if (C26117w.m106865q(this.f61813b)) {
                Context context = this.f61812a;
                return m66941a(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            if (this.f61814c != null) {
                HashMap map = new HashMap();
                for (NameValuePair nameValuePair : this.f61814c) {
                    map.put(nameValuePair.getName(), nameValuePair.getValue());
                }
                strM135959g = C33627c.m135960h(this.f61813b, map);
            } else {
                strM135959g = C33627c.m135959g(this.f61813b);
            }
            if (C26115u.m106829l(strM135959g)) {
                Context context2 = this.f61812a;
                return m66941a(context2, null, context2.getString(C25727R.string.exception_data_get_error));
            }
            TDataDynamicList<T> tDataDynamicList = (TDataDynamicList) C41243d.m166798a().m107936s(strM135959g, type(TDataDynamicList.class, this.f61815d));
            if (tDataDynamicList.getData() == null) {
                tDataDynamicList.setData(new TDynamicList<>());
            }
            if (tDataDynamicList.getData().getList() == null) {
                tDataDynamicList.getData().setList(new ArrayList());
            }
            return tDataDynamicList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m66941a(this.f61812a, e11, null);
        }
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new C17275a(args, raw);
    }

    /* renamed from: a */
    public TDataDynamicList<T> m66941a(Context context, Exception e11, String errorMsg) {
        TDataDynamicList<T> tDataDynamicList = new TDataDynamicList<>();
        tDataDynamicList.setResult(0);
        if (e11 != null) {
            tDataDynamicList.setErrorMsg(C26119y.m106895L(context, e11));
            return tDataDynamicList;
        }
        tDataDynamicList.setErrorMsg(errorMsg);
        return tDataDynamicList;
    }

    public DataDynamicListLoader(Context context, Bundle paramBundle, Class clazz, boolean saveCookies) {
        super(context);
        this.f61812a = context;
        this.f61813b = paramBundle.getString("url");
        this.f61814c = (List) paramBundle.getSerializable("nameValuePairs");
        this.f61815d = clazz;
        this.f61816e = saveCookies;
        this.f61818g = paramBundle;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
