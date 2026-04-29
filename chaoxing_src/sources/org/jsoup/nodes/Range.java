package org.jsoup.nodes;

import com.xiaomi.mipush.sdk.Constants;
import org.jsoup.helper.Validate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Range {
    private static final Range Untracked;
    private static final Position UntrackedPos;
    private final Position end;
    private final Position start;
    private static final String RangeKey = Attributes.internalKey("jsoup.sourceRange");
    private static final String EndRangeKey = Attributes.internalKey("jsoup.endSourceRange");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Position {
        private final int columnNumber;
        private final int lineNumber;
        private final int pos;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                Position position = (Position) obj;
                if (this.pos == position.pos && this.lineNumber == position.lineNumber && this.columnNumber == position.columnNumber) {
                    return true;
                }
            }
            return false;
        }

        public int columnNumber() {
            return this.columnNumber;
        }

        public int hashCode() {
            return (((this.pos * 31) + this.lineNumber) * 31) + this.columnNumber;
        }

        public int lineNumber() {
            return this.lineNumber;
        }

        public int pos() {
            return this.pos;
        }

        public String toString() {
            return this.lineNumber + "," + this.columnNumber + Constants.COLON_SEPARATOR + this.pos;
        }

        public Position(int i11, int i12, int i13) {
            this.pos = i11;
            this.lineNumber = i12;
            this.columnNumber = i13;
        }

        public boolean isTracked() {
            if (this != Range.UntrackedPos) {
                return true;
            }
            return false;
        }
    }

    static {
        Position position = new Position(-1, -1, -1);
        UntrackedPos = position;
        Untracked = new Range(position, position);
    }

    /* renamed from: of */
    public static Range m158151of(Node node, boolean z11) {
        String str = z11 ? RangeKey : EndRangeKey;
        return !node.hasAttr(str) ? Untracked : (Range) Validate.ensureNotNull(node.attributes().getUserData(str));
    }

    public Position end() {
        return this.end;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Range range = (Range) obj;
        if (this.start.equals(range.start)) {
            return this.end.equals(range.end);
        }
        return false;
    }

    public int hashCode() {
        return (this.start.hashCode() * 31) + this.end.hashCode();
    }

    public boolean isTracked() {
        return this != Untracked;
    }

    public Position start() {
        return this.start;
    }

    public String toString() {
        return this.start + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.end;
    }

    public Range(Position position, Position position2) {
        this.start = position;
        this.end = position2;
    }

    public void track(Node node, boolean z11) {
        String str;
        Attributes attributes = node.attributes();
        if (z11) {
            str = RangeKey;
        } else {
            str = EndRangeKey;
        }
        attributes.putUserData(str, this);
    }
}
