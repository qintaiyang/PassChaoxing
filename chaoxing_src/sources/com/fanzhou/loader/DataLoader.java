package com.fanzhou.loader;

import android.content.AsyncTaskLoader;
import android.content.Context;
import android.os.Bundle;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.fanzhou.C25727R;
import ie.C33960f;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import p1119yd.C41628a;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DataLoader extends AsyncTaskLoader<Result> {
    public static final String ARGS_API_URL = "apiUrl";
    public static final String ARGS_FIELDS_MAP = "fieldsMap";
    public static final String ARGS_FILES_MAP = "filesMap";
    private Context mContext;
    private Map<String, String> mFieldsMap;
    private Map<String, File> mFilesMap;
    private String mUrl;
    private OnCompleteListener onCompleteListener;
    private OnLoadingListener onLoadingListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnCompleteListener {
        void onCompleteInBackground(int loaderId, Result result);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnLoadingListener {
        void onLoadingInBackground(DataLoader loader, Result result);
    }

    public OnCompleteListener getOnCompleteListener() {
        return this.onCompleteListener;
    }

    public OnLoadingListener getOnLoadingListener() {
        return this.onLoadingListener;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.content.AsyncTaskLoader
    public Result loadInBackground() {
        Result result = new Result();
        result.setStatus(0);
        OnLoadingListener onLoadingListener = this.onLoadingListener;
        if (onLoadingListener != null) {
            onLoadingListener.onLoadingInBackground(this, result);
            return result;
        }
        if (C33960f.m137127c(this.mUrl)) {
            Context context = this.mContext;
            return DataParser.processError(context, result, null, context.getString(C25727R.string.exception_url_is_empty));
        }
        try {
            String strM135963k = !this.mFilesMap.isEmpty() ? C33627c.m135963k(this.mUrl, this.mFieldsMap, this.mFilesMap) : !this.mFieldsMap.isEmpty() ? C33627c.m135960h(this.mUrl, this.mFieldsMap) : C33627c.m135959g(this.mUrl);
            if (C33960f.m137127c(strM135963k)) {
                result.setMessage(C41628a.m168537a(new ApiDataEmptyException()));
            }
            result.setRawData(strM135963k);
            OnCompleteListener onCompleteListener = this.onCompleteListener;
            if (onCompleteListener != null) {
                onCompleteListener.onCompleteInBackground(getId(), result);
            }
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setMessage(C41628a.m168537a(e11));
            return result;
        }
    }

    public void setOnCompleteListener(OnCompleteListener onCompleteListener) {
        this.onCompleteListener = onCompleteListener;
    }

    public void setOnLoadingListener(OnLoadingListener onLoadingListener) {
        this.onLoadingListener = onLoadingListener;
    }

    public DataLoader(Context context, Bundle args) {
        super(context);
        this.mFieldsMap = new LinkedHashMap();
        this.mFilesMap = new LinkedHashMap();
        this.mContext = context;
        if (args != null) {
            this.mUrl = args.getString("apiUrl");
            Map<? extends String, ? extends String> map = (Map) args.getSerializable("fieldsMap");
            if (map != null) {
                this.mFieldsMap.putAll(map);
            }
            Map<? extends String, ? extends File> map2 = (Map) args.getSerializable("filesMap");
            if (map2 != null) {
                this.mFilesMap.putAll(map2);
            }
        }
    }

    @Override // android.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
