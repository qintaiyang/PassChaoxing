package com.fanzhou.loader;

import ae.C0133a;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import ie.C33960f;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import p1119yd.C41628a;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DepDataLoader<T> extends AsyncTaskLoader<TData<T>> {
    public static final String ARGS_FIELDS_MAP = "fieldsMap";
    public static final String ARGS_FILES_MAP = "filesMap";
    public static final String ARGS_URL = "url";
    private Class mClazz;
    private Context mContext;
    private Map<String, String> mFieldsMap;
    private Map<String, File> mFilesMap;
    private String mUrl;

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new ParameterizedType() { // from class: com.fanzhou.loader.DepDataLoader.1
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

    public TData<T> generateErrorResult(Exception e11, String errorMsg) {
        TData<T> tData = new TData<>();
        tData.setResult(0);
        if (e11 != null) {
            tData.setErrorMsg(C41628a.m168537a(e11));
            return tData;
        }
        tData.setErrorMsg(errorMsg);
        return tData;
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    @NonNull
    public TData<T> loadInBackground() {
        if (C33960f.m137127c(this.mUrl)) {
            return generateErrorResult(null, this.mContext.getString(C25727R.string.exception_url_is_empty));
        }
        try {
            String strM135963k = !this.mFilesMap.isEmpty() ? C33627c.m135963k(this.mUrl, this.mFieldsMap, this.mFilesMap) : !this.mFieldsMap.isEmpty() ? C33627c.m135960h(this.mUrl, this.mFieldsMap) : C33627c.m135959g(this.mUrl);
            if (C33960f.m137127c(strM135963k)) {
                return generateErrorResult(new ApiDataEmptyException(), null);
            }
            TData<T> tData = (TData) C0133a.m638c(strM135963k, type(TData.class, this.mClazz));
            tData.setJson(strM135963k);
            return tData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return generateErrorResult(e11, null);
        }
    }

    public DepDataLoader(Context context, Bundle args, Class clazz) {
        super(context);
        this.mFieldsMap = new HashMap();
        this.mFilesMap = new HashMap();
        this.mContext = context;
        if (args != null) {
            this.mUrl = args.getString("url");
            Map<? extends String, ? extends String> map = (Map) args.getSerializable("fieldsMap");
            if (map != null) {
                this.mFieldsMap.putAll(map);
            }
            Map<? extends String, ? extends File> map2 = (Map) args.getSerializable("filesMap");
            if (map2 != null) {
                this.mFilesMap.putAll(map2);
            }
        }
        this.mClazz = clazz;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
