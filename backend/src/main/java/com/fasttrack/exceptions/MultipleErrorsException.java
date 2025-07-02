package com.fasttrack.exceptions;

import com.fasttrack.utils.CollectionsUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
public class MultipleErrorsException extends RuntimeException{
    private final Set<String> errors;
    private final Integer code;

    @Override
    public String getMessage() {
        return errors==null?null:String.join(",",errors);
    }

    public MultipleErrorsException(Set<String> errors){
        this(errors,400);
    }

    public MultipleErrorsException(List<String> errors){
        this(CollectionsUtil.toSet(errors));
    }

    public MultipleErrorsException(List<String> errors,Integer code){
        this(CollectionsUtil.toSet(errors),code);
    }
}
