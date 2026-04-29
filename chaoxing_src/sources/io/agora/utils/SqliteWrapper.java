package io.agora.utils;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.Logging;
import java.io.File;
import kotlinx.coroutines.C37120q0;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
class SqliteWrapper {
    private static final String TAG = "SQLITE";
    private final Object lock = new Object();

    /* renamed from: db */
    private SQLiteDatabase f129557db = null;

    public static class StorageItem {
        long actualSize;
        byte[] data;
        long expired;

        public StorageItem() {
            this.data = null;
            this.actualSize = 0L;
            this.expired = 0L;
        }

        public StorageItem(byte[] data, long size, long exp) {
            this.data = data;
            this.actualSize = size;
            this.expired = exp;
        }

        @CalledByNative("StorageItem")
        public long getActualSize() {
            return this.actualSize;
        }

        @CalledByNative("StorageItem")
        public byte[] getData() {
            return this.data;
        }

        @CalledByNative("StorageItem")
        public long getExpired() {
            return this.expired;
        }
    }

    private boolean isDatabaseValid() {
        SQLiteDatabase sQLiteDatabase = this.f129557db;
        return (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || this.f129557db.isReadOnly()) ? false : true;
    }

    @CalledByNative
    public void dispose() {
        synchronized (this.lock) {
            try {
                SQLiteDatabase sQLiteDatabase = this.f129557db;
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    this.f129557db.close();
                }
                this.f129557db = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @CalledByNative
    public boolean drop(String path) {
        return executeCommandOnPath(path, "drop table if exists \"" + path + "\";");
    }

    @CalledByNative
    public boolean touch(String path) {
        return executeCommandOnPath(path, "create table if not exists \"" + path + "\" (key text primary key, value text, expired INTEGER);");
    }

    @CalledByNative
    public SqliteWrapper() {
    }

    private boolean executeCommandOnPath(String path, String cmd) {
        if (!isDatabaseValid() || !isPathValid(path)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.f129557db;
                    if (!C0264s.m968a(sQLiteDatabase)) {
                        sQLiteDatabase.execSQL(cmd);
                    } else {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, cmd);
                    }
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    private boolean isPathValid(String path) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        for (int i11 = 0; i11 < path.length(); i11++) {
            char cCharAt = path.charAt(i11);
            if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == ';') {
                return false;
            }
        }
        return !path.toLowerCase().contains("sqlite_master");
    }

    @CalledByNative
    public void close() {
        if (!isDatabaseValid()) {
            return;
        }
        synchronized (this.lock) {
            this.f129557db.close();
            this.f129557db = null;
        }
    }

    @CalledByNative
    public boolean delete(String path, String key) {
        if (!isDatabaseValid() || !isPathValid(path) || !isPathValid(key)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                String str = "delete from \"" + path + "\" where key = \"" + key + "\";";
                try {
                    SQLiteDatabase sQLiteDatabase = this.f129557db;
                    if (!C0264s.m968a(sQLiteDatabase)) {
                        sQLiteDatabase.execSQL(str);
                    } else {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
                    }
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StorageItem load(String query, String cmd, boolean testSize) {
        Cursor cursorRawQuery;
        long j11;
        long length;
        byte[] bArr;
        boolean z11;
        if (!isDatabaseValid()) {
            Logging.m137320w(TAG, "database is invalid");
            return new StorageItem();
        }
        if (TextUtils.isEmpty(query)) {
            Logging.m137320w(TAG, "query is invalid");
            return new StorageItem();
        }
        if (TextUtils.isEmpty(cmd)) {
            Logging.m137320w(TAG, "cmd is invalid");
            return new StorageItem();
        }
        synchronized (this.lock) {
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.f129557db;
                    String[] strArr = new String[0];
                    if (!C0264s.m968a(sQLiteDatabase)) {
                        cursorRawQuery = sQLiteDatabase.rawQuery(query, strArr);
                    } else {
                        cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, query, strArr);
                    }
                    if (cursorRawQuery != null) {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            cursorRawQuery.close();
                            cursorRawQuery = null;
                        } catch (Exception unused) {
                        }
                    } else {
                        z11 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception unused2) {
                cursorRawQuery = null;
            }
            if (!z11) {
                Logging.m137320w(TAG, "table is not exist");
            } else {
                SQLiteDatabase sQLiteDatabase2 = this.f129557db;
                String[] strArr2 = new String[0];
                if (!C0264s.m968a(sQLiteDatabase2)) {
                    cursorRawQuery = sQLiteDatabase2.rawQuery(cmd, strArr2);
                } else {
                    cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, cmd, strArr2);
                }
                if (!cursorRawQuery.isClosed() && cursorRawQuery.moveToFirst() && cursorRawQuery.getCount() == 1) {
                    byte[] blob = cursorRawQuery.getBlob(1);
                    long j12 = cursorRawQuery.getLong(2);
                    if (blob.length > 524288) {
                        length = 524288;
                    } else {
                        length = blob.length;
                    }
                    j11 = j12;
                    bArr = blob;
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                        Logging.m137320w(TAG, "cursor close exception");
                    }
                }
                if (length != 0 && bArr.length != 0) {
                    return new StorageItem(bArr, length, j11);
                }
                return new StorageItem();
            }
            bArr = null;
            length = 0;
            j11 = 0;
            if (cursorRawQuery != null) {
            }
            if (length != 0) {
                return new StorageItem(bArr, length, j11);
            }
            return new StorageItem();
        }
    }

