package com.chaoxing.reader;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.reader.p262db.ReadingRecord;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.router.reader.bean.CBook;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadingRecordLoader {
    private static final ExecutorService SERIAL_EXECUTOR = Executors.newSingleThreadExecutor();
    private static Handler mHandler;
    private Context mContext;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.ReadingRecordLoader$a */
    public final class RunnableC23503a implements Runnable {
        CBook mCBook;
        ReadingRecordLoaderCallback mCallback;
        String mUserId;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.ReadingRecordLoader$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ReadingRecord val$record;

            public a(final ReadingRecord val$record) {
                this.val$record = val$record;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC23503a runnableC23503a = RunnableC23503a.this;
                ReadingRecordLoaderCallback readingRecordLoaderCallback = runnableC23503a.mCallback;
                if (readingRecordLoaderCallback != null) {
                    readingRecordLoaderCallback.onComplete(runnableC23503a.mUserId, runnableC23503a.mCBook, this.val$record);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC23503a(String userId, CBook cBook, ReadingRecordLoaderCallback callback) {
            this.mUserId = userId;
            this.mCBook = cBook;
            this.mCallback = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C23893r.m97225c(this.mCBook.getId())) {
                CBook cBook = this.mCBook;
                cBook.setId(cBook.calcId());
            }
            if (!C23893r.m97225c(this.mCBook.getId())) {
                ReadingRecordLoader.mHandler.post(new a(C23521c.m94828c(ReadingRecordLoader.this.mContext).m94833g(this.mUserId, this.mCBook.getId())));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.ReadingRecordLoader$b */
    public final class RunnableC23504b implements Runnable {
        List<CBook> mCBookList;
        ReadingRecordsLoaderCallback mCallback;
        String mUserId;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.ReadingRecordLoader$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$recordList;

            public a(final List val$recordList) {
                this.val$recordList = val$recordList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC23504b runnableC23504b = RunnableC23504b.this;
                ReadingRecordsLoaderCallback readingRecordsLoaderCallback = runnableC23504b.mCallback;
                if (readingRecordsLoaderCallback != null) {
                    readingRecordsLoaderCallback.onComplete(runnableC23504b.mUserId, runnableC23504b.mCBookList, this.val$recordList);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC23504b(String userId, List<CBook> cBookList, ReadingRecordsLoaderCallback callback) {
            this.mUserId = userId;
            ArrayList arrayList = new ArrayList();
            this.mCBookList = arrayList;
            if (cBookList != null) {
                arrayList.addAll(cBookList);
            }
            this.mCallback = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (CBook cBook : this.mCBookList) {
                if (C23893r.m97225c(cBook.getId())) {
                    cBook.setId(cBook.calcId());
                }
                if (!C23893r.m97225c(cBook.getId())) {
                    arrayList.add(C23521c.m94828c(ReadingRecordLoader.this.mContext).m94833g(this.mUserId, cBook.getId()));
                }
            }
            ReadingRecordLoader.mHandler.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public void loadReadingRecord(String userId, CBook cBook, ReadingRecordLoaderCallback callback) {
        if (callback == null) {
            return;
        }
        SERIAL_EXECUTOR.execute(new RunnableC23503a(userId, cBook, callback));
    }

    public void loadReadingRecords(String userId, List<CBook> cBookList, ReadingRecordsLoaderCallback callback) {
        if (callback == null) {
            return;
        }
        SERIAL_EXECUTOR.execute(new RunnableC23504b(userId, cBookList, callback));
    }

    public ReadingRecordLoader(Context context) {
        this.mContext = context.getApplicationContext();
        mHandler = new Handler(Looper.getMainLooper());
    }
}
