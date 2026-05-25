package se.bytebase.subsystems;

public class CodecFactory {
  public static Codec extract(VideoFile file) {
    String type = file.getCodecType();
    if (type.equals("mp4")) {
      System.out.println("CodecFactory: extracting MPEG4 audio codec...");
      return new MPEG4CompressionCodec();
    } else {
      System.out.println("CodecFactory: extracting OGG audio codec...");
      return new OggCompressionCodec();
    }
  }
}
