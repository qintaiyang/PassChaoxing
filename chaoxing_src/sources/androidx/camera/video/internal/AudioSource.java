package androidx.camera.video.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Observable;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.video.internal.AutoValue_AudioSource_Settings;
import androidx.camera.video.internal.BufferProvider;
import androidx.camera.video.internal.compat.Api23Impl;
import androidx.camera.video.internal.compat.Api24Impl;
import androidx.camera.video.internal.compat.Api29Impl;
import androidx.camera.video.internal.compat.Api31Impl;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import androidx.camera.video.internal.compat.quirk.DeviceQuirks;
import androidx.camera.video.internal.encoder.InputBuffer;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.ksyun.media.streamer.kit.StreamerConstants;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p1001uw.InterfaceFutureC40583a;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AudioSource {
    public static final List<Integer> COMMON_SAMPLE_RATES = Collections.unmodifiableList(Arrays.asList(48000, Integer.valueOf(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE), 22050, 11025, 8000, 4800));
    private static final String TAG = "AudioSource";
    private FutureCallback<InputBuffer> mAcquireBufferCallback;
    final AudioRecord mAudioRecord;
    private AudioManager.AudioRecordingCallback mAudioRecordingCallback;
    AudioSourceCallback mAudioSourceCallback;
    BufferProvider<InputBuffer> mBufferProvider;
    final int mBufferSize;
    final int mBytesPerFrame;
    Executor mCallbackExecutor;
    final Executor mExecutor;
    boolean mIsSendingAudio;
    final int mSampleRate;
    private Observable.Observer<BufferProvider.State> mStateObserver;
    AtomicBoolean mSourceSilence = new AtomicBoolean(false);
    long mTotalFramesRead = 0;
    InternalState mState = InternalState.CONFIGURED;
    BufferProvider.State mBufferProviderState = BufferProvider.State.INACTIVE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(29)
    public class AudioRecordingApi29Callback extends AudioManager.AudioRecordingCallback {
        public AudioRecordingApi29Callback() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            super.onRecordingConfigChanged(list);
            AudioSource audioSource = AudioSource.this;
            if (audioSource.mCallbackExecutor != null && audioSource.mAudioSourceCallback != null) {
                Iterator<AudioRecordingConfiguration> it = list.iterator();
                while (it.hasNext()) {
                    AudioRecordingConfiguration audioRecordingConfigurationM1504a = C0913h.m1504a(it.next());
                    if (Api24Impl.getClientAudioSessionId(audioRecordingConfigurationM1504a) == AudioSource.this.mAudioRecord.getAudioSessionId()) {
                        final boolean zIsClientSilenced = Api29Impl.isClientSilenced(audioRecordingConfigurationM1504a);
                        if (AudioSource.this.mSourceSilence.getAndSet(zIsClientSilenced) != zIsClientSilenced) {
                            AudioSource.this.mCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.video.internal.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AudioSource.this.mAudioSourceCallback.onSilenced(zIsClientSilenced);
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioSourceCallback {
        void onError(@NonNull Throwable th2);

        void onSilenced(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum InternalState {
        CONFIGURED,
        STARTED,
        RELEASED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    public static abstract class Settings {
        public abstract int getAudioFormat();

        public abstract int getAudioSource();

        @IntRange(from = 1)
        public abstract int getChannelCount();

        @IntRange(from = 1)
        public abstract int getSampleRate();

        @NonNull
        public abstract Builder toBuilder();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC40103c.a
        public static abstract class Builder {
            public abstract Settings autoBuild();

            @NonNull
            public abstract Builder setAudioFormat(int i11);

            @NonNull
            public abstract Builder setAudioSource(int i11);

            @NonNull
            public abstract Builder setChannelCount(@IntRange(from = 1) int i11);

            @NonNull
            public abstract Builder setSampleRate(@IntRange(from = 1) int i11);

            @NonNull
            public final Settings build() {
                Settings settingsAutoBuild = autoBuild();
                String str = "";
                if (settingsAutoBuild.getAudioSource() == -1) {
                    str = " audioSource";
                }
                if (settingsAutoBuild.getSampleRate() <= 0) {
                    str = str + " sampleRate";
                }
                if (settingsAutoBuild.getChannelCount() <= 0) {
                    str = str + " channelCount";
                }
                if (settingsAutoBuild.getAudioFormat() == -1) {
                    str = str + " audioFormat";
                }
                if (str.isEmpty()) {
                    return settingsAutoBuild;
                }
                throw new IllegalArgumentException("Required settings missing or non-positive:" + str);
            }
        }

        @NonNull
        @SuppressLint({"Range"})
        public static Builder builder() {
            return new AutoValue_AudioSource_Settings.Builder().setAudioSource(-1).setSampleRate(-1).setChannelCount(-1).setAudioFormat(-1);
        }
    }

    private static int channelCountToChannelConfig(int i11) {
        return i11 == 1 ? 16 : 12;
    }

    private static int channelCountToChannelMask(int i11) {
        return i11 == 1 ? 16 : 12;
    }

    public static boolean isSettingsSupported(int i11, int i12, int i13) {
        return i11 > 0 && i12 > 0 && getMinBufferSize(i11, i12, i13) > 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.camera.video.internal.AudioSource$3 */
    public static /* synthetic */ class C08513 {

        /* renamed from: $SwitchMap$androidx$camera$video$internal$AudioSource$InternalState */
        static final /* synthetic */ int[] f1296xaa87cc27;

        static {
            int[] iArr = new int[InternalState.values().length];
            f1296xaa87cc27 = iArr;
            try {
                iArr[InternalState.CONFIGURED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1296xaa87cc27[InternalState.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1296xaa87cc27[InternalState.RELEASED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m1454b(final AudioSource audioSource, final CallbackToFutureAdapter.Completer completer) {
        audioSource.mExecutor.execute(new Runnable() { // from class: androidx.camera.video.internal.a
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.m1456d(this.f1297a, completer);
            }
        });
        return "AudioSource-release";
    }

    private static long computeInterpolatedTimeUs(int i11, long j11, @NonNull AudioTimestamp audioTimestamp) {
        long nanos = audioTimestamp.nanoTime + ((TimeUnit.SECONDS.toNanos(1L) * (j11 - audioTimestamp.framePosition)) / i11);
        if (nanos < 0) {
            return 0L;
        }
        return TimeUnit.NANOSECONDS.toMicros(nanos);
    }

    private static int getBytesPerFrame(int i11, int i12) {
        Preconditions.checkState(i12 > 0);
        if (i11 == 2) {
            return i12 * 2;
        }
        if (i11 == 3) {
            return i12;
        }
        if (i11 != 4) {
            if (i11 == 21) {
                return i12 * 3;
            }
            if (i11 != 22) {
                throw new IllegalArgumentException("Invalid audio format: " + i11);
            }
        }
        return i12 * 4;
    }

    private static boolean hasAudioTimestampQuirk() {
        return DeviceQuirks.get(AudioTimestampFramePositionIncorrectQuirk.class) != null;
    }

    private void resetBufferProvider(@Nullable final BufferProvider<InputBuffer> bufferProvider) throws IllegalStateException {
        BufferProvider<InputBuffer> bufferProvider2 = this.mBufferProvider;
        if (bufferProvider2 != null) {
            bufferProvider2.removeObserver(this.mStateObserver);
            this.mBufferProvider = null;
            this.mStateObserver = null;
            this.mAcquireBufferCallback = null;
        }
        this.mBufferProviderState = BufferProvider.State.INACTIVE;
        updateSendingAudio();
        if (bufferProvider != null) {
            this.mBufferProvider = bufferProvider;
            this.mStateObserver = new Observable.Observer<BufferProvider.State>() { // from class: androidx.camera.video.internal.AudioSource.1
                @Override // androidx.camera.core.impl.Observable.Observer
                public void onError(@NonNull Throwable th2) {
                    AudioSource audioSource = AudioSource.this;
                    if (audioSource.mBufferProvider == bufferProvider) {
                        audioSource.notifyError(th2);
                    }
                }

                @Override // androidx.camera.core.impl.Observable.Observer
                public void onNewData(@Nullable BufferProvider.State state) throws IllegalStateException {
                    if (AudioSource.this.mBufferProvider == bufferProvider) {
                        Logger.m1210d(AudioSource.TAG, "Receive BufferProvider state change: " + AudioSource.this.mBufferProviderState + " to " + state);
                        AudioSource audioSource = AudioSource.this;
                        audioSource.mBufferProviderState = state;
                        audioSource.updateSendingAudio();
                    }
                }
            };
            this.mAcquireBufferCallback = new FutureCallback<InputBuffer>() { // from class: androidx.camera.video.internal.AudioSource.2
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onFailure(@NonNull Throwable th2) {
                    if (AudioSource.this.mBufferProvider != bufferProvider) {
                        Logger.m1210d(AudioSource.TAG, "Unable to get input buffer, the BufferProvider could be transitioning to INACTIVE state.");
                        AudioSource.this.notifyError(th2);
                    }
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public void onSuccess(InputBuffer inputBuffer) {
                    AudioSource audioSource = AudioSource.this;
                    if (!audioSource.mIsSendingAudio || audioSource.mBufferProvider != bufferProvider) {
                        inputBuffer.cancel();
                        return;
                    }
                    ByteBuffer byteBuffer = inputBuffer.getByteBuffer();
                    AudioSource audioSource2 = AudioSource.this;
                    int i11 = audioSource2.mAudioRecord.read(byteBuffer, audioSource2.mBufferSize);
                    if (i11 > 0) {
                        byteBuffer.limit(i11);
                        inputBuffer.setPresentationTimeUs(AudioSource.this.generatePresentationTimeUs());
                        inputBuffer.submit();
                        AudioSource.this.mTotalFramesRead += i11 / r5.mBytesPerFrame;
                    } else {
                        Logger.m1216w(AudioSource.TAG, "Unable to read data from AudioRecord.");
                        inputBuffer.cancel();
                    }
                    AudioSource.this.sendNextAudio();
                }
            };
            this.mBufferProvider.addObserver(this.mExecutor, this.mStateObserver);
        }
    }

    private void startSendingAudio() throws IllegalStateException {
        if (this.mIsSendingAudio) {
            return;
        }
        try {
            Logger.m1210d(TAG, "startSendingAudio");
            this.mAudioRecord.startRecording();
            if (this.mAudioRecord.getRecordingState() == 3) {
                this.mTotalFramesRead = 0L;
                this.mIsSendingAudio = true;
                sendNextAudio();
            } else {
                throw new IllegalStateException("Unable to start AudioRecord with state: " + this.mAudioRecord.getRecordingState());
            }
        } catch (IllegalStateException e11) {
            Logger.m1217w(TAG, "Failed to start AudioRecord", e11);
            setState(InternalState.CONFIGURED);
            notifyError(new AudioSourceAccessException("Unable to start the audio record.", e11));
        }
    }

    private void stopSendingAudio() throws IllegalStateException {
        if (this.mIsSendingAudio) {
            this.mIsSendingAudio = false;
            try {
                Logger.m1210d(TAG, "stopSendingAudio");
                this.mAudioRecord.stop();
                if (this.mAudioRecord.getRecordingState() == 1) {
                    return;
                }
                throw new IllegalStateException("Unable to stop AudioRecord with state: " + this.mAudioRecord.getRecordingState());
            } catch (IllegalStateException e11) {
                Logger.m1217w(TAG, "Failed to stop AudioRecord", e11);
                notifyError(e11);
            }
        }
    }

    public long generatePresentationTimeUs() {
        long jComputeInterpolatedTimeUs;
        if (Build.VERSION.SDK_INT < 24 || hasAudioTimestampQuirk()) {
            jComputeInterpolatedTimeUs = -1;
        } else {
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            if (Api24Impl.getTimestamp(this.mAudioRecord, audioTimestamp, 0) == 0) {
                jComputeInterpolatedTimeUs = computeInterpolatedTimeUs(this.mSampleRate, this.mTotalFramesRead, audioTimestamp);
            } else {
                Logger.m1216w(TAG, "Unable to get audio timestamp");
                jComputeInterpolatedTimeUs = -1;
            }
        }
        return jComputeInterpolatedTimeUs == -1 ? TimeUnit.NANOSECONDS.toMicros(System.nanoTime()) : jComputeInterpolatedTimeUs;
    }

    public void notifyError(final Throwable th2) {
        Executor executor = this.mCallbackExecutor;
        if (executor == null || this.mAudioSourceCallback == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f1304a.mAudioSourceCallback.onError(th2);
            }
        });
    }

    @NonNull
    public InterfaceFutureC40583a<Void> release() {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.video.internal.d
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return AudioSource.m1454b(this.f1303a, completer);
            }
        });
    }

    public void sendNextAudio() {
        Futures.addCallback(this.mBufferProvider.acquireBuffer(), this.mAcquireBufferCallback, this.mExecutor);
    }

    public void setAudioSourceCallback(@NonNull final Executor executor, @NonNull final AudioSourceCallback audioSourceCallback) {
        this.mExecutor.execute(new Runnable() { // from class: androidx.camera.video.internal.g
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.m1455c(this.f1383a, executor, audioSourceCallback);
            }
        });
    }

    public void setBufferProvider(@NonNull final BufferProvider<InputBuffer> bufferProvider) {
        this.mExecutor.execute(new Runnable() { // from class: androidx.camera.video.internal.b
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                AudioSource.m1457e(this.f1299a, bufferProvider);
            }
        });
    }

    public void setState(InternalState internalState) {
        Logger.m1210d(TAG, "Transitioning internal state: " + this.mState + " --> " + internalState);
        this.mState = internalState;
    }

    public void start() {
        this.mExecutor.execute(new Runnable() { // from class: androidx.camera.video.internal.c
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                AudioSource.m1453a(this.f1301a);
            }
        });
    }

    public void stop() {
        this.mExecutor.execute(new Runnable() { // from class: androidx.camera.video.internal.f
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                AudioSource.m1458f(this.f1382a);
            }
        });
    }

    public void updateSendingAudio() throws IllegalStateException {
        if (this.mState == InternalState.STARTED && this.mBufferProviderState == BufferProvider.State.ACTIVE) {
            startSendingAudio();
        } else {
            stopSendingAudio();
        }
    }

    @RequiresPermission("android.permission.RECORD_AUDIO")
    public AudioSource(@NonNull Settings settings, @NonNull Executor executor, @Nullable Context context) throws AudioSourceAccessException {
        if (isSettingsSupported(settings.getSampleRate(), settings.getChannelCount(), settings.getAudioFormat())) {
            int minBufferSize = getMinBufferSize(settings.getSampleRate(), settings.getChannelCount(), settings.getAudioFormat());
            Preconditions.checkState(minBufferSize > 0);
            Executor executorNewSequentialExecutor = CameraXExecutors.newSequentialExecutor(executor);
            this.mExecutor = executorNewSequentialExecutor;
            int i11 = minBufferSize * 2;
            this.mBufferSize = i11;
            this.mSampleRate = settings.getSampleRate();
            try {
                this.mBytesPerFrame = getBytesPerFrame(settings.getAudioFormat(), settings.getChannelCount());
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 23) {
                    AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(settings.getSampleRate()).setChannelMask(channelCountToChannelMask(settings.getChannelCount())).setEncoding(settings.getAudioFormat()).build();
                    AudioRecord.Builder builderCreateAudioRecordBuilder = Api23Impl.createAudioRecordBuilder();
                    if (i12 >= 31 && context != null) {
                        Api31Impl.setContext(builderCreateAudioRecordBuilder, context);
                    }
                    Api23Impl.setAudioSource(builderCreateAudioRecordBuilder, settings.getAudioSource());
                    Api23Impl.setAudioFormat(builderCreateAudioRecordBuilder, audioFormatBuild);
                    Api23Impl.setBufferSizeInBytes(builderCreateAudioRecordBuilder, i11);
                    this.mAudioRecord = Api23Impl.build(builderCreateAudioRecordBuilder);
                } else {
                    this.mAudioRecord = new AudioRecord(settings.getAudioSource(), settings.getSampleRate(), channelCountToChannelConfig(settings.getChannelCount()), settings.getAudioFormat(), i11);
                }
                if (this.mAudioRecord.getState() == 1) {
                    if (i12 >= 29) {
                        AudioRecordingApi29Callback audioRecordingApi29Callback = new AudioRecordingApi29Callback();
                        this.mAudioRecordingCallback = audioRecordingApi29Callback;
                        Api29Impl.registerAudioRecordingCallback(this.mAudioRecord, executorNewSequentialExecutor, audioRecordingApi29Callback);
                        return;
                    }
                    return;
                }
                this.mAudioRecord.release();
                throw new AudioSourceAccessException("Unable to initialize AudioRecord");
            } catch (IllegalArgumentException e11) {
                throw new AudioSourceAccessException("Unable to create AudioRecord", e11);
            }
        }
        throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(settings.getSampleRate()), Integer.valueOf(settings.getChannelCount()), Integer.valueOf(settings.getAudioFormat())));
    }

    /* renamed from: a */
    public static /* synthetic */ void m1453a(AudioSource audioSource) throws IllegalStateException {
        audioSource.getClass();
        int i11 = C08513.f1296xaa87cc27[audioSource.mState.ordinal()];
        if (i11 != 1) {
            if (i11 != 3) {
            } else {
                throw new AssertionError("AudioRecorder is released");
            }
        } else {
            audioSource.setState(InternalState.STARTED);
            audioSource.updateSendingAudio();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m1455c(AudioSource audioSource, Executor executor, AudioSourceCallback audioSourceCallback) {
        audioSource.getClass();
        int i11 = C08513.f1296xaa87cc27[audioSource.mState.ordinal()];
        if (i11 != 1) {
            if (i11 != 2 && i11 != 3) {
            } else {
                throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
            }
        } else {
            audioSource.mCallbackExecutor = executor;
            audioSource.mAudioSourceCallback = audioSourceCallback;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m1456d(AudioSource audioSource, CallbackToFutureAdapter.Completer completer) {
        audioSource.getClass();
        try {
            int i11 = C08513.f1296xaa87cc27[audioSource.mState.ordinal()];
            if (i11 == 1 || i11 == 2) {
                audioSource.resetBufferProvider(null);
                if (Build.VERSION.SDK_INT >= 29) {
                    Api29Impl.unregisterAudioRecordingCallback(audioSource.mAudioRecord, audioSource.mAudioRecordingCallback);
                }
                audioSource.mAudioRecord.release();
                audioSource.stopSendingAudio();
                audioSource.setState(InternalState.RELEASED);
            }
            completer.set(null);
        } catch (Throwable th2) {
            completer.setException(th2);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m1457e(AudioSource audioSource, BufferProvider bufferProvider) throws IllegalStateException {
        audioSource.getClass();
        int i11 = C08513.f1296xaa87cc27[audioSource.mState.ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                throw new AssertionError("AudioRecorder is released");
            }
        } else if (audioSource.mBufferProvider != bufferProvider) {
            audioSource.resetBufferProvider(bufferProvider);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m1458f(AudioSource audioSource) throws IllegalStateException {
        audioSource.getClass();
        int i11 = C08513.f1296xaa87cc27[audioSource.mState.ordinal()];
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            Logger.m1216w(TAG, "AudioRecorder is released. Calling stop() is a no-op.");
        } else {
            audioSource.setState(InternalState.CONFIGURED);
            audioSource.updateSendingAudio();
        }
    }

    private static int getMinBufferSize(int i11, int i12, int i13) {
        return AudioRecord.getMinBufferSize(i11, channelCountToChannelConfig(i12), i13);
    }
}
