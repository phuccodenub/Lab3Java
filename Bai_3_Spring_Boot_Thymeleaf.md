# BÀI 3 – XÂY DỰNG ỨNG DỤNG SPRING BOOT VÀ THYMELEAF

## MỤC TIÊU
- Hiểu Spring Boot, Spring Bean và IoC Container
- Làm việc với Controller trong Spring MVC
- Sử dụng Thymeleaf xây dựng giao diện
- Hoàn thành bài tập ứng dụng web CRUD cơ bản

---

## NỘI DUNG
1. Tổng quan Spring Bean
2. Làm việc với Controller
3. Sử dụng Thymeleaf
4. Bài tập thực hành (QUAN TRỌNG)

---

## 1. TỔNG QUAN SPRING BEAN

### 1.1 Spring Bean
- Là đối tượng Java được Spring quản lý
- Được khởi tạo, inject và quản lý vòng đời bởi Spring IoC Container

### 1.2 Spring IoC Container
- Quản lý các Bean
- Tự động inject dependency
- Giảm coupling giữa các class

### 1.3 Cách khai báo Spring Bean
```java
@Component
@Service
@Repository
@Controller
```

### 1.4 Scope của Bean
- singleton (mặc định)
- prototype
- request
- session

### 1.5 Dependency Injection
- Constructor Injection (khuyến nghị)
- Setter Injection
- Field Injection (@Autowired)

---

## 2. LÀM VIỆC VỚI CONTROLLER

### 2.1 Controller
- Xử lý request HTTP
- Trả về View (HTML) hoặc redirect

```java
@Controller
@RequestMapping("/home")
public class HomeController {
}
```

### 2.2 Mapping
- @GetMapping
- @PostMapping
- @PutMapping
- @DeleteMapping

### 2.3 Truyền dữ liệu sang View
```java
@GetMapping("/hello")
public String hello(Model model) {
    model.addAttribute("name", "Spring Boot");
    return "hello";
}
```

### 2.4 Nhận dữ liệu từ request
```java
@RequestParam
@PathVariable
```

### 2.5 Redirect & Forward
```java
return "redirect:/books";
return "forward:/books";
```

---

## 3. SỬ DỤNG THYMELEAF

### 3.1 Thymeleaf
- Template Engine cho Spring Boot
- Viết trực tiếp trong HTML
- Dễ đọc và dễ debug

### 3.2 Cấu trúc thư mục
```
src/main/resources/templates/
```

### 3.3 Cú pháp cơ bản
```html
<p th:text="${name}"></p>
```

| Thuộc tính | Ý nghĩa |
|----------|--------|
| th:text | Hiển thị dữ liệu |
| th:if | Điều kiện |
| th:each | Lặp |
| th:href | Link |
| th:value | Gán giá trị |

### 3.4 Vòng lặp
```html
<tr th:each="book : ${books}">
    <td th:text="${book.title}"></td>
</tr>
```

### 3.5 Form Binding
```html
<form th:action="@{/books/save}" th:object="${book}" method="post">
    <input th:field="*{title}" />
</form>
```

### 3.6 Layout & Fragment
```html
<div th:replace="layout :: header"></div>
```

---

## 4. BÀI TẬP THỰC HÀNH (ĐẦY ĐỦ – CHÍNH XÁC)

### YÊU CẦU
Xây dựng ứng dụng Spring Boot + Thymeleaf quản lý sách.

### 4.1 Entity
```java
public class Book {
    private Long id;
    private String title;
    private String author;
    private double price;
}
```

### 4.2 Controller
- GET /books – hiển thị danh sách
- GET /books/add – form thêm
- POST /books/save – lưu sách
- GET /books/edit/{id} – form sửa
- POST /books/update – cập nhật
- GET /books/delete/{id} – xóa

### 4.3 View (Thymeleaf)
- books.html: danh sách sách
- add.html: thêm sách
- edit.html: sửa sách

### 4.4 Yêu cầu kỹ thuật
- Sử dụng Model để truyền dữ liệu
- Sử dụng th:each, th:field
- Redirect sau khi submit form
- Không hard-code dữ liệu trong view

### 4.5 Nâng cao (khuyến nghị)
- Validation (@Valid)
- Layout Thymeleaf
- Service layer
- Kết nối DB (H2/MySQL)
- Bootstrap UI

---

## AGENT INSTRUCTIONS

```markdown
Bạn là Spring Boot Agent.
Mục tiêu: hoàn thành bài tập quản lý sách.

- Tạo project Spring Boot MVC
- Entity Book (id, title, author, price)
- Controller CRUD đầy đủ
- Thymeleaf chuẩn MVC
- Có redirect, comment rõ ràng
- Đề xuất cải tiến (validation, layout, service)
```

---

## KẾT LUẬN
Hoàn thành bài này giúp:
- Nắm vững Spring MVC
- Thành thạo Thymeleaf
- Làm được bài tập CRUD web cơ bản
