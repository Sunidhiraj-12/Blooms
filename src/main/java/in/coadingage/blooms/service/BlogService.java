package in.coadingage.blooms.service;

import in.coadingage.blooms.dto.BlogRequest;
import in.coadingage.blooms.dto.BlogResponse;
import in.coadingage.blooms.dto.CategoryDetail;

import java.util.List;

public interface BlogService {

    List<CategoryDetail> getAllCategoriesWithSubCategories();

    void createBlog(BlogRequest request);

    BlogResponse getBlogById(String blogId);

    List<BlogResponse> getAllBlogs();

    Boolean deleteBlog(String blogId);

    BlogResponse updateBlog(BlogRequest request);

}
