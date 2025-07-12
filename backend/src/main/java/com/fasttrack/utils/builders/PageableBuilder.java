package com.fasttrack.utils.builders;


import lombok.Data;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * Class builder for building pageable used to extract data from db as pages
 */
@Data
public class PageableBuilder {
    public static Integer DEFAULT_PAGE = 0;
    public static Integer DEFAULT_SIZE = 15;
    private Integer page = DEFAULT_PAGE;
    private Integer size = DEFAULT_SIZE;

    private PageableBuilder() {}

    public static PageableBuilder newBuilder() {
        return new PageableBuilder();
    }

    public PageableBuilder page(Integer page) {
        if (page == null || page < 0) return this;
        this.page = page;
        return this;
    }

    public PageableBuilder size(Integer size) {
        if (size == null || size == 0) return this;
        this.size = size;
        return this;
    }

    public Pageable build(boolean sortByCreationDate) {
        return (sortByCreationDate?
                PageRequest.of(page, size, Sort.Direction.DESC,"createdAt")
                : PageRequest.of(page, size));
    }

    public Pageable build() {
        return this.build(false);
    }
}
