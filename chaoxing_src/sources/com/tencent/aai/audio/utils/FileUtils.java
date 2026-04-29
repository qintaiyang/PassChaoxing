package com.tencent.aai.audio.utils;

import android.os.Environment;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FileUtils {
    private static String rootPath = "/tencent/tencent_aai/audio/";
    private static final String AUDIO_PCM_BASEPATH = "/" + rootPath + "";
    private static final String AUDIO_WAV_BASEPATH = "/" + rootPath + "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.audio.utils.FileUtils$a */
    public class RunnableC30286a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f115240a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30286a(List list) {
            this.f115240a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (PcmToWav.mergePCMFilesToWAVFile(this.f115240a, FileUtils.getWavFileAbsolutePath("merge.wav"))) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                IllegalStateException illegalStateException = new IllegalStateException("mergePCMFilesToWAVFile fail");
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw illegalStateException;
            }
        }
    }

    public static List<File> getPcmFiles() {
        ArrayList arrayList = new ArrayList();
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + AUDIO_PCM_BASEPATH);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                arrayList.add(file2);
            }
        }
        return arrayList;
    }

    public static List<File> getWavFiles() {
        ArrayList arrayList = new ArrayList();
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + AUDIO_WAV_BASEPATH);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                arrayList.add(file2);
            }
        }
        return arrayList;
    }

    public static void mergePCMFilesToWAVFile(List<String> list) {
        new Thread(new RunnableC30286a(list)).start();
    }

    public static String getPcmFileAbsolutePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (isSdcardExit()) {
                if (isSdcardExit()) {
                    if (!str.endsWith(".pcm")) {
                        str = str + ".pcm";
                    }
                    String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + AUDIO_PCM_BASEPATH;
                    File file = new File(str2);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return str2 + str;
                }
                return "";
            }
            throw new IllegalStateException("SDcard no found");
        }
        throw new NullPointerException("fileName isEmpty");
    }

    public static String getWavFileAbsolutePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (isSdcardExit()) {
                if (isSdcardExit()) {
                    if (!str.endsWith(".wav")) {
                        str = str + ".wav";
                    }
                    String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + AUDIO_WAV_BASEPATH;
                    File file = new File(str2);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return str2 + str;
                }
                return "";
            }
            throw new IllegalStateException("SDcard no found");
        }
        throw new NullPointerException("fileName can't be null");
    }

    public static boolean isSdcardExit() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
