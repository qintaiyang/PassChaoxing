package com.meizu.p356m0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.p348i0.C28955c;
import com.meizu.p348i0.InterfaceC28953a;
import com.meizu.p350j0.C28959c;
import com.meizu.p362p0.C29005c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.pro.C30836f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.m0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28980a implements InterfaceC28983d {

    /* renamed from: f */
    private static final String f109057f = "a";

    /* renamed from: a */
    private SQLiteDatabase f109058a;

    /* renamed from: b */
    private final C28981b f109059b;

    /* renamed from: c */
    private final String[] f109060c = {"id", "eventData", "dateCreated"};

    /* renamed from: d */
    private long f109061d = -1;

    /* renamed from: e */
    private final int f109062e;

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: a */
    public C28959c mo116005a() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Map<String, Object> map : m116006a(this.f109062e)) {
            C28955c c28955c = new C28955c();
            c28955c.m115811a((Map) map.get("eventData"));
            linkedList.add((Long) map.get("id"));
            arrayList.add(c28955c);
        }
        return new C28959c(arrayList, linkedList);
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: b */
    public long mo116010b() {
        if (m116012c()) {
            return DatabaseUtils.queryNumEntries(this.f109058a, C30836f.f118372ax);
        }
        return 0L;
    }

    /* renamed from: a */
    private String m116002a(Context context) {
        String str = null;
        try {
            str = (String) Class.forName("com.meizu.cloud.utils.ProcessUtils").getDeclaredMethod("getCurrentProcessName", Context.class).invoke(null, context);
        } catch (Exception e11) {
            DebugLogger.m115483e(f109057f, "getCurrentProcessName error " + e11.getMessage());
        }
        if (TextUtils.isEmpty(str)) {
            return "PushEvents.db";
        }
        return str + "_PushEvents.db";
    }

    /* renamed from: b */
    public long m116011b(InterfaceC28953a interfaceC28953a) throws IOException {
        if (m116012c()) {
            byte[] bArrM116004a = m116004a((Map<String, String>) interfaceC28953a.mo115807b());
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("eventData", bArrM116004a);
            SQLiteDatabase sQLiteDatabase = this.f109058a;
            this.f109061d = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(C30836f.f118372ax, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, C30836f.f118372ax, null, contentValues);
        }
        C29005c.m116084a(f109057f, "Added event to database: " + this.f109061d, new Object[0]);
        return this.f109061d;
    }

    /* renamed from: c */
    public boolean m116012c() {
        SQLiteDatabase sQLiteDatabase = this.f109058a;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }

    public C28980a(Context context, int i11) {
        this.f109059b = C28981b.m116014a(context, m116002a(context));
        m116013d();
        this.f109062e = i11;
    }

    /* renamed from: a */
    public List<Map<String, Object>> m116006a(int i11) {
        return m116007a(null, "id ASC LIMIT " + i11);
    }

    /* renamed from: d */
    public void m116013d() {
        if (!m116012c()) {
            try {
                SQLiteDatabase writableDatabase = this.f109059b.getWritableDatabase();
                this.f109058a = writableDatabase;
                writableDatabase.enableWriteAheadLogging();
            } catch (Exception e11) {
                C29005c.m116085b(f109057f, " open database error " + e11.getMessage(), new Object[0]);
            }
        }
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    public boolean isOpen() {
        return m116012c();
    }

    /* renamed from: a */
    public List<Map<String, Object>> m116007a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (m116012c()) {
            SQLiteDatabase sQLiteDatabase = this.f109058a;
            String[] strArr = this.f109060c;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C30836f.f118372ax, strArr, str, null, null, null, str2) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C30836f.f118372ax, strArr, str, null, null, null, str2);
            cursorQuery.moveToFirst();
            while (!cursorQuery.isAfterLast()) {
                HashMap map = new HashMap(4);
                map.put("id", Long.valueOf(cursorQuery.getLong(0)));
                map.put("eventData", m116003a(cursorQuery.getBlob(1)));
                map.put("dateCreated", cursorQuery.getString(2));
                cursorQuery.moveToNext();
                arrayList.add(map);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Map<String, String> m116003a(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            HashMap map = (HashMap) objectInputStream.readObject();
            objectInputStream.close();
            byteArrayInputStream.close();
            return map;
        } catch (IOException | ClassNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: a */
    public void mo116008a(InterfaceC28953a interfaceC28953a) throws IOException {
        m116011b(interfaceC28953a);
    }

    @Override // com.meizu.p356m0.InterfaceC28983d
    /* renamed from: a */
    public boolean mo116009a(long j11) {
        int iDelete;
        if (m116012c()) {
            SQLiteDatabase sQLiteDatabase = this.f109058a;
            String str = "id=" + j11;
            iDelete = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C30836f.f118372ax, str, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C30836f.f118372ax, str, null);
        } else {
            iDelete = -1;
        }
        C29005c.m116084a(f109057f, "Removed event from database: " + j11, new Object[0]);
        return iDelete == 1;
    }

    /* renamed from: a */
    public static byte[] m116004a(Map<String, String> map) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
