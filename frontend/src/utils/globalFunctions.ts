import type HttpCallback from "@/utils/HttpCallback";

export function appendDataToForm(formData, obj) {
    for (let i in obj) {
        formData.append(i, obj[i] === null ? "" : obj[i]);
    }
    return formData;
}

export function paginateData(data, size, page) {
    const start = (page - 1) * size;
    const end = start + size;
    return data.slice(start, end);
}

export const initHttpCallBack = (functions: object): HttpCallback => {
    const defaultFunction = () => {};
    return {
        onSuccess: functions?.onSuccess ? functions.onSuccess : defaultFunction,
        onError: functions?.onError ? functions.onError : defaultFunction,
        onComplete: functions?.onComplete ? functions.onComplete : defaultFunction,
        beforeSend: functions?.beforeSend ? functions.beforeSend : defaultFunction,
    }
}