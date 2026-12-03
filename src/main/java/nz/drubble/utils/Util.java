package nz.drubble.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Util {

    public static String getLinesAsString(String filename) {
        try (
            InputStream resource = Objects.requireNonNull(Util.class.getClassLoader().getResourceAsStream(filename), "failed to find: "+ filename);
        ) {
            return new String(resource.readAllBytes(), StandardCharsets.UTF_8); // just in case ;)
        //   return new BufferedReader(new InputStreamReader(resource)).lines();
        } catch (IOException ioe) {
            throw new UncheckedIOException("could NOT read successfully: "+ filename, ioe);
        }   
    }



    public static List<String> getLinesAsListOfStrings(String filename) {
        return getLinesAsString(filename).lines().toList();
    }
    public static Stream<String> getLinesAsStreamOfStrings(String filename) {
        return getLinesAsString(filename).lines();
    }
}
