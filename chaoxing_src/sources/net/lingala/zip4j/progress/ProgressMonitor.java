package net.lingala.zip4j.progress;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ProgressMonitor {

    /* renamed from: a */
    public State f140026a;

    /* renamed from: b */
    public long f140027b;

    /* renamed from: c */
    public long f140028c;

    /* renamed from: d */
    public int f140029d;

    /* renamed from: e */
    public Task f140030e;

    /* renamed from: f */
    public String f140031f;

    /* renamed from: g */
    public Result f140032g;

    /* renamed from: h */
    public Exception f140033h;

    /* renamed from: i */
    public boolean f140034i;

    /* renamed from: j */
    public boolean f140035j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Result {
        SUCCESS,
        WORK_IN_PROGRESS,
        ERROR,
        CANCELLED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        READY,
        BUSY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Task {
        NONE,
        ADD_ENTRY,
        REMOVE_ENTRY,
        CALCULATE_CRC,
        EXTRACT_ENTRY,
        MERGE_ZIP_FILES,
        SET_COMMENT,
        RENAME_FILE
    }

    /* renamed from: a */
    public void m156107a() {
        this.f140032g = Result.SUCCESS;
        this.f140029d = 100;
        m156120n();
    }

    /* renamed from: b */
    public void m156108b(Exception exc) {
        this.f140032g = Result.ERROR;
        this.f140033h = exc;
        m156120n();
    }

    /* renamed from: d */
    public Task m156110d() {
        return this.f140030e;
    }

    /* renamed from: e */
    public Exception m156111e() {
        return this.f140033h;
    }

    /* renamed from: f */
    public String m156112f() {
        return this.f140031f;
    }

    /* renamed from: g */
    public int m156113g() {
        return this.f140029d;
    }

    /* renamed from: h */
    public Result m156114h() {
        return this.f140032g;
    }

    /* renamed from: i */
    public State m156115i() {
        return this.f140026a;
    }

    /* renamed from: j */
    public long m156116j() {
        return this.f140027b;
    }

    /* renamed from: k */
    public long m156117k() {
        return this.f140028c;
    }

    /* renamed from: l */
    public boolean m156118l() {
        return this.f140034i;
    }

    /* renamed from: m */
    public boolean m156119m() {
        return this.f140035j;
    }

    /* renamed from: n */
    public final void m156120n() {
        this.f140030e = Task.NONE;
        this.f140026a = State.READY;
    }

    /* renamed from: o */
    public void m156121o(boolean z11) {
        this.f140034i = z11;
    }

    /* renamed from: p */
    public void m156122p(Task task) {
        this.f140030e = task;
    }

    /* renamed from: q */
    public void m156123q(Exception exc) {
        this.f140033h = exc;
    }

    /* renamed from: r */
    public void m156124r(String str) {
        this.f140031f = str;
    }

    /* renamed from: s */
    public void m156125s(boolean z11) {
        this.f140035j = z11;
    }

    /* renamed from: t */
    public void m156126t(int i11) {
        this.f140029d = i11;
    }

    /* renamed from: u */
    public void m156127u(Result result) {
        this.f140032g = result;
    }

    /* renamed from: v */
    public void m156128v(State state) {
        this.f140026a = state;
    }

    /* renamed from: w */
    public void m156129w(long j11) {
        this.f140027b = j11;
    }

    /* renamed from: x */
    public void m156130x(long j11) throws InterruptedException {
        long j12 = this.f140028c + j11;
        this.f140028c = j12;
        long j13 = this.f140027b;
        if (j13 > 0) {
            int i11 = (int) ((j12 * 100) / j13);
            this.f140029d = i11;
            if (i11 > 100) {
                this.f140029d = 100;
            }
        }
        while (this.f140035j) {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public ProgressMonitor() {
        m156120n();
    }

    /* renamed from: c */
    public void m156109c() {
        m156120n();
        this.f140031f = null;
        this.f140027b = 0L;
        this.f140028c = 0L;
        this.f140029d = 0;
    }
}
