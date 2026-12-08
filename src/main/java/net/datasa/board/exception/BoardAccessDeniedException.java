package net.datasa.board.exception;

/**
 * 작성자 본인이 아닌 사람이 글을 수정·삭제하려 할 때 던지는 예외.
 *
 * {@code BoardNotFoundException}과 달리 {@code @ResponseStatus}를 붙이지 않았다.
 * 이 예외는 {@code ViewExceptionAdvice}의 {@code @ExceptionHandler}가 직접 잡아
 * <b>403</b> 상태와 안내 화면(error/403.html)을 만든다.
 */
public class BoardAccessDeniedException extends RuntimeException {

    private final Long boardId;

    public BoardAccessDeniedException(Long boardId) {
        super("본인이 쓴 글만 수정·삭제할 수 있습니다.");
        this.boardId = boardId;
    }

    /** 안내 화면에서 "글로 돌아가기" 링크를 만들 때 쓴다 */
    public Long getBoardId() {
        return boardId;
    }
}
