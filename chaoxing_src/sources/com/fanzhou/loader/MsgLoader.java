package com.fanzhou.loader;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MsgLoader<T> extends AsyncTaskLoader<TMsg<T>> {
    public static final String ARGS_API_URL = "url";
    public static final String ARGS_FIELDS_MAP = "fieldsMap";
    public static final String ARGS_FILES_MAP = "filesMap";
    public static final int ERROR_NET = -20;
    private Class mClazz;
    private Context mContext;
    private Map<String, String> mFieldsMap;
    private String mUrl;

    private TMsg<T> generateErrorResult(Context context, Exception e11, String errorMsg) {
        TMsg<T> tMsg = new TMsg<>();
        tMsg.setResult(-20);
        if (e11 != null) {
            tMsg.setErrorMsg(C41628a.m168537a(e11));
            return tMsg;
        }
        tMsg.setErrorMsg(errorMsg);
        return tMsg;
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new ParameterizedType() { // from class: com.fanzhou.loader.MsgLoader.1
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
    public TMsg<T> loadInBackground() {
        try {
            if (C6782k.m24737l(this.mUrl)) {
                Context context = this.mContext;
                return generateErrorResult(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            String strM135960h = !this.mFieldsMap.isEmpty() ? C33627c.m135960h(this.mUrl, this.mFieldsMap) : C33627c.m135959g(this.mUrl);
            return C33960f.m137129e(strM135960h) ? generateErrorResult(this.mContext, new ApiDataEmptyException(), null) : (TMsg) C41243d.m166798a().m107936s(strM135960h, type(TMsg.class, this.mClazz));
        } catch (Exception e11) {
            e11.printStackTrace();
            return generateErrorResult(this.mContext, e11, null);
        }
    }

    public MsgLoader(Context context, Bundle args, Class clazz) {
        super(context);
        this.mFieldsMap = new LinkedHashMap();
        this.mContext = context;
        if (args != null) {
            this.mUrl = args.getString("url");
            Map<? extends String, ? extends String> map = (Map) args.getSerializable("fieldsMap");
            if (map != null) {
                this.mFieldsMap.putAll(map);
            }
        }
        this.mClazz = clazz;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
