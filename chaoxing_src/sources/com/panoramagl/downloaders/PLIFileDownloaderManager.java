package com.panoramagl.downloaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIFileDownloaderManager {
    void add(PLIFileDownloader pLIFileDownloader);

    void download(PLIFileDownloader pLIFileDownloader);

    boolean isRunning();

    boolean remove(PLIFileDownloader pLIFileDownloader);

    boolean removeAll();

    boolean start();

    boolean stop();
}
