
@echo off
start "" "C:\Users\Admin\AppData\Local\Android\Sdk\emulator\emulator.exe" ^
-avd Pixel_7 ^
-gpu swiftshader_indirect ^
-no-snapshot ^
-no-boot-anim ^
-memory 4096 ^
-netdelay none ^
-netspeed full