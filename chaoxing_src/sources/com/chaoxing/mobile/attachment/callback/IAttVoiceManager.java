package com.chaoxing.mobile.attachment.callback;

import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice;
import pe.InterfaceC38986g;
import pe.InterfaceC38987h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface IAttVoiceManager {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum VoicePlayStatus {
        PLAY,
        PAUSE,
        STOP,
        CLOSE
    }

    /* renamed from: a */
    int mo31786a(Attachment attachment, int i11, String str);

    /* renamed from: b */
    void mo31787b(Attachment attachment, String str, int i11);

    /* renamed from: c */
    void mo31788c(String str, Attachment attachment);

    /* renamed from: d */
    VoicePlayStatus mo31789d(Attachment attachment);

    /* renamed from: f */
    void mo31790f(Attachment attachment);

    /* renamed from: h */
    void mo31791h(InterfaceC38987h interfaceC38987h);

    /* renamed from: l */
    void mo31792l(InterfaceC38986g interfaceC38986g);

    /* renamed from: m */
    void mo31793m(ViewAttachmentNewVoice viewAttachmentNewVoice, Attachment attachment);

    /* renamed from: n */
    void mo31794n(InterfaceC38986g interfaceC38986g);

    /* renamed from: o */
    void mo31795o(InterfaceC38987h interfaceC38987h);
}
