package com.chaoxing.study.contacts.manager;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.study.contacts.bean.TContactDataList;
import com.chaoxing.study.contacts.bean.TContactList;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DataListLoader<T> extends AsyncTaskLoader<TContactDataList<T>> {

    /* renamed from: a */
    public Context f90999a;

    /* renamed from: b */
    public String f91000b;

    /* renamed from: c */
    public Class f91001c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.manager.DataListLoader$a */
    public class C24181a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f91002a;

        /* renamed from: b */
        public final /* synthetic */ Class f91003b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C24181a(final Type[] val$args, final Class val$raw) {
            this.f91002a = val$args;
            this.f91003b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f91002a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f91003b;
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public TContactDataList<T> loadInBackground() {
        try {
            if (C26117w.m106865q(this.f91000b)) {
                Context context = this.f90999a;
                return m98415a(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            String strM135959g = C33627c.m135959g(this.f91000b);
            if (C26115u.m106829l(strM135959g)) {
                Context context2 = this.f90999a;
                return m98415a(context2, null, context2.getString(C25727R.string.exception_data_get_error));
            }
            TContactDataList<T> tContactDataList = (TContactDataList) C41243d.m166798a().m107936s(strM135959g, type(TContactDataList.class, this.f91001c));
            if (tContactDataList.getData() == null) {
                tContactDataList.setData(new TContactList<>());
            }
            if (tContactDataList.getData().getList() == null) {
                tContactDataList.getData().setList(new ArrayList());
            }
            return tContactDataList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m98415a(this.f90999a, e11, null);
        }
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new C24181a(args, raw);
    }

    /* renamed from: a */
    public TContactDataList<T> m98415a(Context context, Exception e11, String errorMsg) {
        TContactDataList<T> tContactDataList = new TContactDataList<>();
        tContactDataList.setResult(0);
        if (e11 != null) {
            tContactDataList.setErrorMsg(C26119y.m106895L(context, e11));
            return tContactDataList;
        }
        tContactDataList.setErrorMsg(errorMsg);
        return tContactDataList;
    }

    public DataListLoader(Context context, Bundle paramBundle, Class clazz) {
        super(context);
        this.f90999a = context;
        this.f91000b = paramBundle.getString("url");
        this.f91001c = clazz;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
