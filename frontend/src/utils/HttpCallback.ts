export default interface HttpCallback{
    onSuccess(response: any): void;
    onError(error: any): void;
    onComplete(): void;
    beforeSend(): void;
}