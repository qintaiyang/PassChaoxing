package com.umeng.message.component;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.message.common.UPLog;
import com.umeng.message.proguard.AbstractC31303y6;
import com.umeng.message.proguard.AbstractC31313z5;
import com.umeng.message.proguard.C31042bd;
import com.umeng.message.proguard.C31043be;
import com.umeng.message.proguard.C31265v1;
import com.umeng.message.proguard.C31267v3;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengMessageProvider extends ContentProvider {

    /* renamed from: a */
    public final UriMatcher f119618a = new UriMatcher(-1);

    /* renamed from: b */
    public volatile C31042bd f119619b;

    /* renamed from: c */
    public volatile C31043be f119620c;

    /* renamed from: a */
    public final C31042bd m126631a() {
        if (this.f119619b == null) {
            synchronized (C31042bd.class) {
                try {
                    if (this.f119619b == null) {
                        this.f119619b = new C31042bd(getContext());
                    }
                } finally {
                }
            }
        }
        return this.f119619b;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        try {
            int iMatch = this.f119618a.match(uri);
            if (iMatch != 2) {
                if (iMatch == 3) {
                    SQLiteDatabase writableDatabase = m126631a().getWritableDatabase();
                    if (writableDatabase == null) {
                        return null;
                    }
                    NBSSQLiteInstrumentation.insertWithOnConflict(writableDatabase, "MsgAlias", null, contentValues, 5);
                } else if (iMatch == 5) {
                    SQLiteDatabase writableDatabase2 = m126632b().getWritableDatabase();
                    if (writableDatabase2 == null) {
                        return null;
                    }
                    NBSSQLiteInstrumentation.insertWithOnConflict(writableDatabase2, "MsgLogStore", null, contentValues, 5);
                } else if (iMatch == 10) {
                    SQLiteDatabase writableDatabase3 = m126632b().getWritableDatabase();
                    if (writableDatabase3 == null) {
                        return null;
                    }
                    NBSSQLiteInstrumentation.insertWithOnConflict(writableDatabase3, "InAppLogStore", null, contentValues, 5);
                }
            } else {
                if (contentValues == null) {
                    return null;
                }
                String asString = contentValues.getAsString("k");
                String asString2 = contentValues.getAsString("v");
                if (!TextUtils.isEmpty(asString)) {
                    C31267v3.m126842a().m126845a(asString, asString2);
                }
            }
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteDatabase readableDatabase;
        try {
            int iMatch = this.f119618a.match(uri);
            if (iMatch != 2) {
                if (iMatch == 3) {
                    SQLiteDatabase readableDatabase2 = m126631a().getReadableDatabase();
                    if (readableDatabase2 == null) {
                        return null;
                    }
                    return NBSSQLiteInstrumentation.query(readableDatabase2, "MsgAlias", strArr, str, strArr2, null, null, str2);
                }
                if (iMatch != 5) {
                    if (iMatch == 10 && (readableDatabase = m126632b().getReadableDatabase()) != null) {
                        return NBSSQLiteInstrumentation.query(readableDatabase, "InAppLogStore", strArr, str, strArr2, null, null, str2);
                    }
                    return null;
                }
                SQLiteDatabase readableDatabase3 = m126632b().getReadableDatabase();
                if (readableDatabase3 == null) {
                    return null;
                }
                return NBSSQLiteInstrumentation.query(readableDatabase3, "MsgLogStore", strArr, str, strArr2, null, null, str2);
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"k", "v"});
            Map<String, ?> all = C31267v3.m126842a().f120298a.getAll();
            if (strArr2 == null || strArr2.length == 0) {
                for (String str3 : all.keySet()) {
                    Object obj = all.get(str3);
                    if (obj instanceof String) {
                        matrixCursor.addRow(new Object[]{str3, obj});
                    }
                }
            } else {
                for (String str4 : strArr2) {
                    Object obj2 = all.get(str4);
                    if (obj2 instanceof String) {
                        matrixCursor.addRow(new Object[]{str4, obj2});
                    }
                }
            }
            return matrixCursor;
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        SQLiteDatabase writableDatabase;
        try {
            int iMatch = this.f119618a.match(uri);
            if (iMatch != 2) {
                if (iMatch == 3) {
                    SQLiteDatabase writableDatabase2 = m126631a().getWritableDatabase();
                    if (writableDatabase2 != null) {
                        return writableDatabase2.updateWithOnConflict("MsgAlias", contentValues, str, strArr, 5);
                    }
                } else if (iMatch == 10 && (writableDatabase = m126632b().getWritableDatabase()) != null) {
                    return writableDatabase.updateWithOnConflict("InAppLogStore", contentValues, str, strArr, 5);
                }
            } else if (contentValues != null && strArr != null && strArr.length != 0) {
                String str2 = strArr[0];
                String asString = contentValues.getAsString("v");
                if (!TextUtils.isEmpty(str2)) {
                    C31267v3.m126842a().m126845a(str2, asString);
                    return 1;
                }
            }
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
        }
        return 0;
    }

    /* renamed from: b */
    public final C31043be m126632b() {
        if (this.f119620c == null) {
            synchronized (C31043be.class) {
                try {
                    if (this.f119620c == null) {
                        this.f119620c = new C31043be(getContext());
                    }
                } finally {
                }
            }
        }
        return this.f119620c;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        SQLiteDatabase writableDatabase;
        try {
            int iMatch = this.f119618a.match(uri);
            if (iMatch == 10) {
                SQLiteDatabase writableDatabase2 = m126632b().getWritableDatabase();
                if (writableDatabase2 == null) {
                    return 0;
                }
                return NBSSQLiteInstrumentation.delete(writableDatabase2, "InAppLogStore", str, strArr);
            }
            if (iMatch == 2) {
                if (strArr != null && strArr.length != 0) {
                    return C31267v3.m126842a().m126843a(strArr);
                }
                return 0;
            }
            if (iMatch == 3) {
                SQLiteDatabase writableDatabase3 = m126631a().getWritableDatabase();
                if (writableDatabase3 == null) {
                    return 0;
                }
                return NBSSQLiteInstrumentation.delete(writableDatabase3, "MsgAlias", str, strArr);
            }
            if (iMatch != 4) {
                if (iMatch == 5 && (writableDatabase = m126632b().getWritableDatabase()) != null) {
                    return NBSSQLiteInstrumentation.delete(writableDatabase, "MsgLogStore", str, strArr);
                }
                return 0;
            }
            SQLiteDatabase writableDatabase4 = m126631a().getWritableDatabase();
            if (writableDatabase4 == null) {
                return 0;
            }
            return NBSSQLiteInstrumentation.delete(writableDatabase4, "MsgAlias", null, null);
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
            return 0;
        }
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        int iMatch = this.f119618a.match(uri);
        if (iMatch == 2 || iMatch == 3 || iMatch == 5) {
            return "vnd.android.cursor.dir/vnd.umeng.message";
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        try {
            Context context = getContext();
            if (AbstractC31313z5.f120398a == null && context != null) {
                AbstractC31313z5.f120398a = (Application) context.getApplicationContext();
                C31265v1.m126841a();
            }
            Uri uriM126903a = AbstractC31303y6.m126903a(context);
            this.f119618a.addURI(uriM126903a.getAuthority(), uriM126903a.getPath(), 3);
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("content");
            builder.authority(AbstractC31303y6.m126904b(context));
            builder.path("MsgAliasDeleteAll");
            Uri uriBuild = builder.build();
            this.f119618a.addURI(uriBuild.getAuthority(), uriBuild.getPath(), 4);
            Uri uriM126906d = AbstractC31303y6.m126906d(context);
            this.f119618a.addURI(uriM126906d.getAuthority(), uriM126906d.getPath(), 5);
            Uri uriM126905c = AbstractC31303y6.m126905c(context);
            this.f119618a.addURI(uriM126905c.getAuthority(), uriM126905c.getPath(), 10);
            Uri.Builder builder2 = new Uri.Builder();
            builder2.scheme("content");
            builder2.authority(AbstractC31303y6.m126904b(context));
            builder2.path("sp");
            Uri uriBuild2 = builder2.build();
            this.f119618a.addURI(uriBuild2.getAuthority(), uriBuild2.getPath(), 2);
            return true;
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public final ContentProviderResult[] applyBatch(ArrayList arrayList) {
        SQLiteDatabase writableDatabase = m126632b().getWritableDatabase();
        try {
            if (writableDatabase == null) {
                return super.applyBatch(arrayList);
            }
            try {
                writableDatabase.beginTransaction();
                ContentProviderResult[] contentProviderResultArrApplyBatch = super.applyBatch(arrayList);
                writableDatabase.setTransactionSuccessful();
                return contentProviderResultArrApplyBatch;
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (Throwable unused) {
            return super.applyBatch(arrayList);
        }
    }

    /* renamed from: a */
    public static boolean m126630a(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z11 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String str2 = "select count(*) as c from sqlite_master where type = 'table' and name = '" + str.trim() + "'";
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str2, null);
            if (cursorRawQuery != null) {
                if (cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0) {
                    z11 = true;
                }
                cursorRawQuery.close();
            }
            return z11;
        } catch (Throwable th2) {
            UPLog.m126625e("MessageProvider", th2);
            return z11;
        }
    }
}
