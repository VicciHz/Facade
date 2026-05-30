package se.bytebase;

import java.io.File;

import se.bytebase.subsystems.AudioMixer;
import se.bytebase.subsystems.BitrateReader;
import se.bytebase.subsystems.Codec;
import se.bytebase.subsystems.CodecFactory;
import se.bytebase.subsystems.MPEG4CompressionCodec;
import se.bytebase.subsystems.VideoFile;

// TODO: Main does everything itself — calls CodecFactory, BitrateReader, AudioMixer directly.
// Create a VideoConversionFacade that wraps all conversion steps into one method.
// Main should only use the facade, not know about the subsystem.
// BONUS: Create your own "Compression" type and use it in the Facade.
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