    @CalledByNative
    public boolean open(String path) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        if (!isPathValid(path)) {
            return false;
        }
        synchronized (this.lock) {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        C34177f.m137386a();
                        SQLiteDatabase.OpenParams.Builder builderM137385a = C34176e.m137385a();
                        builderM137385a.setOpenFlags(268435456);
                        builderM137385a.setJournalMode(C37120q0.f137322e);
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(new File(path), builderM137385a.build());
                    } else {
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(path, null, 268435456);
                    }
                    this.f129557db = sQLiteDatabaseOpenDatabase;
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f129557db;
                        if (!C0264s.m968a(sQLiteDatabase)) {
                            sQLiteDatabase.execSQL("PRAGMA TEMP_STORE = MEMORY;");
                        } else {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "PRAGMA TEMP_STORE = MEMORY;");
                        }
                        SQLiteDatabase sQLiteDatabase2 = this.f129557db;
                        if (!C0264s.m968a(sQLiteDatabase2)) {
                            sQLiteDatabase2.execSQL("PRAGMA SYNCHRONOUS = OFF;");
                        } else {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, "PRAGMA SYNCHRONOUS = OFF;");
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        if (this.f129557db.isOpen()) {
                            this.f129557db.close();
                        }
                        this.f129557db = null;
                        Logging.m137316d(TAG, "Can not open database: " + path);
                        return false;
                    }
                } catch (Exception unused) {
                    SQLiteDatabase sQLiteDatabase3 = this.f129557db;
                    if (sQLiteDatabase3 != null && sQLiteDatabase3.isOpen()) {
                        this.f129557db.close();
                    }
                    this.f129557db = null;
                    Logging.m137316d(TAG, "Can not open database: " + path);
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @CalledByNative
    public long save(String path, String key, byte[] buffer, long expired) {
        SQLiteStatement sQLiteStatementCompileStatement;
        long length = 0;
        if (!isPathValid(path) || !isPathValid(key) || buffer == null || buffer.length == 0 || buffer.length >= 524288 || !touch(path)) {
            return 0L;
        }
        synchronized (this.lock) {
            try {
                String str = "replace into \"" + path + "\" (key, value, expired) values (\"" + key + "\", ?, " + expired + ");";
                this.f129557db.beginTransaction();
                try {
                    sQLiteStatementCompileStatement = this.f129557db.compileStatement(str);
                    try {
                        sQLiteStatementCompileStatement.bindBlob(1, buffer);
                        sQLiteStatementCompileStatement.execute();
                        length = buffer.length;
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    sQLiteStatementCompileStatement = null;
                }
                this.f129557db.setTransactionSuccessful();
                this.f129557db.endTransaction();
                if (sQLiteStatementCompileStatement != null) {
                    sQLiteStatementCompileStatement.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return length;
    }
}
