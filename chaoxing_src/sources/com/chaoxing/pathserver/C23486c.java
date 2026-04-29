package com.chaoxing.pathserver;

import com.chaoxing.pathserver.AsynPathRequest;
import java.net.URI;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pathserver.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23486c implements AsynPathRequest.InterfaceC23479c {
    @Override // com.chaoxing.pathserver.AsynPathRequest.InterfaceC23479c
    /* renamed from: a */
    public URI mo94252a(String bookProtocol) {
        try {
            return new URI(bookProtocol.replaceFirst("^book://", "https://"));
        } catch (URISyntaxException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.pathserver.AsynPathRequest.InterfaceC23479c
    public String charset() {
        return "gbk";
    }
}
