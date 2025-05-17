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