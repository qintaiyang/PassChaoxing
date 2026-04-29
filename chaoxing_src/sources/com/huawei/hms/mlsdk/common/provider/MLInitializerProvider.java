package com.huawei.hms.mlsdk.common.provider;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.huawei.hms.p317ml.common.utils.ActivityMgr;
import com.huawei.hms.p317ml.common.utils.SmartLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MLInitializerProvider extends ContentProvider {
    private static final String TAG = "MLInitializerProvider";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            ActivityMgr.INST.init((Application) getContext().getApplicationContext());
            SmartLog.m110606e(TAG, "MLInitializerProvider Done");
            return false;
        } catch (Throwable th2) {
            SmartLog.m110606e(TAG, "MLInitializerProvider e: " + th2);
            return false;
        }
    }
}
