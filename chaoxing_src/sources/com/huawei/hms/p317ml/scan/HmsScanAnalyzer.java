package com.huawei.hms.p317ml.scan;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.mlsdk.common.MLAnalyzer;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsScanAnalyzer extends MLAnalyzer<HmsScan> {
    private static final String TAG = "HmsScanAnalyzer";
    private Context mContext;
    private HmsScanAnalyzerOptions mlVisionScanDetectorOptions;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Creator {
        private Context mContext;
        private HmsScanAnalyzerOptions mOptions;

        public Creator(Context context) {
            this.mContext = context;
        }

        public Creator setHmsScanTypes(int i11, int... iArr) {
            this.mOptions = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(i11, iArr).create();
            return this;
        }

        public HmsScanAnalyzer create() {
            Context context = this.mContext;
            HmsScanAnalyzerOptions hmsScanAnalyzerOptionsCreate = this.mOptions;
            if (hmsScanAnalyzerOptionsCreate == null) {
                hmsScanAnalyzerOptionsCreate = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(0, new int[0]).create();
            }
            return new HmsScanAnalyzer(context, hmsScanAnalyzerOptionsCreate);
        }

        public Creator setHmsScanTypes(HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
            if (hmsScanAnalyzerOptions == null) {
                this.mOptions = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(0, new int[0]).create();
                return this;
            }
            this.mOptions = hmsScanAnalyzerOptions;
            return this;
        }

        public Creator() {
            this.mContext = AGConnectInstance.getInstance().getContext();
        }
    }

    public HmsScanAnalyzer(HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        this.mContext = AGConnectInstance.getInstance().getContext();
        this.mlVisionScanDetectorOptions = hmsScanAnalyzerOptions;
    }

    @Override // com.huawei.hms.mlsdk.common.MLAnalyzer
    public SparseArray<HmsScan> analyseFrame(MLFrame mLFrame) {
        C27718o4.m111792b("scankit mul", "start analyseFrame");
        if (mLFrame == null) {
            return new SparseArray<>();
        }
        HmsScan[] hmsScanArrDetectForHmsDector = ScanUtil.detectForHmsDector(this.mContext, mLFrame, this.mlVisionScanDetectorOptions);
        C27718o4.m111792b("scankit mul", "analyseFrame end");
        SparseArray<HmsScan> sparseArray = new SparseArray<>();
        for (HmsScan hmsScan : hmsScanArrDetectForHmsDector) {
            if (hmsScan != null && !TextUtils.isEmpty(hmsScan.originalValue)) {
                sparseArray.append(hmsScan.originalValue.hashCode(), hmsScan);
            }
        }
        return sparseArray;
    }

    public Task<List<HmsScan>> analyzInAsyn(final MLFrame mLFrame) {
        return Tasks.callInBackground(new Callable<List<HmsScan>>() { // from class: com.huawei.hms.ml.scan.HmsScanAnalyzer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ List<HmsScan> call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                List<HmsScan> listCall2 = call2();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return listCall2;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public List<HmsScan> call2() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (mLFrame == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                HmsScan[] hmsScanArrDetectForHmsDector = ScanUtil.detectForHmsDector(HmsScanAnalyzer.this.mContext, mLFrame, HmsScanAnalyzer.this.mlVisionScanDetectorOptions);
                ArrayList arrayList = new ArrayList();
                for (HmsScan hmsScan : hmsScanArrDetectForHmsDector) {
                    if (hmsScan != null && !TextUtils.isEmpty(hmsScan.originalValue)) {
                        arrayList.add(hmsScan);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
        });
    }

    @Override // com.huawei.hms.mlsdk.common.MLAnalyzer
    public boolean isAvailable() {
        return ScanUtil.isScanAvailable(this.mContext);
    }

    public void destory() throws IOException {
        super.destroy();
    }

    public HmsScanAnalyzer() {
        if (AGConnectInstance.getInstance() != null) {
            this.mContext = AGConnectInstance.getInstance().getContext();
        } else {
            C27718o4.m111795e(TAG, "AGConnectInstanceImpl contect is null");
        }
    }

    private HmsScanAnalyzer(Context context, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        this.mContext = context;
        this.mlVisionScanDetectorOptions = hmsScanAnalyzerOptions;
    }
}
