package com.fasttrack.mappers;

import com.fasttrack.models.r2objects.Blog;
import com.fasttrack.models.request.BlogRequest;
import com.fasttrack.models.response.BlogResponse;
import org.mapstruct.*;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface BlogMapper {
    BlogResponse toResponse(Blog blog);
    @Mapping(source = "metaTitle",target = "meta.title")
    @Mapping(source = "metaDescription",target = "meta.description")
    Blog fromRequest(BlogRequest request);
    @Mapping(source = "metaTitle",target = "meta.title")
    @Mapping(source = "metaDescription",target = "meta.description")
    Blog partialUpdate(BlogRequest request, @MappingTarget Blog old);
}
