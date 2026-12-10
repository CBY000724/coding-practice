package com.example.board;


import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Sort;
@Controller
public class BoardController {
 private final PostRepository posts;
 public BoardController(PostRepository posts) { this.posts=posts; }
 public static class PostForm {
  @NotBlank(message="제목을 입력하세요.") @Size(max=200,message="제목은 200자 이하입니다.") private String title;
  @NotBlank(message="작성자를 입력하세요.") @Size(max=40,message="작성자는 40자 이하입니다.") private String author;
  @NotBlank(message="내용을 입력하세요.") @Size(max=10000,message="내용은 10000자 이하입니다.") private String content;
  public String getTitle(){return title;} public void setTitle(String v){title=v;}
  public String getAuthor(){return author;} public void setAuthor(String v){author=v;}
  public String getContent(){return content;} public void setContent(String v){content=v;}
 }
 @GetMapping("/") public String home(){return "redirect:/posts";}
 @GetMapping("/posts") public String list(Model m){m.addAttribute("posts",posts.findAll(Sort.by(Sort.Direction.DESC,"id")));return "posts/list";}
 @GetMapping("/posts/new") public String form(Model m){m.addAttribute("form",new PostForm());return "posts/form";}
 @PostMapping("/posts") public String create(@Valid @ModelAttribute("form") PostForm f,BindingResult errors){
  if(errors.hasErrors()) return "posts/form";
  Post p=posts.save(new Post(f.title.strip(),f.author.strip(),f.content.strip())); return "redirect:/posts/"+p.getId();
 }
 @GetMapping("/posts/{id}") public String detail(@PathVariable Long id,Model m){
  m.addAttribute("post",posts.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)));return "posts/detail";
 }
}
