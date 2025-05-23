@echo off

cd frontend
set REACT_APP_BACKEND_URL=/
set REACT_APP_PHOTO_URL=https://pub-a312be3f0b9245cf9389ae13afc30c4f.r2.dev
call npm run build
cd ..

if exist "./backend/src/main/webapp/" (
    del /s /q "./backend/src/main/webapp\*" > nul 2>&1
    for /d %%X in ("./backend/src/main/webapp\*") do rmdir /s /q "%%X"
)

call xcopy "./frontend/build" "./backend/src/main/webapp/" /h /i /c /k /e /r /y

pause
