package com.employee.test;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.IntStream;

import org.junit.Test;

public class NIOFileAPITest {

    private static final String HOME = System.getProperty("user.home");
    private static final String PLAY_WITH_NIO = "TempPlayGround";

    @Test
    public void givenPathWhenCheckedThenConfirm() throws IOException{

        //check File Exists
        Path homePath = Paths.get(HOME);
        assertTrue(Files.exists(homePath));

        //delete file and check file not exists
        Path playPath = Paths.get(HOME , PLAY_WITH_NIO);

        //Delete If Already Exists
        if (Files.exists(playPath)) {
            deleteDirectory(playPath);
        }
        assertTrue(Files.notExists(playPath));

        //create directory
        Files.createDirectories(playPath);
        assertTrue(Files.exists(playPath));



        //Create file for that directory
        IntStream.range(1, 10).forEach(
            num -> {
                Path tempFile = Paths.get(playPath.toString(), "temp" + num + ".txt");
                try {
                    Files.createFile(tempFile);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        );

        //list only files
        Files.list(playPath).filter(Files::isRegularFile).forEach(System.out::println);

        //list directories
        Files.newDirectoryStream(playPath).forEach(System.out::println);

        //list files with extensions
        Files.newDirectoryStream(playPath, "*.txt").forEach(System.out::println);
    }
    
     // Utility Method to Delete Directory 
    private static void deleteDirectory(Path path) throws IOException {
        Files.walk(path)
             .sorted((p1, p2) -> p2.compareTo(p1)) // delete children first
             .forEach(p -> {
                 try {
                     Files.delete(p);
                 } catch (IOException e) {
                     e.printStackTrace();
                 }
             });
    }
}