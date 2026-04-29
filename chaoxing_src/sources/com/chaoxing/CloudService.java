package com.chaoxing;

import android.app.IntentService;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import androidx.activity.C0264s;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.C6827b;
import com.chaoxing.document.CloudResult;
import com.chaoxing.document.CloudSetsEx;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import p1059wq.C41225c;
import p584ft.C33144d;
import p584ft.C33159s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CloudService extends IntentService {

    /* renamed from: h */
    public static final String f16784h = "CloudService";

    /* renamed from: i */
    public static final int f16785i = 1;

    /* renamed from: j */
    public static final int f16786j = 2;

    /* renamed from: k */
    public static final int f16787k = 3;

    /* renamed from: l */
    public static final int f16788l = 4;

    /* renamed from: m */
    public static final int f16789m = 5;

    /* renamed from: n */
    public static final int f16790n = 6;

    /* renamed from: o */
    public static final int f16791o = 7;

    /* renamed from: a */
    public String f16792a;

    /* renamed from: b */
    public SQLiteDatabase f16793b;

    /* renamed from: c */
    public String f16794c;

    /* renamed from: d */
    public String f16795d;

    /* renamed from: e */
    public String f16796e;

    /* renamed from: f */
    public String f16797f;

    /* renamed from: g */
    public int f16798g;

    public CloudService() {
        super(f16784h);
        this.f16792a = "https://cloud.chaoxing.com/chaoxing_cloud";
    }

    @Override // android.app.IntentService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: a */
    private int m18727a(String shareDir, String shareUserName, boolean pdftype) {
        CloudResult cloudResultM134571b;
        String str;
        C33144d c33144d = new C33144d();
        String str2 = this.f16792a + "/download.php?ssid=" + this.f16796e + "&user_name=" + C6782k.m24724P(shareUserName) + "&dl_share=1";
        String str3 = shareDir + "/" + this.f16796e + "_" + shareUserName + C41225c.f149684w;
        if (pdftype) {
            cloudResultM134571b = c33144d.m134571b(str2 + "&note_type=1", str3);
            str = shareDir + "/" + this.f16796e + "_" + shareUserName + "_txt.ann";
        } else {
            cloudResultM134571b = null;
            str = str3;
        }
        CloudResult cloudResultM134571b2 = c33144d.m134571b(str2, str);
        if (cloudResultM134571b2.result != 0 || cloudResultM134571b2.resultCode != 1 || cloudResultM134571b2.sendBroadcast != 1) {
            return 0;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.CLOUD_NOTIFY");
        intent.putExtra("note_file", str);
        intent.putExtra("dshare", 1);
        if (cloudResultM134571b != null && cloudResultM134571b.sendBroadcast == 1 && cloudResultM134571b.result == 0 && cloudResultM134571b.resultCode == 1) {
            intent.putExtra("note_ex_file", str3);
        }
        sendBroadcast(intent);
        return 0;
    }

    /* renamed from: b */
    private int m18728b(int type) {
        CloudResult cloudResultM134578i = new C33144d().m134578i(this.f16792a + "/query.php?ssid=" + this.f16796e + "&query_type=1");
        if (cloudResultM134578i.result != 0 || cloudResultM134578i.resultCode != 1 || cloudResultM134578i.sendBroadcast != 1) {
            return 0;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.CLOUD_NOTIFY");
        intent.putExtra("cloud_notify_type", 2);
        intent.putExtra("share_list", cloudResultM134578i.content);
        sendBroadcast(intent);
        return 0;
    }

    /* renamed from: c */
    private int m18729c(int type) {
        CloudResult cloudResultM134579j = new C33144d().m134579j(this.f16792a + "/query.php?ssid=" + this.f16796e + "&user_name=" + C6782k.m24724P(this.f16794c) + "&query_type=2");
        if (cloudResultM134579j.result == 0 && cloudResultM134579j.resultCode == 1) {
            if (cloudResultM134579j.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                intent.putExtra("cloud_notify_type", 5);
                intent.putExtra("share_status", cloudResultM134579j.share_status);
                sendBroadcast(intent);
            }
            if (this.f16793b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ContentValues contentValues = new ContentValues();
                contentValues.put("ssid", this.f16796e);
                contentValues.put("user_name", this.f16794c);
                contentValues.put("share", Integer.valueOf(cloudResultM134579j.share_status));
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
    private int m18730d(int share, int type) {
        boolean z11;
        CloudResult cloudResultM134580k = new C33144d().m134580k(this.f16792a + "/update.php?ssid=" + this.f16796e + "&user_name=" + C6782k.m24724P(this.f16794c) + "&share=" + share);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ssid='");
        sb2.append(this.f16796e);
        sb2.append("' and user_name='");
        sb2.append(this.f16794c);
        sb2.append("'");
        String string = sb2.toString();
        SQLiteDatabase sQLiteDatabase = this.f16793b;
        if (sQLiteDatabase != null) {
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("share_records", null, string, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "share_records", null, string, null, null, null, null);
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
        if (cloudResultM134580k.result == 0) {
            if (this.f16793b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z11) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("share", Integer.valueOf(share));
                    contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
                    SQLiteDatabase sQLiteDatabase2 = this.f16793b;
                    if (C0264s.m968a(sQLiteDatabase2)) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabase2, "share_records", contentValues, string, null);
                    } else {
                        sQLiteDatabase2.update("share_records", contentValues, string, null);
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
            if (cloudResultM134580k.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                int i11 = cloudResultM134580k.resultCode;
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
    private int m18731e() {
        int i11;
        boolean z11;
        C33144d c33144d = new C33144d();
        String strM24724P = C6782k.m24724P(this.f16794c);
        String strM134574e = c33144d.m134574e(c33144d.m134572c(this.f16793b, this.f16796e));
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
        CloudResult cloudResultM134581l = c33144d.m134581l(this.f16792a + "/download.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&up_type=1&file_md5=" + strM134574e + "&local_revison=" + i11);
        if (cloudResultM134581l.result == 0) {
            if (cloudResultM134581l.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                intent.putExtra("cloud_notify_type", 1);
                sendBroadcast(intent);
            }
            SQLiteDatabase sQLiteDatabase2 = this.f16793b;
            if (sQLiteDatabase2 != null && cloudResultM134581l.resultCode == 1) {
                m18737f(this.f16796e, sQLiteDatabase2, cloudResultM134581l.content);
                String strM134574e2 = c33144d.m134574e(cloudResultM134581l.content);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z11) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("revision", Integer.valueOf(cloudResultM134581l.newRevision));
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
                    contentValues2.put("revision", Integer.valueOf(cloudResultM134581l.newRevision));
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
    private int m18732g(boolean pdfType) throws IOException {
        int i11;
        boolean z11;
        CloudResult cloudResultM134582m;
        C33144d c33144d = new C33144d();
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
        String strM24724P = C6782k.m24724P(this.f16794c);
        String string = this.f16797f + "/note/" + this.f16796e + C41225c.f149684w;
        File file = new File(string);
        if (pdfType) {
            cloudResultM134582m = c33144d.m134582m(this.f16792a + "/download.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&file_md5=" + (file.exists() ? c33144d.m134573d(file.getAbsolutePath()) : "") + "&local_revison=" + i11 + "&note_type=1", file.getAbsolutePath());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f16797f);
            sb2.append("/note/");
            sb2.append(this.f16796e);
            sb2.append("_txt.ann");
            string = sb2.toString();
        } else {
            cloudResultM134582m = null;
        }
        File file2 = new File(string);
        String strM134573d = file2.exists() ? c33144d.m134573d(file2.getAbsolutePath()) : "";
        StringBuilder sb3 = new StringBuilder();
        boolean z12 = z11;
        sb3.append(this.f16792a);
        sb3.append("/download.php?ssid=");
        sb3.append(this.f16796e);
        sb3.append("&user_name=");
        sb3.append(strM24724P);
        sb3.append("&file_md5=");
        sb3.append(strM134573d);
        sb3.append("&local_revison=");
        sb3.append(i11);
        CloudResult cloudResultM134582m2 = c33144d.m134582m(sb3.toString(), file2.getAbsolutePath());
        if (cloudResultM134582m2.result == 0 && cloudResultM134582m2.resultCode == 1) {
            String absolutePath = file2.getAbsolutePath();
            if (this.f16793b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM134573d2 = c33144d.m134573d(absolutePath);
                if (z12) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("revision", Integer.valueOf(cloudResultM134582m2.newRevision));
                    contentValues.put("last_update_md5", strM134573d2);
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
                    contentValues2.put("revision", Integer.valueOf(cloudResultM134582m2.newRevision));
                    contentValues2.put("last_update_md5", strM134573d2);
                    contentValues2.put("update_time", Long.valueOf(jCurrentTimeMillis));
                    SQLiteDatabase sQLiteDatabase3 = this.f16793b;
                    if (C0264s.m968a(sQLiteDatabase3)) {
                        NBSSQLiteInstrumentation.insert(sQLiteDatabase3, "note_cloud_log", null, contentValues2);
                    } else {
                        sQLiteDatabase3.insert("note_cloud_log", null, contentValues2);
                    }
                }
            }
            if (cloudResultM134582m2.sendBroadcast == 1) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CLOUD_NOTIFY");
                intent.putExtra("note_file", absolutePath);
                if (cloudResultM134582m != null && cloudResultM134582m.sendBroadcast == 1 && cloudResultM134582m.result == 0 && cloudResultM134582m.resultCode == 1) {
                    intent.putExtra("note_ex_file", file.getAbsolutePath());
                }
                sendBroadcast(intent);
            }
        }
        return 0;
    }

    /* renamed from: h */
    private void m18733h(CloudResult cloudResult) {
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
    private int m18734i() {
        C33144d c33144d = new C33144d();
        String strM24724P = C6782k.m24724P(this.f16794c);
        String strM134572c = c33144d.m134572c(this.f16793b, this.f16796e);
        if (c33144d.m134576g(this.f16792a + "/query.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&up_type=1", strM134572c) != 1) {
            return 0;
        }
        CloudResult cloudResultM134583n = c33144d.m134583n(this.f16792a + "/upload.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&up_type=1&content_md5=" + c33144d.m134574e(strM134572c), strM134572c, this.f16794c + "_" + this.f16796e + ".bm");
        if (cloudResultM134583n.result != 0 || cloudResultM134583n.resultCode != 1 || cloudResultM134583n.newRevision <= 0 || this.f16793b == null) {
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
            contentValues.put("revision", Integer.valueOf(cloudResultM134583n.newRevision));
            contentValues.put("update_time", Long.valueOf(jCurrentTimeMillis));
            SQLiteDatabase sQLiteDatabase2 = this.f16793b;
            if (C0264s.m968a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabase2, "book_mark_cloud_log", null, contentValues);
            } else {
                sQLiteDatabase2.insert("book_mark_cloud_log", null, contentValues);
            }
        } else {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("revision", Integer.valueOf(cloudResultM134583n.newRevision));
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
    private int m18735j() throws IOException {
        C33144d c33144d = new C33144d();
        String str = this.f16797f + "/note/" + this.f16796e + C41225c.f149684w;
        String strM24724P = C6782k.m24724P(this.f16794c);
        File file = new File(str);
        if (!file.exists()) {
            return 0;
        }
        String absolutePath = file.getAbsolutePath();
        if (c33144d.m134577h(this.f16792a + "/query.php?ssid=" + this.f16796e + "&user_name=" + strM24724P, absolutePath) != 1) {
            return 0;
        }
        CloudResult cloudResultM134584o = c33144d.m134584o(this.f16792a + "/upload.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&content_md5=" + c33144d.m134573d(absolutePath), absolutePath);
        if (cloudResultM134584o.result != 0 || cloudResultM134584o.resultCode != 1 || cloudResultM134584o.newRevision <= 0) {
            return 0;
        }
        m18733h(cloudResultM134584o);
        return 0;
    }

    /* renamed from: k */
    private int m18736k() throws IOException {
        C33144d c33144d = new C33144d();
        String str = this.f16797f + "/note/" + this.f16796e + "_txt.ann";
        String strM24724P = C6782k.m24724P(this.f16794c);
        String str2 = this.f16797f + "/note/" + this.f16796e + C41225c.f149684w;
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists()) {
            return 0;
        }
        String absolutePath = file.getAbsolutePath();
        if (c33144d.m134577h(this.f16792a + "/query.php?ssid=" + this.f16796e + "&user_name=" + strM24724P, absolutePath) == 1) {
            String str3 = this.f16792a + "/upload.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&content_md5=" + c33144d.m134573d(absolutePath);
            if (file2.exists()) {
                String absolutePath2 = file2.getAbsolutePath();
                c33144d.m134584o(this.f16792a + "/upload.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&content_md5=" + c33144d.m134573d(absolutePath2) + "&note_type=1", absolutePath2);
            }
            CloudResult cloudResultM134584o = c33144d.m134584o(str3, absolutePath);
            if (cloudResultM134584o.result != 0 || cloudResultM134584o.resultCode != 1 || cloudResultM134584o.newRevision <= 0) {
                return 0;
            }
            m18733h(cloudResultM134584o);
            return 0;
        }
        if (!file2.exists()) {
            return 0;
        }
        String absolutePath3 = file2.getAbsolutePath();
        if (c33144d.m134577h(this.f16792a + "/query.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&note_type=1", absolutePath3) != 1) {
            return 0;
        }
        c33144d.m134584o(this.f16792a + "/upload.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&content_md5=" + c33144d.m134573d(absolutePath3) + "&note_type=1", absolutePath3);
        CloudResult cloudResultM134584o2 = c33144d.m134584o(this.f16792a + "/upload.php?ssid=" + this.f16796e + "&user_name=" + strM24724P + "&content_md5=" + c33144d.m134573d(absolutePath), absolutePath);
        if (cloudResultM134584o2.result != 0 || cloudResultM134584o2.resultCode != 1 || cloudResultM134584o2.newRevision <= 0) {
            return 0;
        }
        m18733h(cloudResultM134584o2);
        return 0;
    }

    /* renamed from: f */
    public void m18737f(String ssid, SQLiteDatabase userDb, String content) {
        String str;
        try {
            JSONArray jSONArray = new JSONArray(content);
            C6827b c6827b = new C6827b(null);
            c6827b.m24995a(ssid);
            int i11 = 0;
            while (i11 < jSONArray.length()) {
                int i12 = jSONArray.getJSONObject(i11).getInt("bmtype");
                String string = jSONArray.getJSONObject(i11).getString("title");
                int i13 = jSONArray.getJSONObject(i11).getInt("page_type");
                int i14 = jSONArray.getJSONObject(i11).getInt("page_no");
                String string2 = jSONArray.getJSONObject(i11).getString("remark");
                String string3 = jSONArray.getJSONObject(i11).getString("font_type");
                int i15 = jSONArray.getJSONObject(i11).getInt("font_no");
                if (i12 == 0) {
                    String str2 = ssid;
                    c6827b.m25012r(str2, i13, i14, i15, string3, "");
                    ssid = str2;
                } else {
                    if (i12 == 1) {
                        str = ssid;
                        c6827b.m25009o(str, string, i13, i14, string2, i15, string3, "");
                    }
                    i11++;
                    ssid = str;
                }
                str = ssid;
                i11++;
                ssid = str;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        try {
            boolean booleanExtra = intent.getBooleanExtra("extra_read", false);
            if (booleanExtra) {
                String stringExtra = intent.getStringExtra("extra_cloud_svr");
                String stringExtra2 = intent.getStringExtra("extra_user_name");
                if (stringExtra != null && stringExtra.length() > 0 && stringExtra2 != null && stringExtra2.length() > 0) {
                    this.f16792a = stringExtra;
                    this.f16794c = stringExtra2;
                }
                return;
            }
            this.f16794c = intent.getStringExtra("user_name");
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
                    if (i11 == 51 || i11 == 2 || i11 == 100) {
                        m18732g(true);
                    } else {
                        m18732g(false);
                    }
                }
                if (booleanExtra || CloudSetsEx.get().cloudBookMark == 1) {
                    m18731e();
                }
            } else if (intExtra == 2) {
                if (booleanExtra || CloudSetsEx.get().cloudNote == 1) {
                    int i12 = this.f16798g;
                    if (i12 == 51 || i12 == 2 || i12 == 100) {
                        int intExtra4 = intent.getIntExtra("up_oldnote", 0);
                        if (intExtra2 == 1 || intExtra4 == 1) {
                            m18736k();
                        }
                    } else if (intExtra2 == 1) {
                        m18735j();
                    }
                }
                if ((booleanExtra || CloudSetsEx.get().cloudBookMark == 1) && intExtra3 == 1) {
                    m18734i();
                }
            } else if (intExtra == 3) {
                if (booleanExtra || CloudSetsEx.get().cloudNote == 1) {
                    int i13 = this.f16798g;
                    if (i13 == 51 || i13 == 2 || i13 == 100) {
                        int intExtra5 = intent.getIntExtra("up_oldnote", 0);
                        if (intExtra2 == 1 || intExtra5 == 1) {
                            m18736k();
                        }
                    } else if (intExtra2 == 1) {
                        m18735j();
                    }
                }
            } else if (intExtra == 4) {
                m18728b(0);
            } else if (intExtra == 5) {
                m18730d(intent.getIntExtra("share", 0), 0);
            } else if (intExtra == 6) {
                String stringExtra3 = intent.getStringExtra("share_dir");
                String stringExtra4 = intent.getStringExtra("query_user_name");
                int i14 = this.f16798g;
                if (i14 == 51 || i14 == 2 || i14 == 100) {
                    m18727a(stringExtra3, stringExtra4, true);
                } else {
                    m18727a(stringExtra3, stringExtra4, false);
                }
            } else if (intExtra == 7) {
                m18729c(0);
            }
            if (booleanExtra && intExtra == 2) {
                C33159s.m134698a();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public CloudService(String name) {
        super(name);
        this.f16792a = "https://cloud.chaoxing.com/chaoxing_cloud";
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        CloudSetsEx.get();
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
