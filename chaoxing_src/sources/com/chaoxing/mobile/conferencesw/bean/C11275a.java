package com.chaoxing.mobile.conferencesw.bean;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import io.agora.rtc2.proxy.LocalAccessPointConfiguration;
import io.agora.rtc2.video.VideoEncoderConfiguration;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.bean.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11275a {

    /* renamed from: a */
    public String f38094a;

    /* renamed from: b */
    public String f38095b;

    /* renamed from: c */
    public String f38096c;

    /* renamed from: d */
    public String f38097d = "GLOBAL";

    /* renamed from: e */
    public String f38098e = "";

    /* renamed from: f */
    public boolean f38099f = false;

    /* renamed from: g */
    public String f38100g = "";

    /* renamed from: h */
    public int f38101h = 80;

    /* renamed from: i */
    public String f38102i = "";

    /* renamed from: j */
    public boolean f38103j = false;

    /* renamed from: a */
    public int m43060a() {
        if (C27341e.f103034e.equals(this.f38097d)) {
            return 1;
        }
        if ("NA".equals(this.f38097d)) {
            return 2;
        }
        if ("EU".equals(this.f38097d)) {
            return 4;
        }
        if ("AS".equals(this.f38097d)) {
            return 8;
        }
        if ("JP".equals(this.f38097d)) {
            return 16;
        }
        return "IN".equals(this.f38097d) ? 32 : -1;
    }

    /* renamed from: b */
    public String m43061b() {
        return this.f38097d;
    }

    /* renamed from: c */
    public LocalAccessPointConfiguration m43062c() {
        LocalAccessPointConfiguration localAccessPointConfiguration = new LocalAccessPointConfiguration();
        if (!TextUtils.isEmpty(this.f38098e)) {
            ArrayList<String> arrayList = new ArrayList<>();
            localAccessPointConfiguration.ipList = arrayList;
            arrayList.add(this.f38098e);
            localAccessPointConfiguration.domainList = new ArrayList<>();
            localAccessPointConfiguration.mode = 1;
            if (this.f38099f) {
                LocalAccessPointConfiguration.AdvancedConfigInfo advancedConfigInfo = new LocalAccessPointConfiguration.AdvancedConfigInfo();
                LocalAccessPointConfiguration.LogUploadServerInfo logUploadServerInfo = new LocalAccessPointConfiguration.LogUploadServerInfo();
                logUploadServerInfo.serverDomain = this.f38100g;
                logUploadServerInfo.serverPort = this.f38101h;
                logUploadServerInfo.serverPath = this.f38102i;
                logUploadServerInfo.serverHttps = this.f38103j;
                advancedConfigInfo.logUploadServer = logUploadServerInfo;
                localAccessPointConfiguration.advancedConfig = advancedConfigInfo;
            }
        }
        return localAccessPointConfiguration;
    }

    /* renamed from: d */
    public String m43063d() {
        String str = this.f38094a;
        return str == null ? "VD_640x360" : str;
    }

    /* renamed from: e */
    public VideoEncoderConfiguration.VideoDimensions m43064e() throws NoSuchFieldException, SecurityException {
        String str = this.f38094a;
        if (str == null) {
            return VideoEncoderConfiguration.VD_640x360;
        }
        VideoEncoderConfiguration.VideoDimensions videoDimensions = VideoEncoderConfiguration.VD_640x360;
        try {
            Field declaredField = VideoEncoderConfiguration.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            return (VideoEncoderConfiguration.VideoDimensions) declaredField.get(null);
        } catch (IllegalAccessException unused) {
            Log.e("Field", "Could not access field " + this.f38094a);
            return videoDimensions;
        } catch (NoSuchFieldException unused2) {
            Log.e("Field", "Can not find field " + this.f38094a);
            return videoDimensions;
        }
    }

    /* renamed from: f */
    public String m43065f() {
        String str = this.f38095b;
        return str == null ? VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_15.name() : str;
    }

    /* renamed from: g */
    public String m43066g() {
        String str = this.f38096c;
        return str == null ? VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_ADAPTIVE.name() : str;
    }

    /* renamed from: h */
    public void m43067h(String areaCodeStr) {
        this.f38097d = areaCodeStr;
    }

    /* renamed from: i */
    public void m43068i(String videoEncodingDimension) {
        this.f38094a = videoEncodingDimension;
    }

    /* renamed from: j */
    public void m43069j(String videoEncodingFrameRate) {
        this.f38095b = videoEncodingFrameRate;
    }

    /* renamed from: k */
    public void m43070k(String videoEncodingOrientation) {
        this.f38096c = videoEncodingOrientation;
    }
}
