package se.bytebase;

import java.io.File;

import se.bytebase.subsystems.AudioMixer;
import se.bytebase.subsystems.BitrateReader;
import se.bytebase.subsystems.Codec;
import se.bytebase.subsystems.CodecFactory;
import se.bytebase.subsystems.MPEG4CompressionCodec;
import se.bytebase.subsystems.VideoFile;

// Goal: Create a reuasable "Facade" that the client uses to convert its video, also add support for OOG conversion
public class Main {
  public static void main(String[] args) {

    VideoFile file = new VideoFile("funny-cats.ogg");
    Codec sourceCodec = CodecFactory.extract(file);
    System.out.println("\nstarting conversion...");

    Codec destinationCodec;
    destinationCodec = new MPEG4CompressionCodec();

    VideoFile buffer = BitrateReader.read(file, sourceCodec);
    VideoFile intermediateResult = BitrateReader.convert(buffer, destinationCodec);
    File result = new AudioMixer().fix(intermediateResult);

    System.out.println("conversion completed.");
  }
}
