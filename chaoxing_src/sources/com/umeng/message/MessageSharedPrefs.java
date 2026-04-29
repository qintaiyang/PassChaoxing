package com.umeng.message;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.message.common.UPLog;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31303y6;
import com.umeng.message.proguard.AbstractC31313z5;
import com.umeng.message.proguard.C31286x0;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MessageSharedPrefs {

    /* renamed from: d */
    public static volatile MessageSharedPrefs f119611d;

    /* renamed from: a */
    public final Context f119612a;

    /* renamed from: b */
    public final C31286x0 f119613b = new C31286x0("push");

    /* renamed from: c */
    public Boolean f119614c = null;

    /* renamed from: a */
    public final void m126615a(String str, String str2, int i11, long j11) {
        Cursor cursorQuery = null;
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            try {
                this.f119612a.getContentResolver().delete(AbstractC31303y6.m126903a(this.f119612a), "type=?", new String[]{str2});
            } catch (Exception e11) {
                UPLog.m126625e("Prefs", e11);
            }
            String[] strArr = {str, str2, i11 + ""};
            cursorQuery = applicationM126914a.getContentResolver().query(AbstractC31303y6.m126903a(applicationM126914a), null, "alias=? and type=? and exclusive=?", strArr, "time desc");
            ContentValues contentValues = new ContentValues();
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            contentValues.put(RemoteMessageConst.TTL, Long.valueOf(j11));
            contentValues.put("type", str2);
            contentValues.put("alias", str);
            contentValues.put("exclusive", Integer.valueOf(i11));
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                this.f119612a.getContentResolver().insert(AbstractC31303y6.m126903a(applicationM126914a), contentValues);
            } else {
                this.f119612a.getContentResolver().update(AbstractC31303y6.m126903a(applicationM126914a), contentValues, "alias=? and type=? and exclusive=?", strArr);
            }
        } catch (Exception e12) {
            UPLog.m126625e("Prefs", e12);
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable th2) {
                UPLog.m126625e("Prefs", th2);
            }
        }
    }

    /* renamed from: b */
    public final boolean m126618b(String str) {
        long jM126874a = this.f119613b.m126874a(str.concat("interval"), 0L);
        if (jM126874a > 0) {
            return Math.abs(System.currentTimeMillis() - this.f119613b.m126874a(str.concat("ts"), 0L)) / 1000 >= jM126874a;
        }
        return true;
    }

    public static MessageSharedPrefs getInstance(Context context) {
        if (f119611d == null) {
            synchronized (MessageSharedPrefs.class) {
                try {
                    if (f119611d == null) {
                        f119611d = new MessageSharedPrefs(context);
                    }
                } finally {
                }
            }
        }
        return f119611d;
    }

    private void setMessageAppKey(String str) {
        if (AbstractC31273v9.m126869c(this.f119612a)) {
            if (TextUtils.isEmpty(str)) {
                UPLog.m126626e("Prefs", "appkey is empty!");
            } else {
                C31286x0.m126872b(this.f119613b.m126875a("appkey"), String.valueOf(str));
            }
        }
    }

    private void setMessageAppSecret(String str) {
        if (AbstractC31273v9.m126869c(this.f119612a)) {
            if (TextUtils.isEmpty(str)) {
                UPLog.m126626e("Prefs", "message secret is empty!");
            } else {
                C31286x0.m126872b(this.f119613b.m126875a("message_secret"), String.valueOf(str));
            }
        }
    }

    private void setMessageChannel(String str) {
        if (AbstractC31273v9.m126869c(this.f119612a)) {
            C31286x0.m126872b(this.f119613b.m126875a("channel"), String.valueOf(str));
        }
    }

    /* renamed from: d */
    public final boolean m126620d() {
        Throwable th2;
        long jM126874a;
        try {
            jM126874a = this.f119613b.m126874a("start_time", 0L);
            if (jM126874a > 0) {
                try {
                    UPLog.m126627i("Prefs", "today first start:", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(jM126874a)));
                } catch (Throwable th3) {
                    th2 = th3;
                    UPLog.m126625e("Prefs", th2);
                    return AbstractC31273v9.m126866a(jM126874a);
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            jM126874a = 0;
        }
        return AbstractC31273v9.m126866a(jM126874a);
    }

    public MessageSharedPrefs(Context context) {
        this.f119612a = context.getApplicationContext();
    }

    /* renamed from: c */
    public final int m126619c() {
        Calendar calendar = Calendar.getInstance();
        String str = String.format(Locale.getDefault(), "%d.%d.", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(6)));
        String strM126871a = C31286x0.m126871a(this.f119613b.m126875a("re_pop_times"), "");
        if (strM126871a.startsWith(str)) {
            try {
                return Integer.parseInt(strM126871a.replace(str, ""));
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* renamed from: b */
    public final int m126617b() {
        Calendar calendar = Calendar.getInstance();
        String str = String.format(Locale.getDefault(), "%d.%d.", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(6)));
        String strM126871a = C31286x0.m126871a(this.f119613b.m126875a("ia_times"), "");
        if (strM126871a.startsWith(str)) {
            try {
                return Integer.parseInt(strM126871a.replace(str, ""));
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m126610a(int i11, String str) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            cursorQuery = this.f119612a.getContentResolver().query(AbstractC31303y6.m126903a(this.f119612a), new String[]{"alias"}, "type=? and exclusive=?", new String[]{str, String.valueOf(i11)}, "time desc");
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToFirst();
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("alias"));
                            try {
                                cursorQuery.close();
                                return string;
                            } catch (Throwable th3) {
                                UPLog.m126625e("Prefs", th3);
                                return string;
                            }
                        }
                    } catch (Exception e11) {
                        exc = e11;
                        UPLog.m126625e("Prefs", exc);
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th4) {
                                UPLog.m126625e("Prefs", th4);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        try {
                            cursor.close();
                            throw th2;
                        } catch (Throwable th6) {
                            UPLog.m126625e("Prefs", th6);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                    return null;
                } catch (Throwable th7) {
                    UPLog.m126625e("Prefs", th7);
                }
            }
            return null;
        } catch (Exception e12) {
            exc = e12;
            cursorQuery = null;
        } catch (Throwable th8) {
            th2 = th8;
            if (cursor == null) {
            }
        }
    }

    /* renamed from: a */
    public final boolean m126616a(int i11, String str, String str2) {
        boolean z11;
        String[] strArr;
        Cursor cursorQuery = null;
        try {
            try {
                strArr = new String[]{str2, str, String.valueOf(i11)};
                UPLog.m126627i("Prefs", "type", str2, "alias", str, "exclusive", Integer.valueOf(i11));
                z11 = false;
            } catch (Exception e11) {
                e = e11;
                z11 = false;
            }
            try {
                cursorQuery = this.f119612a.getContentResolver().query(AbstractC31303y6.m126903a(this.f119612a), null, "type=? and alias=? and exclusive=?", strArr, null);
            } catch (Exception e12) {
                e = e12;
                UPLog.m126625e("Prefs", e);
                if (0 != 0) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        UPLog.m126625e("Prefs", th2);
                    }
                }
                return z11;
            }
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                        return false;
                    } catch (Throwable th3) {
                        UPLog.m126625e("Prefs", th3);
                    }
                }
                return false;
            }
            int count = cursorQuery.getCount();
            UPLog.m126627i("Prefs", "count", Integer.valueOf(count));
            if (count <= 0) {
                try {
                    cursorQuery.close();
                    return false;
                } catch (Throwable th4) {
                    UPLog.m126625e("Prefs", th4);
                    return false;
                }
            }
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("type"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("alias"));
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex(RemoteMessageConst.TTL));
            boolean z12 = Math.abs(System.currentTimeMillis() - cursorQuery.getLong(cursorQuery.getColumnIndex("time"))) < 1000 * j11;
            UPLog.m126627i("Prefs", "type", string, "alias", string2, "alive", Boolean.valueOf(z12), RemoteMessageConst.TTL, Long.valueOf(j11));
            if (z12 && TextUtils.equals(string, str2)) {
                if (TextUtils.equals(str, string2)) {
                    try {
                        cursorQuery.close();
                        return true;
                    } catch (Throwable th5) {
                        UPLog.m126625e("Prefs", th5);
                        return true;
                    }
                }
            }
            cursorQuery.close();
            return z11;
        } catch (Throwable th6) {
            if (0 != 0) {
                try {
                    cursorQuery.close();
                    throw th6;
                } catch (Throwable th7) {
                    UPLog.m126625e("Prefs", th7);
                    throw th6;
                }
            }
            throw th6;
        }
    }

    /* renamed from: a */
    public final void m126614a(String str, long j11) {
        C31286x0.m126872b(this.f119613b.m126875a(str.concat("interval")), String.valueOf(j11));
        C31286x0.m126872b(this.f119613b.m126875a(str.concat("ts")), String.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: a */
    public final void m126613a(String str) {
        this.f119613b.m126879b(str.concat("interval"));
        this.f119613b.m126879b(str.concat("ts"));
    }

    /* renamed from: a */
    public final void m126612a(Application application) {
        this.f119613b.m126879b("has_register");
        this.f119613b.m126879b("start_time");
        this.f119613b.m126879b("re_pop_times");
        this.f119613b.m126879b("re_pop_cfg");
        this.f119613b.m126879b("tags");
        this.f119613b.m126879b("tag_remain");
        m126613a("tag_add_");
        m126613a("tag_del_");
        m126613a("tag_get_");
        m126613a("alias_del_");
        m126613a("alias_set_");
        m126613a("alias_add_");
        try {
            ContentResolver contentResolver = application.getContentResolver();
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("content");
            builder.authority(AbstractC31303y6.m126904b(application));
            builder.path("MsgAliasDeleteAll");
            contentResolver.delete(builder.build(), null, null);
        } catch (Throwable th2) {
            UPLog.m126625e("Prefs", th2);
        }
    }

    /* renamed from: a */
    public final String m126609a() {
        return C31286x0.m126871a(this.f119613b.m126875a(RemoteMessageConst.DEVICE_TOKEN), "");
    }

    /* renamed from: a */
    public final void m126611a(int i11) {
        Calendar calendar = Calendar.getInstance();
        C31286x0.m126872b(this.f119613b.m126875a("re_pop_times"), String.format(Locale.getDefault(), "%d.%d.%d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(6)), Integer.valueOf(i11)));
    }
}
