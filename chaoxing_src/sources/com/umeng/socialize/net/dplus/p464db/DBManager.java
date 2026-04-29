package com.umeng.socialize.net.dplus.p464db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.socialize.utils.ContextUtil;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DBManager {

    /* renamed from: a */
    private static DBManager f120829a;

    /* renamed from: b */
    private static StandardDBHelper f120830b;

    public synchronized void closeDatabase() {
        f120830b.close();
    }

    public synchronized void delete(ArrayList<Integer> arrayList, String str) {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = f120830b.getWritableDatabase();
            writableDatabase.beginTransaction();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                NBSSQLiteInstrumentation.execSQL(writableDatabase, "delete from " + str + " where Id='" + arrayList.get(i11) + "' ");
            }
            writableDatabase.setTransactionSuccessful();
        } catch (Throwable unused) {
            if (writableDatabase != null) {
            }
        }
        try {
            writableDatabase.endTransaction();
        } catch (Throwable unused2) {
        }
    }

    public synchronized void deleteTable(String str) {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = f120830b.getWritableDatabase();
            writableDatabase.beginTransaction();
            NBSSQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM " + str + ";");
            writableDatabase.setTransactionSuccessful();
        } catch (Throwable unused) {
            if (writableDatabase != null) {
            }
        }
        try {
            writableDatabase.endTransaction();
        } catch (Throwable unused2) {
        }
    }

    public synchronized void insertAuth(JSONObject jSONObject) {
        SQLiteDatabase writableDatabase;
        if (jSONObject == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = f120830b.getWritableDatabase();
            } catch (Throwable unused) {
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConfig.VALUE, jSONObject.toString());
                NBSSQLiteInstrumentation.insert(writableDatabase, "auth", null, contentValues);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable unused2) {
                sQLiteDatabase = writableDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public synchronized void insertDau(JSONObject jSONObject) {
        SQLiteDatabase writableDatabase;
        if (jSONObject == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = f120830b.getWritableDatabase();
            } catch (Throwable unused) {
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConfig.VALUE, jSONObject.toString());
                NBSSQLiteInstrumentation.insert(writableDatabase, "dau", null, contentValues);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable unused2) {
                sQLiteDatabase = writableDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public synchronized void insertS_E(JSONObject jSONObject) {
        SQLiteDatabase writableDatabase;
        if (jSONObject == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = f120830b.getWritableDatabase();
            } catch (Throwable unused) {
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConfig.VALUE, jSONObject.toString());
                NBSSQLiteInstrumentation.insert(writableDatabase, "s_e", null, contentValues);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable unused2) {
                sQLiteDatabase = writableDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public synchronized void insertStats(JSONObject jSONObject) {
        SQLiteDatabase writableDatabase;
        if (jSONObject == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = f120830b.getWritableDatabase();
            } catch (Throwable unused) {
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConfig.VALUE, jSONObject.toString());
                NBSSQLiteInstrumentation.insert(writableDatabase, "stats", null, contentValues);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable unused2) {
                sQLiteDatabase = writableDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public synchronized void insertUserInfo(JSONObject jSONObject) {
        SQLiteDatabase writableDatabase;
        if (jSONObject == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = f120830b.getWritableDatabase();
            } catch (Throwable unused) {
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConfig.VALUE, jSONObject.toString());
                NBSSQLiteInstrumentation.insert(writableDatabase, "userinfo", null, contentValues);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable unused2) {
                sQLiteDatabase = writableDatabase;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public synchronized JSONArray select(String str, ArrayList<Integer> arrayList, double d11, boolean z11) throws JSONException {
        JSONArray jSONArray;
        SQLiteDatabase writableDatabase;
        JSONException jSONException;
        jSONArray = new JSONArray();
        Cursor cursorQuery = null;
        try {
            try {
                writableDatabase = f120830b.getWritableDatabase();
            } catch (Throwable unused) {
            }
            try {
                writableDatabase.beginTransaction();
                cursorQuery = NBSSQLiteInstrumentation.query(writableDatabase, str, null, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    int i11 = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    if (z11 && jSONArray.toString().getBytes().length + string.getBytes().length > d11) {
                        break;
                    }
                    jSONArray.put(new JSONObject(string));
                    if (!arrayList.contains(Integer.valueOf(i11))) {
                        arrayList.add(Integer.valueOf(i11));
                    }
                }
                writableDatabase.setTransactionSuccessful();
                cursorQuery.close();
            } catch (JSONException e11) {
                jSONException = e11;
                try {
                    throw jSONException;
                } catch (Throwable th2) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused2) {
                            throw th2;
                        }
                    }
                    if (writableDatabase == null) {
                        throw th2;
                    }
                    writableDatabase.endTransaction();
                    throw th2;
                }
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (writableDatabase != null) {
                    writableDatabase.endTransaction();
                }
                return jSONArray;
            }
        } catch (JSONException e12) {
            jSONException = e12;
            writableDatabase = null;
        } catch (Throwable unused4) {
            writableDatabase = null;
        }
        writableDatabase.endTransaction();
        return jSONArray;
    }

    public static synchronized DBManager get(Context context) {
        try {
            if (f120829a == null) {
                f120829a = new DBManager();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f120829a;
    }

    private DBManager() {
        f120830b = new StandardDBHelper(ContextUtil.getContext());
    }
}
