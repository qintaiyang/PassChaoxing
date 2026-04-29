package com.chaoxing.aicommon.utils;

import android.content.Context;
import android.media.AudioManager;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5665j {

    /* renamed from: a */
    public static int f16845a = -10;

    /* renamed from: a */
    public static void m18881a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        audioManager.setMode(3);
        audioManager.startBluetoothSco();
        audioManager.setBluetoothScoOn(true);
        audioManager.setSpeakerphoneOn(false);
    }

    /* renamed from: b */
    public static void m18882b(Context context) {
        ((AudioManager) context.getSystemService("audio")).setMode(0);
    }

    /* renamed from: c */
    public static void m18883c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        audioManager.setSpeakerphoneOn(false);
        audioManager.setMode(3);
    }

    /* renamed from: d */
    public static void m18884d(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        audioManager.setMode(3);
        audioManager.stopBluetoothSco();
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(true);
    }

    /* renamed from: f */
    public static void m18886f(Context context, AudioManager.OnAudioFocusChangeListener focusRequest) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        audioManager.setMode(f16845a);
        if (audioManager.isBluetoothScoOn()) {
            audioManager.setBluetoothScoOn(false);
            audioManager.stopBluetoothSco();
        }
        audioManager.unloadSoundEffects();
        if (focusRequest != null) {
            audioManager.abandonAudioFocus(focusRequest);
        }
    }

    /* renamed from: g */
    public static void m18887g(Context context) {
        f16845a = ((AudioManager) context.getSystemService("audio")).getMode();
    }

    /* renamed from: h */
    public static boolean m18888h(Context context) {
        return ((AudioManager) context.getSystemService("audio")).isBluetoothA2dpOn();
    }

    /* renamed from: i */
    public static boolean m18889i(Context context) {
        return ((AudioManager) context.getSystemService("audio")).isWiredHeadsetOn();
    }

    /* renamed from: j */
    public static void m18890j(Context context, AudioManager.OnAudioFocusChangeListener focusRequest) {
        ((AudioManager) context.getSystemService("audio")).requestAudioFocus(focusRequest, 3, 1);
    }

    /* renamed from: e */
    public static void m18885e(Context context) {
        if (m18889i(context)) {
            m18883c(context);
        } else if (m18888h(context)) {
            m18881a(context);
        } else {
            m18884d(context);
        }
    }

    /* renamed from: k */
    public static void m18891k() {
        AudioManager audioManager = (AudioManager) C0092b.m378f().m385g().getSystemService("audio");
        if (audioManager != null) {
            audioManager.setMode(0);
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
            audioManager.setSpeakerphoneOn(false);
        }
    }
}
