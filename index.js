let isFirstClick = true;

document.addEventListener("click", () => {
  if (isFirstClick) {
    isFirstClick=false;
    gsap.registerPlugin(SplitText);
    const splitTextIntoLines = (selector, options = {}) => {
      const defaults = {
        type: "lines",
        mask: "lines",
        linesClass: "line",
        ...options,
      };
      return SplitText.create(selector, defaults);
    };
    splitTextIntoLines(".preloader-copy p");
    splitTextIntoLines(".preloader-counter p");

    gsap.set(["#main"], {
      y: "35svh",
    });

    const animateCounter = (selector, duration = 5, delay = 0) => {
      const counterElement = document.querySelector(selector);
      let currentValue = 0;
      const updateInterval = 200;
      const maxDuration = duration * 1000;
      const startTime = Date.now();

      setTimeout(() => {
        const updateCounter = () => {
          const elapsedTime = Date.now() - startTime;
          const progress = elapsedTime / maxDuration;

          if (currentValue < 100 && elapsedTime < maxDuration) {
            const target = Math.floor(progress * 100);
            const jump = Math.floor(Math.random() * 25) + 5;
            currentValue = Math.min(currentValue + jump, target, 100);

            counterElement.textContent = currentValue
              .toString()
              .padStart(2, "0");
            setTimeout(updateCounter, updateInterval + Math.random() * 100);
          } else {
            counterElement.textContent = "100";
          }
        };
        updateCounter();
      }, delay * 1000);
    };
    animateCounter(".preloader-counter p", 6.8, 2);
    const tl = gsap.timeline();

    tl .to([".start-gradient"], {
      opacity:"100%",
      duration: 1,
      ease: "power1.out",
    })
    .to([".preloader-copy p .line", ".preloader-counter p .line"], {
      y: "0%",
      duration: 1,
      stagger: 0.075,
      ease: "power3.out",
      delay: 1,
    })
      .to(
        ".preloader-revealer",
        {
          scale: 0.1,
          duration: 0.75,
          ease: "power2.out",
          delay: 2,
        },
        "<"
      )
      .to(".preloader-revealer", {
        scale: 0.25,
        duration: 1,
        ease: "power3.out",
      })
      .to(".preloader-revealer", {
        scale: 0.5,
        duration: 0.75,
        ease: "power3.out",
      })
      .to(".preloader-revealer", {
        scale: 0.75,
        duration: 0.5,
        ease: "power2. out",
      })
      .to(".preloader-revealer", {
        scale: 1,
        duration: 1,
        ease: "power3.out",
      })
      .to(
        ".preloader",
        {
          clipPath: "polygon(0% 0%, 100% 0%, 100% 0%, 0% 0%)",
          duration: 1.25,
          ease: "power3.out",
        },
        "-=1"
      )
      .to(
        "#main",
        {
          y: "0%",
          duration: 1.25,
          ease: "power3.out",
        },
        "<"
      );
  }
});

const start = document.getElementById("start");
const main = document.getElementById("main");

start.addEventListener("click", async () => {
  try {
    const elem = document.documentElement;
    if (elem.requestFullscreen) {
      await elem.requestFullscreen();
    } else if (elem.webkitRequestFullscreen) {
      await elem.webkitRequestFullscreen();
    } else if (elem.msRequestFullscreen) {
      await elem.msRequestFullscreen();
    }

    setTimeout(() => {
  start.style.display = "none";
  main.style.display = "flex";
}, 1000);
  } catch (error) {
    console.error("Failed to enter fullscreen:", error);
  }
});

async function init() {
  const data = await fetch("./data.json").then((r) => r.json());
  buildTree(data.folders);
  buildFiles(data.files);
}

// BUILD TREE IN SIDEBAR (For folders)
function buildTree(folders) {
  const sidebar = document.getElementById("sidebar-tree");

  for (let folder in folders) {
    const folderContainer = document.createElement("div");
    folderContainer.className = "folder-container";
    sidebar.appendChild(folderContainer);

    const folderEl = document.createElement("div");
    folderEl.className = "folder";
    folderEl.innerHTML = `
      <i class="fa-solid fa-folder"></i> ${folder}
      <i class="fa-solid fa-caret-right toggle-icon"></i>
    `;
    folderContainer.appendChild(folderEl);

    // Subfolder container
    const subfolderContainer = document.createElement("div");
    subfolderContainer.className = "subfolders";
    subfolderContainer.style.display = "none";
    folderContainer.appendChild(subfolderContainer);

    // Toggle folder visibility on click
    folderEl.addEventListener("click", () => {
      const isCollapsed = subfolderContainer.style.display === "none";
      subfolderContainer.style.display = isCollapsed ? "block" : "none";
      const toggleIcon = folderEl.querySelector(".toggle-icon");

      if (isCollapsed) {
        toggleIcon.classList.remove("fa-caret-right");
        toggleIcon.classList.add("fa-caret-down");
      } else {
        toggleIcon.classList.remove("fa-caret-down");
        toggleIcon.classList.add("fa-caret-right");
      }
    });

    // Recursively build subfolders and files
    if (folders[folder].folders) {
      buildTree(folders[folder].folders); 
    }

    if (folders[folder].files) {
      buildFiles(folders[folder].files, folder, subfolderContainer);
    }
  }
}

