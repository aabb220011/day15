# SpringMVC 复盘笔记

## 一、核心组件

| 组件 | 作用 |
|------|------|
| DispatcherServlet | 前端控制器，统一接收请求 |
| HandlerMapping | 根据URL找到对应的Controller方法 |
| HandlerAdapter | 调用Controller方法，适配参数 |
| ViewResolver | 将逻辑视图名解析为真实视图 |
| HandlerInterceptor | 拦截器，在前后执行额外逻辑 |

## 二、请求全链路
请求 → DispatcherServlet
→ HandlerMapping（查找处理器）
→ HandlerAdapter（执行处理器）
→ Interceptor.preHandle()
→ Controller方法执行
→ Interceptor.postHandle()
→ ViewResolver视图解析
→ Interceptor.afterCompletion()
→ 响应客户端

## 三、核心注解速查

| 注解 | 作用 |
|------|------|
| @RestController | 标注Controller，默认返回JSON |
| @RequestMapping | 映射URL |
| @GetMapping/@PostMapping | 简化HTTP方法映射 |
| @RequestParam | 接收Query参数 |
| @PathVariable | 接收路径变量 |
| @RequestBody | 接收JSON请求体 |
| @CrossOrigin | 解决跨域 |

## 四、统一响应封装

```java
@Data
public class Result<T> {
    private Integer code;
    private String message;
    private T data;
    
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }
}
## 五、全局异常处理
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        return Result.error(500, e.getMessage());
    }
}
六、CORS配置
```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
七、常见问题排错
错误现象	             原因	             解决方案
404	            URL错误或包未扫描	     检查@RequestMapping，添加@ComponentScan
参数接收不到	 注解使用错误	          GET用@RequestParam，路径参数用@PathVariable
JSON返回报错	缺少getter/setter	     添加Lombok的@Data
跨域失败	    未配置CORS	             添加@CrossOrigin或全局配置