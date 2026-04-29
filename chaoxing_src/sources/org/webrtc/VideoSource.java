package org.webrtc;

import org.webrtc.VideoProcessor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class VideoSource extends MediaSource {
    private final CapturerObserver capturerObserver;
    private boolean isCapturerRunning;
    private final NativeAndroidVideoTrackSource nativeAndroidVideoTrackSource;
    private VideoProcessor videoProcessor;
    private final Object videoProcessorLock;

    public void adaptOutputFormat(int i11, int i12, int i13) {
        int iMax = Math.max(i11, i12);
        int iMin = Math.min(i11, i12);
        adaptOutputFormat(iMax, iMin, iMin, iMax, i13);
    }

    @Override // org.webrtc.MediaSource
    public void dispose() {
        setVideoProcessor(null);
        super.dispose();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AspectRatio {
        public static final AspectRatio UNDEFINED = new AspectRatio(0, 0);
        public final int height;
        public final int width;

        public AspectRatio(int i11, int i12) {
            this.width = i11;
            this.height = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVideoProcessor$0(VideoFrame videoFrame) {
        this.nativeAndroidVideoTrackSource.onFrameCaptured(videoFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVideoProcessor$1(final VideoFrame videoFrame) {
        runWithReference(new Runnable() { // from class: org.webrtc.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f141592a.lambda$setVideoProcessor$0(videoFrame);
            }
        });
    }

    public CapturerObserver getCapturerObserver() {
        return this.capturerObserver;
    }

    public void setIsScreencast(boolean z11) {
        this.nativeAndroidVideoTrackSource.setIsScreencast(z11);
    }

    public void setVideoProcessor(VideoProcessor videoProcessor) {
        synchronized (this.videoProcessorLock) {
            try {
                VideoProcessor videoProcessor2 = this.videoProcessor;
                if (videoProcessor2 != null) {
                    videoProcessor2.setSink(null);
                    if (this.isCapturerRunning) {
                        this.videoProcessor.onCapturerStopped();
                    }
                }
                this.videoProcessor = videoProcessor;
                if (videoProcessor != null) {
                    videoProcessor.setSink(new VideoSink() { // from class: org.webrtc.f1
                        @Override // org.webrtc.VideoSink
                        public final void onFrame(VideoFrame videoFrame) {
                            this.f141594a.lambda$setVideoProcessor$1(videoFrame);
                        }
                    });
                    if (this.isCapturerRunning) {
                        videoProcessor.onCapturerStarted(true);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public VideoSource(long j11) {
        super(j11);
        this.videoProcessorLock = new Object();
        this.capturerObserver = new CapturerObserver() { // from class: org.webrtc.VideoSource.1
            @Override // org.webrtc.CapturerObserver
            public void onCapturerStarted(boolean z11) {
                VideoSource.this.nativeAndroidVideoTrackSource.setState(z11);
                synchronized (VideoSource.this.videoProcessorLock) {
                    try {
                        VideoSource videoSource = VideoSource.this;
                        videoSource.isCapturerRunning = z11;
                        VideoProcessor videoProcessor = videoSource.videoProcessor;
                        if (videoProcessor != null) {
                            videoProcessor.onCapturerStarted(z11);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // org.webrtc.CapturerObserver
            public void onCapturerStopped() {
                VideoSource.this.nativeAndroidVideoTrackSource.setState(false);
                synchronized (VideoSource.this.videoProcessorLock) {
                    try {
                        VideoSource videoSource = VideoSource.this;
                        videoSource.isCapturerRunning = false;
                        VideoProcessor videoProcessor = videoSource.videoProcessor;
                        if (videoProcessor != null) {
                            videoProcessor.onCapturerStopped();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // org.webrtc.CapturerObserver
            public void onFrameCaptured(VideoFrame videoFrame) {
                VideoProcessor.FrameAdaptationParameters frameAdaptationParametersAdaptFrame = VideoSource.this.nativeAndroidVideoTrackSource.adaptFrame(videoFrame);
                synchronized (VideoSource.this.videoProcessorLock) {
                    try {
                        VideoProcessor videoProcessor = VideoSource.this.videoProcessor;
                        if (videoProcessor != null) {
                            videoProcessor.onFrameCaptured(videoFrame, frameAdaptationParametersAdaptFrame);
                            return;
                        }
                        VideoFrame videoFrameM158552b = C38781d1.m158552b(videoFrame, frameAdaptationParametersAdaptFrame);
                        if (videoFrameM158552b != null) {
                            VideoSource.this.nativeAndroidVideoTrackSource.onFrameCaptured(videoFrameM158552b);
                            videoFrameM158552b.release();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.nativeAndroidVideoTrackSource = new NativeAndroidVideoTrackSource(j11);
    }

    public long getNativeVideoTrackSource() {
        return getNativeMediaSource();
    }

    public void adaptOutputFormat(int i11, int i12, int i13, int i14, int i15) {
        adaptOutputFormat(new AspectRatio(i11, i12), Integer.valueOf(i11 * i12), new AspectRatio(i13, i14), Integer.valueOf(i13 * i14), Integer.valueOf(i15));
    }

    public void adaptOutputFormat(AspectRatio aspectRatio, Integer num, AspectRatio aspectRatio2, Integer num2, Integer num3) {
        this.nativeAndroidVideoTrackSource.adaptOutputFormat(aspectRatio, num, aspectRatio2, num2, num3);
    }
}
