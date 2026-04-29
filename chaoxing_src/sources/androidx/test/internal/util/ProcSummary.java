package androidx.test.internal.util;

import androidx.annotation.VisibleForTesting;
import io.noties.markwon.ext.latex.C34207e;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ProcSummary {
    public final String cmdline;
    public final String name;
    public final String parent;
    public final String pid;
    public final String realUid;
    public final long startTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    public static class Builder {
        private String cmdline;
        private String name;
        private String parent;
        private String pid;
        private String realUid;
        private long startTime;

        public ProcSummary build() {
            return new ProcSummary(this);
        }

        public Builder withCmdline(String cmdline) {
            this.cmdline = cmdline;
            return this;
        }

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withStartTime(long startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder withParent(String ppid) throws NumberFormatException {
            try {
                Integer.parseInt(ppid);
                this.parent = ppid;
                return this;
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("not a pid: " + ppid);
            }
        }

        public Builder withPid(String pid) throws NumberFormatException {
            try {
                Integer.parseInt(pid);
                this.pid = pid;
                return this;
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("not a pid: " + pid);
            }
        }

        public Builder withRealUid(String uid) throws NumberFormatException {
            try {
                Integer.parseInt(uid);
                this.realUid = uid;
                return this;
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("not a uid: " + uid);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SummaryException extends RuntimeException {
        public SummaryException(String msg, Throwable cause) {
            super(msg, cause);
        }

        public SummaryException(String msg) {
            super(msg);
        }
    }

    public boolean equals(Object o11) {
        if (o11 == null || !(o11 instanceof ProcSummary)) {
            return false;
        }
        ProcSummary procSummary = (ProcSummary) o11;
        return procSummary.name.equals(this.name) && procSummary.pid.equals(this.pid) && procSummary.parent.equals(this.parent) && procSummary.realUid.equals(this.realUid) && procSummary.cmdline.equals(this.cmdline) && procSummary.startTime == this.startTime;
    }

    private ProcSummary(Builder b11) {
        this.name = (String) Checks.checkNotNull(b11.name);
        this.pid = (String) Checks.checkNotNull(b11.pid);
        this.realUid = (String) Checks.checkNotNull(b11.realUid);
        this.parent = (String) Checks.checkNotNull(b11.parent);
        this.cmdline = (String) Checks.checkNotNull(b11.cmdline);
        this.startTime = b11.startTime;
    }

    @VisibleForTesting
    public static ProcSummary parse(String statLine, String statusContent, String cmdline) {
        String[] strArrSplit = statLine.substring(statLine.lastIndexOf(41) + 2).split(" ", -1);
        String strSubstring = statusContent.substring(statusContent.indexOf("\nUid:") + 1);
        return new Builder().withPid(statLine.substring(0, statLine.indexOf(32))).withName(statLine.substring(statLine.indexOf(40) + 1, statLine.lastIndexOf(41))).withParent(strArrSplit[1]).withRealUid(strSubstring.substring(0, strSubstring.indexOf(10)).split("\\s", -1)[1]).withCmdline(cmdline.trim().replace((char) 0, C34207e.f129636e)).withStartTime(Long.parseLong(strArrSplit[19])).build();
    }

    private static final String readToString(File path) throws Throwable {
        StringBuilder sb2 = new StringBuilder();
        char[] cArr = new char[1024];
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(new FileInputStream(path));
                while (true) {
                    try {
                        int i11 = inputStreamReader2.read(cArr, 0, 1024);
                        if (i11 == -1) {
                            break;
                        }
                        sb2.append(cArr, 0, i11);
                    } catch (IOException e11) {
                        e = e11;
                        throw new SummaryException("Could not read: " + String.valueOf(path), e);
                    } catch (RuntimeException e12) {
                        e = e12;
                        throw new SummaryException("Error reading: " + String.valueOf(path), e);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = inputStreamReader2;
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                }
                String string = sb2.toString();
                try {
                    inputStreamReader2.close();
                } catch (IOException unused2) {
                }
                return string;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e = e13;
        } catch (RuntimeException e14) {
            e = e14;
        }
    }

    public static ProcSummary summarize(String pid) {
        return parse(readToString(new File(new File("/proc", pid), "stat")), readToString(new File(new File("/proc", pid), "status")), readToString(new File(new File("/proc", pid), "cmdline")));
    }

    public int hashCode() {
        return this.pid.hashCode();
    }

    public String toString() {
        return String.format("ProcSummary(name: '%s', cmdline: '%s', pid: '%s', parent: '%s', realUid: '%s', startTime: %d)", this.name, this.cmdline, this.pid, this.parent, this.realUid, Long.valueOf(this.startTime));
    }
}
