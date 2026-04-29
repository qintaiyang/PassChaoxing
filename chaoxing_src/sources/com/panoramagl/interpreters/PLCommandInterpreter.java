package com.panoramagl.interpreters;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ksyun.media.player.IMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.PLICamera;
import com.panoramagl.PLIView;
import com.panoramagl.PLObjectBase;
import com.panoramagl.enumerations.PLTokenType;
import com.panoramagl.loaders.PLJSONLoader;
import com.panoramagl.transitions.PLTransitionBlend;
import com.panoramagl.utils.PLLog;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLCommandInterpreter extends PLObjectBase implements PLIInterpreter {
    private PLIView mView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class PLCommandRunnable implements Runnable {
        private PLITokenInfo mTokenInfo;
        private PLIView mView;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void finalize() throws Throwable {
            this.mView = null;
            this.mTokenInfo = null;
            super.finalize();
        }

        public PLCommandRunnable(PLIView pLIView, PLITokenInfo pLITokenInfo) {
            this.mView = pLIView;
            this.mTokenInfo = pLITokenInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            PLITokenInfo tokenInfo;
            boolean z11;
            float f11;
            float f12;
            float f13;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.mTokenInfo.getName().equals(TrackLoadSettingsAtom.TYPE)) {
                    PLTransitionBlend pLTransitionBlend = null;
                    if (this.mTokenInfo.hasValue(2)) {
                        tokenInfo = this.mTokenInfo.getTokenInfo(2);
                    } else {
                        tokenInfo = null;
                    }
                    if (tokenInfo != null && tokenInfo.getName().equals("null")) {
                        tokenInfo = null;
                    }
                    PLIView pLIView = this.mView;
                    PLJSONLoader pLJSONLoader = new PLJSONLoader(this.mTokenInfo.getString(0));
                    if (this.mTokenInfo.hasValue(1)) {
                        z11 = this.mTokenInfo.getBoolean(1);
                    } else {
                        z11 = false;
                    }
                    if (tokenInfo != null) {
                        float f14 = tokenInfo.getFloat(0);
                        if (tokenInfo.hasValue(1)) {
                            f13 = tokenInfo.getFloat(1);
                        } else {
                            f13 = -1.0f;
                        }
                        pLTransitionBlend = new PLTransitionBlend(f14, f13);
                    }
                    PLTransitionBlend pLTransitionBlend2 = pLTransitionBlend;
                    if (this.mTokenInfo.hasValue(3)) {
                        f11 = this.mTokenInfo.getFloat(3);
                    } else {
                        f11 = -3.8297137E9f;
                    }
                    if (this.mTokenInfo.hasValue(4)) {
                        f12 = this.mTokenInfo.getFloat(4);
                    } else {
                        f12 = -3.8297137E9f;
                    }
                    pLIView.load(pLJSONLoader, z11, pLTransitionBlend2, f11, f12);
                }
            } catch (Throwable th2) {
                PLLog.error("PLCommandRunnable::run", th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public void finalize() throws Throwable {
        this.mView = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mView = null;
    }

    public PLIView getView() {
        return this.mView;
    }

    @Override // com.panoramagl.interpreters.PLIInterpreter
    public boolean interpret(PLIView pLIView, String str) {
        this.mView = pLIView;
        try {
            PLCommandTokenizer pLCommandTokenizer = new PLCommandTokenizer();
            pLCommandTokenizer.tokenize(str);
            parseCommands(pLCommandTokenizer.getTokens(), 0);
            this.mView = null;
            return true;
        } catch (Throwable th2) {
            try {
                PLLog.error("PLCommandInterpreter::interpret", th2);
                return false;
            } finally {
                this.mView = null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x013b, code lost:
    
        r1 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0149, code lost:
    
        if (r17.get(r3).getType() != com.panoramagl.enumerations.PLTokenType.PLTokenTypeCloseBracket) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        throw new java.lang.RuntimeException("parseFunction expected ) character");
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084 A[PHI: r7
  0x0084: PHI (r7v5 int) = (r7v1 int), (r7v0 int) binds: [B:35:0x00c7, B:19:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int parseFunction(List<PLIToken> list, int i11, PLITokenInfo pLITokenInfo, int... iArr) {
        PLIToken pLIToken;
        String sequence;
        int i12 = i11 + 1;
        if (list.get(i11).getType() != PLTokenType.PLTokenTypeOpenBracket) {
            throw new RuntimeException("parseFunction expected ( character");
        }
        int length = iArr.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                break;
            }
            int function = i12 + 1;
            PLIToken pLIToken2 = list.get(i12);
            int i14 = iArr[i13];
            int iOrdinal = pLIToken2.getType().ordinal();
            boolean z11 = true;
            boolean z12 = (i14 & 10000) == 10000;
            if (z12) {
                i14 &= IMediaPlayer.MEDIA_ERROR_UNSUPPORT_PROTOCOL;
            }
            if (i14 != PLTokenType.PLTokenTypeFunction.ordinal()) {
                if (i14 == PLTokenType.PLTokenTypeNumber.ordinal()) {
                    if (iOrdinal == PLTokenType.PLTokenTypePlusOrMinus.ordinal()) {
                        sequence = pLIToken2.getSequence();
                        int i15 = i12 + 2;
                        PLIToken pLIToken3 = list.get(function);
                        iOrdinal = pLIToken3.getType().ordinal();
                        if (i14 != iOrdinal) {
                            throw new RuntimeException("parseFunction expected a number");
                        }
                        pLIToken = pLIToken3;
                        function = i15;
                    } else {
                        pLIToken = pLIToken2;
                        sequence = "";
                    }
                    PLIToken pLIToken4 = pLIToken;
                    if (i14 == iOrdinal) {
                        pLITokenInfo.addValue(sequence + pLIToken4.getSequence());
                    }
                } else {
                    if (i14 == iOrdinal) {
                        String sequence2 = pLIToken2.getSequence();
                        if (iOrdinal == PLTokenType.PLTokenTypeString.ordinal()) {
                            sequence2 = sequence2.substring(1, sequence2.length() - 1);
                        }
                        pLITokenInfo.addValue(sequence2);
                    }
                    i12 = function;
                    z11 = false;
                    if (!z11) {
                    }
                }
                i12 = function;
                if (!z11) {
                }
            } else if (i14 == iOrdinal) {
                String sequence3 = pLIToken2.getSequence();
                if (sequence3.equals("BLEND")) {
                    PLTokenInfo pLTokenInfo = new PLTokenInfo(sequence3);
                    PLTokenType pLTokenType = PLTokenType.PLTokenTypeNumber;
                    function = parseFunction(list, function, pLTokenInfo, pLTokenType.ordinal(), pLTokenType.ordinal() | 10000);
                    pLITokenInfo.addValue(pLTokenInfo);
                } else if (sequence3.equals("null")) {
                    pLITokenInfo.addValue(new PLTokenInfo(sequence3));
                } else {
                    z11 = false;
                }
                i12 = function;
                if (!z11) {
                    if (i13 < length - 1) {
                        int i16 = i12 + 1;
                        PLIToken pLIToken5 = list.get(i12);
                        if (pLIToken5.getType() == PLTokenType.PLTokenTypeCloseBracket) {
                            break;
                        }
                        if (pLIToken5.getType() != PLTokenType.PLTokenTypeParameterSeparator) {
                            throw new RuntimeException("parseFunction expected , character");
                        }
                        i12 = i16;
                    }
                    i13++;
                } else {
                    if (!z12) {
                        throw new RuntimeException("parseFunction expected a valid parameter");
                    }
                    i12--;
                }
            } else {
                i12 = function;
                z11 = false;
                if (!z11) {
                }
            }
        }
    }

    public void setView(PLIView pLIView) {
        this.mView = pLIView;
    }

    public void parseCommands(List<PLIToken> list, int i11) {
        int function;
        if (i11 < list.size()) {
            int i12 = i11 + 1;
            PLIToken pLIToken = list.get(i11);
            PLTokenType type = pLIToken.getType();
            PLTokenType pLTokenType = PLTokenType.PLTokenTypeFunction;
            if (type == pLTokenType) {
                String sequence = pLIToken.getSequence();
                PLTokenInfo pLTokenInfo = new PLTokenInfo(sequence);
                if (sequence.equals(TrackLoadSettingsAtom.TYPE)) {
                    int iOrdinal = PLTokenType.PLTokenTypeString.ordinal();
                    int iOrdinal2 = PLTokenType.PLTokenTypeBoolean.ordinal() | 10000;
                    int iOrdinal3 = pLTokenType.ordinal() | 10000;
                    PLTokenType pLTokenType2 = PLTokenType.PLTokenTypeNumber;
                    function = parseFunction(list, i12, pLTokenInfo, iOrdinal, iOrdinal2, iOrdinal3, pLTokenType2.ordinal() | 10000, pLTokenType2.ordinal() | 10000);
                    this.mView.getActivity().runOnUiThread(new PLCommandRunnable(this.mView, pLTokenInfo));
                } else {
                    boolean z11 = false;
                    if (sequence.equals("lookAt")) {
                        PLTokenType pLTokenType3 = PLTokenType.PLTokenTypeNumber;
                        function = parseFunction(list, i12, pLTokenInfo, pLTokenType3.ordinal(), pLTokenType3.ordinal(), PLTokenType.PLTokenTypeBoolean.ordinal() | 10000);
                        PLICamera camera = this.mView.getCamera();
                        if (camera != null) {
                            float f11 = pLTokenInfo.getFloat(0);
                            float f12 = pLTokenInfo.getFloat(1);
                            if (pLTokenInfo.hasValue(2)) {
                                z11 = pLTokenInfo.getBoolean(2);
                            }
                            camera.lookAt(f11, f12, z11);
                        }
                    } else if (sequence.equals("lookAtAndZoom")) {
                        PLTokenType pLTokenType4 = PLTokenType.PLTokenTypeNumber;
                        function = parseFunction(list, i12, pLTokenInfo, pLTokenType4.ordinal(), pLTokenType4.ordinal(), pLTokenType4.ordinal(), PLTokenType.PLTokenTypeBoolean.ordinal() | 10000);
                        PLICamera camera2 = this.mView.getCamera();
                        if (camera2 != null) {
                            float f13 = pLTokenInfo.getFloat(0);
                            float f14 = pLTokenInfo.getFloat(1);
                            float f15 = pLTokenInfo.getFloat(2);
                            if (pLTokenInfo.hasValue(3)) {
                                z11 = pLTokenInfo.getBoolean(3);
                            }
                            camera2.lookAtAndZoomFactor(f13, f14, f15, z11);
                        }
                    } else if (sequence.equals("zoom")) {
                        function = parseFunction(list, i12, pLTokenInfo, PLTokenType.PLTokenTypeNumber.ordinal(), PLTokenType.PLTokenTypeBoolean.ordinal() | 10000);
                        PLICamera camera3 = this.mView.getCamera();
                        if (camera3 != null) {
                            float f16 = pLTokenInfo.getFloat(0);
                            if (pLTokenInfo.hasValue(1)) {
                                z11 = pLTokenInfo.getBoolean(1);
                            }
                            camera3.setZoomFactor(f16, z11);
                        }
                    } else if (sequence.equals("fov")) {
                        function = parseFunction(list, i12, pLTokenInfo, PLTokenType.PLTokenTypeNumber.ordinal(), PLTokenType.PLTokenTypeBoolean.ordinal() | 10000);
                        PLICamera camera4 = this.mView.getCamera();
                        if (camera4 != null) {
                            float f17 = pLTokenInfo.getFloat(0);
                            if (pLTokenInfo.hasValue(1)) {
                                z11 = pLTokenInfo.getBoolean(1);
                            }
                            camera4.setFov(f17, z11);
                        }
                    } else {
                        throw new RuntimeException("parseCommands expected a valid function name");
                    }
                }
                parseCommands(list, function);
                return;
            }
            if (pLIToken.getType() == PLTokenType.PLTokenTypeEOS) {
                parseCommands(list, i12);
                return;
            }
            throw new RuntimeException("parseCommands expected a valid command");
        }
    }
}
