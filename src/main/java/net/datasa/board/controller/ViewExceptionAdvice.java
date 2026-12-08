package net.datasa.board.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.board.exception.BoardAccessDeniedException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * 화면 컨트롤러에서 난 예외를 직접 잡아 안내 화면을 만드는 곳.
 *
 * {@code @ControllerAdvice}는 여러 컨트롤러에 공통으로 적용된다.
 * basePackages로 화면 컨트롤러 패키지(controller)에만 적용 범위를 좁혔다.
 * (예외를 잡지 못하면 스프링 부트 오류 페이지(error/404.html, 5xx.html)로 넘어간다.)
 */
@Slf4j
@ControllerAdvice(basePackages = "net.datasa.board.controller")
public class ViewExceptionAdvice {

    /** 남의 글 수정·삭제 → 403 + 안내 화면 */
    @ExceptionHandler(BoardAccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String handleAccessDenied(BoardAccessDeniedException e, Model model) {
        log.info("[예외] 권한 없음: boardId={}", e.getBoardId());
        model.addAttribute("message", e.getMessage());
        model.addAttribute("boardId", e.getBoardId());
        return "error/403";
    }
}
