package com.xiaomi.push.providers;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.providers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32104a extends SQLiteOpenHelper {

    /* renamed from: a */
    private static int f123815a = 1;

    /* renamed from: a */
    public static final Object f123816a = new Object();

    /* renamed from: a */
    private static final String[] f123817a = {"package_name", "TEXT", "message_ts", " LONG DEFAULT 0 ", "bytes", " LONG DEFAULT 0 ", C30777bt.f117943T, " INT DEFAULT -1 ", "rcv", " INT DEFAULT -1 ", Constants.KEY_IMSI, "TEXT"};

    public C32104a(Context context) {
        super(context, "traffic.db", (SQLiteDatabase.CursorFactory) null, f123815a);
    }

    /* renamed from: a */
    private void m130593a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        StringBuilder sb2 = new StringBuilder("CREATE TABLE traffic(_id INTEGER  PRIMARY KEY ,");
        int i11 = 0;
        while (true) {
            String[] strArr = f123817a;
            if (i11 >= strArr.length - 1) {
                break;
            }
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(strArr[i11]);
            sb2.append(" ");
            sb2.append(strArr[i11 + 1]);
            i11 += 2;
        }
        sb2.append(");");
        String string = sb2.toString();
        if (C0264s.m968a(sQLiteDatabase)) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string);
        } else {
            sQLiteDatabase.execSQL(string);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        synchronized (f123816a) {
            try {
                m130593a(sQLiteDatabase);
            } catch (SQLException e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
