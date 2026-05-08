package com.tenco.myBlog._core.errors;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception400.class)
  @ResponseBody
  public String ex400(Exception400 e) {
    log.warn("400 Bad Request 발생 : {}" , e.getMessage());
    return Script.back(e.getMessage());
  }

  @ExceptionHandler(Exception401.class)
  @ResponseBody
  public String ex401(Exception401 e) {
    log.warn("401 Unauthorized 발생 : {}" , e.getMessage());
    return Script.href(e.getMessage(), "/login-form");
  }

  @ExceptionHandler(Exception403.class)
  @ResponseBody
  public String ex403(Exception403 e) {
    log.warn("403 Forbidden 발생 :  {}" , e.getMessage());
    return Script.back(e.getMessage());
  }

  @ExceptionHandler(Exception404.class)
  @ResponseBody
  public String ex404(Exception404 e) {
    log.warn("404 Not Found 발생 : {}", e.getMessage());
    return Script.back(e.getMessage());
  }

  @ExceptionHandler(Exception500.class)
  @ResponseBody
  public String ex500(Exception500 e) {
    log.warn("500 Internal Server Error : {}" , e.getMessage());
    return Script.back(e.getMessage());
  }


  public static class Script {
    public static String back(String msg) {
      return "<script>" +
          "alert('" + msg + "');" +
          "history.back();" +
          "</script>";
    }

    public static String href(String msg, String url) {
      return "<script>" +
          "alert('" + msg + "');" +
          "location.href='" + url + "';" +
          "</script>";
    }
  }

}
// 400 뒤로
// 401 로그인
// 403 뒤로
// 404 뒤로
// 500 500페이지가 뜨게 만들기