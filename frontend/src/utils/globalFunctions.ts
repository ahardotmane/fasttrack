import type HttpCallback from "@/utils/HttpCallback";

export function appendDataToForm(formData, obj) {
    for (let i in obj) {
        if(obj[i]) formData.append(i, obj[i]);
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

export const formatCurrency = (value) => {
    return new Intl.NumberFormat('en-US', { style: 'currency', currency: 'USD' }).format(value);
}

export const getMonthLabel = (month) => {
    const monthMap = {
    'JANUARY': 'Jan',
    'FEBRUARY': 'Feb',
    'MARCH': 'Mar',
    'APRIL': 'Apr',
    'MAY': 'May',
    'JUNE': 'Jun',
    'JULY': 'Jul',
    'AUGUST': 'Aug',
    'SEPTEMBER': 'Sep',
    'OCTOBER': 'Oct',
    'NOVEMBER': 'Nov',
    'DECEMBER': 'Dec'
    };
    return monthMap[month] || month;
}