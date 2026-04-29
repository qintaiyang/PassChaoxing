package com.chaoxing.aicore.analysis;

import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiAgentImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnalysisFile {

    /* renamed from: a */
    public AnalysisFileType f16862a;

    /* renamed from: b */
    public AiAgentImage f16863b;

    /* renamed from: c */
    public AiAgentFile f16864c;

    /* renamed from: d */
    public int f16865d;

    /* renamed from: e */
    public UploadState f16866e = UploadState.non;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum UploadState {
        non,
        uploading,
        success,
        failed
    }

    public AiAnalysisFile(AiUriFile uriFile, AnalysisFileType fileType) {
        this.f16862a = fileType;
        if (fileType == AnalysisFileType.image) {
            this.f16863b = m18928b(uriFile);
        } else if (fileType == AnalysisFileType.file) {
            this.f16864c = m18927a(uriFile);
        }
    }

    /* renamed from: a */
    public static AiAgentFile m18927a(AiUriFile uriFile) {
        AiAgentFile aiAgentFile = new AiAgentFile();
        aiAgentFile.setName(uriFile.getName());
        aiAgentFile.setMimeType(uriFile.getMimeType());
        aiAgentFile.setLength(uriFile.length());
        aiAgentFile.setLocalUri(uriFile.getUri().toString());
        return aiAgentFile;
    }

    /* renamed from: b */
    public static AiAgentImage m18928b(AiUriFile uriFile) {
        AiAgentImage aiAgentImage = new AiAgentImage();
        aiAgentImage.setName(uriFile.getName());
        aiAgentImage.setLength(uriFile.length());
        aiAgentImage.setLocalUri(uriFile.getUri().toString());
        aiAgentImage.setMimeType(uriFile.getMimeType());
        return aiAgentImage;
    }

    /* renamed from: c */
    public AiAgentFile m18929c() {
        return this.f16864c;
    }

    /* renamed from: d */
    public AiAgentImage m18930d() {
        return this.f16863b;
    }

    /* renamed from: e */
    public AnalysisFileType m18931e() {
        return this.f16862a;
    }

    /* renamed from: f */
    public int m18932f() {
        return this.f16865d;
    }

    /* renamed from: g */
    public UploadState m18933g() {
        return this.f16866e;
    }

    /* renamed from: h */
    public void m18934h(AiAgentFile agentFile) {
        this.f16864c = agentFile;
    }

    /* renamed from: i */
    public void m18935i(AiAgentImage agentImage) {
        this.f16863b = agentImage;
    }

    /* renamed from: j */
    public void m18936j(AnalysisFileType fileType) {
        this.f16862a = fileType;
    }

    /* renamed from: k */
    public void m18937k(int uploadProgress) {
        this.f16865d = uploadProgress;
    }

    /* renamed from: l */
    public void m18938l(UploadState uploadState) {
        this.f16866e = uploadState;
    }

    public AiAnalysisFile(AiAgentFile agentFile, AnalysisFileType fileType) {
        this.f16864c = agentFile;
        this.f16862a = fileType;
    }

    public AiAnalysisFile(AiAgentImage agentImage, AnalysisFileType fileType) {
        this.f16863b = agentImage;
        this.f16862a = fileType;
    }
}
