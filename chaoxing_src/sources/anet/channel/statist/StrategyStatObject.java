package anet.channel.statist;

import anet.channel.GlobalAppRuntimeInfo;
import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Monitor(module = "networkPrefer", monitorPoint = "strategy_stat")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class StrategyStatObject extends StatObject {

    @Dimension
    public StringBuilder errorTrace;

    @Dimension
    public int isFileExists;

    @Dimension
    public int isReadObjectSucceed;

    @Dimension
    public int isRenameSucceed;

    @Dimension
    public int isSucceed;

    @Dimension
    public int isTempWriteSucceed;

    @Measure
    public long readCostTime;

    @Dimension
    public String readStrategyFileId;

    @Dimension
    public String readStrategyFilePath;

    @Dimension
    public int type;

    @Measure
    public long writeCostTime;

    @Dimension
    public String writeStrategyFileId;

    @Dimension
    public String writeStrategyFilePath;

    @Dimension
    public String writeTempFilePath;

    public StrategyStatObject(int i11) {
        this.type = i11;
    }

    public void appendErrorTrace(String str, Throwable th2) {
        String message = th2.getMessage();
        if (this.errorTrace == null) {
            this.errorTrace = new StringBuilder();
        }
        StringBuilder sb2 = this.errorTrace;
        sb2.append('[');
        sb2.append(str);
        sb2.append(']');
        sb2.append(str);
        sb2.append(C34207e.f129636e);
        sb2.append(message);
        sb2.append('\n');
    }

    @Override // anet.channel.statist.StatObject
    public boolean beforeCommit() {
        return GlobalAppRuntimeInfo.isTargetProcess();
    }
}
