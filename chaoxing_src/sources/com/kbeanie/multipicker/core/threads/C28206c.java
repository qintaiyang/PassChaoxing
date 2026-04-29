package com.kbeanie.multipicker.core.threads;

import android.content.Context;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.kbeanie.multipicker.api.entity.ChosenImage;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import ky.InterfaceC37275d;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.core.threads.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28206c extends C28205b {
    private static final String TAG = "c";
    private InterfaceC37275d callback;
    private int maxImageHeight;
    private int maxImageWidth;
    private int quality;
    private boolean shouldGenerateMetadata;
    private boolean shouldGenerateThumbnails;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.core.threads.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28206c.this.callback.mo113391H2(C28206c.this.files);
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

    private ChosenImage postProcessImage(ChosenImage chosenImage) throws Throwable {
        int i11;
        int i12 = this.maxImageWidth;
        if (i12 != -1 && (i11 = this.maxImageHeight) != -1) {
            chosenImage = ensureMaxWidthAndHeight(i12, i11, this.quality, chosenImage);
        }
        C37572d.m154496a(TAG, "postProcessImage: " + chosenImage.getMimeType());
        if (this.shouldGenerateMetadata) {
            try {
                chosenImage = generateMetadata(chosenImage);
            } catch (Exception e11) {
                C37572d.m154496a(TAG, "postProcessImage: Error generating metadata");
                e11.printStackTrace();
            }
        }
        if (this.shouldGenerateThumbnails) {
            chosenImage = generateThumbnails(chosenImage);
        }
        C37572d.m154496a(TAG, "postProcessImage: " + chosenImage);
        return chosenImage;
    }

    private void postProcessImages() throws Throwable {
        Iterator<? extends ChosenFile> it = this.files.iterator();
        while (it.hasNext()) {
            ChosenImage chosenImage = (ChosenImage) it.next();
            try {
                postProcessImage(chosenImage);
                chosenImage.setSuccess(true);
            } catch (PickerException e11) {
                e11.printStackTrace();
                chosenImage.setSuccess(false);
            }
        }
    }

    public void setImagePickerCallback(InterfaceC37275d interfaceC37275d) {
        this.callback = interfaceC37275d;
    }

    public void setOutputImageDimensions(int i11, int i12) {
        this.maxImageWidth = i11;
        this.maxImageHeight = i12;
    }

    public void setOutputImageQuality(int i11) {
        this.quality = i11;
    }

    public void setShouldGenerateMetadata(boolean z11) {
        this.shouldGenerateMetadata = z11;
    }

    public void setShouldGenerateThumbnails(boolean z11) {
        this.shouldGenerateThumbnails = z11;
    }

    public C28206c(Context context, List<ChosenImage> list, int i11) {
        super(context, list, i11);
        this.maxImageWidth = -1;
        this.maxImageHeight = -1;
        this.quality = 100;
    }

    private ChosenImage generateMetadata(ChosenImage chosenImage) {
        chosenImage.setWidth(Integer.parseInt(getWidthOfImage(chosenImage.getOriginalPath())));
        chosenImage.setHeight(Integer.parseInt(getHeightOfImage(chosenImage.getOriginalPath())));
        chosenImage.setOrientation(getOrientation(chosenImage.getOriginalPath()));
        return chosenImage;
    }

    private ChosenImage generateThumbnails(ChosenImage chosenImage) throws PickerException {
        chosenImage.setThumbnailPath(downScaleAndSaveImage(chosenImage.getOriginalPath(), 1, this.quality));
        chosenImage.setThumbnailSmallPath(downScaleAndSaveImage(chosenImage.getOriginalPath(), 2, this.quality));
        return chosenImage;
    }

    @Override // com.kbeanie.multipicker.core.threads.C28205b, java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        super.run();
        postProcessImages();
        onDone();
    }
}
