package user_service.commons;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@Component
@RequiredArgsConstructor
public class FileUtils {
    private final ResourceLoader resourceLoader;

    public String fileRead(String file) throws IOException {
        File getFile = resourceLoader.getResource("classpath:%s".formatted(file)).getFile();
        return new String(Files.readAllBytes(getFile.toPath()));

    }
}
