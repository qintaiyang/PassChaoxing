package com.chaoxing.core.util;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.chaoxing.android.log.C6335d;
import com.ksyun.media.player.p329d.C28264d;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6779h {

    /* renamed from: a */
    public static MediaPlayer f21011a = null;

    /* renamed from: b */
    public static e f21012b = null;

    /* renamed from: c */
    public static File f21013c = null;

    /* renamed from: d */
    public static String f21014d = null;

    /* renamed from: e */
    public static String f21015e = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.h$e */
    public interface e {
        /* renamed from: a */
        void m24693a();

        /* renamed from: b */
        void m24694b();

        /* renamed from: c */
        void m24695c();
    }

    /* renamed from: c */
    public static void m24689c(Context mContext, File file, String objId) throws IllegalStateException, IOException, IllegalArgumentException {
        f21014d = null;
        f21015e = objId;
        File file2 = f21013c;
        if (file2 == null || !file2.equals(file)) {
            m24692f();
            f21013c = file;
        }
        if (file.exists()) {
            e eVar = f21012b;
            if (eVar != null) {
                eVar.m24693a();
            }
            if (f21011a == null) {
                AudioManager audioManager = (AudioManager) mContext.getSystemService("audio");
                f21011a = new MediaPlayer();
                audioManager.setMode(0);
                audioManager.setSpeakerphoneOn(false);
                f21011a.setAudioStreamType(3);
                try {
                    f21011a.setDataSource(new FileInputStream(file).getFD());
                    f21011a.prepare();
                    f21011a.setOnCompletionListener(new d());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            f21011a.start();
        }
    }

    /* renamed from: d */
    public static void m24690d(Context mContext, String url, String objId) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        f21013c = null;
        f21015e = objId;
        String str = f21014d;
        if (str == null || !str.equals(url)) {
            m24692f();
            f21014d = url;
        }
        e eVar = f21012b;
        if (eVar != null) {
            eVar.m24693a();
        }
        if (f21011a == null) {
            AudioManager audioManager = (AudioManager) mContext.getSystemService("audio");
            f21011a = new MediaPlayer();
            audioManager.setMode(0);
            audioManager.setSpeakerphoneOn(false);
            f21011a.setAudioStreamType(3);
            try {
                f21011a.setOnPreparedListener(new a());
                f21011a.setOnBufferingUpdateListener(new b());
                f21011a.setOnCompletionListener(new c());
                f21011a.setDataSource(url);
                f21011a.prepareAsync();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.h$a */
    public class a implements MediaPlayer.OnPreparedListener {
        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mp2) throws IllegalStateException {
            C6335d.m22919d().mo22905d("RecordVoicePlayUtil", C28264d.f106601aq);
            C6779h.f21011a.start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.h$b */
    public class b implements MediaPlayer.OnBufferingUpdateListener {
        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mp2, int percent) {
            C6335d.m22919d().mo22905d("RecordVoicePlayUtil", "onBufferingUpdate:" + percent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.h$c */
    public class c implements MediaPlayer.OnCompletionListener {
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp2) throws IllegalStateException {
            C6779h.m24692f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.h$d */
    public class d implements MediaPlayer.OnCompletionListener {
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp2) throws IllegalStateException {
            C6779h.m24692f();
        }
    }

    /* renamed from: b */
    public static void m24688b() throws IllegalStateException {
        f21015e = "";
        MediaPlayer mediaPlayer = f21011a;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            f21011a.pause();
        }
        e eVar = f21012b;
        if (eVar != null) {
            eVar.m24694b();
        }
    }

    /* renamed from: e */
    public static void m24691e(e onPlayStatusListener) {
        e eVar = f21012b;
        if (eVar != null) {
            eVar.m24695c();
        }
        f21012b = onPlayStatusListener;
    }

    /* renamed from: f */
    public static void m24692f() throws IllegalStateException {
        f21015e = "";
        MediaPlayer mediaPlayer = f21011a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                f21011a.stop();
            }
            f21011a.release();
            f21011a = null;
        }
        e eVar = f21012b;
        if (eVar != null) {
            eVar.m24695c();
        }
    }
}
