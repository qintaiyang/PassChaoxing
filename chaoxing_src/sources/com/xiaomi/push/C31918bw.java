package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.service.C32154ah;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31918bw {

    /* renamed from: a */
    private static volatile C31918bw f122085a;

    /* renamed from: a */
    private Context f122086a;

    /* renamed from: a */
    private AbstractC31917bv f122087a;

    /* renamed from: a */
    private final HashMap<String, AbstractC31916bu> f122089a = new HashMap<>();

    /* renamed from: a */
    private ThreadPoolExecutor f122090a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    private final ArrayList<a> f122088a = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.bw$a */
    public static abstract class a implements Runnable {

        /* renamed from: a */
        private a f122094a;

        /* renamed from: a */
        private String f122095a;

        /* renamed from: a */
        private WeakReference<Context> f122096a;

        /* renamed from: b */
        protected String f122098b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        protected AbstractC31916bu f122093a = null;

        /* renamed from: a */
        private Random f122097a = new Random();

        /* renamed from: a */
        private int f122092a = 0;

        /* renamed from: a */
        public Object mo128831a() {
            return null;
        }

        /* renamed from: a */
        public abstract void mo128849a(Context context, SQLiteDatabase sQLiteDatabase);

        public a(String str) {
            this.f122095a = str;
        }

        /* renamed from: a */
        public void m128850a(AbstractC31916bu abstractC31916bu, Context context) {
            this.f122093a = abstractC31916bu;
            this.f122098b = abstractC31916bu.m128835a();
            this.f122096a = new WeakReference<>(context);
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            WeakReference<Context> weakReference = this.f122096a;
            if (weakReference == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            final Context context = weakReference.get();
            if (context != null && context.getFilesDir() != null && this.f122093a != null && !TextUtils.isEmpty(this.f122095a)) {
                File file = new File(this.f122095a);
                AbstractRunnableC32215u.m131244a(context, new File(file.getParentFile(), C31896ba.m128758b(file.getAbsolutePath())), new Runnable() { // from class: com.xiaomi.push.bw.a.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        SQLiteDatabase sQLiteDatabaseMo128846a = null;
                        try {
                            try {
                                sQLiteDatabaseMo128846a = a.this.mo128846a();
                                if (sQLiteDatabaseMo128846a != null && sQLiteDatabaseMo128846a.isOpen()) {
                                    sQLiteDatabaseMo128846a.beginTransaction();
                                    a.this.mo128849a(context, sQLiteDatabaseMo128846a);
                                    sQLiteDatabaseMo128846a.setTransactionSuccessful();
                                }
                                if (sQLiteDatabaseMo128846a != null) {
                                    try {
                                        sQLiteDatabaseMo128846a.endTransaction();
                                    } catch (Exception e11) {
                                        e = e11;
                                        AbstractC31818b.m128231a(e);
                                        a.this.mo128848a(context);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                }
                                AbstractC31916bu abstractC31916bu = a.this.f122093a;
                                if (abstractC31916bu != null) {
                                    abstractC31916bu.close();
                                }
                            } catch (Throwable th2) {
                                if (sQLiteDatabaseMo128846a != null) {
                                    try {
                                        sQLiteDatabaseMo128846a.endTransaction();
                                    } catch (Exception e12) {
                                        AbstractC31818b.m128231a(e12);
                                        a.this.mo128848a(context);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        throw th2;
                                    }
                                }
                                AbstractC31916bu abstractC31916bu2 = a.this.f122093a;
                                if (abstractC31916bu2 != null) {
                                    abstractC31916bu2.close();
                                }
                                a.this.mo128848a(context);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th2;
                            }
                        } catch (Exception e13) {
                            AbstractC31818b.m128231a(e13);
                            if (sQLiteDatabaseMo128846a != null) {
                                try {
                                    sQLiteDatabaseMo128846a.endTransaction();
                                } catch (Exception e14) {
                                    e = e14;
                                    AbstractC31818b.m128231a(e);
                                    a.this.mo128848a(context);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                            AbstractC31916bu abstractC31916bu3 = a.this.f122093a;
                            if (abstractC31916bu3 != null) {
                                abstractC31916bu3.close();
                            }
                        }
                        a.this.mo128848a(context);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: a */
        public boolean m128852a() {
            return this.f122093a == null || TextUtils.isEmpty(this.f122098b) || this.f122096a == null;
        }

        /* renamed from: a */
        public void m128851a(a aVar) {
            this.f122094a = aVar;
        }

        /* renamed from: a */
        public void mo128828a(Context context, Object obj) {
            C31918bw.m128838a(context).m128842a(this);
        }

        /* renamed from: a */
        public String m128847a() {
            return this.f122095a;
        }

        /* renamed from: a */
        public SQLiteDatabase mo128846a() {
            return this.f122093a.getWritableDatabase();
        }

        /* renamed from: a */
        public void mo128848a(Context context) {
            a aVar = this.f122094a;
            if (aVar != null) {
                aVar.mo128828a(context, mo128831a());
            }
            m128853b(context);
        }

        /* renamed from: b */
        public void m128853b(Context context) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.bw$d */
    public static class d extends a {

        /* renamed from: a */
        private String f122110a;

        /* renamed from: a */
        protected String[] f122111a;

        @Override // com.xiaomi.push.C31918bw.a
        /* renamed from: a */
        public void mo128849a(Context context, SQLiteDatabase sQLiteDatabase) {
            String str = this.f122098b;
            String str2 = this.f122110a;
            String[] strArr = this.f122111a;
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabase, str, str2, strArr);
            } else {
                sQLiteDatabase.delete(str, str2, strArr);
            }
        }

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.f122110a = str2;
            this.f122111a = strArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.bw$e */
    public static class e extends a {

        /* renamed from: a */
        private ContentValues f122112a;

        @Override // com.xiaomi.push.C31918bw.a
        /* renamed from: a */
        public void mo128849a(Context context, SQLiteDatabase sQLiteDatabase) {
            String str = this.f122098b;
            ContentValues contentValues = this.f122112a;
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabase, str, null, contentValues);
            } else {
                sQLiteDatabase.insert(str, null, contentValues);
            }
        }

        public e(String str, ContentValues contentValues) {
            super(str);
            this.f122112a = contentValues;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.bw$b */
    public static abstract class b<T> extends a {

        /* renamed from: a */
        private int f122101a;

        /* renamed from: a */
        private String f122102a;

        /* renamed from: a */
        private List<String> f122103a;

        /* renamed from: a */
        private String[] f122104a;

        /* renamed from: b */
        private List<T> f122105b;

        /* renamed from: c */
        private String f122106c;

        /* renamed from: d */
        private String f122107d;

        /* renamed from: e */
        private String f122108e;

        /* renamed from: a */
        public abstract T mo128830a(Context context, Cursor cursor);

        @Override // com.xiaomi.push.C31918bw.a
        /* renamed from: a */
        public void mo128849a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.f122105b.clear();
            List<String> list = this.f122103a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f122103a.size()];
                this.f122103a.toArray(strArr2);
                strArr = strArr2;
            }
            int i11 = this.f122101a;
            String strValueOf = i11 > 0 ? String.valueOf(i11) : null;
            String str = super.f122098b;
            String str2 = this.f122102a;
            String[] strArr3 = this.f122104a;
            String str3 = this.f122106c;
            String str4 = this.f122107d;
            String str5 = this.f122108e;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, strArr, str2, strArr3, str3, str4, str5, strValueOf) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, strArr, str2, strArr3, str3, str4, str5, strValueOf);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    T tMo128830a = mo128830a(context, cursorQuery);
                    if (tMo128830a != null) {
                        this.f122105b.add(tMo128830a);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            mo128832a(context, (List) this.f122105b);
        }

        /* renamed from: a */
        public abstract void mo128832a(Context context, List<T> list);

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i11) {
            super(str);
            this.f122105b = new ArrayList();
            this.f122103a = list;
            this.f122102a = str2;
            this.f122104a = strArr;
            this.f122106c = str3;
            this.f122107d = str4;
            this.f122108e = str5;
            this.f122101a = i11;
        }

        @Override // com.xiaomi.push.C31918bw.a
        /* renamed from: a */
        public SQLiteDatabase mo128846a() {
            return ((a) this).f122093a.getReadableDatabase();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.bw$c */
    public static class c extends a {

        /* renamed from: a */
        private ArrayList<a> f122109a;

        @Override // com.xiaomi.push.C31918bw.a
        /* renamed from: a */
        public void mo128849a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<a> it = this.f122109a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.mo128849a(context, sQLiteDatabase);
                }
            }
        }

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            ArrayList<a> arrayList2 = new ArrayList<>();
            this.f122109a = arrayList2;
            arrayList2.addAll(arrayList);
        }

        @Override // com.xiaomi.push.C31918bw.a
        /* renamed from: a */
        public final void mo128848a(Context context) {
            super.mo128848a(context);
            Iterator<a> it = this.f122109a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.mo128848a(context);
                }
            }
        }
    }

    /* renamed from: a */
    public static C31918bw m128838a(Context context) {
        if (f122085a == null) {
            synchronized (C31918bw.class) {
                try {
                    if (f122085a == null) {
                        f122085a = new C31918bw(context);
                    }
                } finally {
                }
            }
        }
        return f122085a;
    }

    /* renamed from: b */
    public void m128845b(a aVar) {
        AbstractC31916bu abstractC31916buM128836a;
        if (aVar == null) {
            return;
        }
        if (this.f122087a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM128847a = aVar.m128847a();
        synchronized (this.f122089a) {
            try {
                abstractC31916buM128836a = this.f122089a.get(strM128847a);
                if (abstractC31916buM128836a == null) {
                    abstractC31916buM128836a = this.f122087a.m128836a(this.f122086a, strM128847a);
                    this.f122089a.put(strM128847a, abstractC31916buM128836a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f122090a.isShutdown()) {
            return;
        }
        aVar.m128850a(abstractC31916buM128836a, this.f122086a);
        m128843a((Runnable) aVar);
    }

    private C31918bw(Context context) {
        this.f122086a = context;
    }

    /* renamed from: a */
    private void m128840a() {
        C31873ae.m128579a(this.f122086a).m128591b(new C31873ae.a() { // from class: com.xiaomi.push.bw.1
            @Override // com.xiaomi.push.C31873ae.a
            /* renamed from: a */
            public String mo128271a() {
                return "100957";
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (C31918bw.this.f122088a) {
                    try {
                        if (C31918bw.this.f122088a.size() > 0) {
                            if (C31918bw.this.f122088a.size() > 1) {
                                C31918bw c31918bw = C31918bw.this;
                                c31918bw.m128844a(c31918bw.f122088a);
                            } else {
                                C31918bw c31918bw2 = C31918bw.this;
                                c31918bw2.m128845b((a) c31918bw2.f122088a.get(0));
                            }
                            C31918bw.this.f122088a.clear();
                            System.gc();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }, C32154ah.m130805a(this.f122086a).m130809a(EnumC32041gk.StatDataProcessFrequency.m129895a(), 5));
    }

    /* renamed from: a */
    public void m128842a(a aVar) {
        AbstractC31916bu abstractC31916buM128836a;
        if (aVar == null) {
            return;
        }
        if (this.f122087a != null) {
            String strM128847a = aVar.m128847a();
            synchronized (this.f122089a) {
                try {
                    abstractC31916buM128836a = this.f122089a.get(strM128847a);
                    if (abstractC31916buM128836a == null) {
                        abstractC31916buM128836a = this.f122087a.m128836a(this.f122086a, strM128847a);
                        this.f122089a.put(strM128847a, abstractC31916buM128836a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f122090a.isShutdown()) {
                return;
            }
            aVar.m128850a(abstractC31916buM128836a, this.f122086a);
            synchronized (this.f122088a) {
                this.f122088a.add(aVar);
                m128840a();
            }
            return;
        }
        throw new IllegalStateException("should exec init method first!");
    }

    /* renamed from: a */
    public void m128843a(Runnable runnable) {
        if (this.f122090a.isShutdown()) {
            return;
        }
        this.f122090a.execute(runnable);
    }

    /* renamed from: a */
    public String m128841a(String str) {
        return m128837a(str).m128835a();
    }

    /* renamed from: a */
    public void m128844a(ArrayList<a> arrayList) {
        if (this.f122087a != null) {
            HashMap map = new HashMap();
            if (this.f122090a.isShutdown()) {
                return;
            }
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.m128852a()) {
                    next.m128850a(m128837a(next.m128847a()), this.f122086a);
                }
                ArrayList arrayList2 = (ArrayList) map.get(next.m128847a());
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(next.m128847a(), arrayList2);
                }
                arrayList2.add(next);
            }
            for (String str : map.keySet()) {
                ArrayList arrayList3 = (ArrayList) map.get(str);
                if (arrayList3 != null && arrayList3.size() > 0) {
                    c cVar = new c(str, arrayList3);
                    cVar.m128850a(((a) arrayList3.get(0)).f122093a, this.f122086a);
                    this.f122090a.execute(cVar);
                }
            }
            return;
        }
        throw new IllegalStateException("should exec setDbHelperFactory method first!");
    }

    /* renamed from: a */
    private AbstractC31916bu m128837a(String str) {
        AbstractC31916bu abstractC31916buM128836a = this.f122089a.get(str);
        if (abstractC31916buM128836a != null) {
            return abstractC31916buM128836a;
        }
        synchronized (this.f122089a) {
            if (abstractC31916buM128836a == null) {
                try {
                    abstractC31916buM128836a = this.f122087a.m128836a(this.f122086a, str);
                    this.f122089a.put(str, abstractC31916buM128836a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return abstractC31916buM128836a;
    }
}
