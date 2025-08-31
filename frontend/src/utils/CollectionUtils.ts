export function hasDuplicates(array) {
    return (new Set(array)).size !== array.length;
}

export function hasValue(array,values){
    if(!array||array?.length===0) return false;
    for(const i of values){
        if(array.includes(i))
            return true;
    }
    return false;
}