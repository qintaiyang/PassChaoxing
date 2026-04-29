package io.agora.rtc2.internal;

import android.text.TextUtils;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.LocalTranscoderConfiguration;
import io.agora.rtc2.live.LiveInjectStreamConfig;
import io.agora.rtc2.live.LiveTranscoding;
import io.agora.rtc2.video.AgoraImage;
import io.agora.rtc2.video.ContentInspectConfig;
import io.agora.rtc2.video.VideoCompositingLayout;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RtcEngineMessage {

    public static class PActiveSpeaker extends Marshallable {
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PApiCallExecuted extends Marshallable {
        public String api;
        public int error;
        public String result;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.error = popInt();
            this.api = popString16UTF8();
            this.result = popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PAudioMetadataReceived extends Marshallable {
        byte[] payload;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.payload = popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PAudioMixingPositionChanged extends Marshallable {
        long position;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.position = popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PAudioMixingStateChanged extends Marshallable {
        int reasonCode;
        int state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popInt();
            this.reasonCode = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PAudioRoutingChanged extends Marshallable {
        int routing;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.routing = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PCameraExposureAreaChanged extends Marshallable {
        public int height;
        public int width;

        /* renamed from: x */
        public int f129537x;

        /* renamed from: y */
        public int f129538y;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.f129537x);
            pushInt(this.f129538y);
            pushInt(this.width);
            pushInt(this.height);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.f129537x = popInt();
            this.f129538y = popInt();
            this.width = popInt();
            this.height = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PCameraFocusAreaChanged extends Marshallable {
        public int height;
        public int width;

        /* renamed from: x */
        public int f129539x;

        /* renamed from: y */
        public int f129540y;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.f129539x);
            pushInt(this.f129540y);
            pushInt(this.width);
            pushInt(this.height);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.f129539x = popInt();
            this.f129540y = popInt();
            this.width = popInt();
            this.height = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PClientRoleChangeFailed extends Marshallable {
        int currentRole;
        int reason;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.reason = popInt();
            this.currentRole = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PClientRoleChanged extends Marshallable {
        int newRole;
        int newRoleLatencyLevel;
        int oldRole;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.oldRole = popInt();
            this.newRole = popInt();
            this.newRoleLatencyLevel = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PConnectionState extends Marshallable {
        public int reason;
        public int state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.state);
            pushInt(this.reason);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popInt();
            this.reason = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PContentInspectConfig extends Marshallable {
        private void marshall(Marshallable m11, ContentInspectConfig config) {
            int i11;
            if (config == null || (i11 = config.moduleCount) <= 0 || i11 > 32) {
                return;
            }
            m11.pushString16(config.extraInfo);
            pushShort((short) config.moduleCount);
            for (int i12 = 0; i12 < config.moduleCount; i12++) {
                m11.pushInt(config.modules[i12].type);
                m11.pushInt(config.modules[i12].interval);
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(byte[] buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }

        public byte[] marshall(ContentInspectConfig config) {
            marshall(this, config);
            return super.marshall();
        }
    }

    public static class PContentInspectResult extends Marshallable {
        public int result;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.result);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.result = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PCrossChannelEvent extends Marshallable {
        public int code;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.code);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.code = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PCrossChannelState extends Marshallable {
        public int code;
        public int state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.state);
            pushInt(this.code);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popInt();
            this.code = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PDownlinkNetworkInfoUpdated extends Marshallable {
        int bandwidth_estimation_bps;
        int lastmile_buffer_delay_time_ms;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.lastmile_buffer_delay_time_ms = popInt();
            this.bandwidth_estimation_bps = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PEncryptionError extends Marshallable {
        int errorType;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.errorType);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.errorType = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PError extends Marshallable {
        public int err;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.err = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFacePositionChanged extends Marshallable {
        public int imageHeight;
        public int imageWidth;
        public int num;
        FaceRect[] rectArr = null;
        int[] disArr = null;

        public static class FaceRect {
            public int height;
            public int width;

            /* renamed from: x */
            public int f129541x;

            /* renamed from: y */
            public int f129542y;
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.imageWidth = popInt();
            this.imageHeight = popInt();
            int iPopShort = popShort();
            if (iPopShort > 0) {
                this.rectArr = new FaceRect[iPopShort];
                for (int i11 = 0; i11 < iPopShort; i11++) {
                    this.rectArr[i11] = new FaceRect();
                    this.rectArr[i11].f129541x = popInt();
                    this.rectArr[i11].f129542y = popInt();
                    this.rectArr[i11].width = popInt();
                    this.rectArr[i11].height = popInt();
                }
            }
            int iPopShort2 = popShort();
            if (iPopShort2 > 0) {
                this.disArr = new int[iPopShort2];
                for (int i12 = 0; i12 < iPopShort2; i12++) {
                    this.disArr[i12] = popInt();
                }
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstLocalAudioFrame extends Marshallable {
        public int elapsed;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstLocalVideoFrame extends Marshallable {
        public int elapsed;
        public int height;
        public int source;
        public int width;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushByte((byte) this.source);
            pushInt(this.width);
            pushInt(this.height);
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.source = popByte();
            this.width = popInt();
            this.height = popInt();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstLocalVideoFramePublished extends Marshallable {
        public int elapsed;
        public int source;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushByte((byte) this.source);
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.source = popByte();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstRemoteAudioDecoded extends Marshallable {
        public int elapsed;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstRemoteAudioFrame extends Marshallable {
        public int elapsed;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstRemoteVideoDecoded extends Marshallable {
        public int elapsed;
        public int height;
        public int uid;
        public int width;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushInt(this.width);
            pushInt(this.height);
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.width = popInt();
            this.height = popInt();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PFirstRemoteVideoFrame extends Marshallable {
        public int elapsed;
        public int height;
        public int uid;
        public int width;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushInt(this.width);
            pushInt(this.height);
            pushInt(this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.width = popInt();
            this.height = popInt();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PHostInRequest extends Marshallable {
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PHostInResponse extends Marshallable {
        public boolean accepted;
        public int error;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.accepted = popBool().booleanValue();
            this.error = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PHostInStopped extends Marshallable {
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PInjectStreamConfig extends Marshallable {
        private static final short SERVER_TYPE = 0;
        private static final short URI = 25;

        private void marshall(Marshallable m11, LiveInjectStreamConfig config) {
            m11.pushShort((short) 0);
            m11.pushShort(URI);
            m11.pushInt(config.width);
            m11.pushInt(config.height);
            m11.pushInt(config.videoGop);
            m11.pushInt(config.videoFramerate);
            m11.pushInt(config.videoBitrate);
            m11.pushInt(LiveInjectStreamConfig.AudioSampleRateType.getValue(config.audioSampleRate));
            m11.pushInt(config.audioBitrate);
            m11.pushInt(config.audioChannels);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(byte[] buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }

        public byte[] marshall(LiveInjectStreamConfig config) {
            marshall(this, config);
            return super.marshall();
        }
    }

    public static class PLayout extends Marshallable {
        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(byte[] buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PLicenseVerifyFailed extends Marshallable {
        int reason;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.reason = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PLiveTranscoding extends Marshallable {
        private static final short SERVER_TYPE = 0;
        private static final short URI = 23;

        private void marshall(Marshallable m11, LiveTranscoding transcoding) {
            m11.pushShort((short) 0);
            m11.pushShort((short) 23);
            m11.pushInt(transcoding.width);
            m11.pushInt(transcoding.height);
            m11.pushInt(transcoding.videoGop);
            m11.pushInt(transcoding.videoFramerate);
            m11.pushInt(LiveTranscoding.VideoCodecProfileType.getValue(transcoding.videoCodecProfile));
            m11.pushInt(LiveTranscoding.VideoCodecType.getValue(transcoding.videoCodecType));
            m11.pushInt(transcoding.videoBitrate);
            marshallWatermarks(m11, transcoding);
            marshallBackgroundImage(m11, transcoding);
            m11.pushBool(Boolean.valueOf(transcoding.lowLatency));
            m11.pushInt(LiveTranscoding.AudioSampleRateType.getValue(transcoding.audioSampleRate));
            m11.pushInt(transcoding.audioBitrate);
            m11.pushInt(transcoding.audioChannels);
            m11.pushInt(LiveTranscoding.AudioCodecProfileType.getValue(transcoding.audioCodecProfile));
            m11.pushInt(transcoding.backgroundColor & 16777215);
            if (TextUtils.isEmpty(transcoding.userConfigExtraInfo)) {
                transcoding.userConfigExtraInfo = "";
            }
            m11.pushString16(transcoding.userConfigExtraInfo);
            if (TextUtils.isEmpty(transcoding.metadata)) {
                transcoding.metadata = "";
            }
            m11.pushString16(transcoding.metadata);
            if (transcoding.getUsers() == null || transcoding.getUsers().size() <= 0) {
                pushShort((short) 0);
            } else {
                pushShort((short) transcoding.getUserCount());
                Iterator<LiveTranscoding.TranscodingUser> it = transcoding.getUsers().iterator();
                while (it.hasNext()) {
                    marshallUserConfig(m11, it.next());
                }
            }
            pushShort((short) transcoding.getAdvancedFeatures().size());
            for (Map.Entry<String, Boolean> entry : transcoding.getAdvancedFeatures().entrySet()) {
                m11.pushString16(entry.getKey());
                m11.pushBool(entry.getValue());
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        private void marshallBackgroundImage(Marshallable m11, LiveTranscoding transcoding) {
            ArrayList arrayList = new ArrayList();
            if (transcoding.getBackgroundImageList() != null && !transcoding.getBackgroundImageList().isEmpty()) {
                arrayList.addAll(transcoding.getBackgroundImageList());
            }
            pushShort((short) arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                marshallImage(m11, (AgoraImage) it.next());
            }
        }

        private void marshallImage(Marshallable m11, AgoraImage image) {
            m11.pushString16(image.url);
            m11.pushInt(image.f129550x);
            m11.pushInt(image.f129551y);
            m11.pushInt(image.width);
            m11.pushInt(image.height);
            m11.pushInt(image.zOrder);
            m11.pushDouble(image.alpha);
        }

        private void marshallUserConfig(Marshallable m11, LiveTranscoding.TranscodingUser user) {
            m11.pushInt(user.uid);
            String str = user.userId;
            if (str == null) {
                str = "";
            }
            pushBytes(str.getBytes());
            m11.pushInt(user.f129548x);
            m11.pushInt(user.f129549y);
            m11.pushInt(user.width);
            m11.pushInt(user.height);
            m11.pushInt(user.zOrder);
            m11.pushDouble(user.alpha);
            m11.pushInt(user.audioChannel);
        }

        private void marshallWatermarks(Marshallable m11, LiveTranscoding transcoding) {
            ArrayList arrayList = new ArrayList();
            if (transcoding.getWatermarkList() != null && !transcoding.getWatermarkList().isEmpty()) {
                arrayList.addAll(transcoding.getWatermarkList());
            }
            pushShort((short) arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                marshallImage(m11, (AgoraImage) it.next());
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(byte[] buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }

        public byte[] marshall(LiveTranscoding transcoding) {
            marshall(this, transcoding);
            return super.marshall();
        }
    }

    public static class PLocalAudioStat extends Marshallable {
        public IRtcEngineEventHandler.LocalAudioStats stats = new IRtcEngineEventHandler.LocalAudioStats();

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.stats.numChannels);
            pushInt(this.stats.sentSampleRate);
            pushInt(this.stats.sentBitrate);
            pushInt(this.stats.internalCodec);
            pushShort((short) this.stats.txPacketLossRate);
            pushInt(this.stats.audioDeviceDelay);
            pushInt(this.stats.audioPlayoutDelay);
            pushInt(this.stats.earMonitorDelay);
            pushInt(this.stats.aecEstimatedDelay);
            pushInt(this.stats.aedMusicRes);
            pushInt(this.stats.aedVoiceRes);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.stats.numChannels = popInt();
            this.stats.sentSampleRate = popInt();
            this.stats.sentBitrate = popInt();
            this.stats.internalCodec = popInt();
            this.stats.txPacketLossRate = popShort();
            this.stats.audioDeviceDelay = popInt();
            this.stats.audioPlayoutDelay = popInt();
            this.stats.earMonitorDelay = popInt();
            this.stats.aecEstimatedDelay = popInt();
            this.stats.aedMusicRes = popInt();
            this.stats.aedVoiceRes = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PLocalAudioState extends Marshallable {
        public int errorCode;
        public int state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushByte((byte) this.state);
            pushByte((byte) this.errorCode);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popByte();
            this.errorCode = popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PLocalFallbackStatus extends Marshallable {
        boolean state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popBool().booleanValue();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PLocalLiveTranscoderConfiguration extends Marshallable {
        private void marshall(Marshallable m11, LocalTranscoderConfiguration localTranscoderConfiguration) {
            m11.pushInt(localTranscoderConfiguration.transcodingVideoStreams.size());
            m11.pushBool(Boolean.valueOf(localTranscoderConfiguration.syncWithPrimaryCamera));
            marshallVideoEncoderConfiguration(m11, localTranscoderConfiguration);
            marshallTranscodingVideoStream(m11, localTranscoderConfiguration);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        private void marshallLocalTranscodingVideoStream(Marshallable m11, LocalTranscoderConfiguration.TranscodingVideoStream transcodingVideoStream) {
            m11.pushInt(Constants.VideoSourceType.getValue(transcodingVideoStream.sourceType));
            m11.pushInt(transcodingVideoStream.remoteUserUid);
            m11.pushString16(transcodingVideoStream.imageUrl);
            m11.pushInt(transcodingVideoStream.mediaPlayerId);
            m11.pushInt(transcodingVideoStream.f129534x);
            m11.pushInt(transcodingVideoStream.f129535y);
            m11.pushInt(transcodingVideoStream.width);
            m11.pushInt(transcodingVideoStream.height);
            m11.pushInt(transcodingVideoStream.zOrder);
            m11.pushDouble(transcodingVideoStream.alpha);
            m11.pushBool(Boolean.valueOf(transcodingVideoStream.mirror));
        }

        private void marshallTranscodingVideoStream(Marshallable m11, LocalTranscoderConfiguration localTranscoderConfiguration) {
            ArrayList arrayList = new ArrayList();
            ArrayList<LocalTranscoderConfiguration.TranscodingVideoStream> arrayList2 = localTranscoderConfiguration.transcodingVideoStreams;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList.addAll(localTranscoderConfiguration.transcodingVideoStreams);
            }
            pushShort((short) localTranscoderConfiguration.transcodingVideoStreams.size());
            Iterator<LocalTranscoderConfiguration.TranscodingVideoStream> it = localTranscoderConfiguration.transcodingVideoStreams.iterator();
            while (it.hasNext()) {
                marshallLocalTranscodingVideoStream(m11, it.next());
            }
        }

        private void marshallVideoEncoderConfiguration(Marshallable m11, LocalTranscoderConfiguration localTranscoderConfiguration) {
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.dimensions.width);
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.dimensions.height);
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.frameRate);
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.bitrate);
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.minBitrate);
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.orientationMode.getValue());
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.mirrorMode.getValue());
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.degradationPrefer.getValue());
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.advanceOptions.compressionPreference.getValue());
            m11.pushInt(localTranscoderConfiguration.videoOutputConfiguration.advanceOptions.encodingPreference.getValue());
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(byte[] buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }

        public byte[] marshall(LocalTranscoderConfiguration localTranscoderConfiguration) {
            marshall(this, localTranscoderConfiguration);
            return super.marshall();
        }
    }

    public static class PLocalVideoStat extends Marshallable {
        public int source;
        public IRtcEngineEventHandler.LocalVideoStats stats = new IRtcEngineEventHandler.LocalVideoStats();

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushByte((byte) this.source);
            pushInt(this.stats.uid);
            pushInt(this.stats.sentBitrate);
            pushInt(this.stats.sentFrameRate);
            pushInt(this.stats.captureFrameRate);
            pushInt(this.stats.regulatedCaptureFrameRate);
            pushInt(this.stats.captureFrameWidth);
            pushInt(this.stats.captureFrameHeight);
            pushInt(this.stats.regulatedCaptureFrameWidth);
            pushInt(this.stats.regulatedCaptureFrameHeight);
            pushInt(this.stats.encoderOutputFrameRate);
            pushInt(this.stats.rendererOutputFrameRate);
            pushInt(this.stats.targetBitrate);
            pushInt(this.stats.targetFrameRate);
            pushInt(this.stats.encodedBitrate);
            pushInt(this.stats.encodedFrameWidth);
            pushInt(this.stats.encodedFrameHeight);
            pushInt(this.stats.encodedFrameCount);
            pushInt(this.stats.codecType);
            pushInt(this.stats.qualityAdaptIndication);
            pushShort((short) this.stats.txPacketLossRate);
            pushInt(this.stats.captureBrightnessLevel);
            pushBool(Boolean.valueOf(this.stats.dualStreamEnabled));
            pushInt(this.stats.hwEncoderAccelerating);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.source = popByte();
            this.stats.uid = popInt();
            this.stats.sentBitrate = popInt();
            this.stats.sentFrameRate = popInt();
            this.stats.captureFrameRate = popInt();
            this.stats.regulatedCaptureFrameRate = popInt();
            this.stats.captureFrameWidth = popInt();
            this.stats.captureFrameHeight = popInt();
            this.stats.regulatedCaptureFrameWidth = popInt();
            this.stats.regulatedCaptureFrameHeight = popInt();
            this.stats.encoderOutputFrameRate = popInt();
            this.stats.rendererOutputFrameRate = popInt();
            this.stats.targetBitrate = popInt();
            this.stats.targetFrameRate = popInt();
            this.stats.encodedBitrate = popInt();
            this.stats.encodedFrameWidth = popInt();
            this.stats.encodedFrameHeight = popInt();
            this.stats.encodedFrameCount = popInt();
            this.stats.codecType = popInt();
            this.stats.qualityAdaptIndication = popInt();
            this.stats.txPacketLossRate = popShort();
            this.stats.captureBrightnessLevel = popInt();
            this.stats.dualStreamEnabled = popBool().booleanValue();
            this.stats.hwEncoderAccelerating = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PLocalVideoState extends Marshallable {
        public int errorCode;
        public int source;
        public int state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushByte((byte) this.source);
            pushByte((byte) this.state);
            pushByte((byte) this.errorCode);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.source = popByte();
            this.state = popByte();
            this.errorCode = popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaEngineEvent extends Marshallable {
        int code;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.code = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResAudioEffectFinished extends Marshallable {
        int soundId;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.soundId = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResAudioQuality extends Marshallable {
        short delay;
        short lost;
        int quality;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.quality = popInt();
            this.delay = popShort();
            this.lost = popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResJoinMedia extends Marshallable {
        public String channel;
        public int elapsed;
        public boolean firstSuccess;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.channel = popString16UTF8();
            this.uid = popInt();
            this.elapsed = popInt();
            this.firstSuccess = popBool().booleanValue();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResLastmileProbeResult extends Marshallable {
        LastmileProbeOneWayResult downlinkReport;
        int rtt;
        short state;
        LastmileProbeOneWayResult uplinkReport;

        public static class LastmileProbeOneWayResult {
            public int availableBandwidth;
            public int jitter;
            public int packetLossRate;
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushShort(this.state);
            pushInt(this.uplinkReport.packetLossRate);
            pushInt(this.uplinkReport.jitter);
            pushInt(this.uplinkReport.availableBandwidth);
            pushInt(this.downlinkReport.packetLossRate);
            pushInt(this.downlinkReport.jitter);
            pushInt(this.downlinkReport.availableBandwidth);
            pushInt(this.rtt);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popShort();
            this.uplinkReport = new LastmileProbeOneWayResult();
            this.downlinkReport = new LastmileProbeOneWayResult();
            this.uplinkReport.packetLossRate = popInt();
            this.uplinkReport.jitter = popInt();
            this.uplinkReport.availableBandwidth = popInt();
            this.downlinkReport.packetLossRate = popInt();
            this.downlinkReport.jitter = popInt();
            this.downlinkReport.availableBandwidth = popInt();
            this.rtt = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResLastmileQuality extends Marshallable {
        int quality;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.quality = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResNetworkQuality extends Marshallable {
        int rxQuality;
        int txQuality;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.txQuality = popInt();
            this.rxQuality = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResRtcStats extends Marshallable {
        int connectTimeMs;
        int cpuAppUsage;
        int cpuTotalUsage;
        int gatewayRtt;
        int lastmileDelay;
        int memoryAppUsageInKbytes;
        double memoryAppUsageRatio;
        double memoryTotalUsageRatio;
        int playoutDeviceGlitch;
        int rxAudioBytes;
        int rxAudioKBitRate;
        int rxKBitRate;
        int rxPacketLossRate;
        int rxVideoBytes;
        int rxVideoKBitRate;
        int totalDuration;
        int totalRxBytes;
        int totalTxBytes;
        int txAudioBytes;
        int txAudioKBitRate;
        int txKBitRate;
        int txPacketLossRate;
        int txVideoBytes;
        int txVideoKBitRate;
        int users;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.totalDuration = popInt();
            this.totalTxBytes = popInt();
            this.totalRxBytes = popInt();
            this.txAudioBytes = popInt();
            this.rxAudioBytes = popInt();
            this.txVideoBytes = popInt();
            this.rxVideoBytes = popInt();
            this.txKBitRate = popShort();
            this.rxKBitRate = popShort();
            this.txAudioKBitRate = popShort();
            this.rxAudioKBitRate = popShort();
            this.txVideoKBitRate = popShort();
            this.rxVideoKBitRate = popShort();
            this.lastmileDelay = popShort();
            this.txPacketLossRate = popInt();
            this.rxPacketLossRate = popInt();
            this.cpuTotalUsage = popInt();
            this.gatewayRtt = popInt();
            this.cpuAppUsage = popInt();
            this.memoryAppUsageRatio = popDouble();
            this.memoryTotalUsageRatio = popDouble();
            this.memoryAppUsageInKbytes = popInt();
            this.users = popInt();
            this.connectTimeMs = popInt();
            this.playoutDeviceGlitch = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResSpeakersReport extends Marshallable {
        int mixVolume;
        Speaker[] speakers;

        public static class Speaker {
            public int uid;
            public int vad;
            public double voicePitch;
            public int volume;
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.mixVolume);
            int length = this.speakers.length;
            pushShort((short) length);
            for (int i11 = 0; i11 < length; i11++) {
                pushInt(this.speakers[i11].uid);
                pushInt(this.speakers[i11].volume);
                pushInt(this.speakers[i11].vad);
                pushDouble(this.speakers[i11].voicePitch);
            }
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.mixVolume = popInt();
            int iPopShort = popShort();
            if (iPopShort > 0) {
                this.speakers = new Speaker[iPopShort];
                for (int i11 = 0; i11 < iPopShort; i11++) {
                    this.speakers[i11] = new Speaker();
                    this.speakers[i11].uid = popInt();
                    this.speakers[i11].volume = popInt();
                    this.speakers[i11].vad = popInt();
                    this.speakers[i11].voicePitch = popDouble();
                }
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResTransportQuality extends Marshallable {
        public int bitrate;
        public short delay;
        public boolean isAudio;
        public short lost;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.isAudio = popBool().booleanValue();
            this.uid = popInt();
            this.bitrate = popInt();
            this.delay = popShort();
            this.lost = popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResUserJoinedEvent extends Marshallable {
        int elapsed;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResUserOfflineEvent extends Marshallable {
        int reason;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.reason = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResUserState extends Marshallable {
        boolean state;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.state = popBool().booleanValue();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResWlAccMessage extends Marshallable {
        public int action;
        public int reason;
        public String wlAccMsg;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.reason);
            pushInt(this.action);
            pushString16(this.wlAccMsg);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.reason = popInt();
            this.action = popInt();
            this.wlAccMsg = popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PMediaResWlAccStats extends Marshallable {
        public short e2eDelayPercentAve;
        public short e2eDelayPercentCur;
        public short frozenRatioPercentAve;
        public short frozenRatioPercentCur;
        public short lossRatePercentAve;
        public short lossRatePercentCur;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushShort(this.e2eDelayPercentCur);
            pushShort(this.frozenRatioPercentCur);
            pushShort(this.lossRatePercentCur);
            pushShort(this.e2eDelayPercentAve);
            pushShort(this.frozenRatioPercentAve);
            pushShort(this.lossRatePercentAve);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.e2eDelayPercentCur = popShort();
            this.frozenRatioPercentCur = popShort();
            this.lossRatePercentCur = popShort();
            this.e2eDelayPercentAve = popShort();
            this.frozenRatioPercentAve = popShort();
            this.lossRatePercentAve = popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PNetworkTypeChanged extends Marshallable {
        public int type;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.type);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.type = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PPermissionError extends Marshallable {
        int permission;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.permission);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.permission = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PPrivilegeWillExpire extends Marshallable {
        public String token;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushBytes(this.token.getBytes());
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.token = popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PProxyConnect extends Marshallable {
        public String channel;
        public int elapsed;
        public String localProxyIp;
        public int proxyType;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.channel = popString16UTF8();
            this.uid = popInt();
            this.proxyType = popInt();
            this.localProxyIp = popString16UTF8();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PPublishAudioStateChanged extends Marshallable {
        String channelId;
        int elapseSinceLastState;
        short newState;
        short oldState;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.channelId = popString16UTF8();
            this.oldState = popShort();
            this.newState = popShort();
            this.elapseSinceLastState = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PPublishVideoStateChanged extends Marshallable {
        String channelId;
        int elapseSinceLastState;
        short newState;
        short oldState;
        int source;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.source = popByte();
            this.channelId = popString16UTF8();
            this.oldState = popShort();
            this.newState = popShort();
            this.elapseSinceLastState = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PRemoteAudioStat extends Marshallable {
        public IRtcEngineEventHandler.RemoteAudioStats stats = new IRtcEngineEventHandler.RemoteAudioStats();

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.stats.uid);
            pushInt(this.stats.quality);
            pushInt(this.stats.networkTransportDelay);
            pushInt(this.stats.jitterBufferDelay);
            pushInt(this.stats.audioLossRate);
            pushInt(this.stats.numChannels);
            pushInt(this.stats.receivedSampleRate);
            pushInt(this.stats.receivedBitrate);
            pushInt(this.stats.totalFrozenTime);
            pushInt(this.stats.frozenRate);
            pushInt64(this.stats.totalActiveTime);
            pushInt64(this.stats.publishDuration);
            pushInt(this.stats.qoeQuality);
            pushInt(this.stats.qualityChangedReason);
            pushInt(this.stats.mosValue);
            pushInt(this.stats.rxAudioBytes);
            pushInt(this.stats.e2eDelay);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.stats.uid = popInt();
            this.stats.quality = popInt();
            this.stats.networkTransportDelay = popInt();
            this.stats.jitterBufferDelay = popInt();
            this.stats.audioLossRate = popInt();
            this.stats.numChannels = popInt();
            this.stats.receivedSampleRate = popInt();
            this.stats.receivedBitrate = popInt();
            this.stats.totalFrozenTime = popInt();
            this.stats.frozenRate = popInt();
            this.stats.totalActiveTime = popInt64();
            this.stats.publishDuration = popInt64();
            this.stats.qoeQuality = popInt();
            this.stats.qualityChangedReason = popInt();
            this.stats.mosValue = popInt();
            this.stats.rxAudioBytes = popInt();
            this.stats.e2eDelay = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PRemoteAudioState extends Marshallable {
        public int elapsed;
        public int reason;
        public int state;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushByte((byte) this.state);
            pushByte((byte) this.reason);
            pushByte((byte) this.elapsed);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.state = popByte();
            this.reason = popByte();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PRemoteVideoStat extends Marshallable {
        public IRtcEngineEventHandler.RemoteVideoStats stats = new IRtcEngineEventHandler.RemoteVideoStats();

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.stats.uid);
            pushInt(this.stats.delay);
            pushInt(this.stats.width);
            pushInt(this.stats.height);
            pushInt(this.stats.receivedBitrate);
            pushInt(this.stats.decoderOutputFrameRate);
            pushInt(this.stats.rendererOutputFrameRate);
            pushInt(this.stats.frameLossRate);
            pushInt(this.stats.packetLossRate);
            pushInt(this.stats.rxStreamType);
            pushInt(this.stats.totalFrozenTime);
            pushInt(this.stats.frozenRate);
            pushInt(this.stats.avSyncTimeMs);
            pushInt64(this.stats.totalActiveTime);
            pushInt64(this.stats.publishDuration);
            pushInt(this.stats.mosValue);
            pushInt(this.stats.rxVideoBytes);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.stats.uid = popInt();
            this.stats.delay = popInt();
            this.stats.width = popInt();
            this.stats.height = popInt();
            this.stats.receivedBitrate = popInt();
            this.stats.decoderOutputFrameRate = popInt();
            this.stats.rendererOutputFrameRate = popInt();
            this.stats.frameLossRate = popInt();
            this.stats.packetLossRate = popInt();
            this.stats.rxStreamType = popInt();
            this.stats.totalFrozenTime = popInt();
            this.stats.frozenRate = popInt();
            this.stats.avSyncTimeMs = popInt();
            this.stats.totalActiveTime = popInt64();
            this.stats.publishDuration = popInt64();
            this.stats.mosValue = popInt();
            this.stats.rxVideoBytes = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PRemoteVideoState extends Marshallable {
        public int elapsed;
        public int reason;
        public int state;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushInt(this.state);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.state = popByte();
            this.reason = popByte();
            this.elapsed = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PRhythmPlayerStateChanged extends Marshallable {
        int errorCode;
        int state;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.state = popInt();
            this.errorCode = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PSnapshotTaken extends Marshallable {
        public int errCode;
        public String filepath;
        public int height;
        public int uid;
        public int width;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushBytes(this.filepath.getBytes());
            pushInt(this.width);
            pushInt(this.height);
            pushInt(this.errCode);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.filepath = popString16UTF8();
            this.width = popInt();
            this.height = popInt();
            this.errCode = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamInjectedStatus extends Marshallable {
        public int status;
        public String url;
        public int userId;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushBytes(this.url.getBytes());
            pushInt(this.userId);
            pushInt(this.status);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.url = popString16UTF8();
            this.userId = popInt();
            this.status = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamMessage extends Marshallable {
        byte[] payload;
        long sentTs;
        int streamId;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.streamId = popInt();
            this.sentTs = popInt64();
            this.payload = popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamMessageError extends Marshallable {
        int cached;
        int error;
        int missed;
        int streamId;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.streamId = popInt();
            this.error = popInt();
            this.missed = popInt();
            this.cached = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamPublishEvent extends Marshallable {
        public int event;
        public String url;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.url = popString16UTF8();
            this.event = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamPublishState extends Marshallable {
        public int error;
        public int state;
        public String url;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.url = popString16UTF8();
            this.state = popInt();
            this.error = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamPublished extends Marshallable {
        public int error;
        public String url;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.url = popString16UTF8();
            this.error = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PStreamUnPublished extends Marshallable {
        public String url;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.url = popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PSubscribeAudioStateChanged extends Marshallable {
        String channelId;
        int elapseSinceLastState;
        short newState;
        short oldState;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.channelId = popString16UTF8();
            this.uid = popInt();
            this.oldState = popShort();
            this.newState = popShort();
            this.elapseSinceLastState = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PSubscribeVideoStateChanged extends Marshallable {
        String channelId;
        int elapseSinceLastState;
        short newState;
        short oldState;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.channelId = popString16UTF8();
            this.uid = popInt();
            this.oldState = popShort();
            this.newState = popShort();
            this.elapseSinceLastState = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PTranscodingVideoStream extends Marshallable {
        public double alpha;
        public int error;
        public int height;
        public String imageUrl;
        public boolean mirror;
        public int remoteUserUid;
        public int sourceType;
        public int width;

        /* renamed from: x */
        public int f129543x;

        /* renamed from: y */
        public int f129544y;
        public int zOrder;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.error = popInt();
            this.sourceType = popInt();
            this.remoteUserUid = popInt();
            this.imageUrl = popString16UTF8();
            this.f129543x = popInt();
            this.f129544y = popInt();
            this.width = popInt();
            this.height = popInt();
            this.zOrder = popInt();
            this.alpha = popDouble();
            this.mirror = popBool().booleanValue();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PUplinkNetworkInfoUpdated extends Marshallable {
        int videoEncoderTargetBitrateBps;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.videoEncoderTargetBitrateBps = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PUploadLogResult extends Marshallable {
        public int reason;
        public String requestId;
        public boolean success;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.requestId = popString16();
            this.success = popBool().booleanValue();
            this.reason = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PUserInfoState extends Marshallable {
        public int uid;
        public String userAccount;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushBytes(this.userAccount.getBytes());
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.userAccount = popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PUserStateChanged extends Marshallable {
        int state;
        int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.state = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PUserTransportStat extends Marshallable {
        public short delay;
        public boolean isAudio;
        public short lost;
        public int peer_uid;
        public short rxKBitRate;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.isAudio = popBool().booleanValue();
            this.peer_uid = popInt();
            this.delay = popShort();
            this.lost = popShort();
            this.rxKBitRate = popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PVideoCompositingLayout extends Marshallable {
        private static final short SERVER_TYPE = 0;
        private static final short URI = 20;

        private void marshall(Marshallable m11, VideoCompositingLayout layout) {
            int i11 = 0;
            m11.pushShort((short) 0);
            m11.pushShort((short) 20);
            m11.pushInt(layout.canvasWidth);
            m11.pushInt(layout.canvasHeight);
            String str = layout.backgroundColor;
            if (str != null) {
                m11.pushBytes(str.getBytes());
            } else {
                m11.pushBytes("".getBytes());
            }
            byte[] bArr = layout.appData;
            if (bArr != null) {
                m11.pushBytes(bArr);
            } else {
                m11.pushBytes("".getBytes());
            }
            m11.pushShort((short) layout.regions.length);
            while (true) {
                VideoCompositingLayout.Region[] regionArr = layout.regions;
                if (i11 >= regionArr.length) {
                    return;
                }
                marshallRegion(m11, regionArr[i11]);
                i11++;
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        private void marshallRegion(Marshallable m11, VideoCompositingLayout.Region region) {
            m11.pushInt(region.uid);
            if (TextUtils.isEmpty(region.userId)) {
                m11.pushBytes("".getBytes());
            } else {
                m11.pushBytes(region.userId.getBytes());
            }
            m11.pushDouble(region.f129552x);
            m11.pushDouble(region.f129553y);
            m11.pushDouble(region.width);
            m11.pushDouble(region.height);
            m11.pushInt(region.zOrder);
            m11.pushDouble(region.alpha);
            m11.pushInt(region.renderMode);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(byte[] buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] marshall() {
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }

        public byte[] marshall(VideoCompositingLayout layout) {
            marshall(this, layout);
            return super.marshall();
        }
    }

    public static class PVideoLayoutInfo extends Marshallable {
        public int height;
        public int layoutCount;
        public Layout[] layoutList;
        public String service;
        public int uid;
        public int width;

        public static class Layout {
            public String channel;
            public int height;
            public String strUid;
            public int uid;
            public int videoState;
            public int width;

            /* renamed from: x */
            public int f129545x;

            /* renamed from: y */
            public int f129546y;
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushString16(this.service);
            pushInt(this.uid);
            pushInt(this.width);
            pushInt(this.height);
            int length = this.layoutList.length;
            pushInt(length);
            for (int i11 = 0; i11 < length; i11++) {
                pushString16(this.layoutList[i11].channel);
                pushInt(this.layoutList[i11].uid);
                pushString16(this.layoutList[i11].strUid);
                pushInt(this.layoutList[i11].f129545x);
                pushInt(this.layoutList[i11].f129546y);
                pushInt(this.layoutList[i11].width);
                pushInt(this.layoutList[i11].height);
                pushInt(this.layoutList[i11].videoState);
            }
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.service = popString16UTF8();
            this.uid = popInt();
            this.width = popInt();
            this.height = popInt();
            this.layoutCount = popInt();
            popShort();
            int i11 = this.layoutCount;
            if (i11 > 0) {
                this.layoutList = new Layout[i11];
                for (int i12 = 0; i12 < this.layoutCount; i12++) {
                    this.layoutList[i12] = new Layout();
                    this.layoutList[i12].channel = popString16UTF8();
                    this.layoutList[i12].uid = popInt();
                    this.layoutList[i12].strUid = popString16UTF8();
                    this.layoutList[i12].f129545x = popInt();
                    this.layoutList[i12].f129546y = popInt();
                    this.layoutList[i12].width = popInt();
                    this.layoutList[i12].height = popInt();
                    this.layoutList[i12].videoState = popInt();
                }
            }
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PVideoNetOptions extends Marshallable {
        short bitrate;
        short frameRate;
        short height;
        short width;

        public void marshall(Marshallable m11) {
            m11.pushShort(this.width);
            m11.pushShort(this.height);
            m11.pushShort(this.frameRate);
            m11.pushShort(this.bitrate);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.width = popShort();
            this.height = popShort();
            this.frameRate = popShort();
            this.bitrate = popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            marshall(this);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PVideoRenderingTracingInfo extends Marshallable {
        public int elapsedTime;
        public short event;
        public int join2JoinSuccess;
        public int joinSuccess2RemoteJoined;
        public int remoteJoined2PacketReceived;
        public int remoteJoined2SetView;
        public int remoteJoined2UnmuteVideo;
        public int start2JoinChannel;
        public int uid;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushInt(this.uid);
            pushShort(this.event);
            pushInt(this.elapsedTime);
            pushInt(this.start2JoinChannel);
            pushInt(this.join2JoinSuccess);
            pushInt(this.joinSuccess2RemoteJoined);
            pushInt(this.remoteJoined2SetView);
            pushInt(this.remoteJoined2UnmuteVideo);
            pushInt(this.remoteJoined2PacketReceived);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.uid = popInt();
            this.event = popShort();
            this.elapsedTime = popInt();
            this.start2JoinChannel = popInt();
            this.join2JoinSuccess = popInt();
            this.joinSuccess2RemoteJoined = popInt();
            this.remoteJoined2SetView = popInt();
            this.remoteJoined2UnmuteVideo = popInt();
            this.remoteJoined2PacketReceived = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static class PVideoSizeChanged extends Marshallable {
        public int height;
        public int rotation;
        public int source;
        public int uid;
        public int width;

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void marshall(ByteBuffer buf) {
            super.marshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(int[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void unmarshall(ByteBuffer buf) {
            super.unmarshall(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public byte[] marshall() {
            pushByte((byte) this.source);
            pushInt(this.uid);
            pushInt(this.width);
            pushInt(this.height);
            pushInt(this.rotation);
            return super.marshall();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushIntArray(Integer[] vals) {
            super.pushIntArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public void unmarshall(byte[] buf) {
            super.unmarshall(buf);
            this.source = popByte();
            this.uid = popInt();
            this.width = popInt();
            this.height = popInt();
            this.rotation = popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ ByteBuffer getBuffer() {
            return super.getBuffer();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popAll() {
            return super.popAll();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ Boolean popBool() {
            return super.popBool();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte popByte() {
            return super.popByte();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes() {
            return super.popBytes();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ byte[] popBytes32() {
            return super.popBytes32();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ double popDouble() {
            return super.popDouble();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int popInt() {
            return super.popInt();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ long popInt64() {
            return super.popInt64();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ int[] popIntArray() {
            return super.popIntArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short popShort() {
            return super.popShort();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ short[] popShortArray() {
            return super.popShortArray();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16() {
            return super.popString16();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ String popString16UTF8() {
            return super.popString16UTF8();
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBool(Boolean val) {
            super.pushBool(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushByte(byte val) {
            super.pushByte(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes(byte[] buf) {
            super.pushBytes(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushBytes32(byte[] buf) {
            super.pushBytes32(buf);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushDouble(double val) {
            super.pushDouble(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt(int val) {
            super.pushInt(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushInt64(long val) {
            super.pushInt64(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShort(short val) {
            super.pushShort(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushShortArray(short[] vals) {
            super.pushShortArray(vals);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushString16(String val) {
            super.pushString16(val);
        }

        @Override // io.agora.rtc2.internal.Marshallable
        public /* bridge */ /* synthetic */ void pushStringArray(ArrayList vals) {
            super.pushStringArray(vals);
        }
    }

    public static int toIntegerUserId(String userId) {
        if (userId == null) {
            return 0;
        }
        try {
            return (int) Long.parseLong(userId);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long toIntegerUserId(int uid) {
        return uid & 4294967295L;
    }

    public static String toStringUserId(int uid) {
        return String.valueOf(toIntegerUserId(uid));
    }
}
