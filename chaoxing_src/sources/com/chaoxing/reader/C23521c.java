package com.chaoxing.reader;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.chaoxing.reader.epub.AbstractC23652k1;
import com.chaoxing.reader.epub.C23717z1;
import com.chaoxing.reader.p262db.CReaderDatabase;
import com.chaoxing.reader.p262db.Preference;
import com.chaoxing.reader.p262db.ReadingRecord;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23521c {

    /* renamed from: b */
    public static C23521c f87528b;

    /* renamed from: a */
    public CReaderDatabase f87529a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.c$a */
    public class a extends AbstractC23652k1<Preference, Boolean> {
        public a() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Boolean> mo94836d(Preference preference) {
            try {
                return C23521c.this.f87529a.mo94847i().mo94862e(preference.getUserId()) == null ? C23521c.this.f87529a.mo94847i().mo94859b(preference) > 0 ? C23717z1.m95811k(Boolean.TRUE) : C23717z1.m95808a("保存失败", Boolean.FALSE) : C23521c.this.f87529a.mo94847i().mo94860c(preference) > 0 ? C23717z1.m95811k(Boolean.TRUE) : C23717z1.m95808a("更新失败", Boolean.FALSE);
            } catch (Exception e11) {
                e11.printStackTrace();
                return C23717z1.m95808a(e11.getMessage(), Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.c$b */
    public class b extends AbstractC23652k1<Preference, Boolean> {
        public b() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Boolean> mo94836d(Preference preference) {
            try {
                return C23521c.this.f87529a.mo94847i().mo94858a(preference) > 0 ? C23717z1.m95811k(Boolean.TRUE) : C23717z1.m95808a("保存失败", Boolean.FALSE);
            } catch (Exception e11) {
                e11.printStackTrace();
                return C23717z1.m95808a(e11.getMessage(), Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.c$c */
    public class c extends AbstractC23652k1<ReadingRecord, Boolean> {
        public c() {
        }

        @Override // com.chaoxing.reader.epub.AbstractC23652k1
        @NonNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C23717z1<Boolean> mo94836d(ReadingRecord record) {
            try {
                ReadingRecord readingRecordMo94871d = C23521c.this.f87529a.mo94848j().mo94871d(record.getUserId(), record.getBookId());
                if (readingRecordMo94871d == null) {
                    return C23521c.this.f87529a.mo94848j().mo94869b(record) > 0 ? C23717z1.m95811k(Boolean.TRUE) : C23717z1.m95808a("保存失败", Boolean.FALSE);
                }
                if (record.getPageNumber() == 0 || record.getPageCount() == 0) {
                    record.setPageNumber(readingRecordMo94871d.getPageNumber());
                    record.setPageCount(readingRecordMo94871d.getPageCount());
                }
                return C23521c.this.f87529a.mo94848j().mo94868a(record) > 0 ? C23717z1.m95811k(Boolean.TRUE) : C23717z1.m95808a("更新失败", Boolean.FALSE);
            } catch (Exception e11) {
                e11.printStackTrace();
                return C23717z1.m95808a(e11.getMessage(), Boolean.FALSE);
            }
        }
    }

    /* renamed from: c */
    public static C23521c m94828c(Context context) {
        if (f87528b == null) {
            synchronized (C23521c.class) {
                try {
                    if (f87528b == null) {
                        f87528b = new C23521c(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f87528b;
    }

    /* renamed from: b */
    public LiveData<C23717z1<Boolean>> m94829b(Preference preference) {
        return new b().m95501b(preference);
    }

    /* renamed from: d */
    public LiveData<Preference> m94830d(@NonNull String userId) {
        return this.f87529a.mo94847i().mo94861d(userId);
    }

    /* renamed from: e */
    public Preference m94831e(String userId) {
        return this.f87529a.mo94847i().mo94862e(userId);
    }

    /* renamed from: f */
    public LiveData<ReadingRecord> m94832f(@NonNull String userId, @NonNull String bookId) {
        return this.f87529a.mo94848j().mo94870c(userId, bookId);
    }

    /* renamed from: g */
    public ReadingRecord m94833g(@NonNull String userId, @NonNull String bookId) {
        return this.f87529a.mo94848j().mo94871d(userId, bookId);
    }

    /* renamed from: h */
    public LiveData<C23717z1<Boolean>> m94834h(Preference preference) {
        return new a().m95501b(preference);
    }

    /* renamed from: i */
    public LiveData<C23717z1<Boolean>> m94835i(ReadingRecord record) {
        return new c().m95501b(record);
    }

    public C23521c(Context context) {
        this.f87529a = CReaderDatabase.m94846h(context.getApplicationContext());
    }
}
