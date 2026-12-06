package com.example; // 换成你自己的包名

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TemplateMod implements ModInitializer {

	public static final Logger LOGGER = LoggerFactory.getLogger("cpp-template");

	@Override
	public void onInitialize() {
		LOGGER.info("=========================================");
		LOGGER.info(" 正在启动 C++ 模组模板...");
		LOGGER.info("=========================================");

		try {

			NativeLoader.load();

			int result = native_h.add(5, 10);

			LOGGER.info(" C++ Native Engine Loaded Successfully! ");
			LOGGER.info(" Test 5 + 10 = {}", result);
			LOGGER.info("=========================================");

		} catch (Throwable t) {
			LOGGER.error("致命错误：无法加载 C++ 原生库！请检查你是否运行了编译脚本。");
			t.printStackTrace();
			throw new RuntimeException("C++ 加载失败，模组无法启动", t);
		}
	}
}