const fs = require("fs");
const path = require("path");

const baseDirectory = "./"; 

function generateJsonStructure(directory) {
  const result = {
    files: {},
    folders: {}
  };

  const filesAndDirs = fs.readdirSync(directory);

  filesAndDirs.forEach((fileOrDir) => {
    const fullPath = path.join(directory, fileOrDir);

    if (fs.statSync(fullPath).isDirectory()) {
      result.folders[fileOrDir] = generateJsonStructure(fullPath);
    } else {
            if (path.extname(fileOrDir).toLowerCase() === ".class" || path.extname(fileOrDir).toLowerCase() === ".json") {
        return;
      }


      result.files[fileOrDir] = fs.readFileSync(fullPath, 'utf-8');
    }
  });

  return result;
}

const jsonStructure = generateJsonStructure(baseDirectory);

fs.writeFileSync("data.json", JSON.stringify(jsonStructure, null, 2));

console.log("data.json has been generated!");
