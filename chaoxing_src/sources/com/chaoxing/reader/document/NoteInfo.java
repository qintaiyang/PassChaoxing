package com.chaoxing.reader.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteInfo {
    public int index = -1;
    public int curPageID = -1;
    public int curBookId = -1;
    public int curFileId = -1;
    public int type = 0;
    public int s_contentID = -1;
    public int s_offset = -1;
    public int e_contentID = -1;
    public int e_offset = -1;
    public int status = 1;
    public int colorIndex = 0;
    private int s_unicodID = -1;
    private int e_unicodID = -1;
    private int s_lineIndex = -1;
    private int e_lineIndex = -1;
    private String noteTag = "";

    private String unicodeToString(int unicode) {
        return String.valueOf((char) unicode);
    }

    public void init() {
        this.index = -1;
        this.curPageID = -1;
        this.curBookId = -1;
        this.curFileId = -1;
        this.type = 0;
        this.s_contentID = -1;
        this.s_offset = -1;
        this.e_contentID = -1;
        this.e_offset = -1;
        this.status = 1;
        this.colorIndex = 0;
        this.s_unicodID = -1;
        this.e_unicodID = -1;
        this.s_lineIndex = 0;
        this.e_lineIndex = 0;
        this.noteTag = "";
    }

    public boolean existBeginWord() {
        return this.s_contentID >= 0;
    }

    public boolean existEndWord() {
        return this.e_contentID >= 0;
    }

    public int getBookID() {
        return this.curBookId;
    }

    public int getColorIndex() {
        return this.colorIndex;
    }

    public int getContentID_E() {
        return this.e_contentID;
    }

    public int getContentID_S() {
        return this.s_contentID;
    }

    public int getFileID() {
        return this.curFileId;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLineIndex_E() {
        return this.e_lineIndex;
    }

    public int getLineIndex_S() {
        return this.s_lineIndex;
    }

    public String getNoteBeginAndEndInfo() {
        return "s_contentID:" + this.s_contentID + ", s_offset:" + this.s_offset + ", e_contentID:" + this.e_contentID + ", e_offset:" + this.e_offset;
    }

    public String getNoteTag() {
        return this.noteTag;
    }

    public int getOffset_E() {
        return this.e_offset;
    }

    public int getOffset_S() {
        return this.s_offset;
    }

    public int getPageID() {
        return this.curPageID;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public int getUnicodID_E() {
        return this.e_unicodID;
    }

    public int getUnicodID_S() {
        return this.s_unicodID;
    }

    public String getWordBeginAndEnd() {
        return (this.s_unicodID + "=" + unicodeToString(this.s_unicodID) + "<<==>>") + this.e_unicodID + "=" + unicodeToString(this.e_unicodID);
    }

    public boolean hasWord() {
        int i11 = this.s_contentID;
        if (i11 == -1) {
            return false;
        }
        int i12 = this.e_contentID;
        if (i11 < i12) {
            return true;
        }
        if (i11 != i12) {
            return false;
        }
        int i13 = this.s_offset;
        if (i13 <= -1 || this.e_offset - i13 <= 0) {
            return i13 > -1 && this.e_offset < 0;
        }
        return true;
    }

    public boolean isContainWordInfo(WordInfo wordInfo) {
        int i11 = wordInfo.contentID;
        int i12 = wordInfo.offset;
        int i13 = this.s_contentID;
        if (i13 >= i11 || this.e_contentID <= i11) {
            return (i13 == i11 && i11 == this.e_contentID) ? this.s_offset <= i12 && this.e_offset >= i12 : i13 == i11 ? this.s_offset <= i12 : this.e_contentID == i11 && this.e_offset >= i12;
        }
        return true;
    }

    public int selectedLines() {
        int i11;
        int i12 = this.s_lineIndex;
        if (i12 == -1 && this.e_lineIndex == -1) {
            return (this.e_contentID >= 0 || this.e_offset >= 0 || this.s_contentID < 0 || this.s_offset < 0) ? 0 : 1;
        }
        if (i12 <= -1 || (i11 = this.e_lineIndex) <= -1) {
            return 0;
        }
        return (i11 - i12) + 1;
    }

    public void setBookID(int bid) {
        this.curBookId = bid;
    }

    public void setColorIndex(int idx) {
        this.colorIndex = idx;
    }

    public void setContentID_E(int ecd) {
        this.e_contentID = ecd;
    }

    public void setContentID_S(int scd) {
        this.s_contentID = scd;
    }

    public void setEndWord(WordInfo wi2) {
        this.e_contentID = wi2.contentID;
        this.e_offset = wi2.offset;
        this.e_unicodID = wi2.WordUnicod;
        this.e_lineIndex = wi2.getLineIndex();
    }

    public void setFileID(int fid) {
        this.curFileId = fid;
    }

    public void setIndex(int idx) {
        this.index = idx;
    }

    public void setLineIndex_E(int ei2) {
        this.e_lineIndex = ei2;
    }

    public void setLineIndex_S(int si2) {
        this.s_lineIndex = si2;
    }

    public void setNoteTag(String tag) {
        this.noteTag = tag;
    }

    public void setOffset_E(int os2) {
        this.e_offset = os2;
    }

    public void setOffset_S(int os2) {
        this.s_offset = os2;
    }

    public void setPageID(int pid) {
        this.curPageID = pid;
    }

    public void setStartWord(WordInfo wi2) {
        this.s_contentID = wi2.contentID;
        this.s_offset = wi2.offset;
        this.s_unicodID = wi2.WordUnicod;
        this.s_lineIndex = wi2.getLineIndex();
        if (existEndWord()) {
            return;
        }
        setEndWord(wi2);
    }

    public void setStatus(int stu) {
        this.status = stu;
    }

    public void setType(int tp2) {
        this.type = tp2;
    }

    public void setUnicodID_E(int eud) {
        this.e_unicodID = eud;
    }

    public void setUnicodID_S(int sud) {
        this.s_unicodID = sud;
    }

    public String toString() {
        return ((("index:" + this.index + ", curPageID:" + this.curPageID + ", curBookId:" + this.curBookId + ", curFileId:" + this.curFileId + ", type:" + this.type + ", s_contentID:") + this.s_contentID + ", s_offset:" + this.s_offset + ", e_contentID:" + this.e_contentID + ", e_offset:" + this.e_offset + ", status:") + this.status + ", colorIndex:" + this.colorIndex + ", s_unicodID:" + this.s_unicodID + "=" + unicodeToString(this.s_unicodID) + ", e_unicodID:") + this.e_unicodID + "=" + unicodeToString(this.e_unicodID) + ", s_lineIndex:" + this.s_lineIndex + ", e_lineIndex:" + this.e_lineIndex;
    }

    public int getNoteID() {
        return getBookID();
    }

    public void setNoteID(int nid) {
        setBookID(nid);
    }
}
