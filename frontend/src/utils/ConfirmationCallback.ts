export default interface ConfirmationCallback{
    done(): void;
    cancel(): void;
}

export default interface ConfirmationCallbackReason{
    done(reason:string): void;
    cancel(): void;
}