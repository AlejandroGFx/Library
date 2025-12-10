package org.example.library;

import java.util.ArrayList;
import java.util.List;

public class BookListMapper {

    public static List<BookResumeDTO> bookListToBookResumeDTOList(List<Book> books) {
        List<BookResumeDTO> bookResumeDTOList = new ArrayList<>();
        for (Book book : books) {
            BookResumeDTO bookResumeDTO = BookMapper.bookToBookResumeDTO(book);
            bookResumeDTOList.add(bookResumeDTO);
        }
        return  bookResumeDTOList;
    }

    public static List<BookDetailDTO> bookListToBookDetailDTOList(List<Book> bookList) {
        List<BookDetailDTO> bookDetailDTOList = new ArrayList<>();
        for (Book book : bookList) {
            BookDetailDTO bookDetailDTO = BookMapper.bookToBookDetailDTO(book);
            bookDetailDTOList.add(bookDetailDTO);
        }
        return bookDetailDTOList;
    }
}
