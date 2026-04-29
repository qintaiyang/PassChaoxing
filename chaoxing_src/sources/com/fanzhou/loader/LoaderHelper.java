package com.fanzhou.loader;

import android.content.Context;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import okhttp3.RequestBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoaderHelper {
    public Result load(Context context, String apiUrl) {
        Context applicationContext = context.getApplicationContext();
        Result result = new Result();
        result.setStatus(0);
        try {
            if (C26117w.m106865q(apiUrl)) {
                return DataParser.processError(applicationContext, result, null, applicationContext.getString(C25727R.string.exception_url_is_empty));
            }
            String strM106677j = C26107m.m106677j(apiUrl);
            if (C26117w.m106865q(strM106677j)) {
                return DataParser.processError(applicationContext, result, null, applicationContext.getString(C25727R.string.exception_data_get_error));
            }
            result.setRawData(strM106677j);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return DataParser.processError(applicationContext, result, e11, null);
        }
    }

    public Result load(Context context, String apiUrl, RequestBody requestBody) {
        Context applicationContext = context.getApplicationContext();
        Result result = new Result();
        result.setStatus(0);
        try {
            if (C26117w.m106865q(apiUrl)) {
                return DataParser.processError(applicationContext, result, null, applicationContext.getString(C25727R.string.exception_url_is_empty));
            }
            String strM106679l = C26107m.m106679l(apiUrl, requestBody);
            if (C26117w.m106865q(strM106679l)) {
                return DataParser.processError(applicationContext, result, null, applicationContext.getString(C25727R.string.exception_data_get_error));
            }
            result.setRawData(strM106679l);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return DataParser.processError(applicationContext, result, e11, null);
        }
    }
}
