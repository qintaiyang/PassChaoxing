package com.chaoxing.reader;

import com.chaoxing.reader.p262db.ReadingRecord;
import com.chaoxing.router.reader.bean.CBook;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface ReadingRecordsLoaderCallback {
    void onComplete(String userId, List<CBook> cBookList, List<ReadingRecord> recordList);
}
