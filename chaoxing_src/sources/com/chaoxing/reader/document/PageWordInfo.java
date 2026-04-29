package com.chaoxing.reader.document;

import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageWordInfo {
    public int fileID = 0;
    public LineInfo[] lines;

    public String getFirstWordRecord() {
        LineInfo[] lineInfoArr = this.lines;
        if (lineInfoArr == null || lineInfoArr.length <= 0) {
            return "";
        }
        return this.fileID + "|" + this.lines[0].firstWordToRecord();
    }

    public String getLastWordRecord() {
        LineInfo[] lineInfoArr = this.lines;
        if (lineInfoArr == null || lineInfoArr.length <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.fileID);
        sb2.append("|");
        sb2.append(this.lines[r1.length - 1].lastWordToRecord());
        return sb2.toString();
    }

    public LineInfo[] getLines() {
        if (this.lines == null) {
            this.lines = new LineInfo[0];
        }
        return this.lines;
    }

    public int lineCount() {
        LineInfo[] lineInfoArr = this.lines;
        if (lineInfoArr != null) {
            return lineInfoArr.length;
        }
        return 0;
    }

    public void printLog(String tag) {
        LineInfo[] lineInfoArr = this.lines;
        if (lineInfoArr == null || lineInfoArr.length <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            LineInfo[] lineInfoArr2 = this.lines;
            if (i11 >= lineInfoArr2.length) {
                return;
            }
            lineInfoArr2[i11].printLog(tag);
            i11++;
        }
    }

    public String subString(int length) {
        LineInfo[] lineInfoArr = this.lines;
        String str = "";
        if (lineInfoArr != null && lineInfoArr.length > 0) {
            int i11 = 0;
            int i12 = 0;
            boolean z11 = false;
            while (true) {
                LineInfo[] lineInfoArr2 = this.lines;
                if (i11 >= lineInfoArr2.length) {
                    break;
                }
                LineInfo lineInfo = lineInfoArr2[i11];
                int i13 = 0;
                while (true) {
                    if (i13 >= lineInfo.words.length) {
                        break;
                    }
                    if (i12 >= length) {
                        z11 = true;
                        break;
                    }
                    str = str + lineInfo.words[i13].toWord();
                    i12++;
                    i13++;
                }
                if (z11) {
                    return str;
                }
                if (i11 != this.lines.length - 1) {
                    str = str + "  ";
                }
                i11++;
            }
        }
        return str;
    }

    public String toString() {
        String str = "fileID:" + this.fileID + ", ";
        LineInfo[] lineInfoArr = this.lines;
        if (lineInfoArr == null || lineInfoArr.length <= 0) {
            return "{" + str + C37850f.f139769d;
        }
        int i11 = 0;
        String str2 = "{";
        while (true) {
            if (i11 >= this.lines.length) {
                return str2 + C37850f.f139769d;
            }
            if (i11 == r5.length - 1) {
                str2 = str2 + "{" + str + this.lines[i11].toString() + C37850f.f139769d;
            } else {
                str2 = str2 + "{" + str + this.lines[i11].toString() + "},";
            }
            i11++;
        }
    }

    public String toWord() {
        LineInfo[] lineInfoArr = this.lines;
        if (lineInfoArr == null || lineInfoArr.length <= 0) {
            return "";
        }
        String str = "{";
        int i11 = 0;
        while (true) {
            if (i11 >= this.lines.length) {
                return str + C37850f.f139769d;
            }
            if (i11 == r2.length - 1) {
                str = str + "[" + this.lines[i11].toWord() + "]";
            } else {
                str = str + "[" + this.lines[i11].toWord() + "],";
            }
            i11++;
        }
    }
}
