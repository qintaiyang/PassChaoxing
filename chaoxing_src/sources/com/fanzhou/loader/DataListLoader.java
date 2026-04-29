package com.fanzhou.loader;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import okhttp3.FormBody;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DataListLoader<T> extends AsyncTaskLoader<TDataList<T>> {
    private Class mClazz;
    protected Context mContext;
    protected Map<String, String> mEntity;
    protected Map<String, String> mNameValuePairs;
    protected boolean mParaUnEncodeUTF_8;
    protected boolean mSaveCookies;
    protected String mUrl;
    private boolean persistenceCookie;

    public DataListLoader(Context context, Bundle paramBundle, Class clazz, boolean saveCookies) {
        this(false, context, paramBundle, clazz, saveCookies);
    }

    public DataListLoader(boolean persistenceCookie, Context context, Bundle paramBundle, Class clazz, boolean saveCookies) {
        super(context);
        this.persistenceCookie = persistenceCookie;
        this.mContext = context;
        this.mUrl = paramBundle.getString("url");
        this.mNameValuePairs = (Map) paramBundle.getSerializable("nameValuePairs");
        this.mClazz = clazz;
        this.mSaveCookies = saveCookies;
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new ParameterizedType() { // from class: com.fanzhou.loader.DataListLoader.1
            @Override // java.lang.reflect.ParameterizedType
            public Type getOwnerType() {
                return null;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type[] getActualTypeArguments() {
                return args;
            }

            @Override // java.lang.reflect.ParameterizedType
            public Type getRawType() {
                return raw;
            }
        };
    }

    public TDataList<T> generateErrorResult(Context context, Exception e11, String errorMsg) {
        TDataList<T> tDataList = new TDataList<>();
        tDataList.setResult(0);
        if (e11 != null) {
            tDataList.setErrorMsg(C41628a.m168537a(e11));
            return tDataList;
        }
        tDataList.setErrorMsg(errorMsg);
        return tDataList;
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public TDataList<T> loadInBackground() {
        String strM135959g;
        try {
            if (C26117w.m106865q(this.mUrl)) {
                Context context = this.mContext;
                return generateErrorResult(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            Map<String, String> map = this.mNameValuePairs;
            if (map != null) {
                strM135959g = C26107m.m106678k(this.mUrl, map);
            } else if (this.mEntity != null) {
                FormBody.Builder builder = new FormBody.Builder();
                for (Map.Entry<String, String> entry : this.mEntity.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        builder.add(entry.getKey(), entry.getValue());
                    }
                }
                strM135959g = C26107m.m106679l(this.mUrl, builder.build());
            } else {
                strM135959g = C33627c.m135959g(this.mUrl);
            }
            if (C26115u.m106829l(strM135959g)) {
                Context context2 = this.mContext;
                return generateErrorResult(context2, null, context2.getString(C25727R.string.exception_data_get_error));
            }
            TDataList<T> tDataList = (TDataList) C41243d.m166798a().m107936s(strM135959g, type(TDataList.class, this.mClazz));
            if (tDataList.getData() == null) {
                tDataList.setData(new TList<>());
            }
            if (tDataList.getData().getList() == null) {
                tDataList.getData().setList(new ArrayList());
            }
            return tDataList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return generateErrorResult(this.mContext, e11, null);
        }
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }

    public DataListLoader(Context context, Bundle paramBundle, Map<String, String> entity, Class clazz, boolean saveCookies) {
        super(context);
        this.mContext = context;
        this.mUrl = paramBundle.getString("url");
        this.mNameValuePairs = (HashMap) paramBundle.getSerializable("nameValuePairs");
        this.mEntity = entity;
        this.mClazz = clazz;
        this.mSaveCookies = saveCookies;
    }

    public DataListLoader(Context context, Bundle paramBundle, Class clazz, boolean saveCookies, boolean paraUnEncodeUTF_8) {
        super(context);
        this.mContext = context;
        this.mUrl = paramBundle.getString("url");
        this.mNameValuePairs = (HashMap) paramBundle.getSerializable("nameValuePairs");
        this.mClazz = clazz;
        this.mSaveCookies = saveCookies;
        this.mParaUnEncodeUTF_8 = paraUnEncodeUTF_8;
    }
}
