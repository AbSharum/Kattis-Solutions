$temp = (Get-Location).Drive.Name
$temp = $temp+':'
if (Get-ChildItem -Path $temp+"\Katis" -Filter "*.java"){
    javac *.java
    Move-Item *.java "F:\Katis\JavaFiles"
    Move-Item *.class "F:\Katis\ClassFiles"
    Write-Output{
    Files in Personal Code folder found and Compiled
    all .java files sorted to JavaFiles folder, all .class files sorted to
    ClassFiles folder
    }
}
elseif (Get-ChildItem -Path "F:\Katis\JavaFiles" -Filter "*.java") {
    Push-Location "F:\Katis\ClassFiles"
    Remove-Item *.class 
    Write-Output{
    Old class files deleted
    }
    Pop-Location

    Push-Location 'F:\Katis\JavaFiles'
    javac *.java
    Move-Item *.java "F:\Katis\JavaFiles"
    Move-Item *.class "F:\Katis\ClassFiles"
    Pop-Location
    Write-Output {
    Compiled all java files within the JavaFiles folder
    all .class files sorted into the ClassFiles folder.
    }
}
else {
    Write-Output "No files were found!"
}

if($args.Length -eq 1) {
    if((Get-Location).path -eq "F:\Katis\JavaFiles" -or (Get-Location).path -eq "F:\Katis)") {
        Push-Location "F:\Katis\ClassFiles"
    }
    java $args[0]
    Pop-Location
}




