package in.coadingage.blooms.service.impl;

import in.coadingage.blooms.dto.BlogRequest;
import in.coadingage.blooms.dto.BlogResponse;
import in.coadingage.blooms.dto.CategoryDetail;
import in.coadingage.blooms.dto.SubCategoryDetail;
import in.coadingage.blooms.models.Blog;
import in.coadingage.blooms.models.Category;
import in.coadingage.blooms.models.Status;
import in.coadingage.blooms.models.SubCategory;
import in.coadingage.blooms.repository.BlogRepository;
import in.coadingage.blooms.repository.CategoryRepository;
import in.coadingage.blooms.repository.SubCategoryRepository;
import in.coadingage.blooms.service.BlogService;
import in.coadingage.blooms.utils.RandomIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BlogServiceImpl implements BlogService {

    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    public List<CategoryDetail> getAllCategoriesWithSubCategories() {

        List<CategoryDetail> categoryDetails = new ArrayList<>();

        List<Category> categories = categoryRepository.findByActiveTrue();

        categories.forEach(category -> {
            List<SubCategory> subCategories = subCategoryRepository.findAllByCategoryIDAndActiveTrue(category.getId());

            CategoryDetail categoryDetail = new CategoryDetail();
            categoryDetail.setCategoryId(category.getId());
            categoryDetail.setName(category.getName());

            List<SubCategoryDetail> subCategoryDetails = new ArrayList<>();

            subCategories.forEach(subCategory -> {
                SubCategoryDetail subCatDetail = new SubCategoryDetail();
                subCatDetail.setSubcategoryId(subCategory.getId());
                subCatDetail.setName(subCategory.getName());
                subCategoryDetails.add(subCatDetail);
            });

            categoryDetail.setSubCategoryDetailList(subCategoryDetails);

            categoryDetails.add(categoryDetail);
        });
        return categoryDetails;
    }

    @Override
    public void createBlog(BlogRequest request) {
        Blog blog = new Blog();
        blog.setCateforyMappings(request.getCategoryMappings());
        blog.setId(RandomIdUtils.generateRandomId(10));
        blog.setDescription(request.getDescription());
        blog.setTitle(request.getTitle());
        blog.setContent(request.getContent());
        blog.setAuthorId(request.getAuthorId());
        blog.setStatus(Status.PUBLISHED.getDisplayName());
        blog.setCreatedDTTM(LocalDateTime.now());

        blogRepository.save(blog);
    }

    @Override
    public BlogResponse getBlogById(String blogId) {
        BlogResponse response = new BlogResponse();
        Blog blog = blogRepository.findById(blogId).orElse(null);
        if (blog != null) {
            response.setTitle(blog.getTitle());
            response.setDescription(blog.getDescription());
            response.setContent(blog.getContent());
            response.setAuthorId(blog.getAuthorId());
            response.setCategoryMappings(blog.getCateforyMappings());
        }
        return response;
    }

    @Override
    public List<BlogResponse> getAllBlogs() {
        List<BlogResponse> responses = blogRepository.findAll().stream().map(blog -> {
            BlogResponse response = new BlogResponse();
            response.setTitle(blog.getTitle());
            response.setDescription(blog.getDescription());
            response.setContent(blog.getContent());
            response.setAuthorId(blog.getAuthorId());
            response.setCategoryMappings(blog.getCateforyMappings());
            return response;
        }).toList();
        return responses;
    }

    @Override
    public Boolean deleteBlog(String blogId) {
        if (!blogRepository.findById(blogId).isPresent()) {
            return false;
        }
        blogRepository.deleteById(blogId);
        return true;
    }

    @Override
    public BlogResponse updateBlog(BlogRequest request) {
        Blog blog = blogRepository.findById(request.getId()).orElse(null);
        if (blog != null) {
            blog.setTitle(request.getTitle());
            blog.setDescription(request.getDescription());
            blog.setContent(request.getContent());
            blog.setCateforyMappings(request.getCategoryMappings());

            blogRepository.save(blog);

            BlogResponse response = new BlogResponse();
            response.setTitle(blog.getTitle());
            response.setDescription(blog.getDescription());
            response.setContent(blog.getContent());
            response.setAuthorId(blog.getAuthorId());
            response.setCategoryMappings(blog.getCateforyMappings());

            return response;
        }
        return null;
    }



}
