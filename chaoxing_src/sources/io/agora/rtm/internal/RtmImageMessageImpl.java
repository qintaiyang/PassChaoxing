package io.agora.rtm.internal;

import io.agora.rtm.RtmImageMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RtmImageMessageImpl extends RtmImageMessage {
    private String text = "";
    private long serverReceivedTs = 0;
    private boolean isOfflineMessage = false;
    private long size = 0;
    private String mediaId = "";
    private byte[] thumbnail = new byte[0];
    private String fileName = "";
    private int width = 0;
    private int height = 0;
    private int thumbnailWidth = 0;
    private int thumbnailHeight = 0;

    @Override // io.agora.rtm.RtmMessage
    public int getMessageType() {
        return 4;
    }

    @Override // io.agora.rtm.RtmMessage
    public byte[] getRawMessage() {
        return null;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setRawMessage(byte[] bArr) {
    }

    @Override // io.agora.rtm.RtmImageMessage
    public String getFileName() {
        return this.fileName;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public int getHeight() {
        return this.height;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public String getMediaId() {
        return this.mediaId;
    }

    @Override // io.agora.rtm.RtmMessage
    public long getServerReceivedTs() {
        return this.serverReceivedTs;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public long getSize() {
        return this.size;
    }

    @Override // io.agora.rtm.RtmMessage
    public String getText() {
        return this.text;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public byte[] getThumbnail() {
        return this.thumbnail;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public int getThumbnailHeight() {
        return this.thumbnailHeight;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public int getThumbnailWidth() {
        return this.thumbnailWidth;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public int getWidth() {
        return this.width;
    }

    @Override // io.agora.rtm.RtmMessage
    public boolean isOfflineMessage() {
        return this.isOfflineMessage;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public void setFileName(String str) {
        this.fileName = str;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setIsOfflineMessage(boolean z11) {
        this.isOfflineMessage = z11;
    }

    public void setMediaId(String str) {
        this.mediaId = str;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setRawMessage(byte[] bArr, String str) {
    }

    public void setServerReceivedTs(long j11) {
        this.serverReceivedTs = j11;
    }

    public void setSize(long j11) {
        this.size = j11;
    }

    @Override // io.agora.rtm.RtmMessage
    public void setText(String str) {
        this.text = str;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public void setThumbnail(byte[] bArr) {
        this.thumbnail = bArr;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public void setThumbnailHeight(int i11) {
        this.thumbnailHeight = i11;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public void setThumbnailWidth(int i11) {
        this.thumbnailWidth = i11;
    }

    @Override // io.agora.rtm.RtmImageMessage
    public void setWidth(int i11) {
        this.width = i11;
    }
}
