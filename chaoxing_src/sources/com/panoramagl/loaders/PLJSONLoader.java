package com.panoramagl.loaders;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import anet.channel.util.HttpConstant;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.iflytek.cloud.util.AudioDetector;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.PLBlankPanorama;
import com.panoramagl.PLCubicPanorama;
import com.panoramagl.PLCylindricalPanorama;
import com.panoramagl.PLICamera;
import com.panoramagl.PLIImage;
import com.panoramagl.PLIPanorama;
import com.panoramagl.PLIQuadricPanorama;
import com.panoramagl.PLITexture;
import com.panoramagl.PLIView;
import com.panoramagl.PLImage;
import com.panoramagl.PLSpherical2Panorama;
import com.panoramagl.PLSphericalPanorama;
import com.panoramagl.PLTexture;
import com.panoramagl.downloaders.PLFileDownloaderListener;
import com.panoramagl.downloaders.PLHTTPFileDownloader;
import com.panoramagl.downloaders.PLLocalFileDownloader;
import com.panoramagl.enumerations.PLCameraParameterType;
import com.panoramagl.enumerations.PLCubeFaceOrientation;
import com.panoramagl.enumerations.PLPanoramaType;
import com.panoramagl.enumerations.PLTextureColorFormat;
import com.panoramagl.enumerations.PLViewParameterType;
import com.panoramagl.hotspots.PLHotspot;
import com.panoramagl.hotspots.PLIHotspot;
import com.panoramagl.structs.PLCameraParameters;
import com.panoramagl.structs.PLViewParameters;
import com.panoramagl.transitions.PLITransition;
import com.panoramagl.transitions.PLTransitionListener;
import com.panoramagl.utils.PLLog;
import com.panoramagl.utils.PLUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLJSONLoader extends PLLoaderBase {
    private Map<String, PLITexture> mHotspotTextures;
    private float mInitialPitch;
    private float mInitialYaw;
    private boolean mIsPreloadingImages;
    private JSONObject mJSON;
    private byte[] mJSONData;
    private PLViewParameters mKeepParameters;
    private PLITransition mTransition;
    private String mURL;
    private PLIView mView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class PLDataRunnable implements Runnable {
        private byte[] mData;
        private PLFileDownloaderListener mListener;
        private long mStartTime;
        private String mURL;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void finalize() throws Throwable {
            this.mListener = null;
            this.mURL = null;
            this.mData = null;
            super.finalize();
        }

        public PLDataRunnable(PLFileDownloaderListener pLFileDownloaderListener, String str, byte[] bArr, long j11) {
            this.mListener = pLFileDownloaderListener;
            this.mURL = str;
            this.mData = bArr;
            this.mStartTime = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.mListener.didEndDownload(this.mURL, this.mData, System.currentTimeMillis() - this.mStartTime);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PLImageFileDownloaderListener implements PLFileDownloaderListener {
        private PLTextureColorFormat mColorFormat;
        private PLIImage mImage;

        public void finalize() throws Throwable {
            this.mImage = null;
            super.finalize();
        }

        public PLImageFileDownloaderListener(PLIImage pLIImage, PLTextureColorFormat pLTextureColorFormat) {
            this.mImage = pLIImage;
            this.mColorFormat = pLTextureColorFormat;
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didEndDownload(String str, byte[] bArr, long j11) {
            this.mImage.assign(PLUtils.getBitmap(bArr, this.mColorFormat), false);
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didStopDownload(String str) {
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didBeginDownload(String str, long j11) {
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didProgressDownload(String str, int i11) {
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didErrorDownload(String str, String str2, int i11, byte[] bArr) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PLPanoramaImageFileDownloaderListener implements PLFileDownloaderListener {
        private PLTextureColorFormat mColorFormat;
        private int mIndex;
        private PLIPanorama mPanorama;

        public PLPanoramaImageFileDownloaderListener(PLJSONLoader pLJSONLoader, PLIPanorama pLIPanorama, PLTextureColorFormat pLTextureColorFormat) {
            this(pLIPanorama, pLTextureColorFormat, 0);
        }

        public void finalize() throws Throwable {
            this.mPanorama = null;
            super.finalize();
        }

        public PLPanoramaImageFileDownloaderListener(PLIPanorama pLIPanorama, PLTextureColorFormat pLTextureColorFormat, int i11) {
            this.mPanorama = pLIPanorama;
            this.mColorFormat = pLTextureColorFormat;
            this.mIndex = 0;
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didEndDownload(String str, byte[] bArr, long j11) {
            PLImage pLImage = new PLImage(PLUtils.getBitmap(bArr, this.mColorFormat), false);
            PLIPanorama pLIPanorama = this.mPanorama;
            if (pLIPanorama instanceof PLCubicPanorama) {
                ((PLCubicPanorama) pLIPanorama).setImage(pLImage, this.mIndex);
            } else if (pLIPanorama instanceof PLIQuadricPanorama) {
                ((PLIQuadricPanorama) pLIPanorama).setImage(pLImage);
            }
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didStopDownload(String str) {
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didBeginDownload(String str, long j11) {
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didProgressDownload(String str, int i11) {
        }

        @Override // com.panoramagl.downloaders.PLFileDownloaderListener
        public void didErrorDownload(String str, String str2, int i11, byte[] bArr) {
        }
    }

    public PLJSONLoader(byte[] bArr) {
        this.mJSONData = bArr;
    }

    public void didComplete(boolean z11) {
        if (z11) {
            this.mView.getActivity().runOnUiThread(new Runnable() { // from class: com.panoramagl.loaders.PLJSONLoader.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PLJSONLoader.this.didComplete();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            didComplete();
        }
    }

    public void didError(final Throwable th2) {
        this.mView.getActivity().runOnUiThread(new Runnable() { // from class: com.panoramagl.loaders.PLJSONLoader.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PLJSONLoader.this.didError(th2.toString());
                PLLog.error("PLJSONLoader", th2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void didStop(boolean z11) {
        if (z11) {
            this.mView.getActivity().runOnUiThread(new Runnable() { // from class: com.panoramagl.loaders.PLJSONLoader.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PLJSONLoader.this.didStop();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            didStop();
        }
    }

    @Override // com.panoramagl.loaders.PLLoaderBase
    public void finalize() throws Throwable {
        this.mView = null;
        this.mTransition = null;
        this.mJSON = null;
        this.mKeepParameters = null;
        this.mHotspotTextures.clear();
        this.mHotspotTextures = null;
        super.finalize();
    }

    @Override // com.panoramagl.loaders.PLILoader
    public void load(PLIView pLIView) {
        load(pLIView, null, -3.8297137E9f, -3.8297137E9f);
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0313 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:3:0x0031, B:5:0x0055, B:7:0x005b, B:9:0x0064, B:12:0x006e, B:13:0x0076, B:16:0x007a, B:18:0x008b, B:20:0x0094, B:30:0x00ce, B:32:0x00da, B:34:0x00f3, B:39:0x0104, B:42:0x010d, B:44:0x0115, B:46:0x012f, B:49:0x013a, B:51:0x013e, B:53:0x0146, B:55:0x014f, B:56:0x0156, B:58:0x015c, B:59:0x0163, B:61:0x016c, B:63:0x0170, B:65:0x0178, B:67:0x0187, B:70:0x0190, B:72:0x0198, B:74:0x01a0, B:76:0x01a6, B:77:0x01af, B:79:0x01b5, B:80:0x01be, B:82:0x01c4, B:84:0x01ca, B:86:0x01d0, B:87:0x01d9, B:89:0x01df, B:90:0x01e9, B:92:0x01ef, B:94:0x01f7, B:96:0x01ff, B:98:0x0205, B:99:0x020e, B:101:0x0216, B:102:0x021f, B:105:0x0228, B:107:0x0232, B:109:0x023a, B:111:0x0240, B:112:0x0249, B:114:0x024f, B:115:0x0259, B:117:0x025f, B:119:0x0269, B:121:0x0271, B:123:0x0277, B:124:0x0280, B:126:0x0286, B:127:0x0290, B:129:0x0298, B:130:0x02a2, B:132:0x02aa, B:133:0x02b3, B:135:0x02bb, B:136:0x02c4, B:138:0x02cf, B:140:0x02d5, B:142:0x02e4, B:144:0x02ef, B:152:0x030b, B:154:0x0313, B:155:0x0318, B:158:0x0326, B:160:0x032c, B:162:0x0332, B:164:0x0338, B:166:0x0341, B:169:0x034e, B:171:0x0357, B:173:0x0365, B:175:0x036e, B:177:0x037c, B:179:0x0385, B:181:0x0396, B:183:0x039c, B:185:0x03aa, B:187:0x03ba, B:188:0x03cc, B:190:0x03d5, B:191:0x03e7, B:193:0x03f0, B:194:0x03fa, B:195:0x0404, B:196:0x0408, B:197:0x040d, B:199:0x0413, B:202:0x0432, B:205:0x043c, B:208:0x0446, B:211:0x0450, B:214:0x045a, B:229:0x04b1, B:231:0x04ba, B:232:0x04c3, B:234:0x04c7, B:235:0x04d0, B:217:0x0463, B:219:0x046f, B:221:0x047d, B:222:0x0491, B:224:0x0495, B:225:0x04a0, B:227:0x04a4, B:237:0x04df, B:238:0x04e7, B:147:0x02fc, B:149:0x0304, B:239:0x04e8, B:240:0x04f0, B:66:0x0183, B:35:0x00f6, B:37:0x00ff, B:21:0x009c, B:23:0x00a5, B:24:0x00ad, B:26:0x00b6, B:27:0x00be, B:29:0x00c7, B:241:0x04f1, B:242:0x04f9, B:243:0x04fa, B:244:0x0502, B:245:0x0503, B:246:0x050b), top: B:249:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0326 A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #0 {all -> 0x0077, blocks: (B:3:0x0031, B:5:0x0055, B:7:0x005b, B:9:0x0064, B:12:0x006e, B:13:0x0076, B:16:0x007a, B:18:0x008b, B:20:0x0094, B:30:0x00ce, B:32:0x00da, B:34:0x00f3, B:39:0x0104, B:42:0x010d, B:44:0x0115, B:46:0x012f, B:49:0x013a, B:51:0x013e, B:53:0x0146, B:55:0x014f, B:56:0x0156, B:58:0x015c, B:59:0x0163, B:61:0x016c, B:63:0x0170, B:65:0x0178, B:67:0x0187, B:70:0x0190, B:72:0x0198, B:74:0x01a0, B:76:0x01a6, B:77:0x01af, B:79:0x01b5, B:80:0x01be, B:82:0x01c4, B:84:0x01ca, B:86:0x01d0, B:87:0x01d9, B:89:0x01df, B:90:0x01e9, B:92:0x01ef, B:94:0x01f7, B:96:0x01ff, B:98:0x0205, B:99:0x020e, B:101:0x0216, B:102:0x021f, B:105:0x0228, B:107:0x0232, B:109:0x023a, B:111:0x0240, B:112:0x0249, B:114:0x024f, B:115:0x0259, B:117:0x025f, B:119:0x0269, B:121:0x0271, B:123:0x0277, B:124:0x0280, B:126:0x0286, B:127:0x0290, B:129:0x0298, B:130:0x02a2, B:132:0x02aa, B:133:0x02b3, B:135:0x02bb, B:136:0x02c4, B:138:0x02cf, B:140:0x02d5, B:142:0x02e4, B:144:0x02ef, B:152:0x030b, B:154:0x0313, B:155:0x0318, B:158:0x0326, B:160:0x032c, B:162:0x0332, B:164:0x0338, B:166:0x0341, B:169:0x034e, B:171:0x0357, B:173:0x0365, B:175:0x036e, B:177:0x037c, B:179:0x0385, B:181:0x0396, B:183:0x039c, B:185:0x03aa, B:187:0x03ba, B:188:0x03cc, B:190:0x03d5, B:191:0x03e7, B:193:0x03f0, B:194:0x03fa, B:195:0x0404, B:196:0x0408, B:197:0x040d, B:199:0x0413, B:202:0x0432, B:205:0x043c, B:208:0x0446, B:211:0x0450, B:214:0x045a, B:229:0x04b1, B:231:0x04ba, B:232:0x04c3, B:234:0x04c7, B:235:0x04d0, B:217:0x0463, B:219:0x046f, B:221:0x047d, B:222:0x0491, B:224:0x0495, B:225:0x04a0, B:227:0x04a4, B:237:0x04df, B:238:0x04e7, B:147:0x02fc, B:149:0x0304, B:239:0x04e8, B:240:0x04f0, B:66:0x0183, B:35:0x00f6, B:37:0x00ff, B:21:0x009c, B:23:0x00a5, B:24:0x00ad, B:26:0x00b6, B:27:0x00be, B:29:0x00c7, B:241:0x04f1, B:242:0x04f9, B:243:0x04fa, B:244:0x0502, B:245:0x0503, B:246:0x050b), top: B:249:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0413 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:3:0x0031, B:5:0x0055, B:7:0x005b, B:9:0x0064, B:12:0x006e, B:13:0x0076, B:16:0x007a, B:18:0x008b, B:20:0x0094, B:30:0x00ce, B:32:0x00da, B:34:0x00f3, B:39:0x0104, B:42:0x010d, B:44:0x0115, B:46:0x012f, B:49:0x013a, B:51:0x013e, B:53:0x0146, B:55:0x014f, B:56:0x0156, B:58:0x015c, B:59:0x0163, B:61:0x016c, B:63:0x0170, B:65:0x0178, B:67:0x0187, B:70:0x0190, B:72:0x0198, B:74:0x01a0, B:76:0x01a6, B:77:0x01af, B:79:0x01b5, B:80:0x01be, B:82:0x01c4, B:84:0x01ca, B:86:0x01d0, B:87:0x01d9, B:89:0x01df, B:90:0x01e9, B:92:0x01ef, B:94:0x01f7, B:96:0x01ff, B:98:0x0205, B:99:0x020e, B:101:0x0216, B:102:0x021f, B:105:0x0228, B:107:0x0232, B:109:0x023a, B:111:0x0240, B:112:0x0249, B:114:0x024f, B:115:0x0259, B:117:0x025f, B:119:0x0269, B:121:0x0271, B:123:0x0277, B:124:0x0280, B:126:0x0286, B:127:0x0290, B:129:0x0298, B:130:0x02a2, B:132:0x02aa, B:133:0x02b3, B:135:0x02bb, B:136:0x02c4, B:138:0x02cf, B:140:0x02d5, B:142:0x02e4, B:144:0x02ef, B:152:0x030b, B:154:0x0313, B:155:0x0318, B:158:0x0326, B:160:0x032c, B:162:0x0332, B:164:0x0338, B:166:0x0341, B:169:0x034e, B:171:0x0357, B:173:0x0365, B:175:0x036e, B:177:0x037c, B:179:0x0385, B:181:0x0396, B:183:0x039c, B:185:0x03aa, B:187:0x03ba, B:188:0x03cc, B:190:0x03d5, B:191:0x03e7, B:193:0x03f0, B:194:0x03fa, B:195:0x0404, B:196:0x0408, B:197:0x040d, B:199:0x0413, B:202:0x0432, B:205:0x043c, B:208:0x0446, B:211:0x0450, B:214:0x045a, B:229:0x04b1, B:231:0x04ba, B:232:0x04c3, B:234:0x04c7, B:235:0x04d0, B:217:0x0463, B:219:0x046f, B:221:0x047d, B:222:0x0491, B:224:0x0495, B:225:0x04a0, B:227:0x04a4, B:237:0x04df, B:238:0x04e7, B:147:0x02fc, B:149:0x0304, B:239:0x04e8, B:240:0x04f0, B:66:0x0183, B:35:0x00f6, B:37:0x00ff, B:21:0x009c, B:23:0x00a5, B:24:0x00ad, B:26:0x00b6, B:27:0x00be, B:29:0x00c7, B:241:0x04f1, B:242:0x04f9, B:243:0x04fa, B:244:0x0502, B:245:0x0503, B:246:0x050b), top: B:249:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0463 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:3:0x0031, B:5:0x0055, B:7:0x005b, B:9:0x0064, B:12:0x006e, B:13:0x0076, B:16:0x007a, B:18:0x008b, B:20:0x0094, B:30:0x00ce, B:32:0x00da, B:34:0x00f3, B:39:0x0104, B:42:0x010d, B:44:0x0115, B:46:0x012f, B:49:0x013a, B:51:0x013e, B:53:0x0146, B:55:0x014f, B:56:0x0156, B:58:0x015c, B:59:0x0163, B:61:0x016c, B:63:0x0170, B:65:0x0178, B:67:0x0187, B:70:0x0190, B:72:0x0198, B:74:0x01a0, B:76:0x01a6, B:77:0x01af, B:79:0x01b5, B:80:0x01be, B:82:0x01c4, B:84:0x01ca, B:86:0x01d0, B:87:0x01d9, B:89:0x01df, B:90:0x01e9, B:92:0x01ef, B:94:0x01f7, B:96:0x01ff, B:98:0x0205, B:99:0x020e, B:101:0x0216, B:102:0x021f, B:105:0x0228, B:107:0x0232, B:109:0x023a, B:111:0x0240, B:112:0x0249, B:114:0x024f, B:115:0x0259, B:117:0x025f, B:119:0x0269, B:121:0x0271, B:123:0x0277, B:124:0x0280, B:126:0x0286, B:127:0x0290, B:129:0x0298, B:130:0x02a2, B:132:0x02aa, B:133:0x02b3, B:135:0x02bb, B:136:0x02c4, B:138:0x02cf, B:140:0x02d5, B:142:0x02e4, B:144:0x02ef, B:152:0x030b, B:154:0x0313, B:155:0x0318, B:158:0x0326, B:160:0x032c, B:162:0x0332, B:164:0x0338, B:166:0x0341, B:169:0x034e, B:171:0x0357, B:173:0x0365, B:175:0x036e, B:177:0x037c, B:179:0x0385, B:181:0x0396, B:183:0x039c, B:185:0x03aa, B:187:0x03ba, B:188:0x03cc, B:190:0x03d5, B:191:0x03e7, B:193:0x03f0, B:194:0x03fa, B:195:0x0404, B:196:0x0408, B:197:0x040d, B:199:0x0413, B:202:0x0432, B:205:0x043c, B:208:0x0446, B:211:0x0450, B:214:0x045a, B:229:0x04b1, B:231:0x04ba, B:232:0x04c3, B:234:0x04c7, B:235:0x04d0, B:217:0x0463, B:219:0x046f, B:221:0x047d, B:222:0x0491, B:224:0x0495, B:225:0x04a0, B:227:0x04a4, B:237:0x04df, B:238:0x04e7, B:147:0x02fc, B:149:0x0304, B:239:0x04e8, B:240:0x04f0, B:66:0x0183, B:35:0x00f6, B:37:0x00ff, B:21:0x009c, B:23:0x00a5, B:24:0x00ad, B:26:0x00b6, B:27:0x00be, B:29:0x00c7, B:241:0x04f1, B:242:0x04f9, B:243:0x04fa, B:244:0x0502, B:245:0x0503, B:246:0x050b), top: B:249:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04ba A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:3:0x0031, B:5:0x0055, B:7:0x005b, B:9:0x0064, B:12:0x006e, B:13:0x0076, B:16:0x007a, B:18:0x008b, B:20:0x0094, B:30:0x00ce, B:32:0x00da, B:34:0x00f3, B:39:0x0104, B:42:0x010d, B:44:0x0115, B:46:0x012f, B:49:0x013a, B:51:0x013e, B:53:0x0146, B:55:0x014f, B:56:0x0156, B:58:0x015c, B:59:0x0163, B:61:0x016c, B:63:0x0170, B:65:0x0178, B:67:0x0187, B:70:0x0190, B:72:0x0198, B:74:0x01a0, B:76:0x01a6, B:77:0x01af, B:79:0x01b5, B:80:0x01be, B:82:0x01c4, B:84:0x01ca, B:86:0x01d0, B:87:0x01d9, B:89:0x01df, B:90:0x01e9, B:92:0x01ef, B:94:0x01f7, B:96:0x01ff, B:98:0x0205, B:99:0x020e, B:101:0x0216, B:102:0x021f, B:105:0x0228, B:107:0x0232, B:109:0x023a, B:111:0x0240, B:112:0x0249, B:114:0x024f, B:115:0x0259, B:117:0x025f, B:119:0x0269, B:121:0x0271, B:123:0x0277, B:124:0x0280, B:126:0x0286, B:127:0x0290, B:129:0x0298, B:130:0x02a2, B:132:0x02aa, B:133:0x02b3, B:135:0x02bb, B:136:0x02c4, B:138:0x02cf, B:140:0x02d5, B:142:0x02e4, B:144:0x02ef, B:152:0x030b, B:154:0x0313, B:155:0x0318, B:158:0x0326, B:160:0x032c, B:162:0x0332, B:164:0x0338, B:166:0x0341, B:169:0x034e, B:171:0x0357, B:173:0x0365, B:175:0x036e, B:177:0x037c, B:179:0x0385, B:181:0x0396, B:183:0x039c, B:185:0x03aa, B:187:0x03ba, B:188:0x03cc, B:190:0x03d5, B:191:0x03e7, B:193:0x03f0, B:194:0x03fa, B:195:0x0404, B:196:0x0408, B:197:0x040d, B:199:0x0413, B:202:0x0432, B:205:0x043c, B:208:0x0446, B:211:0x0450, B:214:0x045a, B:229:0x04b1, B:231:0x04ba, B:232:0x04c3, B:234:0x04c7, B:235:0x04d0, B:217:0x0463, B:219:0x046f, B:221:0x047d, B:222:0x0491, B:224:0x0495, B:225:0x04a0, B:227:0x04a4, B:237:0x04df, B:238:0x04e7, B:147:0x02fc, B:149:0x0304, B:239:0x04e8, B:240:0x04f0, B:66:0x0183, B:35:0x00f6, B:37:0x00ff, B:21:0x009c, B:23:0x00a5, B:24:0x00ad, B:26:0x00b6, B:27:0x00be, B:29:0x00c7, B:241:0x04f1, B:242:0x04f9, B:243:0x04fa, B:244:0x0502, B:245:0x0503, B:246:0x050b), top: B:249:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04c7 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:3:0x0031, B:5:0x0055, B:7:0x005b, B:9:0x0064, B:12:0x006e, B:13:0x0076, B:16:0x007a, B:18:0x008b, B:20:0x0094, B:30:0x00ce, B:32:0x00da, B:34:0x00f3, B:39:0x0104, B:42:0x010d, B:44:0x0115, B:46:0x012f, B:49:0x013a, B:51:0x013e, B:53:0x0146, B:55:0x014f, B:56:0x0156, B:58:0x015c, B:59:0x0163, B:61:0x016c, B:63:0x0170, B:65:0x0178, B:67:0x0187, B:70:0x0190, B:72:0x0198, B:74:0x01a0, B:76:0x01a6, B:77:0x01af, B:79:0x01b5, B:80:0x01be, B:82:0x01c4, B:84:0x01ca, B:86:0x01d0, B:87:0x01d9, B:89:0x01df, B:90:0x01e9, B:92:0x01ef, B:94:0x01f7, B:96:0x01ff, B:98:0x0205, B:99:0x020e, B:101:0x0216, B:102:0x021f, B:105:0x0228, B:107:0x0232, B:109:0x023a, B:111:0x0240, B:112:0x0249, B:114:0x024f, B:115:0x0259, B:117:0x025f, B:119:0x0269, B:121:0x0271, B:123:0x0277, B:124:0x0280, B:126:0x0286, B:127:0x0290, B:129:0x0298, B:130:0x02a2, B:132:0x02aa, B:133:0x02b3, B:135:0x02bb, B:136:0x02c4, B:138:0x02cf, B:140:0x02d5, B:142:0x02e4, B:144:0x02ef, B:152:0x030b, B:154:0x0313, B:155:0x0318, B:158:0x0326, B:160:0x032c, B:162:0x0332, B:164:0x0338, B:166:0x0341, B:169:0x034e, B:171:0x0357, B:173:0x0365, B:175:0x036e, B:177:0x037c, B:179:0x0385, B:181:0x0396, B:183:0x039c, B:185:0x03aa, B:187:0x03ba, B:188:0x03cc, B:190:0x03d5, B:191:0x03e7, B:193:0x03f0, B:194:0x03fa, B:195:0x0404, B:196:0x0408, B:197:0x040d, B:199:0x0413, B:202:0x0432, B:205:0x043c, B:208:0x0446, B:211:0x0450, B:214:0x045a, B:229:0x04b1, B:231:0x04ba, B:232:0x04c3, B:234:0x04c7, B:235:0x04d0, B:217:0x0463, B:219:0x046f, B:221:0x047d, B:222:0x0491, B:224:0x0495, B:225:0x04a0, B:227:0x04a4, B:237:0x04df, B:238:0x04e7, B:147:0x02fc, B:149:0x0304, B:239:0x04e8, B:240:0x04f0, B:66:0x0183, B:35:0x00f6, B:37:0x00ff, B:21:0x009c, B:23:0x00a5, B:24:0x00ad, B:26:0x00b6, B:27:0x00be, B:29:0x00c7, B:241:0x04f1, B:242:0x04f9, B:243:0x04fa, B:244:0x0502, B:245:0x0503, B:246:0x050b), top: B:249:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parseJSON(byte[] bArr) {
        String strTrim;
        PLPanoramaType pLPanoramaType;
        PLIPanorama pLCylindricalPanorama;
        PLPanoramaType pLPanoramaType2;
        String str;
        String str2;
        PLTextureColorFormat pLTextureColorFormat;
        boolean z11;
        JSONArray jSONArray;
        PLPanoramaType pLPanoramaType3;
        JSONObject jSONObject;
        final PLIPanorama pLIPanorama;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        PLJSONLoader pLJSONLoader = this;
        try {
            JSONObject jSONObject8 = new JSONObject(new String(bArr, "utf-8"));
            pLJSONLoader.mJSON = jSONObject8;
            strTrim = jSONObject8.getString("urlBase").trim();
        } catch (Throwable th2) {
            th = th2;
        }
        if (strTrim == null) {
            throw new RuntimeException("urlBase property not exists");
        }
        if (!pLJSONLoader.isHTTPURL(strTrim) && !strTrim.startsWith("res://") && !strTrim.startsWith("file://")) {
            throw new RuntimeException("urlBase property is wrong");
        }
        String strTrim2 = pLJSONLoader.mJSON.getString("type").trim();
        PLPanoramaType pLPanoramaType4 = PLPanoramaType.PLPanoramaTypeUnknow;
        if (strTrim2 == null) {
            throw new RuntimeException("type property not exists");
        }
        if (strTrim2.equals("spherical")) {
            pLPanoramaType = PLPanoramaType.PLPanoramaTypeSpherical;
            pLCylindricalPanorama = new PLSphericalPanorama();
        } else if (strTrim2.equals("spherical2")) {
            pLPanoramaType = PLPanoramaType.PLPanoramaTypeSpherical2;
            pLCylindricalPanorama = new PLSpherical2Panorama();
        } else if (strTrim2.equals("cubic")) {
            pLPanoramaType = PLPanoramaType.PLPanoramaTypeCubic;
            pLCylindricalPanorama = new PLCubicPanorama();
        } else {
            if (!strTrim2.equals("cylindrical")) {
                throw new RuntimeException("Panorama type is wrong");
            }
            pLPanoramaType = PLPanoramaType.PLPanoramaTypeCylindrical;
            pLCylindricalPanorama = new PLCylindricalPanorama();
        }
        PLTextureColorFormat pLTextureColorFormat2 = PLTextureColorFormat.PLTextureColorFormatRGBA8888;
        if (pLJSONLoader.mJSON.has("imageColorFormat")) {
            String upperCase = pLJSONLoader.mJSON.getString("imageColorFormat").trim().toUpperCase(Locale.US);
            PLTextureColorFormat pLTextureColorFormat3 = upperCase.equals("RGB565") ? PLTextureColorFormat.PLTextureColorFormatRGB565 : upperCase.equals("RGBA4444") ? PLTextureColorFormat.PLTextureColorFormatRGBA4444 : pLTextureColorFormat2;
            PLTextureColorFormat pLTextureColorFormat4 = pLTextureColorFormat3;
            if (pLPanoramaType == PLPanoramaType.PLPanoramaTypeCylindrical && pLJSONLoader.mJSON.has("height")) {
                pLPanoramaType2 = pLPanoramaType;
                str = "inertia";
                str2 = "minDistanceToEnableScrolling";
                ((PLCylindricalPanorama) pLCylindricalPanorama).setHeight((float) pLJSONLoader.mJSON.getDouble("height"));
            } else {
                pLPanoramaType2 = pLPanoramaType;
                str = "inertia";
                str2 = "minDistanceToEnableScrolling";
            }
            if (pLJSONLoader.mJSON.has("divisions") && (pLCylindricalPanorama instanceof PLIQuadricPanorama) && (jSONObject7 = pLJSONLoader.mJSON.getJSONObject("divisions")) != null) {
                PLIQuadricPanorama pLIQuadricPanorama = (PLIQuadricPanorama) pLCylindricalPanorama;
                if (jSONObject7.has("preview")) {
                    pLIQuadricPanorama.setPreviewDivs(jSONObject7.getInt("preview"));
                }
                if (jSONObject7.has("panorama")) {
                    pLIQuadricPanorama.setDivs(jSONObject7.getInt("panorama"));
                }
            }
            PLIPanorama panorama = pLJSONLoader.mView.getPanorama();
            PLViewParameters pLViewParametersCheckViewParametersWithMask = (panorama == null || (panorama instanceof PLBlankPanorama) || !pLJSONLoader.mJSON.has("keep")) ? PLViewParameterType.checkViewParametersWithMask(0) : PLViewParameterType.checkViewParametersWithStringMask(pLJSONLoader.mJSON.getString("keep"));
            pLJSONLoader.mKeepParameters = pLViewParametersCheckViewParametersWithMask;
            if (!pLViewParametersCheckViewParametersWithMask.reset && pLJSONLoader.mJSON.has("reset") && (jSONObject5 = pLJSONLoader.mJSON.getJSONObject("reset")) != null) {
                if (jSONObject5.has("enabled")) {
                    pLJSONLoader.mView.setResetEnabled(jSONObject5.getBoolean("enabled"));
                }
                if (jSONObject5.has("numberOfTouches")) {
                    pLJSONLoader.mView.setNumberOfTouchesForReset(jSONObject5.getInt("numberOfTouches"));
                }
                if (jSONObject5.has("shake") && (jSONObject6 = jSONObject5.getJSONObject("shake")) != null) {
                    if (jSONObject6.has("enabled")) {
                        pLJSONLoader.mView.setShakeResetEnabled(jSONObject6.getBoolean("enabled"));
                    }
                    if (jSONObject6.has(AudioDetector.THRESHOLD)) {
                        pLJSONLoader.mView.setShakeThreshold((float) jSONObject6.getDouble(AudioDetector.THRESHOLD));
                    }
                }
            }
            if (!pLJSONLoader.mKeepParameters.scrolling && pLJSONLoader.mJSON.has("scrolling") && (jSONObject4 = pLJSONLoader.mJSON.getJSONObject("scrolling")) != null) {
                if (jSONObject4.has("enabled")) {
                    pLJSONLoader.mView.setScrollingEnabled(jSONObject4.getBoolean("enabled"));
                }
                String str3 = str2;
                if (jSONObject4.has(str3)) {
                    pLJSONLoader.mView.setMinDistanceToEnableScrolling(jSONObject4.getInt(str3));
                }
            }
            if (!pLJSONLoader.mKeepParameters.inertia) {
                String str4 = str;
                if (pLJSONLoader.mJSON.has(str4) && (jSONObject3 = pLJSONLoader.mJSON.getJSONObject(str4)) != null) {
                    if (jSONObject3.has("enabled")) {
                        pLJSONLoader.mView.setInertiaEnabled(jSONObject3.getBoolean("enabled"));
                    }
                    if (jSONObject3.has("interval")) {
                        pLJSONLoader.mView.setInertiaInterval((float) jSONObject3.getDouble("interval"));
                    }
                }
            }
            if (!pLJSONLoader.mKeepParameters.accelerometer && pLJSONLoader.mJSON.has("accelerometer") && (jSONObject2 = pLJSONLoader.mJSON.getJSONObject("accelerometer")) != null) {
                if (jSONObject2.has("enabled")) {
                    pLJSONLoader.mView.setAccelerometerEnabled(jSONObject2.getBoolean("enabled"));
                }
                if (jSONObject2.has("interval")) {
                    pLJSONLoader.mView.setAccelerometerInterval((float) jSONObject2.getDouble("interval"));
                }
                if (jSONObject2.has("sensitivity")) {
                    pLJSONLoader.mView.setAccelerometerSensitivity((float) jSONObject2.getDouble("sensitivity"));
                }
                if (jSONObject2.has("leftRightEnabled")) {
                    pLJSONLoader.mView.setAccelerometerLeftRightEnabled(jSONObject2.getBoolean("leftRightEnabled"));
                }
                if (jSONObject2.has("upDownEnabled")) {
                    pLJSONLoader.mView.setAccelerometerUpDownEnabled(jSONObject2.getBoolean("upDownEnabled"));
                }
            }
            JSONObject jSONObject9 = pLJSONLoader.mJSON.getJSONObject("images");
            if (jSONObject9 == null) {
                throw new RuntimeException("images property not exists");
            }
            if (jSONObject9.has("preview")) {
                String strBuildURL = pLJSONLoader.buildURL(jSONObject9.getString("preview"), strTrim);
                z11 = true;
                if (pLJSONLoader.isHTTPURL(strBuildURL)) {
                    byte[] bArrDownload = new PLHTTPFileDownloader(strBuildURL).download();
                    if (bArrDownload != null) {
                        pLCylindricalPanorama.setPreviewImage(new PLImage(bArrDownload));
                    } else {
                        z11 = false;
                    }
                    pLTextureColorFormat = pLTextureColorFormat4;
                } else {
                    pLTextureColorFormat = pLTextureColorFormat4;
                    PLIImage localImage = pLJSONLoader.getLocalImage(strBuildURL, pLTextureColorFormat);
                    if (localImage != null) {
                        pLCylindricalPanorama.setPreviewImage(localImage);
                    }
                }
                if (pLJSONLoader.mHotspotTextures.size() > 0) {
                    pLJSONLoader.mHotspotTextures.clear();
                }
                jSONArray = pLJSONLoader.mJSON.getJSONArray("hotspots");
                if (jSONArray != null) {
                    int length = jSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        JSONObject jSONObject10 = jSONArray.getJSONObject(i11);
                        if (jSONObject10 != null && jSONObject10.has("image")) {
                            PLIHotspot pLHotspot = new PLHotspot(jSONObject10.has("id") ? jSONObject10.getLong("id") : -1L, jSONObject10.has("atv") ? (float) jSONObject10.getDouble("atv") : 0.0f, jSONObject10.has("ath") ? (float) jSONObject10.getDouble("ath") : 0.0f, jSONObject10.has("width") ? (float) jSONObject10.getDouble("width") : 0.05f, jSONObject10.has("height") ? (float) jSONObject10.getDouble("height") : 0.05f);
                            if (jSONObject10.has("alpha")) {
                                pLHotspot.setDefaultAlpha((float) jSONObject10.getDouble("alpha"));
                                pLHotspot.setAlpha(pLHotspot.getDefaultAlpha());
                            }
                            if (jSONObject10.has("overAlpha")) {
                                pLHotspot.setDefaultOverAlpha((float) jSONObject10.getDouble("overAlpha"));
                                pLHotspot.setOverAlpha(pLHotspot.getDefaultOverAlpha());
                            }
                            if (jSONObject10.has("onClick")) {
                                pLHotspot.setOnClick(jSONObject10.getString("onClick"));
                            }
                            pLJSONLoader.loadHotspotTexture(pLHotspot, jSONObject10.getString("image"), strTrim, pLTextureColorFormat);
                            pLCylindricalPanorama.addHotspot(pLHotspot);
                        }
                    }
                    pLJSONLoader.mHotspotTextures.clear();
                }
                pLPanoramaType3 = pLPanoramaType2;
                if (pLPanoramaType3 != PLPanoramaType.PLPanoramaTypeCubic) {
                    jSONObject = jSONObject9;
                    PLCubicPanorama pLCubicPanorama = (PLCubicPanorama) pLCylindricalPanorama;
                    pLIPanorama = pLCylindricalPanorama;
                    boolean z12 = z11;
                    PLTextureColorFormat pLTextureColorFormat5 = pLTextureColorFormat;
                    pLJSONLoader.loadCubicPanoramaImage(pLCubicPanorama, PLCubeFaceOrientation.PLCubeFaceOrientationFront, jSONObject, "front", strTrim, z12, pLTextureColorFormat5);
                    try {
                        loadCubicPanoramaImage(pLCubicPanorama, PLCubeFaceOrientation.PLCubeFaceOrientationBack, jSONObject, C4504d.f9767u, strTrim, z12, pLTextureColorFormat5);
                        loadCubicPanoramaImage(pLCubicPanorama, PLCubeFaceOrientation.PLCubeFaceOrientationLeft, jSONObject, StudyStatistics.LEFT, strTrim, z12, pLTextureColorFormat5);
                        loadCubicPanoramaImage(pLCubicPanorama, PLCubeFaceOrientation.PLCubeFaceOrientationRight, jSONObject, StudyStatistics.RIGHT, strTrim, z12, pLTextureColorFormat5);
                        loadCubicPanoramaImage(pLCubicPanorama, PLCubeFaceOrientation.PLCubeFaceOrientationUp, jSONObject, "up", strTrim, z12, pLTextureColorFormat5);
                        pLJSONLoader = this;
                        pLJSONLoader.loadCubicPanoramaImage(pLCubicPanorama, PLCubeFaceOrientation.PLCubeFaceOrientationDown, jSONObject, "down", strTrim, z12, pLTextureColorFormat5);
                    } catch (Throwable th3) {
                        th = th3;
                        pLJSONLoader = this;
                    }
                } else {
                    boolean z13 = z11;
                    PLTextureColorFormat pLTextureColorFormat6 = pLTextureColorFormat;
                    jSONObject = jSONObject9;
                    pLIPanorama = pLCylindricalPanorama;
                    if (jSONObject.has("image")) {
                        String strBuildURL2 = pLJSONLoader.buildURL(jSONObject.getString("image"), strTrim);
                        if (pLJSONLoader.isHTTPURL(strBuildURL2)) {
                            pLJSONLoader.mView.getDownloadManager().add(new PLHTTPFileDownloader(strBuildURL2, new PLPanoramaImageFileDownloaderListener(pLJSONLoader, pLIPanorama, pLTextureColorFormat6)));
                        } else if (pLPanoramaType3 == PLPanoramaType.PLPanoramaTypeSpherical2) {
                            ((PLSpherical2Panorama) pLIPanorama).setImage(pLJSONLoader.getLocalImage(strBuildURL2, pLTextureColorFormat6));
                        } else if (pLIPanorama instanceof PLIQuadricPanorama) {
                            ((PLIQuadricPanorama) pLIPanorama).setImage(pLJSONLoader.getLocalImageAsynchronously(strBuildURL2, pLTextureColorFormat6));
                        }
                    } else if (!z13) {
                        throw new RuntimeException("images.image and images.preview properties not exist");
                    }
                }
                if (jSONObject.has("preload")) {
                    pLJSONLoader.mIsPreloadingImages = jSONObject.getBoolean("preload");
                }
                if (pLJSONLoader.mIsPreloadingImages) {
                    pLJSONLoader.mView.getDownloadManager().start();
                }
                pLJSONLoader.mView.getActivity().runOnUiThread(new Runnable() { // from class: com.panoramagl.loaders.PLJSONLoader.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        PLJSONLoader.this.mView.reset(false);
                        if (PLJSONLoader.this.mTransition != null && PLJSONLoader.this.mView.getPanorama() != null) {
                            PLJSONLoader.this.mTransition.getListeners().add(new PLTransitionListener() { // from class: com.panoramagl.loaders.PLJSONLoader.1.1
                                @Override // com.panoramagl.transitions.PLTransitionListener
                                public void didBeginTransition(PLITransition pLITransition) {
                                    synchronized (pLITransition) {
                                        PLJSONLoader.this.parseCameraJSON(pLITransition.getNewPanorama());
                                    }
                                }

                                @Override // com.panoramagl.listeners.PLRemovableListener
                                public boolean isRemovableListener() {
                                    return true;
                                }

                                @Override // com.panoramagl.transitions.PLTransitionListener
                                public void didEndTransition(PLITransition pLITransition) {
                                    if (PLJSONLoader.this.parseSensorialRotationJSON()) {
                                        if (!PLJSONLoader.this.mIsPreloadingImages) {
                                            PLJSONLoader.this.mView.getDownloadManager().start();
                                        }
                                        PLJSONLoader.this.didComplete(true);
                                    }
                                }

                                @Override // com.panoramagl.transitions.PLTransitionListener
                                public void didStopTransition(PLITransition pLITransition, int i12) {
                                    if (PLJSONLoader.this.parseSensorialRotationJSON()) {
                                        PLJSONLoader.this.mView.getDownloadManager().removeAll();
                                        PLJSONLoader.this.didStop(true);
                                    }
                                }

                                @Override // com.panoramagl.transitions.PLTransitionListener
                                public void didProcessTransition(PLITransition pLITransition, int i12) {
                                }
                            });
                            PLJSONLoader.this.mView.startTransition(PLJSONLoader.this.mTransition, pLIPanorama);
                        } else if (PLJSONLoader.this.parseCameraJSON(pLIPanorama)) {
                            PLJSONLoader.this.mView.setPanorama(pLIPanorama);
                            if (PLJSONLoader.this.parseSensorialRotationJSON()) {
                                if (!PLJSONLoader.this.mIsPreloadingImages) {
                                    PLJSONLoader.this.mView.getDownloadManager().start();
                                }
                                PLJSONLoader.this.didComplete(false);
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                return;
            }
            pLTextureColorFormat = pLTextureColorFormat4;
            z11 = false;
            if (pLJSONLoader.mHotspotTextures.size() > 0) {
            }
            jSONArray = pLJSONLoader.mJSON.getJSONArray("hotspots");
            if (jSONArray != null) {
            }
            pLPanoramaType3 = pLPanoramaType2;
            if (pLPanoramaType3 != PLPanoramaType.PLPanoramaTypeCubic) {
            }
            if (jSONObject.has("preload")) {
            }
            if (pLJSONLoader.mIsPreloadingImages) {
            }
            pLJSONLoader.mView.getActivity().runOnUiThread(new Runnable() { // from class: com.panoramagl.loaders.PLJSONLoader.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PLJSONLoader.this.mView.reset(false);
                    if (PLJSONLoader.this.mTransition != null && PLJSONLoader.this.mView.getPanorama() != null) {
                        PLJSONLoader.this.mTransition.getListeners().add(new PLTransitionListener() { // from class: com.panoramagl.loaders.PLJSONLoader.1.1
                            @Override // com.panoramagl.transitions.PLTransitionListener
                            public void didBeginTransition(PLITransition pLITransition) {
                                synchronized (pLITransition) {
                                    PLJSONLoader.this.parseCameraJSON(pLITransition.getNewPanorama());
                                }
                            }

                            @Override // com.panoramagl.listeners.PLRemovableListener
                            public boolean isRemovableListener() {
                                return true;
                            }

                            @Override // com.panoramagl.transitions.PLTransitionListener
                            public void didEndTransition(PLITransition pLITransition) {
                                if (PLJSONLoader.this.parseSensorialRotationJSON()) {
                                    if (!PLJSONLoader.this.mIsPreloadingImages) {
                                        PLJSONLoader.this.mView.getDownloadManager().start();
                                    }
                                    PLJSONLoader.this.didComplete(true);
                                }
                            }

                            @Override // com.panoramagl.transitions.PLTransitionListener
                            public void didStopTransition(PLITransition pLITransition, int i12) {
                                if (PLJSONLoader.this.parseSensorialRotationJSON()) {
                                    PLJSONLoader.this.mView.getDownloadManager().removeAll();
                                    PLJSONLoader.this.didStop(true);
                                }
                            }

                            @Override // com.panoramagl.transitions.PLTransitionListener
                            public void didProcessTransition(PLITransition pLITransition, int i12) {
                            }
                        });
                        PLJSONLoader.this.mView.startTransition(PLJSONLoader.this.mTransition, pLIPanorama);
                    } else if (PLJSONLoader.this.parseCameraJSON(pLIPanorama)) {
                        PLJSONLoader.this.mView.setPanorama(pLIPanorama);
                        if (PLJSONLoader.this.parseSensorialRotationJSON()) {
                            if (!PLJSONLoader.this.mIsPreloadingImages) {
                                PLJSONLoader.this.mView.getDownloadManager().start();
                            }
                            PLJSONLoader.this.didComplete(false);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        pLJSONLoader.didError(th);
    }

    public void requestJSON(PLFileDownloaderListener pLFileDownloaderListener) {
        try {
            String str = this.mURL;
            if (str != null) {
                if (isHTTPURL(str)) {
                    new PLHTTPFileDownloader(this.mURL, pLFileDownloaderListener).downloadAsynchronously();
                    return;
                } else {
                    new PLLocalFileDownloader(this.mView.getActivity().getApplicationContext(), this.mURL, pLFileDownloaderListener).downloadAsynchronously();
                    return;
                }
            }
            try {
                if (this.mJSONData != null) {
                    new Thread(new PLDataRunnable(pLFileDownloaderListener, this.mURL, this.mJSONData, System.currentTimeMillis())).start();
                } else {
                    pLFileDownloaderListener.didErrorDownload(str, "JSON string is empty", -1, null);
                }
            } catch (Throwable th2) {
                th = th2;
                PLLog.error("PLJSONLoader::requestJSON", th);
                pLFileDownloaderListener.didErrorDownload(this.mURL, th.getMessage(), -1, null);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void didEnd() {
        PLIView pLIView = this.mView;
        if (pLIView != null) {
            pLIView.setLocked(false);
            this.mView = null;
        }
        this.mTransition = null;
    }

    public Map<String, PLITexture> getHotspotTextures() {
        return this.mHotspotTextures;
    }

    public JSONObject getJSON() {
        return this.mJSON;
    }

    public byte[] getJSONData() {
        return this.mJSONData;
    }

    public PLIImage getLocalImage(String str, PLTextureColorFormat pLTextureColorFormat) {
        Bitmap bitmap = PLUtils.getBitmap(this.mView.getActivity().getApplicationContext(), str, pLTextureColorFormat);
        if (bitmap != null) {
            return new PLImage(bitmap, false);
        }
        return null;
    }

    public PLIImage getLocalImageAsynchronously(String str, PLTextureColorFormat pLTextureColorFormat) {
        PLImage pLImage = new PLImage();
        this.mView.getDownloadManager().add(new PLLocalFileDownloader(this.mView.getActivity().getApplicationContext(), str, new PLImageFileDownloaderListener(pLImage, pLTextureColorFormat)));
        return pLImage;
    }

    public PLITransition getTransition() {
        return this.mTransition;
    }

    public String getURL() {
        return this.mURL;
    }

    public PLIView getView() {
        return this.mView;
    }

    public boolean isHTTPURL(String str) {
        return str.startsWith("http://") || str.startsWith("https://");
    }

    public boolean isPreloadingImages() {
        return this.mIsPreloadingImages;
    }

    @Override // com.panoramagl.loaders.PLILoader
    public void load(PLIView pLIView, PLITransition pLITransition) {
        load(pLIView, pLITransition, -3.8297137E9f, -3.8297137E9f);
    }

    public void loadHotspotTexture(PLIHotspot pLIHotspot, String str, String str2, PLTextureColorFormat pLTextureColorFormat) {
        if (str != null) {
            String strBuildURL = buildURL(str, str2);
            if (this.mHotspotTextures.containsKey(strBuildURL)) {
                pLIHotspot.addTexture(this.mHotspotTextures.get(strBuildURL));
                return;
            }
            boolean zIsHTTPURL = isHTTPURL(strBuildURL);
            PLTexture pLTexture = new PLTexture(zIsHTTPURL ? new PLImage() : getLocalImageAsynchronously(strBuildURL, pLTextureColorFormat));
            this.mHotspotTextures.put(strBuildURL, pLTexture);
            pLIHotspot.addTexture(pLTexture);
            if (zIsHTTPURL) {
                this.mView.getDownloadManager().add(new PLHTTPFileDownloader(strBuildURL, new PLImageFileDownloaderListener(pLTexture.getImage(), pLTextureColorFormat)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e0 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e8 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0111 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0131 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0152 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0175 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017d A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0196 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01aa A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b2 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c4 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cc A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003d, B:5:0x004a, B:7:0x0052, B:9:0x0058, B:14:0x0063, B:16:0x0069, B:18:0x006f, B:20:0x007c, B:22:0x008a, B:27:0x00a6, B:29:0x00aa, B:33:0x00c0, B:35:0x00c4, B:39:0x00da, B:41:0x00de, B:45:0x00f4, B:47:0x00f8, B:51:0x010d, B:53:0x0111, B:57:0x0127, B:67:0x014a, B:77:0x016b, B:79:0x0175, B:83:0x018a, B:85:0x018e, B:89:0x01a6, B:91:0x01aa, B:95:0x01c0, B:97:0x01c4, B:101:0x01dc, B:103:0x01e0, B:104:0x01e8, B:106:0x01f0, B:107:0x01f9, B:109:0x0201, B:110:0x020a, B:112:0x0212, B:113:0x021b, B:115:0x0223, B:98:0x01cc, B:100:0x01d4, B:92:0x01b2, B:94:0x01b8, B:86:0x0196, B:88:0x019e, B:80:0x017d, B:82:0x0183, B:70:0x0152, B:72:0x0156, B:73:0x015d, B:75:0x0163, B:60:0x0131, B:62:0x0135, B:63:0x013c, B:65:0x0142, B:54:0x0119, B:56:0x011f, B:48:0x0100, B:50:0x0106, B:42:0x00e6, B:44:0x00ec, B:36:0x00cc, B:38:0x00d2, B:30:0x00b2, B:32:0x00b8, B:24:0x0095, B:26:0x009b, B:19:0x0078), top: B:120:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean parseCameraJSON(PLIPanorama pLIPanorama) {
        String str;
        PLCameraParameters pLCameraParametersCheckCameraParametersWithStringMask;
        float initialYaw;
        PLICamera pLICamera;
        String str2;
        String str3;
        float f11;
        try {
            JSONObject jSONObject = this.mJSON.getJSONObject("camera");
            if (jSONObject == null) {
                return true;
            }
            PLIPanorama panorama = this.mView.getPanorama();
            if (panorama != null) {
                str = "fovSensitivity";
                PLICamera camera = panorama instanceof PLBlankPanorama ? null : panorama.getCamera();
                PLICamera camera2 = pLIPanorama.getCamera();
                pLCameraParametersCheckCameraParametersWithStringMask = (camera == null && jSONObject.has("keep")) ? PLCameraParameterType.checkCameraParametersWithStringMask(jSONObject.getString("keep")) : PLCameraParameterType.checkCameraParametersWithMask(0);
                float initialPitch = camera2.getInitialPitch();
                initialYaw = camera2.getInitialYaw();
                pLICamera = camera;
                if (pLCameraParametersCheckCameraParametersWithStringMask.atvMin) {
                    if (jSONObject.has("atvMin")) {
                        str2 = "fovMax";
                        str3 = "fovMin";
                        camera2.setPitchMin((float) jSONObject.getDouble("atvMin"));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.atvMax) {
                        camera2.setPitchMax(pLICamera.getPitchMax());
                    } else if (jSONObject.has("atvMax")) {
                        camera2.setPitchMax((float) jSONObject.getDouble("atvMax"));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.athMin) {
                        camera2.setYawMin(pLICamera.getYawMin());
                    } else if (jSONObject.has("athMin")) {
                        camera2.setYawMin((float) jSONObject.getDouble("athMin"));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.athMax) {
                        camera2.setYawMax(pLICamera.getYawMax());
                    } else if (jSONObject.has("athMax")) {
                        camera2.setYawMax((float) jSONObject.getDouble("athMax"));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.reverseRotation) {
                        camera2.setReverseRotation(pLICamera.isReverseRotation());
                    } else if (jSONObject.has("reverseRotation")) {
                        camera2.setReverseRotation(jSONObject.getBoolean("reverseRotation"));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.rotationSensitivity) {
                        camera2.setRotationSensitivity(pLICamera.getRotationSensitivity());
                    } else if (jSONObject.has("rotationSensitivity")) {
                        camera2.setRotationSensitivity((float) jSONObject.getDouble("rotationSensitivity"));
                    }
                    f11 = this.mInitialPitch;
                    if (f11 == -3.8297137E9f) {
                        f11 = pLCameraParametersCheckCameraParametersWithStringMask.vLookAt ? pLICamera.getLookAtRotation().pitch : jSONObject.has("vLookAt") ? (float) jSONObject.getDouble("vLookAt") : initialPitch;
                    }
                    float f12 = this.mInitialYaw;
                    float f13 = f12 != -3.8297137E9f ? f12 : pLCameraParametersCheckCameraParametersWithStringMask.hLookAt ? pLICamera.getLookAtRotation().yaw : jSONObject.has("hLookAt") ? (float) jSONObject.getDouble("hLookAt") : initialYaw;
                    camera2.setInitialLookAt(f11, f13);
                    camera2.lookAt(f11, f13);
                    if (pLCameraParametersCheckCameraParametersWithStringMask.zoomLevels) {
                        camera2.setZoomLevels(pLICamera.getZoomLevels());
                    } else if (jSONObject.has("zoomLevels")) {
                        camera2.setZoomLevels(jSONObject.getInt("zoomLevels"));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.fovMin) {
                        camera2.setFovMin(pLICamera.getFovMin());
                    } else {
                        String str4 = str3;
                        if (jSONObject.has(str4)) {
                            camera2.setFovMin((float) jSONObject.getDouble(str4));
                        }
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.fovMax) {
                        camera2.setFovMax(pLICamera.getFovMax());
                    } else if (jSONObject.has(str2)) {
                        camera2.setFovMax((float) jSONObject.getDouble(str2));
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.fovSensitivity) {
                        camera2.setFovSensitivity(pLICamera.getFovSensitivity());
                    } else {
                        String str5 = str;
                        if (jSONObject.has(str5)) {
                            camera2.setFovSensitivity((float) jSONObject.getDouble(str5));
                        }
                    }
                    if (pLCameraParametersCheckCameraParametersWithStringMask.fov) {
                        camera2.setFov(pLICamera.getFov());
                        return true;
                    }
                    if (jSONObject.has("fov")) {
                        camera2.setFov((float) jSONObject.getDouble("fov"));
                        return true;
                    }
                    if (jSONObject.has("fovFactor")) {
                        camera2.setFovFactor((float) jSONObject.getDouble("fovFactor"));
                        return true;
                    }
                    if (jSONObject.has("zoomFactor")) {
                        camera2.setZoomFactor((float) jSONObject.getDouble("zoomFactor"));
                        return true;
                    }
                    if (!jSONObject.has("zoomLevel")) {
                        return true;
                    }
                    camera2.setZoomLevel(jSONObject.getInt("zoomLevel"));
                    return true;
                }
                camera2.setPitchMin(pLICamera.getPitchMin());
                str2 = "fovMax";
                str3 = "fovMin";
                if (pLCameraParametersCheckCameraParametersWithStringMask.atvMax) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.athMin) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.athMax) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.reverseRotation) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.rotationSensitivity) {
                }
                f11 = this.mInitialPitch;
                if (f11 == -3.8297137E9f) {
                }
                float f122 = this.mInitialYaw;
                if (f122 != -3.8297137E9f) {
                }
                camera2.setInitialLookAt(f11, f13);
                camera2.lookAt(f11, f13);
                if (pLCameraParametersCheckCameraParametersWithStringMask.zoomLevels) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.fovMin) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.fovMax) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.fovSensitivity) {
                }
                if (pLCameraParametersCheckCameraParametersWithStringMask.fov) {
                }
            } else {
                str = "fovSensitivity";
            }
            PLICamera camera22 = pLIPanorama.getCamera();
            if (camera == null) {
            }
            float initialPitch2 = camera22.getInitialPitch();
            initialYaw = camera22.getInitialYaw();
            pLICamera = camera;
            if (pLCameraParametersCheckCameraParametersWithStringMask.atvMin) {
            }
            str2 = "fovMax";
            str3 = "fovMin";
            if (pLCameraParametersCheckCameraParametersWithStringMask.atvMax) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.athMin) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.athMax) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.reverseRotation) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.rotationSensitivity) {
            }
            f11 = this.mInitialPitch;
            if (f11 == -3.8297137E9f) {
            }
            float f1222 = this.mInitialYaw;
            if (f1222 != -3.8297137E9f) {
            }
            camera22.setInitialLookAt(f11, f13);
            camera22.lookAt(f11, f13);
            if (pLCameraParametersCheckCameraParametersWithStringMask.zoomLevels) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.fovMin) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.fovMax) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.fovSensitivity) {
            }
            if (pLCameraParametersCheckCameraParametersWithStringMask.fov) {
            }
        } catch (Throwable th2) {
            didError(th2);
            return false;
        }
    }

    public boolean parseSensorialRotationJSON() {
        try {
            if (this.mKeepParameters.sensorialRotation || !this.mJSON.has("sensorialRotation")) {
                this.mView.updateInitialSensorialRotation();
                return true;
            }
            if (!this.mJSON.getBoolean("sensorialRotation")) {
                this.mView.stopSensorialRotation();
                return true;
            }
            if (this.mView.startSensorialRotation()) {
                return true;
            }
            this.mView.updateInitialSensorialRotation();
            return true;
        } catch (Throwable th2) {
            didError(th2);
            return false;
        }
    }

    public void setJSON(JSONObject jSONObject) {
        this.mJSON = jSONObject;
    }

    public void setJSONData(byte[] bArr) {
        this.mJSONData = bArr;
    }

    public void setPreloadingImages(boolean z11) {
        this.mIsPreloadingImages = z11;
    }

    public void setTransition(PLITransition pLITransition) {
        this.mTransition = pLITransition;
    }

    public void setURL(String str) {
        this.mURL = str;
    }

    public void setView(PLIView pLIView) {
        this.mView = pLIView;
    }

    public PLJSONLoader(String str) {
        this.mURL = str.trim();
    }

    public String buildURL(String str, String str2) {
        String strTrim = str.trim();
        if (strTrim.indexOf(HttpConstant.SCHEME_SPLIT) == -1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            if (!str2.endsWith("/") && !strTrim.startsWith("/")) {
                strTrim = "/" + strTrim;
            }
            sb2.append(strTrim);
            return sb2.toString();
        }
        return strTrim;
    }

    @SuppressLint({"SuspiciousIndentation"})
    public void didError(String str) {
        PLITransition pLITransition = this.mTransition;
        if (pLITransition != null) {
            pLITransition.getListeners().removeAll();
            this.mTransition.stop();
        }
        this.mView.getDownloadManager().removeAll();
        PLLoaderListener internalListener = getInternalListener();
        PLLoaderListener listener = getListener();
        if (internalListener != null) {
            internalListener.didError(this, str);
        }
        if (listener != null) {
            listener.didError(this, str);
        }
        didEnd();
    }

    @Override // com.panoramagl.loaders.PLLoaderBase, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        this.mView = null;
        this.mTransition = null;
        this.mInitialYaw = -3.8297137E9f;
        this.mInitialPitch = -3.8297137E9f;
        this.mJSONData = null;
        this.mURL = null;
        this.mJSON = null;
        this.mIsPreloadingImages = true;
        this.mKeepParameters = null;
        this.mHotspotTextures = new HashMap();
    }

    @Override // com.panoramagl.loaders.PLILoader
    public void load(PLIView pLIView, PLITransition pLITransition, float f11, float f12) {
        if (pLIView != null) {
            if (this.mURL == null && this.mJSONData == null) {
                return;
            }
            this.mView = pLIView;
            this.mTransition = pLITransition;
            this.mInitialPitch = f11;
            this.mInitialYaw = f12;
            this.mIsPreloadingImages = true;
            this.mKeepParameters = null;
            pLIView.setLocked(true);
            PLLoaderListener internalListener = getInternalListener();
            PLLoaderListener listener = getListener();
            if (internalListener != null) {
                internalListener.didBegin(this);
            }
            if (listener != null) {
                listener.didBegin(this);
            }
            requestJSON(new PLFileDownloaderListener() { // from class: com.panoramagl.loaders.PLJSONLoader.2
                @Override // com.panoramagl.downloaders.PLFileDownloaderListener
                public void didEndDownload(String str, byte[] bArr, long j11) {
                    PLJSONLoader.this.parseJSON(bArr);
                }

                @Override // com.panoramagl.downloaders.PLFileDownloaderListener
                public void didErrorDownload(String str, String str2, int i11, byte[] bArr) {
                    PLJSONLoader.this.didError(new Exception(str2));
                }

                @Override // com.panoramagl.downloaders.PLFileDownloaderListener
                public void didStopDownload(String str) {
                }

                @Override // com.panoramagl.downloaders.PLFileDownloaderListener
                public void didBeginDownload(String str, long j11) {
                }

                @Override // com.panoramagl.downloaders.PLFileDownloaderListener
                public void didProgressDownload(String str, int i11) {
                }
            });
        }
    }

    public void loadCubicPanoramaImage(PLCubicPanorama pLCubicPanorama, PLCubeFaceOrientation pLCubeFaceOrientation, JSONObject jSONObject, String str, String str2, boolean z11, PLTextureColorFormat pLTextureColorFormat) throws Exception {
        if (jSONObject.has(str)) {
            String strBuildURL = buildURL(jSONObject.getString(str), str2);
            if (isHTTPURL(strBuildURL)) {
                this.mView.getDownloadManager().add(new PLHTTPFileDownloader(strBuildURL, new PLPanoramaImageFileDownloaderListener(pLCubicPanorama, pLTextureColorFormat, pLCubeFaceOrientation.ordinal())));
                return;
            } else {
                pLCubicPanorama.setImage(getLocalImageAsynchronously(strBuildURL, pLTextureColorFormat), pLCubeFaceOrientation);
                return;
            }
        }
        if (z11) {
        } else {
            throw new RuntimeException(String.format("images.%s property not exists", str));
        }
    }

    @SuppressLint({"SuspiciousIndentation"})
    public void didComplete() {
        PLLoaderListener internalListener = getInternalListener();
        PLLoaderListener listener = getListener();
        if (internalListener != null) {
            internalListener.didComplete(this);
        }
        if (listener != null) {
            listener.didComplete(this);
        }
        didEnd();
    }

    @SuppressLint({"SuspiciousIndentation"})
    public void didStop() {
        PLLoaderListener internalListener = getInternalListener();
        PLLoaderListener listener = getListener();
        if (internalListener != null) {
            internalListener.didStop(this);
        }
        if (listener != null) {
            listener.didStop(this);
        }
        didEnd();
    }
}
