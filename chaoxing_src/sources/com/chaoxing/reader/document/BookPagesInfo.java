package com.chaoxing.reader.document;

import android.text.TextUtils;
import com.chaoxing.core.util.C6782k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookPagesInfo {
    private int index = 0;
    private int vfileID = 0;
    private int contentID = 0;
    private int offset = 0;

    public BookPagesInfo() {
    }

    public int setRecord(String record) {
        if (record != "") {
            String[] strArrM24721M = C6782k.m24721M(record, "|");
            for (int i11 = 0; i11 < strArrM24721M.length; i11++) {
                String str = strArrM24721M[i11];
                if (!str.equals("")) {
                    if (i11 == 0) {
                        this.vfileID = Integer.valueOf(str).intValue();
                    }
                    if (i11 == 1) {
                        this.contentID = Integer.valueOf(str).intValue();
                    }
                    if (i11 == 2) {
                        this.offset = Integer.valueOf(str).intValue();
                    }
                }
            }
        }
        return 0;
    }

    private BookPagesInfo getBookPageInfo(String record) {
        if (record.equals("")) {
            return null;
        }
        String[] strArrSplit = record.split("|");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (TextUtils.isEmpty(strArrSplit[i11]) && i11 == 0) {
                this.vfileID = Integer.valueOf(strArrSplit[0]).intValue();
            }
        }
        return null;
    }

    public int getContentID() {
        return this.contentID;
    }

    public int getFileID() {
        return this.vfileID;
    }

    public int getIndex() {
        return this.index;
    }

    public int getOffset() {
        return this.offset;
    }

    public String getRecord() {
        return this.vfileID + "|" + this.contentID + "|" + this.offset;
    }

    public void setContentID(int id2) {
        this.contentID = id2;
    }

    public void setFileID(int id2) {
        this.vfileID = id2;
    }

    public void setIndex(int idx) {
        this.index = idx;
    }

    public void setOffset(int size) {
        this.offset = size;
    }

    public String toString() {
        return "index:" + this.index + ", fileID:" + this.vfileID + ", contentID:" + this.contentID + ", offset:" + this.offset;
    }

    public BookPagesInfo(String sRecord) {
        setRecord(sRecord);
    }
}