// BUILD FILES IN SIDEBAR (For files)
function buildFiles(files, parentFolder = "", subfolderContainer) {
  for (let file in files) {
    const fullPath = parentFolder ? `${parentFolder}/${file}` : file;

    const fileEl = document.createElement("div");
    fileEl.className = "file";
    fileEl.innerHTML = `<i class="fa-solid fa-file-code"></i> ${file}`;
    fileEl.onclick = () => {
      document.querySelectorAll(".file.active").forEach(el => {
        el.classList.remove("active");
      });

      // Highlight currently opened file
      fileEl.classList.add("active");

      openFile(fullPath, files);
      removeImage();
    };
    if (subfolderContainer) {
      subfolderContainer.appendChild(fileEl);
    } else {
      sidebar.appendChild(fileEl);
    }
  }
}

// OPEN FILE IN EDITOR
function openFile(path, files) {
  const code = document.getElementById("code-content");
  const parts = path.split("/");
  const newpath = parts.length > 1 ? parts[1] : path;
  const lineNumbersElement = document.getElementById("line-numbers");

  if (files[newpath]) {
    document.getElementById("editor-header").innerText = path;
    code.textContent = files[newpath];
    code.className = detectLang(newpath);

    if (code.dataset.highlighted) {
      delete code.dataset.highlighted;
    }

    hljs.highlightElement(code);
    renderLineNumbers(code);
    syncScrolling(code, lineNumbersElement);
  } else {
    console.log("File not found");
  }
}

// Detect Language Based on File Extension
function detectLang(file) {
  //   if (file.endsWith(".java")) return "language-java";
  //   if (file.endsWith(".css")) return "language-css";
  //   if (file.endsWith(".html")) return "language-html";
  //   if (file.endsWith(".js")) return "language-javascript";
  return "auto";
}

function renderLineNumbers(codeElement) {
  const lineNumbersContainer = document.getElementById("line-numbers");
  const lines = codeElement.textContent.split("\n").length;

  lineNumbersContainer.innerHTML = "";

  const totalLines = lines;
  const linesInView = Math.ceil(codeElement.clientHeight / 18); 

  for (let i = 1; i <= linesInView; i++) {
    const lineNumber = document.createElement("div");
    lineNumber.textContent = i;
    lineNumbersContainer.appendChild(lineNumber);
  }
}

// not working
function syncScrolling(codeElement, lineNumbersElement) {
  const codeScrollHandler = () => {
    const scrollTop = codeElement.scrollTop;
    lineNumbersElement.scrollTop = scrollTop;
  };

  codeElement.addEventListener("scroll", codeScrollHandler);
}

// Debounced Scroll Rendering for Large Files
let scrollTimeout;
function onScrollHandler() {
  clearTimeout(scrollTimeout);
  scrollTimeout = setTimeout(() => {
    const codeElement = document.getElementById("code-content");
    renderLineNumbers(codeElement);
  }, 100);
}

const vscodeImage = document.getElementById("vs-code-container");

function removeImage() {
  if (vscodeImage) {
    vscodeImage.remove();
  }
}
document.addEventListener("keydown", function (event) {
  if (event.ctrlKey && event.key === "x") {
    window.open("https://www.linkedin.com/in/piyushpatelcodes", "_blank");
    event.preventDefault();
  }
});

document
  .getElementById("code-content")
  .addEventListener("scroll", onScrollHandler);

init();



// id card logic
// ID card logic
const trigger = document.querySelector(".trigger");
const container = document.querySelector(".id-card-container");
const card = document.querySelector(".id-card");

let hideTimeout;

function showCard() {
  clearTimeout(hideTimeout);
  container.classList.add("active");
}

function hideCard() {
  clearTimeout(hideTimeout);

  hideTimeout = setTimeout(() => {
    container.classList.remove("active");

    card.style.setProperty("--rotate-x", "0deg");
    card.style.setProperty("--rotate-y", "-10deg");
  }, 250);
}

// Profile photo events
trigger.addEventListener("mouseenter", showCard);
trigger.addEventListener("mouseleave", hideCard);

// ID card events
container.addEventListener("mouseenter", showCard);
container.addEventListener("mouseleave", hideCard);

// Dynamic 3D perspective
card.addEventListener("mousemove", (e) => {
  if (!container.classList.contains("active")) return;

  const rect = card.getBoundingClientRect();

  const x = (e.clientX - rect.left) / rect.width;
  const y = (e.clientY - rect.top) / rect.height;

  const rotateY = (x - 0.5) * 55;
  const rotateX = (0.5 - y) * 45;

  card.style.setProperty("--rotate-x", `${rotateX}deg`);
  card.style.setProperty("--rotate-y", `${rotateY - 10}deg`);
});
