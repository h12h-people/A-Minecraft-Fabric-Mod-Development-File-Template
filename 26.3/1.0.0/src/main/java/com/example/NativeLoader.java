package com.example; //注意：改成你自己的包名

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class NativeLoader{
    private static boolean loaded = false;

    public static void load() {
        if (loaded) return;

        try {
            String os = System.getProperty("os.name").toLowerCase();
            String libName;

            if (os.contains("win")) {
                libName = "native.dll";
            } else if (os.contains("mac")) {
                libName = "libnative.dylib";
            } else {
                libName = "libnative.so";
            }

            InputStream in = NativeLoader.class.getResourceAsStream("/native/" + libName);
            if (in == null) {
                // 如果找不到，请检查有没编译C++
                throw new RuntimeException("找不到原生库: /native/" + libName + "。请先运行编译脚本！");
            }

            Path tempDir = Files.createTempDirectory("minecraft_cpp_mod");
            tempDir.toFile().deleteOnExit();

            Path tempLib = tempDir.resolve(libName);
            Files.copy(in, tempLib, StandardCopyOption.REPLACE_EXISTING);
            tempLib.toFile().deleteOnExit();

            System.load(tempLib.toAbsolutePath().toString());
            loaded = true;
            System.out.println("C++ 原生库加载成功: " + libName);

        } catch (Exception e) {
            System.err.println("致命错误：无法加载原生库！");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}