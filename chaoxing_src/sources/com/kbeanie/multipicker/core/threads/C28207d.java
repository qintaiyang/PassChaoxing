package com.kbeanie.multipicker.core.threads;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.kbeanie.multipicker.api.entity.ChosenVideo;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import ky.InterfaceC37278g;
import ly.C37572d;
import ly.C37574f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.core.threads.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28207d extends C28205b {
    private static final String TAG = "d";
    private InterfaceC37278g callback;
    private int quality;
    private boolean shouldGenerateMetadata;
    private boolean shouldGeneratePreviewImages;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.core.threads.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28207d.this.callback.mo113400x1(C28207d.this.files);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private String createPreviewImage(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 2);
        FileOutputStream fileOutputStream2 = null;
        if (bitmapCreateVideoThumbnail == null) {
            return null;
        }
        String strGenerateFileNameForVideoPreviewImage = generateFileNameForVideoPreviewImage();
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(strGenerateFileNameForVideoPreviewImage));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        }
        try {
            bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            C37574f.m154501c(fileOutputStream);
            C37574f.m154499a(fileOutputStream);
            return strGenerateFileNameForVideoPreviewImage;
        } catch (IOException e12) {
            e = e12;
            throw new PickerException(e);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            C37574f.m154501c(fileOutputStream2);
            C37574f.m154499a(fileOutputStream2);
            throw th;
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

    private void postProcessVideo(ChosenVideo chosenVideo) throws Throwable {
        if (this.shouldGenerateMetadata) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(chosenVideo.getOriginalPath());
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(18);
                    if (strExtractMetadata != null) {
                        chosenVideo.setDuration(Long.parseLong(strExtractMetadata));
                    }
                    if (strExtractMetadata2 != null) {
                        chosenVideo.setOrientation(Integer.parseInt(strExtractMetadata2));
                    }
                    if (strExtractMetadata3 != null) {
                        chosenVideo.setHeight(Integer.parseInt(strExtractMetadata3));
                    }
                    if (strExtractMetadata4 != null) {
                        chosenVideo.setWidth(Integer.parseInt(strExtractMetadata4));
                    }
                } catch (Exception e11) {
                    C37572d.m154496a(TAG, "postProcessVideo: Error generating metadata");
                    e11.printStackTrace();
                }
                mediaMetadataRetriever.release();
            } catch (Throwable th2) {
                mediaMetadataRetriever.release();
                throw th2;
            }
        }
        if (this.shouldGeneratePreviewImages) {
            String strCreatePreviewImage = createPreviewImage(chosenVideo.getOriginalPath());
            chosenVideo.setPreviewImage(strCreatePreviewImage);
            String strDownScaleAndSaveImage = downScaleAndSaveImage(strCreatePreviewImage, 1, this.quality);
            String strDownScaleAndSaveImage2 = downScaleAndSaveImage(strCreatePreviewImage, 2, this.quality);
            chosenVideo.setPreviewThumbnail(strDownScaleAndSaveImage);
            chosenVideo.setPreviewThumbnailSmall(strDownScaleAndSaveImage2);
        }
    }

    private void postProcessVideos() throws Throwable {
        Iterator<? extends ChosenFile> it = this.files.iterator();
        while (it.hasNext()) {
            ChosenVideo chosenVideo = (ChosenVideo) it.next();
            try {
                postProcessVideo(chosenVideo);
                chosenVideo.setSuccess(true);
            } catch (PickerException e11) {
                e11.printStackTrace();
                chosenVideo.setSuccess(false);
            }
        }
    }

    public void setShouldGenerateMetadata(boolean z11) {
        this.shouldGenerateMetadata = z11;
    }

    public void setShouldGeneratePreviewImages(boolean z11) {
        this.shouldGeneratePreviewImages = z11;
    }

    public void setThumbnailsImageQuality(int i11) {
        this.quality = i11;
    }

    public void setVideoPickerCallback(InterfaceC37278g interfaceC37278g) {
        this.callback = interfaceC37278g;
    }

    public C28207d(Context context, List<? extends ChosenFile> list, int i11) {
        super(context, list, i11);
        this.quality = 100;
    }

    @Override // com.kbeanie.multipicker.core.threads.C28205b, java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        super.run();
        postProcessVideos();
        onDone();
    }
}
