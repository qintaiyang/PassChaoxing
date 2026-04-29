package com.umeng.analytics.process;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.pro.C30849s;
import com.umeng.analytics.process.DBFileTraversalUtil;
import com.umeng.analytics.process.InterfaceC30862a;
import com.umeng.common.C30873a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMProcessDBHelper {
    private static UMProcessDBHelper mInstance;
    private Context mContext;
    private FileLockUtil mFileLock = new FileLockUtil();
    private InsertEventCallback ekvCallBack = new InsertEventCallback();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class InsertEventCallback implements FileLockCallback {
        private InsertEventCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i11) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) throws Throwable {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = InterfaceC30862a.f118722c;
            if (str.startsWith(str2)) {
                str = str.replaceFirst(str2, "");
            }
            UMProcessDBHelper.this.insertEvents(str.replace(InterfaceC30862a.f118723d, ""), (JSONArray) obj);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ProcessToMainCallback implements FileLockCallback {
        private ProcessToMainCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i11) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) throws Throwable {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = InterfaceC30862a.f118722c;
            if (str.startsWith(str2)) {
                str = str.replaceFirst(str2, "");
            }
            UMProcessDBHelper.this.processToMain(str.replace(InterfaceC30862a.f118723d, ""));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.process.UMProcessDBHelper$a */
    public class C30861a implements Serializable {

        /* renamed from: a */
        int f118711a;

        /* renamed from: b */
        String f118712b;

        /* renamed from: c */
        String f118713c;

        /* renamed from: d */
        String f118714d;

        /* renamed from: e */
        int f118715e;

        /* renamed from: f */
        String f118716f;

        /* renamed from: g */
        String f118717g;

        /* renamed from: h */
        String f118718h;

        private C30861a() {
        }
    }

    private UMProcessDBHelper() {
    }

    private int getDataSource() {
        return 0;
    }

    private List<C30861a> datasAdapter(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    C30861a c30861a = new C30861a();
                    c30861a.f118713c = jSONObject.optString("id");
                    c30861a.f118717g = UMUtils.getAppVersionName(this.mContext);
                    c30861a.f118718h = UMUtils.getAppVersionCode(this.mContext);
                    c30861a.f118712b = jSONObject.optString("__i");
                    c30861a.f118715e = jSONObject.optInt("__t");
                    c30861a.f118716f = str;
                    if (jSONObject.has("ds")) {
                        jSONObject.remove("ds");
                    }
                    jSONObject.put("ds", getDataSource());
                    jSONObject.remove("__i");
                    jSONObject.remove("__t");
                    c30861a.f118714d = C30873a.m125895a().m125897a(jSONObject.toString());
                    jSONObject.remove("ds");
                    arrayList.add(c30861a);
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    private boolean dbIsExists(String str) {
        try {
            return new File(C30863b.m125835b(this.mContext, str)).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static UMProcessDBHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (UMProcessDBHelper.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UMProcessDBHelper(context);
                    }
                } finally {
                }
            }
        }
        UMProcessDBHelper uMProcessDBHelper = mInstance;
        uMProcessDBHelper.mContext = context;
        return uMProcessDBHelper;
    }

    private boolean processIsService(Context context) {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, this.mContext.getClass()), 0) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.umeng.analytics.process.UMProcessDBHelper$1] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    private List<C30861a> readEventByProcess(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM125838a;
        ArrayList arrayList = new ArrayList();
        ?? r22 = 0;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        try {
            try {
                sQLiteDatabaseM125838a = C30864c.m125836a(this.mContext).m125838a(str);
                try {
                    try {
                        sQLiteDatabaseM125838a.beginTransaction();
                        Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM125838a, InterfaceC30862a.a.f118728a, null, null, null, null, null, null);
                        if (cursorQuery != null) {
                            while (cursorQuery.moveToNext()) {
                                try {
                                    C30861a c30861a = new C30861a();
                                    c30861a.f118711a = cursorQuery.getInt(0);
                                    c30861a.f118712b = cursorQuery.getString(cursorQuery.getColumnIndex("__i"));
                                    c30861a.f118713c = cursorQuery.getString(cursorQuery.getColumnIndex("__e"));
                                    c30861a.f118714d = cursorQuery.getString(cursorQuery.getColumnIndex("__s"));
                                    c30861a.f118715e = cursorQuery.getInt(cursorQuery.getColumnIndex("__t"));
                                    c30861a.f118716f = cursorQuery.getString(cursorQuery.getColumnIndex(InterfaceC30862a.a.f118733f));
                                    c30861a.f118717g = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                                    c30861a.f118718h = cursorQuery.getString(cursorQuery.getColumnIndex("__vc"));
                                    arrayList.add(c30861a);
                                } catch (Exception e11) {
                                    e = e11;
                                    r22 = cursorQuery;
                                    e.printStackTrace();
                                    if (r22 != 0) {
                                        r22.close();
                                    }
                                    if (sQLiteDatabaseM125838a != null) {
                                        sQLiteDatabaseM125838a.endTransaction();
                                    }
                                    C30864c.m125836a(this.mContext).m125839b(str);
                                    return arrayList;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r22 = cursorQuery;
                                    if (r22 != 0) {
                                        try {
                                            r22.close();
                                        } catch (Exception unused) {
                                            C30864c.m125836a(this.mContext).m125839b(str);
                                            throw th;
                                        }
                                    }
                                    if (sQLiteDatabaseM125838a != null) {
                                        sQLiteDatabaseM125838a.endTransaction();
                                    }
                                    C30864c.m125836a(this.mContext).m125839b(str);
                                    throw th;
                                }
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e12) {
                        e = e12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception e13) {
            e = e13;
            sQLiteDatabaseM125838a = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabaseM125838a = null;
        }
        sQLiteDatabaseM125838a.endTransaction();
        C30864c.m125836a(this.mContext).m125839b(str);
        return arrayList;
    }

    public void createDBByProcess(String str) {
        try {
            C30864c.m125836a(this.mContext).m125838a(str);
            C30864c.m125836a(this.mContext).m125839b(str);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void deleteMainProcessEventDatasByIds(List<Integer> list) {
        SQLiteDatabase sQLiteDatabaseM125838a = null;
        try {
            sQLiteDatabaseM125838a = C30864c.m125836a(this.mContext).m125838a(InterfaceC30862a.f118727h);
            sQLiteDatabaseM125838a.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabaseM125838a, InterfaceC30862a.a.f118728a, "id=?", new String[]{String.valueOf(it.next())});
            }
            sQLiteDatabaseM125838a.setTransactionSuccessful();
        } catch (Exception unused) {
            if (sQLiteDatabaseM125838a != null) {
            }
        } catch (Throwable th2) {
            if (sQLiteDatabaseM125838a != null) {
                sQLiteDatabaseM125838a.endTransaction();
            }
            C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
            throw th2;
        }
        sQLiteDatabaseM125838a.endTransaction();
        C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
    }

    public void insertEvents(String str, JSONArray jSONArray) throws Throwable {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            insertEvents_(str, datasAdapter(str, jSONArray));
        }
    }

    public void insertEventsInSubProcess(String str, JSONArray jSONArray) throws Throwable {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            File file = new File(C30863b.m125835b(this.mContext, str));
            if (file.exists()) {
                this.mFileLock.doFileOperateion(file, this.ekvCallBack, jSONArray);
            } else {
                insertEvents(str, jSONArray);
            }
        }
    }

    public void processDBToMain() {
        try {
            DBFileTraversalUtil.traverseDBFiles(C30863b.m125833a(this.mContext), new ProcessToMainCallback(), new DBFileTraversalUtil.InterfaceC30858a() { // from class: com.umeng.analytics.process.UMProcessDBHelper.1
                @Override // com.umeng.analytics.process.DBFileTraversalUtil.InterfaceC30858a
                /* renamed from: a */
                public void mo125831a() {
                    if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                        UMWorkDispatch.sendEvent(UMProcessDBHelper.this.mContext, UMProcessDBDatasSender.UM_PROCESS_CONSTRUCTMESSAGE, UMProcessDBDatasSender.getInstance(UMProcessDBHelper.this.mContext), null);
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject readMainEvents(long j11, List<Integer> list) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM125838a;
        Cursor cursor;
        JSONObject jSONObject = new JSONObject();
        Cursor cursorQuery = null;
        cursorQuery = null;
        cursorQuery = null;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabaseM125838a = C30864c.m125836a(this.mContext).m125838a(InterfaceC30862a.f118727h);
            } catch (Throwable unused) {
            }
            try {
                sQLiteDatabaseM125838a.beginTransaction();
                cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM125838a, InterfaceC30862a.a.f118728a, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    String str = "";
                    while (cursorQuery.moveToNext()) {
                        int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                        int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("__t"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("__i"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("__s"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex(InterfaceC30862a.a.f118733f));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                        if (!TextUtils.isEmpty(string)) {
                            if (TextUtils.isEmpty(str)) {
                                str = string4;
                            }
                            if (!TextUtils.isEmpty(string2) && i12 == 2049) {
                                JSONObject jSONObject3 = new JSONObject(C30873a.m125895a().m125899b(string2));
                                String strOptString = jSONObject3.optString("pn");
                                if (TextUtils.isEmpty(strOptString) || "unknown".equals(strOptString)) {
                                    jSONObject3.put("pn", this.mContext.getPackageName() + Constants.COLON_SEPARATOR + string3);
                                }
                                JSONArray jSONArrayOptJSONArray = jSONObject2.has(string) ? jSONObject2.optJSONArray(string) : new JSONArray();
                                if (C30849s.m125777a(jSONObject3) + C30849s.m125776a(jSONArrayOptJSONArray) <= j11 && str.equalsIgnoreCase(string4)) {
                                    list.add(Integer.valueOf(i11));
                                    jSONArrayOptJSONArray.put(jSONObject3);
                                    jSONObject2.put(string, jSONArrayOptJSONArray);
                                }
                            }
                        }
                    }
                    if (jSONObject2.length() > 0) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            JSONObject jSONObject4 = new JSONObject();
                            String str2 = (String) itKeys.next();
                            jSONObject4.put(str2, new JSONArray(jSONObject2.optString(str2)));
                            if (jSONObject4.length() > 0) {
                                jSONArray.put(jSONObject4);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put("ekv", jSONArray);
                        }
                    }
                }
                sQLiteDatabaseM125838a.setTransactionSuccessful();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                sQLiteDatabaseM125838a.endTransaction();
            } catch (Exception unused2) {
                cursor = cursorQuery;
                sQLiteDatabase = sQLiteDatabaseM125838a;
                try {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 构建子进程事件数据异常，清除数据库数据。");
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "delete from __et_p");
                    } else {
                        sQLiteDatabase.execSQL("delete from __et_p");
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                    sQLiteDatabase.endTransaction();
                    C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                    return jSONObject;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabaseM125838a = sQLiteDatabase;
                    cursorQuery = cursor;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseM125838a != null) {
                        try {
                            sQLiteDatabaseM125838a.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                    C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (cursorQuery != null) {
                }
                if (sQLiteDatabaseM125838a != null) {
                }
                C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                throw th;
            }
        } catch (Exception unused4) {
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabaseM125838a = null;
        }
        C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
        return jSONObject;
    }

    public JSONObject readVersionInfoFromColumId(Integer num) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM125838a;
        JSONObject jSONObject;
        Cursor cursor = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        try {
            sQLiteDatabaseM125838a = C30864c.m125836a(this.mContext).m125838a(InterfaceC30862a.f118727h);
            try {
                try {
                    sQLiteDatabaseM125838a.beginTransaction();
                    Cursor cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabaseM125838a, InterfaceC30862a.a.f118728a, null, "rowid=?", new String[]{String.valueOf(num)}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            try {
                                if (cursorQuery.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("__vc"));
                                        if (!TextUtils.isEmpty(string)) {
                                            jSONObject.put("__av", string);
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject.put("__vc", string2);
                                        }
                                        jSONObject2 = jSONObject;
                                    } catch (Exception e11) {
                                        e = e11;
                                        cursor = cursorQuery;
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused) {
                                                C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                                                return jSONObject;
                                            }
                                        }
                                        if (sQLiteDatabaseM125838a != null) {
                                            sQLiteDatabaseM125838a.endTransaction();
                                        }
                                        C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                                        return jSONObject;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception unused2) {
                                        C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                                        throw th;
                                    }
                                }
                                if (sQLiteDatabaseM125838a != null) {
                                    sQLiteDatabaseM125838a.endTransaction();
                                }
                                C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                                throw th;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            jSONObject = null;
                        }
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception unused3) {
                        }
                    }
                    sQLiteDatabaseM125838a.endTransaction();
                    C30864c.m125836a(this.mContext).m125839b(InterfaceC30862a.f118727h);
                    return jSONObject2;
                } catch (Exception e13) {
                    e = e13;
                    jSONObject = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e14) {
            e = e14;
            jSONObject = null;
            sQLiteDatabaseM125838a = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabaseM125838a = null;
        }
    }

    private boolean insertEvents_(String str, List<C30861a> list) throws Throwable {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return true;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM125838a = C30864c.m125836a(this.mContext).m125838a(str);
            try {
                try {
                    sQLiteDatabaseM125838a.beginTransaction();
                    for (C30861a c30861a : list) {
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("__i", c30861a.f118712b);
                            contentValues.put("__e", c30861a.f118713c);
                            contentValues.put("__t", Integer.valueOf(c30861a.f118715e));
                            contentValues.put(InterfaceC30862a.a.f118733f, c30861a.f118716f);
                            contentValues.put("__av", c30861a.f118717g);
                            contentValues.put("__vc", c30861a.f118718h);
                            contentValues.put("__s", c30861a.f118714d);
                            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM125838a, InterfaceC30862a.a.f118728a, null, contentValues);
                        } catch (Exception unused) {
                        }
                    }
                    sQLiteDatabaseM125838a.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseM125838a.endTransaction();
                    } catch (Throwable unused2) {
                    }
                    C30864c.m125836a(this.mContext).m125839b(str);
                    return true;
                } catch (Exception unused3) {
                    sQLiteDatabase = sQLiteDatabaseM125838a;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused4) {
                        }
                    }
                    C30864c.m125836a(this.mContext).m125839b(str);
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = sQLiteDatabaseM125838a;
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C30864c.m125836a(this.mContext).m125839b(str);
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processToMain(String str) throws Throwable {
        if (dbIsExists(str)) {
            List<C30861a> eventByProcess = readEventByProcess(str);
            if (!eventByProcess.isEmpty() && insertEvents_(InterfaceC30862a.f118727h, eventByProcess)) {
                deleteEventDatas(str, null, eventByProcess);
            }
        }
    }

    public void deleteEventDatas(String str, String str2, List<C30861a> list) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM125838a;
        Throwable th2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseM125838a = C30864c.m125836a(this.mContext).m125838a(str);
            try {
                sQLiteDatabaseM125838a.beginTransaction();
                int size = list.size();
                if (size > 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125838a, "delete from __et_p where rowid=" + list.get(i11).f118711a);
                    }
                } else {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabaseM125838a, InterfaceC30862a.a.f118728a, null, null);
                }
                sQLiteDatabaseM125838a.setTransactionSuccessful();
                sQLiteDatabaseM125838a.endTransaction();
            } catch (Exception unused) {
                sQLiteDatabase = sQLiteDatabaseM125838a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
                C30864c.m125836a(this.mContext).m125839b(str);
            } catch (Throwable th3) {
                th2 = th3;
                if (sQLiteDatabaseM125838a != null) {
                    sQLiteDatabaseM125838a.endTransaction();
                }
                C30864c.m125836a(this.mContext).m125839b(str);
                throw th2;
            }
        } catch (Exception unused2) {
        } catch (Throwable th4) {
            sQLiteDatabaseM125838a = null;
            th2 = th4;
        }
        C30864c.m125836a(this.mContext).m125839b(str);
    }

    private UMProcessDBHelper(Context context) {
        C30873a.m125895a().m125898a(context);
    }
}
