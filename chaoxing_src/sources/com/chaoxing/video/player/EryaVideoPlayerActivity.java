package com.chaoxing.video.player;

import android.os.Bundle;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EryaVideoPlayerActivity extends SsvideoPlayerActivity {
    @Override // com.chaoxing.video.player.SsvideoPlayerActivity
    /* renamed from: f7 */
    public String mo102048f7() {
        return "http://erya.tsk.erya100.com/outputXMLAction!outVideoXml?page=0&count=10000&sid=";
    }

    @Override // com.chaoxing.video.player.SsvideoPlayerActivity, com.chaoxing.video.player.AbstractSsvideoPlayActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws NoSuchAlgorithmException {
        super.onCreate(savedInstanceState);
    }
}
