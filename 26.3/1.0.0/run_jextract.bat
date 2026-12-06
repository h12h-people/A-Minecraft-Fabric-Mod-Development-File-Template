@echo off
chcp 65001 >nul
echo =======================================
echo 正在生成 Java FFM 绑定...
echo =======================================

:: 检查头文件是否存在（注意你的路径）
if not exist "tools\native\native.h" (
    echo [错误] 找不到 tools\native\native.h！
    pause
    exit /b 1
)

:: 运行 jextract（注意修改你的包名 com.example）
jextract --output src/main/java -t com.example -l :native tools\native\native.h

if %errorlevel% neq 0 (
    echo [失败] jextract 执行失败！请检查是否配置了环境变量。
    pause
    exit /b 1
)

echo.
echo [成功] 绑定代码生成完毕！
echo 提示：你可以去 src/main/java/com/example/ 下查看生成的 native_h.java。
pause