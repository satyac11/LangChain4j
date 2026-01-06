package com.langchain4j.practice.RAG;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.Paths;
import java.util.Scanner;

public class Utils {

    public static void startConversation(Assistant assistant){
        System.out.println("Hi How are you?, How can I help you today?");
        //System.out.println(">");
        try(Scanner sc = new Scanner(System.in)){
            while(true){
                System.out.println(">");
                String userMessage = sc.nextLine();
                if("exit".equalsIgnoreCase(userMessage))
                    break;
                String response = assistant.chat(userMessage);
                System.out.println(response);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public static PathMatcher glob(String glob){
        return FileSystems.getDefault().getPathMatcher("glob:"+glob);
    }

    public static Path toPath(String relativePath){
        URL fileUrl = Utils.class.getClassLoader().getResource(relativePath);
        try {
            return Paths.get(fileUrl.toURI());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
