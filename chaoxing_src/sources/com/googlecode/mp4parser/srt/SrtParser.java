package com.googlecode.mp4parser.srt;

import com.googlecode.mp4parser.authoring.tracks.TextTrackImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SrtParser {
    public static TextTrackImpl parse(InputStream inputStream) throws IOException, NumberFormatException {
        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(inputStream, "UTF-8"));
        TextTrackImpl textTrackImpl = new TextTrackImpl();
        while (lineNumberReader.readLine() != null) {
            String line = lineNumberReader.readLine();
            String str = "";
            while (true) {
                String line2 = lineNumberReader.readLine();
                if (line2 == null || line2.trim().equals("")) {
                    break;
                }
                str = String.valueOf(str) + line2 + "\n";
            }
            textTrackImpl.getSubs().add(new TextTrackImpl.Line(parse(line.split("-->")[0]), parse(line.split("-->")[1]), str));
        }
        return textTrackImpl;
    }

    private static long parse(String str) throws NumberFormatException {
        return (Long.parseLong(str.split(Constants.COLON_SEPARATOR)[0].trim()) * 3600000) + (Long.parseLong(str.split(Constants.COLON_SEPARATOR)[1].trim()) * 60000) + (Long.parseLong(str.split(Constants.COLON_SEPARATOR)[2].split(",")[0].trim()) * 1000) + Long.parseLong(str.split(Constants.COLON_SEPARATOR)[2].split(",")[1].trim());
    }
}
