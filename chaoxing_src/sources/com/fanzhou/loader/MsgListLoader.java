package com.fanzhou.loader;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26119y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MsgListLoader<T> extends AsyncTaskLoader<TMsgList<T>> {
    private Class mClazz;
    private Context mContext;
    private boolean mSupportCookie;
    private String mUrl;

    private TMsgList<T> generateErrorResult(Context context, Exception e11, String errorMsg) {
        TMsgList<T> tMsgList = new TMsgList<>();
        tMsgList.setResult(0);
        if (e11 != null) {
            tMsgList.setErrorMsg(C26119y.m106894K(context, e11));
            return tMsgList;
        }
        tMsgList.setErrorMsg(errorMsg);
        return tMsgList;
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new ParameterizedType() { // from class: com.fanzhou.loader.MsgListLoader.1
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

    @Override // androidx.loader.content.AsyncTaskLoader
    public TMsgList<T> loadInBackground() {
        try {
            if (C6782k.m24737l(this.mUrl)) {
                Context context = this.mContext;
                return generateErrorResult(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            String strM106677j = C26107m.m106677j(this.mUrl);
            if (!C6782k.m24737l(strM106677j)) {
                return (TMsgList) C41243d.m166798a().m107936s(strM106677j, type(TMsgList.class, this.mClazz));
            }
            Context context2 = this.mContext;
            return generateErrorResult(context2, null, context2.getString(C25727R.string.exception_data_is_empty));
        } catch (Exception e11) {
            e11.printStackTrace();
            return generateErrorResult(this.mContext, e11, null);
        }
    }

    public MsgListLoader(Context context, Bundle paramBundle, Class clazz, boolean supportCookie) {
        super(context);
        this.mContext = context;
        this.mUrl = paramBundle.getString("url");
        this.mClazz = clazz;
        this.mSupportCookie = supportCookie;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
