package in.coadingage.blooms.controller;

import in.coadingage.blooms.Database;
import in.coadingage.blooms.dto.BlogRequest;
import in.coadingage.blooms.dto.BlogResponse;
import in.coadingage.blooms.dto.CategoryDetail;
import in.coadingage.blooms.models.Blog;
import in.coadingage.blooms.models.Status;
import in.coadingage.blooms.repository.BlogRepository;
import in.coadingage.blooms.service.impl.BlogServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/blog")
public class BlogController {

    // crud -- blog
    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private BlogServiceImpl blogService;

    @GetMapping("/categoriesWithSubCategory")
    public List<CategoryDetail> GetAllCategoriesWithSubCategories() {
        return blogService.getAllCategoriesWithSubCategories();
    }

    @PostMapping
    public void createBlog(@RequestBody BlogRequest blogRequest){
        blogService.createBlog(blogRequest);
    }

    @GetMapping
    public  BlogResponse getBlogById(@RequestParam String blogId){
        return blogService.getBlogById(blogId);
    }

    @GetMapping("/all")
    public List<BlogResponse> getBlogs(){
        return blogService.getAllBlogs();
    }

    @DeleteMapping
    public boolean deleteBlog(@RequestParam String blogId){
        return  blogService.deleteBlog(blogId);
    }

    @PutMapping
    public BlogResponse updateBlog(@RequestBody BlogRequest blogRequest){
        return blogService.updateBlog(blogRequest);
    }

}








//    @PostMapping
//    public void createBlog(BlogRequest blogRequest){
//        Blog blog = new Blog();
//
//        blog.setTitle(blogRequest.getTitle());
//        blog.setDescription(blogRequest.getDescription());
//        blog.setAuthorId(blogRequest.getAuthorId());
//        blog.setContent(blogRequest.getContent());
//        blog.setId(String.valueOf(System.currentTimeMillis()));
//        blog.setCreatedDTTM(LocalDateTime.now());
//        blog.setCateforyMappings(blogRequest.getCategoryMappings());
//
//        blog.setStatus(Status.INREVIEW.getDisplayName());
//
//        blogRepository.save(blog);
//    }
//
//    @GetMapping
//    public BlogResponse getBlogById(String blogId){
////        List<Blog> blogs = Database.getInstance().getBlogList();
//
//        Optional<Blog> blogOptional = blogRepository.findById(blogId);
//        BlogResponse blogResponse = new BlogResponse();
//
//        if(blogOptional.isPresent()){
//            Blog blog = blogOptional.get();
//            blogResponse.setTitle(blog.getTitle());
//            blogResponse.setAuthorId(blog.getAuthorId());
//            blogResponse.setContent(blog.getContent());
//            blogResponse.setDescription(blog.getDescription());
//            blogResponse.setCategoryMappings(blog.getCateforyMappings());
//
//            return blogResponse;
//        }
//
////        for (Blog blog : blogs) {
////            if(blog.getId().equals(blogId)){
////                blogResponse.setTitle(blog.getTitle());
////                blogResponse.setAuthorId(blog.getAuthorId());
////                blogResponse.setContent(blog.getContent());
////                blogResponse.setDescription(blog.getDescription());
////                blogResponse.setCategoryMappings(blog.getCateforyMappings());
////
////                return blogResponse;
////            }
////        }
//        return blogResponse;
//    }
//
//    @GetMapping("/all")
//    public List<BlogResponse> getBlogs(){
////        List<Blog> blogs = Database.getInstance().getBlogList();
//
//        List<Blog> blogs = blogRepository.findAll();
//        List<BlogResponse> blogResponses = new ArrayList<>();
//
//        for (Blog blog : blogs){
//            BlogResponse blogResponse = new BlogResponse();
//
//            blogResponse.setTitle(blog.getTitle());
//            blogResponse.setAuthorId(blog.getAuthorId());
//            blogResponse.setContent(blog.getContent());
//            blogResponse.setDescription(blog.getDescription());
//            blogResponse.setCategoryMappings(blog.getCateforyMappings());
//
//            blogResponses.add(blogResponse);
//        }
//        return blogResponses;
//    }
//
//    @DeleteMapping
//    public boolean deleteBlog(String blogId){
////        List<Blog> blogs = Database.getInstance().getBlogList();
////        for (Blog blog : blogs) {
////            if(blog.getId().equals(blogId)) {
////                blogs.remove(blog);
////                return true;
////            }
////        }
//
//        Optional<Blog> blogOptional = blogRepository.findById(blogId);
//        if(blogOptional.isPresent()){
//            blogRepository.deleteById(blogId);
//            return true;
//        }
//        return false;
//    }
//
//    @PutMapping
//    public BlogResponse updateBlog(BlogRequest blogRequest) {
//        BlogResponse blogResponseNew = new BlogResponse();
////        List<Blog> blogs = Database.getInstance().getBlogList();
//
//        List<Blog> blogs = blogRepository.findAll();
//        if(blogRequest.getAuthorId() == null){
//            return blogResponseNew;
//        }
//
//        for (Blog blog : blogs) {
//            blogResponseNew.setTitle(blogRequest.getTitle());
//            blogResponseNew.setAuthorId(blogRequest.getAuthorId());
//            blogResponseNew.setContent(blogRequest.getContent());
//            blogResponseNew.setDescription(blogRequest.getDescription());
//            blogResponseNew.setCategoryMappings(blogRequest.getCategoryMappings());
//
//            blog.setTitle(blogRequest.getTitle());
//            blog.setAuthorId(blogRequest.getAuthorId());
//            blog.setContent(blogRequest.getContent());
//            blog.setDescription(blogRequest.getDescription());
//            blog.setCateforyMappings(blogRequest.getCategoryMappings());
//
//            return blogResponseNew;
//        }
//        return blogResponseNew;
//    }
//}