package se.bytebase;

import java.io.File;

import se.bytebase.facades.VideoConversionFacade;

public class Main {
  public static void main(String[] args) {
    VideoConversionFacade converter = new VideoConversionFacade();

    // Klienten anropar bara EN metod — delsystemets komplexitet är dold
    File mp4 = converter.convertVideo("funny-cats.ogg", "mp4");
  }
}
