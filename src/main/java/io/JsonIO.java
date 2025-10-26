package io;

import com.fasterxml.jackson.databind.ObjectMapper;
import graph.InputData;
import java.io.File;

public class JsonIO {

    private static final ObjectMapper mapper = new ObjectMapper();

    // Чтение входного JSON
    public static InputData readInput(String path) throws Exception {
        return mapper.readValue(new File(path), InputData.class);
    }

    // Запись выходного JSON
    public static void writeObject(String path, Object data) throws Exception {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), data);
    }
}
