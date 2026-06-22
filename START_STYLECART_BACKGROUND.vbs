Set objFSO = CreateObject("Scripting.FileSystemObject")
strScriptPath = objFSO.GetParentFolderName(WScript.ScriptFullName)

Set WshShell = CreateObject("WScript.Shell")

' Start Backend Silently
WshShell.CurrentDirectory = strScriptPath & "\backend"
WshShell.Run "cmd /c gradlew.bat bootRun", 0, False

' Start Frontend Silently
WshShell.CurrentDirectory = strScriptPath & "\frontend"
WshShell.Run "cmd /c python -m http.server 5500", 0, False

MsgBox "StyleCart servers have been started in the background!" & vbCrLf & vbCrLf & "You can now close VS Code and use the app normally without any black windows.", 64, "StyleCart Background Launcher"
