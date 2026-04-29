package io.agora.rtc2.extensions;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.internal.ContextUtils;
import io.agora.rtc2.extensions.AudioCapture;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MediaProjectionMgr implements ServiceConnection {
    private static final String TAG = "MediaProjectionMgr";

    @Nullable
    @VisibleForTesting
    private static ScreenCaptureActionListener captureActionListener;
    private static final Runnable displayChangeRunnable = new Runnable() { // from class: io.agora.rtc2.extensions.MediaProjectionMgr.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (MediaProjectionMgr.instance == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ConfigurationChangedListener configurationChangedListener = (ConfigurationChangedListener) MediaProjectionMgr.instance.configurationChangedListenerRef.get();
            if (configurationChangedListener == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                configurationChangedListener.onConfigurationChanged(new Configuration());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    };

    @Nullable
    private static MediaProjectionMgr instance;

    @Nullable
    private static ScreenCaptureConfigFactory screenCaptureConfigFactory;

    @NonNull
    private final WeakReference<ConfigurationChangedListener> configurationChangedListenerRef;

    @NonNull
    private final WeakReference<Handler> handlerWeakRef;

    @NonNull
    private final WeakReference<RequestListener> requestListenerRef;
    private volatile boolean requesting = false;

    @NonNull
    private final MediaProjectionManager projectionManager = (MediaProjectionManager) getContext().getSystemService("media_projection");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioFrameListener {
        void onCacheBufferReady(ByteBuffer byteBuffer);

        void onDataIsRecorded(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioRecordErrorCallback {
        void onWebRtcAudioRecordError(String str);

        void onWebRtcAudioRecordInitError(String str);

        void onWebRtcAudioRecordStartError(AudioCapture.AudioRecordStartErrorCode audioRecordStartErrorCode, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ConfigurationChangedListener {
        void onConfigurationChanged(@NonNull Configuration configuration);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IAudioCapture {
        boolean startRecording();

        void stopRecording();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IScreenCapture {
        void changeCaptureFormatAsync(int i11, int i12);

        void changeCaptureFrameRate(int i11);

        void changeConfigurationAsync(@NonNull Configuration configuration);

        void dispose();

        boolean startCaptureMaybeAsync();

        void stopCaptureAndBlockUntilStopped();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class LocalScreenSharingService extends Service {
        private static final String CHANNEL_ID = "dummy_channel_id";
        private static final int NOTIFICATION_ID = 12345678;

        @Nullable
        private ConfigurationCallbacks componentCallbacks;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class ConfigurationCallbacks implements ComponentCallbacks {
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
                ConfigurationChangedListener configurationChangedListener;
                if (MediaProjectionMgr.instance == null || (configurationChangedListener = (ConfigurationChangedListener) MediaProjectionMgr.instance.configurationChangedListenerRef.get()) == null) {
                    return;
                }
                configurationChangedListener.onConfigurationChanged(configuration);
                MediaProjectionMgr.executeDisplayChange(200);
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        }

        private Notification getDefaultNotification() {
            ApplicationInfo applicationInfo = getApplicationContext().getApplicationInfo();
            String string = getApplicationContext().getPackageManager().getApplicationLabel(applicationInfo).toString();
            int i11 = applicationInfo.icon;
            int i12 = android.R.mipmap.sym_def_app_icon;
            try {
                Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getApplicationContext().getResources(), i11);
                if (bitmapDecodeResource == null || bitmapDecodeResource.getByteCount() == 0) {
                    MediaProjectionSource.logW(MediaProjectionMgr.TAG, "Couldn't load icon from icon of applicationInfo, use android default");
                    i11 = android.R.mipmap.sym_def_app_icon;
                }
                i12 = i11;
            } catch (Exception unused) {
                MediaProjectionSource.logW(MediaProjectionMgr.TAG, "Couldn't load icon from icon of applicationInfo, use android default");
            }
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 26) {
                ((NotificationManager) getSystemService("notification")).createNotificationChannel(C6402c.m23248a(CHANNEL_ID, string, 3));
            }
            Notification.Builder when = new Notification.Builder(this).addAction(i12, string, i13 >= 23 ? PendingIntent.getActivity(this, 0, new Intent(), 201326592) : PendingIntent.getActivity(this, 0, new Intent(), 134217728)).setContentText(string).setOngoing(true).setPriority(1).setSmallIcon(i12).setTicker(string).setWhen(System.currentTimeMillis());
            if (i13 >= 26) {
                when.setChannelId(CHANNEL_ID);
            }
            return when.build();
        }

        @Override // android.app.Service
        @Nullable
        public IBinder onBind(Intent intent) {
            MediaProjectionSource.logD(MediaProjectionMgr.TAG, "onBind()");
            Notification notification = getNotification();
            if (notification == null) {
                notification = getDefaultNotification();
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    startForeground(NOTIFICATION_ID, notification, 32);
                } else {
                    startForeground(NOTIFICATION_ID, notification);
                }
            } catch (Exception e11) {
                MediaProjectionSource.logE(MediaProjectionMgr.TAG, "startForeground error: " + e11.getMessage());
            }
            if (this.componentCallbacks == null) {
                ConfigurationCallbacks configurationCallbacks = new ConfigurationCallbacks();
                this.componentCallbacks = configurationCallbacks;
                registerComponentCallbacks(configurationCallbacks);
            }
            return new Binder();
        }

        @Nullable
        private Notification getNotification() {
            if (MediaProjectionMgr.screenCaptureConfigFactory == null) {
                return null;
            }
            return MediaProjectionMgr.screenCaptureConfigFactory.createNotification();
        }

        @Override // android.app.Service, android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            ConfigurationChangedListener configurationChangedListener;
            if (MediaProjectionMgr.instance == null || (configurationChangedListener = (ConfigurationChangedListener) MediaProjectionMgr.instance.configurationChangedListenerRef.get()) == null) {
                return;
            }
            configurationChangedListener.onConfigurationChanged(configuration);
            MediaProjectionMgr.executeDisplayChange(200);
        }

        @Override // android.app.Service
        public void onDestroy() {
            super.onDestroy();
            ConfigurationCallbacks configurationCallbacks = this.componentCallbacks;
            if (configurationCallbacks != null) {
                unregisterComponentCallbacks(configurationCallbacks);
                this.componentCallbacks = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface RequestListener {
        void onProjectionResult(MediaProjection mediaProjection);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    public interface ScreenCaptureActionListener {
        void dispose();

        void screenCaptureRequest();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ScreenCaptureConfigFactory {
        Notification createNotification();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class LocalScreenCaptureAssistantActivity extends Activity {
        public static final int MEDIA_PROJECTION_REQUEST_CODE = 1001;
        WeakReference<MediaProjectionMgr> mgrWeakReference;

        @Override // android.app.Activity
        @RequiresApi(api = 21)
        public void onCreate(Bundle bundle) {
            JniLib.m107279cV(LocalScreenCaptureAssistantActivity.class, this, bundle, Integer.valueOf(InterfaceC32369r.f125195d1));
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            NBSGestureInstrument.dispatchTouchEvent(motionEvent);
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.app.Activity
        public void onActivityResult(int i11, int i12, Intent intent) {
            super.onActivityResult(i11, i12, intent);
            MediaProjectionMgr mediaProjectionMgr = this.mgrWeakReference.get();
            if (i11 == 1001 && mediaProjectionMgr != null) {
                mediaProjectionMgr.onRequestResult(i12, intent);
            }
            finish();
        }

        @Override // android.app.Activity, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i11, KeyEvent keyEvent) {
            NBSActionInstrumentation.onKeyDownAction(i11);
            return super.onKeyDown(i11, keyEvent);
        }

        @Override // android.app.Activity
        public void onRestart() {
            NBSAppInstrumentation.activityRestartBeginIns(this);
            super.onRestart();
            NBSAppInstrumentation.activityRestartEndIns();
        }

        @Override // android.app.Activity
        public void onResume() {
            NBSAppInstrumentation.activityResumeBeginIns(this);
            super.onResume();
            NBSAppInstrumentation.activityResumeEndIns();
        }

        @Override // android.app.Activity
        public void onStart() {
            NBSAppInstrumentation.activityStartBeginIns(this);
            super.onStart();
            NBSAppInstrumentation.activityStartEndIns();
        }

        @Override // android.app.Activity
        public void onStop() {
            NBSAppInstrumentation.activityStop(this);
            super.onStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void executeDisplayChange(int i11) {
        Handler handler;
        MediaProjectionMgr mediaProjectionMgr = instance;
        if (mediaProjectionMgr == null || (handler = mediaProjectionMgr.handlerWeakRef.get()) == null) {
            return;
        }
        handler.postDelayed(displayChangeRunnable, i11);
    }

    @VisibleForTesting
    public static void setCaptureActionListener(@Nullable ScreenCaptureActionListener screenCaptureActionListener) {
        captureActionListener = screenCaptureActionListener;
    }

    public static void setConfigFactory(@Nullable ScreenCaptureConfigFactory screenCaptureConfigFactory2) {
        screenCaptureConfigFactory = screenCaptureConfigFactory2;
    }

    public void dispose() {
        this.requestListenerRef.clear();
        this.configurationChangedListenerRef.clear();
        if (this.handlerWeakRef.get() != null) {
            this.handlerWeakRef.get().getLooper().quit();
        }
        this.handlerWeakRef.clear();
        getContext().unbindService(this);
        instance = null;
        ScreenCaptureActionListener screenCaptureActionListener = captureActionListener;
        if (screenCaptureActionListener != null) {
            screenCaptureActionListener.dispose();
        }
    }

    public void onRequestResult(int i11, Intent intent) {
        MediaProjectionSource.logD(TAG, "onRequestSuccess()");
        RequestListener requestListener = this.requestListenerRef.get();
        this.requesting = false;
        if (requestListener == null) {
            return;
        }
        requestListener.onProjectionResult(this.projectionManager.getMediaProjection(i11, intent));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        MediaProjectionSource.logD(TAG, "local onServiceConnected");
        Context context = getContext();
        Intent intent = new Intent(context, (Class<?>) LocalScreenCaptureAssistantActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        MediaProjectionSource.logD(TAG, "local onServiceDisconnected");
    }

    public void requestPermission() {
        MediaProjectionSource.logD(TAG, "requestPermission()");
        if (this.requesting) {
            MediaProjectionSource.logW(TAG, "mediaProjection request already sent. just waiting...");
            return;
        }
        this.requesting = true;
        Context context = getContext();
        context.bindService(new Intent(context, (Class<?>) LocalScreenSharingService.class), this, 1);
    }

    public MediaProjectionMgr(@NonNull RequestListener requestListener, @NonNull ConfigurationChangedListener configurationChangedListener) {
        this.requestListenerRef = new WeakReference<>(requestListener);
        this.configurationChangedListenerRef = new WeakReference<>(configurationChangedListener);
        HandlerThread handlerThread = new HandlerThread("ScreenCapture");
        handlerThread.start();
        this.handlerWeakRef = new WeakReference<>(new Handler(handlerThread.getLooper()));
        instance = this;
    }

    @NonNull
    public static Context getContext() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        throw new IllegalStateException("context null");
    }
}
