export function followResizeElementById(id,callback){
    const element = document.getElementById(id);
    if(!element) return;
    const resizeObserver = new ResizeObserver(entries => {
        for (const entry of entries) {
            if(callback){
                callback();
            }
        }
    });
    resizeObserver.observe(element);
}

export function getAllSiblings(elem) {
    const sibs = [];
    let sibling = elem.parentNode.firstChild;
    do {
        if (sibling === elem || sibling.nodeType === 3) continue;
        sibs.push(sibling);
    } while (sibling = sibling.nextSibling);
    return sibs;
}

export function htmlToMultilineText(html = "") {
  const el = document.createElement("div");
  el.innerHTML = html;

  // insert newlines for common block/separator tags
  el.querySelectorAll("br").forEach(n => (n.outerHTML = "\n"));
  el.querySelectorAll("p,div,li,ul,ol,header,section,article,footer,blockquote,pre,h1,h2,h3,h4,h5,h6")
    .forEach(n => (n.outerHTML = `\n${n.textContent}\n`));

  const text = el.textContent || "";
  return text
    .replace(/\u00A0/g, " ")  // &nbsp; -> space
    .replace(/\r?\n\s*\r?\n\s*/g, "\n\n") // collapse extra blank lines
    .trim();
}