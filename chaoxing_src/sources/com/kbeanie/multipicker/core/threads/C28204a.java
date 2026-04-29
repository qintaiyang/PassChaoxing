package com.kbeanie.multipicker.core.threads;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import com.kbeanie.multipicker.api.entity.ChosenAudio;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import ky.InterfaceC37272a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.core.threads.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28204a extends C28205b {
    private InterfaceC37272a callback;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.core.threads.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28204a.this.callback.m153236Y2(C28204a.this.files);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void onDone() {
        try {
            if (this.callback != null) {
                getActivityFromContext().runOnUiThread(new a());
            }
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    private void postProcessAudio(ChosenAudio chosenAudio) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(chosenAudio.getOriginalPath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata != null) {
                chosenAudio.setDuration(Long.parseLong(strExtractMetadata));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    private void postProcessAudios() throws IOException {
        Iterator<? extends ChosenFile> it = this.files.iterator();
        while (it.hasNext()) {
            postProcessAudio((ChosenAudio) it.next());
        }
    }

    public void setAudioPickerCallback(InterfaceC37272a interfaceC37272a) {
        this.callback = interfaceC37272a;
    }

    public C28204a(Context context, List<? extends ChosenFile> list, int i11) {
        super(context, list, i11);
    }

    @Override // com.kbeanie.multipicker.core.threads.C28205b, java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        super.run();
        postProcessAudios();
        onDone();
    }
}
