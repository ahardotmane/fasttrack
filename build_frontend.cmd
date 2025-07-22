@echo off

cd frontend
call npm run build 
cd ..

if exist "./backend/src/main/webapp/" (
    del /s /q "./backend/src/main/webapp\*" > nul 2>&1
    for /d %%X in ("./backend/src/main/webapp\*") do rmdir /s /q "%%X"
)

call xcopy "./frontend/dist" "./backend/src/main/webapp/" /h /i /c /k /e /r /y

pause
