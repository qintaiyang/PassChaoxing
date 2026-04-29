package com.chaoxing;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.document.CloudResult;
import com.chaoxing.document.CloudSetsEx;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.io.IOException;
import p1059wq.C41225c;
import p584ft.C33145e;
import p584ft.C33159s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CloudServiceEx extends CloudService {

    /* renamed from: p */
    public static final String f16799p = "CloudServiceEx";

    @Override // com.chaoxing.CloudService, android.app.IntentService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public CloudServiceEx() {
        super(f16799p);
    }

    /* renamed from: a */
    public final int m18738a(String shareDir, String shareUserName, boolean pdftype) {
        CloudResult cloudResultM134588q;
        String str;
        C33145e c33145e = new C33145e();
        String strM24724P = C6782k.m24724P(shareUserName);
        String str2 = shareDir + "/" + this.f16796e + "_" + shareUserName + C41225c.f149684w;
        if (pdftype) {
            cloudResultM134588q = c33145e.m134588q(CloudSetsEx.get().getDownloadSharedNoteUrlex(strM24724P, this.f16796e), str2, CloudSetsEx.get().getIsGyCloud());
            str = shareDir + "/" + this.f16796e + "_" + shareUserName + "_txt.ann";
        } else {
            cloudResultM134588q = null;
            str = str2;
        }
        CloudResult cloudResultM134588q2 = c33145e.m134588q(CloudSetsEx.get().getDownloadSharedNoteUrl(strM24724P, this.f16796e), str, CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134588q2.result != 0 || cloudResultM134588q2.resultCode != 1 || cloudResultM134588q2.sendBroadcast != 1) {
            return 0;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.CLOUD_NOTIFY");
        intent.putExtra("note_file", str);
        intent.putExtra("dshare", 1);
        if (cloudResultM134588q != null && cloudResultM134588q.sendBroadcast == 1 && cloudResultM134588q.result == 0 && cloudResultM134588q.resultCode == 1) {
            intent.putExtra("note_ex_file", str2);
        }
        sendBroadcast(intent);
        return 0;
    }

    /* renamed from: b */
    public final int m18739b(int type) {
        CloudResult cloudResultM134591u = new C33145e().m134591u(CloudSetsEx.get().getQuerySharedUrl(this.f16796e), CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134591u.result != 0 || cloudResultM134591u.resultCode != 1 || cloudResultM134591u.sendBroadcast != 1) {
            return 0;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.CLOUD_NOTIFY");
        intent.putExtra("cloud_notify_type", 2);
        intent.putExtra("share_list", cloudResultM134591u.content);
        sendBroadcast(intent);
        return 0;
    }

    /* renamed from: c */
    public final int m18740c(int type) {
        CloudResult cloudResultM134592v = new C33145e().m134592v(CloudSetsEx.get().getQueryUserSharedUrl(this.f16795d, this.f16796e), CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134592v.result == 0 && cloudResultM134592v.resultCode == 1) {
            if (cloudResultM134592v.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                intent.putExtra("cloud_notify_type", 5);
                intent.putExtra("share_status", cloudResultM134592v.share_status);
                sendBroadcast(intent);
            }
            if (this.f16793b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ContentValues contentValues = new ContentValues();
                contentValues.put("ssid", this.f16796e);
                contentValues.put("user_name", this.f16794c);
                contentValues.put("share", Integer.valueOf(cloudResultM134592v.share_status));
                contentValues.put("data_type", (Integer) 0);
                contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
                SQLiteDatabase sQLiteDatabase = this.f16793b;
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabase, "share_records", null, contentValues);
                } else {
                    sQLiteDatabase.insert("share_records", null, contentValues);
                }
            }
        }
        return 0;
    }

    /* renamed from: d */
    public final int m18741d(int share, int type) {
        boolean z11;
        CloudResult cloudResultM134593w = new C33145e().m134593w(CloudSetsEx.get().getUpdateSharedUrl(this.f16795d, this.f16796e, share), CloudSetsEx.get().getIsGyCloud());
        String str = "ssid='" + this.f16796e + "' and user_name='" + this.f16794c + "'";
        SQLiteDatabase sQLiteDatabase = this.f16793b;
        if (sQLiteDatabase != null) {
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("share_records", null, str, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "share_records", null, str, null, null, null, null);
            if (cursorQuery.getCount() > 0) {
                cursorQuery.moveToFirst();
                z11 = true;
            } else {
                z11 = false;
            }
            cursorQuery.close();
        } else {
            z11 = true;
        }
        if (cloudResultM134593w.result == 0) {
            if (this.f16793b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z11) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("share", Integer.valueOf(share));
                    contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
                    SQLiteDatabase sQLiteDatabase2 = this.f16793b;
                    if (C0264s.m968a(sQLiteDatabase2)) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabase2, "share_records", contentValues, str, null);
                    } else {
                        sQLiteDatabase2.update("share_records", contentValues, str, null);
                    }
                } else {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("ssid", this.f16796e);
                    contentValues2.put("user_name", this.f16794c);
                    contentValues2.put("share", Integer.valueOf(share));
                    contentValues2.put("data_type", (Integer) 0);
                    contentValues2.put("update_time", Long.valueOf(jCurrentTimeMillis));
                    SQLiteDatabase sQLiteDatabase3 = this.f16793b;
                    if (C0264s.m968a(sQLiteDatabase3)) {
                        NBSSQLiteInstrumentation.insert(sQLiteDatabase3, "share_records", null, contentValues2);
                    } else {
                        sQLiteDatabase3.insert("share_records", null, contentValues2);
                    }
                }
            }
            if (cloudResultM134593w.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                int i11 = cloudResultM134593w.resultCode;
                if (i11 == 1) {
                    intent.putExtra("cloud_notify_type", 3);
                    intent.putExtra("share", share);
                    sendBroadcast(intent);
                } else if (i11 == 0) {
                    intent.putExtra("cloud_notify_type", 4);
                    sendBroadcast(intent);
                }
            }
        }
        return 0;
    }

    /* renamed from: e */
    public final int m18742e() {
        int i11;
        boolean z11;
        C33145e c33145e = new C33145e();
        String strM134574e = c33145e.m134574e(c33145e.m134572c(this.f16793b, this.f16796e));
        String str = "ssid='" + this.f16796e + "' and user_name='" + this.f16794c + "'";
        SQLiteDatabase sQLiteDatabase = this.f16793b;
        if (sQLiteDatabase != null) {
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("book_mark_cloud_log", null, str, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "book_mark_cloud_log", null, str, null, null, null, null);
            if (cursorQuery.getCount() > 0) {
                cursorQuery.moveToFirst();
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("revision"));
                z11 = true;
            } else {
                i11 = 0;
                z11 = false;
            }
            cursorQuery.close();
        } else {
            i11 = 0;
            z11 = true;
        }
        CloudResult cloudResultM134594x = c33145e.m134594x(CloudSetsEx.get().getDownloadBookMarkUrl(this.f16795d, this.f16796e, strM134574e, i11), CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134594x.result == 0) {
            if (cloudResultM134594x.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                intent.putExtra("cloud_notify_type", 1);
                sendBroadcast(intent);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f16793b;
            if (sQLiteDatabase2 != null && cloudResultM134594x.resultCode == 1) {
                m18737f(this.f16796e, sQLiteDatabase2, cloudResultM134594x.content);
                String strM134574e2 = c33145e.m134574e(cloudResultM134594x.content);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z11) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("revision", Integer.valueOf(cloudResultM134594x.newRevision));
                    contentValues.put("last_update_md5", strM134574e2);
                    contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
                    SQLiteDatabase sQLiteDatabase3 = this.f16793b;
                    if (C0264s.m968a(sQLiteDatabase3)) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabase3, "book_mark_cloud_log", contentValues, str, null);
                    } else {
                        sQLiteDatabase3.update("book_mark_cloud_log", contentValues, str, null);
                    }
                } else {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("ssid", this.f16796e);
                    contentValues2.put("user_name", this.f16794c);
                    contentValues2.put("revision", Integer.valueOf(cloudResultM134594x.newRevision));
                    contentValues2.put("last_update_md5", strM134574e2);
                    contentValues2.put("update_time", Long.valueOf(jCurrentTimeMillis));
                    SQLiteDatabase sQLiteDatabase4 = this.f16793b;
                    if (C0264s.m968a(sQLiteDatabase4)) {
                        NBSSQLiteInstrumentation.insert(sQLiteDatabase4, "book_mark_cloud_log", null, contentValues2);
                    } else {
                        sQLiteDatabase4.insert("book_mark_cloud_log", null, contentValues2);
                    }
                }
            }
        }
        return 0;
    }

    /* renamed from: g */
    public final int m18743g(boolean pdfType) throws IOException {
        int i11;
        boolean z11;
        CloudResult cloudResultM134595y;
        int i12;
        C33145e c33145e = new C33145e();
        String str = "ssid='" + this.f16796e + "' and user_name='" + this.f16794c + "'";
        SQLiteDatabase sQLiteDatabase = this.f16793b;
        if (sQLiteDatabase != null) {
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("note_cloud_log", null, str, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "note_cloud_log", null, str, null, null, null, null);
            if (cursorQuery.getCount() > 0) {
                cursorQuery.moveToFirst();
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("revision"));
                z11 = true;
            } else {
                i11 = 0;
                z11 = false;
            }
            cursorQuery.close();
        } else {
            i11 = 0;
            z11 = true;
        }
        String str2 = this.f16797f + "/note/" + this.f16796e + C41225c.f149684w;
        File file = new File(str2);
        if (pdfType) {
            cloudResultM134595y = c33145e.m134595y(CloudSetsEx.get().getDownloadUrlex(this.f16795d, this.f16796e, file.exists() ? c33145e.m134573d(file.getAbsolutePath()) : "", i11), file.getAbsolutePath(), CloudSetsEx.get().getIsGyCloud());
            str2 = this.f16797f + "/note/" + this.f16796e + "_txt.ann";
        } else {
            cloudResultM134595y = null;
        }
        File file2 = new File(str2);
        CloudResult cloudResultM134595y2 = c33145e.m134595y(CloudSetsEx.get().getDownloadUrl(this.f16795d, this.f16796e, file2.exists() ? c33145e.m134573d(file2.getAbsolutePath()) : "", i11), file2.getAbsolutePath(), CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134595y2.result != 0 || cloudResultM134595y2.resultCode != 1) {
            return 0;
        }
        String absolutePath = file2.getAbsolutePath();
        if (this.f16793b != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM134573d = c33145e.m134573d(absolutePath);
            i12 = 0;
            if (z11) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("revision", Integer.valueOf(cloudResultM134595y2.newRevision));
                contentValues.put("last_update_md5", strM134573d);
                contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
                SQLiteDatabase sQLiteDatabase2 = this.f16793b;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase2, "note_cloud_log", contentValues, str, null);
                } else {
                    sQLiteDatabase2.update("note_cloud_log", contentValues, str, null);
                }
            } else {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("ssid", this.f16796e);
                contentValues2.put("user_name", this.f16794c);
                contentValues2.put("revision", Integer.valueOf(cloudResultM134595y2.newRevision));
                contentValues2.put("last_update_md5", strM134573d);
                contentValues2.put("update_time", Long.valueOf(jCurrentTimeMillis));
                SQLiteDatabase sQLiteDatabase3 = this.f16793b;
                if (C0264s.m968a(sQLiteDatabase3)) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabase3, "note_cloud_log", null, contentValues2);
                } else {
                    sQLiteDatabase3.insert("note_cloud_log", null, contentValues2);
                }
            }
        } else {
            i12 = 0;
        }
        if (cloudResultM134595y2.sendBroadcast != 1) {
            return i12;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.CLOUD_NOTIFY");
        intent.putExtra("note_file", absolutePath);
        if (cloudResultM134595y != null && cloudResultM134595y.sendBroadcast == 1 && cloudResultM134595y.result == 0 && cloudResultM134595y.resultCode == 1) {
            intent.putExtra("note_ex_file", file.getAbsolutePath());
        }
        sendBroadcast(intent);
        return i12;
    }

    /* renamed from: h */
    public final void m18744h(CloudResult cloudResult) {
        if (this.f16793b != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = "ssid='" + this.f16796e + "' and user_name='" + this.f16794c + "'";
            SQLiteDatabase sQLiteDatabase = this.f16793b;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("note_cloud_log", null, str, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "note_cloud_log", null, str, null, null, null, null);
            if (cursorQuery.getCount() <= 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("ssid", this.f16796e);
                contentValues.put("user_name", this.f16794c);
                contentValues.put("revision", Integer.valueOf(cloudResult.newRevision));
                contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
                SQLiteDatabase sQLiteDatabase2 = this.f16793b;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "note_cloud_log", null, contentValues);
                } else {
                    sQLiteDatabase2.insert("note_cloud_log", null, contentValues);
                }
            } else {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("revision", Integer.valueOf(cloudResult.newRevision));
                contentValues2.put("update_time", Long.valueOf(jCurrentTimeMillis));
                SQLiteDatabase sQLiteDatabase3 = this.f16793b;
                if (C0264s.m968a(sQLiteDatabase3)) {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase3, "note_cloud_log", contentValues2, str, null);
                } else {
                    sQLiteDatabase3.update("note_cloud_log", contentValues2, str, null);
                }
            }
            cursorQuery.close();
        }
    }

    /* renamed from: i */
    public final int m18745i() {
        C33145e c33145e = new C33145e();
        String strM134572c = c33145e.m134572c(this.f16793b, this.f16796e);
        String strM134574e = c33145e.m134574e(strM134572c);
        if (c33145e.m134589s(CloudSetsEx.get().getQueryBookMarkUrl(this.f16795d, this.f16796e, strM134574e), true) != 1) {
            return 0;
        }
        CloudResult cloudResultM134596z = c33145e.m134596z(CloudSetsEx.get().getUploadBookMarkUrl(this.f16795d, this.f16796e, strM134574e), strM134572c, this.f16794c + "_" + this.f16796e + ".bm", CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134596z.result != 0 || cloudResultM134596z.resultCode != 1 || cloudResultM134596z.newRevision <= 0 || this.f16793b == null) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "ssid='" + this.f16796e + "' and user_name='" + this.f16794c + "'";
        SQLiteDatabase sQLiteDatabase = this.f16793b;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("book_mark_cloud_log", null, str, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "book_mark_cloud_log", null, str, null, null, null, null);
        if (cursorQuery.getCount() <= 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("ssid", this.f16796e);
            contentValues.put("user_name", this.f16794c);
            contentValues.put("revision", Integer.valueOf(cloudResultM134596z.newRevision));
            contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
            SQLiteDatabase sQLiteDatabase2 = this.f16793b;
            if (C0264s.m968a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "book_mark_cloud_log", null, contentValues);
            } else {
                sQLiteDatabase2.insert("book_mark_cloud_log", null, contentValues);
            }
        } else {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("revision", Integer.valueOf(cloudResultM134596z.newRevision));
            contentValues2.put("update_time", Long.valueOf(jCurrentTimeMillis));
            SQLiteDatabase sQLiteDatabase3 = this.f16793b;
            if (C0264s.m968a(sQLiteDatabase3)) {
                NBSSQLiteInstrumentation.update(sQLiteDatabase3, "book_mark_cloud_log", contentValues2, str, null);
            } else {
                sQLiteDatabase3.update("book_mark_cloud_log", contentValues2, str, null);
            }
        }
        cursorQuery.close();
        return 0;
    }

    /* renamed from: j */
    public final int m18746j() throws IOException {
        C33145e c33145e = new C33145e();
        File file = new File(this.f16797f + "/note/" + this.f16796e + C41225c.f149684w);
        if (!file.exists()) {
            return 0;
        }
        String absolutePath = file.getAbsolutePath();
        String strM134573d = c33145e.m134573d(absolutePath);
        if (c33145e.m134589s(CloudSetsEx.get().getQueryNoteUrl(this.f16795d, this.f16796e, strM134573d), CloudSetsEx.get().getIsGyCloud()) != 1) {
            return 0;
        }
        CloudResult cloudResultM134586A = c33145e.m134586A(CloudSetsEx.get().getUploadNoteUrl(this.f16795d, this.f16796e, strM134573d), absolutePath, CloudSetsEx.get().getIsGyCloud());
        if (cloudResultM134586A.result != 0 || cloudResultM134586A.resultCode != 1 || cloudResultM134586A.newRevision <= 0) {
            return 0;
        }
        m18744h(cloudResultM134586A);
        return 0;
    }

    /* renamed from: k */
    public final int m18747k() throws IOException {
        C33145e c33145e = new C33145e();
        String str = this.f16797f + "/note/" + this.f16796e + "_txt.ann";
        String str2 = this.f16797f + "/note/" + this.f16796e + C41225c.f149684w;
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists()) {
            return 0;
        }
        String absolutePath = file.getAbsolutePath();
        String strM134573d = c33145e.m134573d(absolutePath);
        CloudResult cloudResultM134586A = c33145e.m134589s(CloudSetsEx.get().getQueryNoteUrl(this.f16795d, this.f16796e, strM134573d), CloudSetsEx.get().getIsGyCloud()) == 1 ? c33145e.m134586A(CloudSetsEx.get().getUploadNoteUrl(this.f16795d, this.f16796e, strM134573d), absolutePath, CloudSetsEx.get().getIsGyCloud()) : null;
        if (file2.exists()) {
            String absolutePath2 = file2.getAbsolutePath();
            String strM134573d2 = c33145e.m134573d(absolutePath2);
            if (c33145e.m134589s(CloudSetsEx.get().getQueryNoteUrlex(this.f16795d, this.f16796e, strM134573d2), CloudSetsEx.get().getIsGyCloud()) == 1) {
                cloudResultM134586A = c33145e.m134586A(CloudSetsEx.get().getUploadNoteUrlex(this.f16795d, this.f16796e, strM134573d2), absolutePath2, CloudSetsEx.get().getIsGyCloud());
            }
        }
        if (cloudResultM134586A == null || cloudResultM134586A.result != 0 || cloudResultM134586A.resultCode != 1 || cloudResultM134586A.newRevision <= 0) {
            return 0;
        }
        m18744h(cloudResultM134586A);
        return 0;
    }

    @Override // com.chaoxing.CloudService, android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        C6335d.m22919d().mo22905d(f16799p, "onCreate");
    }

    @Override // com.chaoxing.CloudService, android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C6335d.m22919d().mo22905d(f16799p, "onDestroy");
    }

    @Override // com.chaoxing.CloudService, android.app.IntentService
    public void onHandleIntent(Intent intent) {
        if (!CloudSetsEx.get().getIsGyCloud()) {
            super.onHandleIntent(intent);
            return;
        }
        try {
            boolean booleanExtra = intent.getBooleanExtra("extra_read", false);
            if (booleanExtra) {
                this.f16794c = intent.getStringExtra("extra_user_name");
            } else {
                this.f16794c = intent.getStringExtra("user_name");
            }
            this.f16795d = C6782k.m24724P(this.f16794c);
            this.f16796e = intent.getStringExtra("ssid");
            this.f16798g = intent.getIntExtra("book_type", -1);
            this.f16797f = intent.getStringExtra("user_root_dir");
            int intExtra = intent.getIntExtra("operation", 0);
            int intExtra2 = intent.getIntExtra("up_note", 0);
            int intExtra3 = intent.getIntExtra("up_bookmark", 0);
            this.f16793b = C33159s.m134700c();
            if (intExtra == 1) {
                if (booleanExtra || CloudSetsEx.get().cloudNote == 1) {
                    int i11 = this.f16798g;
                    if (i11 != 51 && i11 != 2 && i11 != 100) {
                        m18743g(false);
                    } else {
                        m18743g(true);
                    }
                }
                if (booleanExtra || CloudSetsEx.get().cloudBookMark == 1) {
                    m18742e();
                }
            } else if (intExtra == 2) {
                if (booleanExtra || CloudSetsEx.get().cloudNote == 1) {
                    int i12 = this.f16798g;
                    if (i12 != 51 && i12 != 2 && i12 != 100) {
                        if (intExtra2 == 1) {
                            m18746j();
                        }
                    } else {
                        int intExtra4 = intent.getIntExtra("up_oldnote", 0);
                        if (intExtra2 == 1 || intExtra4 == 1) {
                            m18747k();
                        }
                    }
                }
                if ((booleanExtra || CloudSetsEx.get().cloudBookMark == 1) && intExtra3 == 1) {
                    m18745i();
                }
            } else if (intExtra == 3) {
                if (booleanExtra || CloudSetsEx.get().cloudNote == 1) {
                    int i13 = this.f16798g;
                    if (i13 != 51 && i13 != 2 && i13 != 100) {
                        if (intExtra2 == 1) {
                            m18746j();
                        }
                    } else {
                        int intExtra5 = intent.getIntExtra("up_oldnote", 0);
                        if (intExtra2 == 1 || intExtra5 == 1) {
                            m18747k();
                        }
                    }
                }
            } else if (intExtra == 4) {
                m18739b(0);
            } else if (intExtra == 5) {
                m18741d(intent.getIntExtra("share", 0), 0);
            } else if (intExtra == 6) {
                String stringExtra = intent.getStringExtra("share_dir");
                String stringExtra2 = intent.getStringExtra("query_user_name");
                int i14 = this.f16798g;
                if (i14 != 51 && i14 != 2 && i14 != 100) {
                    m18738a(stringExtra, stringExtra2, false);
                } else {
                    m18738a(stringExtra, stringExtra2, true);
                }
            } else if (intExtra == 7) {
                m18740c(0);
            }
            if (booleanExtra && intExtra == 2) {
                C33159s.m134698a();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
